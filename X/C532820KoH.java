package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.aweme.sticker.types.upload_image.StickerUploadImageProcessorImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532820KoH extends C0RQ2 implements C0ROB, ByteXGenericLifecycleObserver {
    public final IStickerUploadImageProcessor b;
    public Effect c;

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return true;
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.c = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C532820KoH(StickerUploadImageProcessorImpl processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.b = processor;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Effect effect;
        String effectId;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect2 = session.LIZ;
        this.c = effect2;
        if (C699860RQn.LJIILIIL(effect2, "needDraftCacheDir") && (effect = this.c) != null && (effectId = effect.getEffectId()) != null && effectId.length() != 0) {
            this.b.createEffectCachePath(this.c);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00ff: INVOKE 
      (r4v2 ?? I:com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor)
      (r1v1 ?? I:int)
      (r2 I:int)
      (r3 I:java.util.List)
     INTERFACE call: com.ss.android.ugc.aweme.sticker.presenter.handler.IStickerUploadImageProcessor.sendUriListToEffect(int, int, java.util.List):void A[MD:(int, int, java.util.List<java.lang.String>):void (m)] (LINE:67567871), block:B:47:0x00d4 */
    @Override // X.C0ROB
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        int iSendUriListToEffect;
        String effectId;
        String effectId2;
        String effectId3;
        String effectId4;
        if (i == 69) {
            if (str != null && str.length() != 0 && i2 == 3) {
                String effectId5 = null;
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i4 = 0; i4 < length; i4++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i4);
                            if (TextUtils.isEmpty(strOptString)) {
                                this.b.sendUriListToEffect(i2, i3, new ArrayList());
                                IStickerUploadImageProcessor iStickerUploadImageProcessor = this.b;
                                Effect effect = this.c;
                                if (effect != null) {
                                    effectId4 = effect.getEffectId();
                                } else {
                                    effectId4 = null;
                                }
                                IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(iStickerUploadImageProcessor, false, effectId4, null, 10001, "RealTimeDuetSticker onMessageReceived path empty", 4, null);
                                return;
                            }
                            Intrinsics.checkNotNull(strOptString);
                            arrayList.add(strOptString);
                        }
                        if (arrayList.size() == 0) {
                            this.b.sendUriListToEffect(i2, i3, new ArrayList());
                            IStickerUploadImageProcessor iStickerUploadImageProcessor2 = this.b;
                            Effect effect2 = this.c;
                            if (effect2 != null) {
                                effectId3 = effect2.getEffectId();
                            } else {
                                effectId3 = null;
                            }
                            IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(iStickerUploadImageProcessor2, false, effectId3, null, 10003, "RealTimeDuetSticker onMessageReceived path list empty", 4, null);
                            return;
                        }
                        IStickerUploadImageProcessor iStickerUploadImageProcessor3 = this.b;
                        Effect effect3 = this.c;
                        if (effect3 != null) {
                            effectId2 = effect3.getEffectId();
                        } else {
                            effectId2 = null;
                        }
                        iStickerUploadImageProcessor3.uploadImageList(i2, i3, arrayList, effectId2);
                        return;
                    }
                    this.b.sendUriListToEffect(i2, i3, new ArrayList());
                    IStickerUploadImageProcessor iStickerUploadImageProcessor4 = this.b;
                    Effect effect4 = this.c;
                    if (effect4 != null) {
                        effectId = effect4.getEffectId();
                    } else {
                        effectId = null;
                    }
                    IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(iStickerUploadImageProcessor4, false, effectId, null, 10001, "RealTimeDuetSticker onMessageReceived path list null", 4, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ha.pit7", "omerec3", "org/json/JSONException", ProfileManager.VERSION);
                    C418520GMl c418520GMl = C418520GMl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RealTimeDuetSticker onMessageReceived parse error: ");
                    sb.append(e.getMessage());
                    C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
                    3.b.sendUriListToEffect(i2, iSendUriListToEffect, new ArrayList());
                    IStickerUploadImageProcessor iStickerUploadImageProcessor5 = 3.b;
                    Effect effect5 = 3.c;
                    if (effect5 != null) {
                        effectId5 = effect5.getEffectId();
                    }
                    Integer numValueOf = Integer.valueOf(BuildConfig.VERSION_CODE);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("RealTimeDuetSticker onMessageReceived json parse error: ");
                    sb2.append(e.getMessage());
                    IStickerUploadImageProcessor.DefaultImpls.mobPitayaDuetEffectUpload$default(iStickerUploadImageProcessor5, false, effectId5, null, numValueOf, StringBuilderCache.release(sb2), 4, null);
                }
            }
        }
    }
}
