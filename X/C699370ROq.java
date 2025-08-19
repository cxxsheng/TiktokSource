package X;

import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ROq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699370ROq {
    public final FragmentActivity LIZ;
    public final LifecycleOwner LIZIZ;
    public final ShortVideoContext LIZJ;
    public final C0RPK LIZLLL;
    public final C699380ROr LJ;

    public final boolean LIZIZ() {
        if (!TextUtils.isEmpty(this.LIZJ.Q4)) {
            try {
                JSONObject jSONObject = new JSONObject(this.LIZJ.Q4);
                String strOptString = jSONObject.optString("effect_key");
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "effect_meta_info_value");
                C0RPK c0rpk = this.LIZLLL;
                Intrinsics.checkNotNull(strOptString);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                c0rpk.setRenderCacheString(strOptString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.eff15.eff16", "seefconmet1i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0RP3] */
    public final void LIZ(final C0RPQ c0rpq) {
        if (!TextUtils.isEmpty(this.LIZJ.U4)) {
            try {
                final JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(this.LIZJ.U4), "effect_image_list");
                if (jSONArray != null && jSONArray.length() > 0) {
                    int length = jSONArray.length();
                    for (final int i = 0; i < length; i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                        final String strOptString = jSONObject.optString("effect_key");
                        String strOptString2 = jSONObject.optString("effect_image_value");
                        FragmentActivity fragmentActivity = this.LIZ;
                        Intrinsics.checkNotNull(strOptString2);
                        C537990Kwc.LIZ(fragmentActivity, strOptString2, new C0RPD(strOptString, i, jSONArray, c0rpq) { // from class: X.0RP3
                            public final /* synthetic */ int b;
                            public final /* synthetic */ JSONArray c;
                            public final /* synthetic */ C0RPQ d;

                            @Override // X.C0RPD, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo downloadInfo) {
                                super.onSuccessed(downloadInfo);
                                if (downloadInfo != null) {
                                    C699370ROq c699370ROq = this.a;
                                    int i2 = this.b;
                                    JSONArray jSONArray2 = this.c;
                                    C0RPQ c0rpq2 = this.d;
                                    C0RPK c0rpk = c699370ROq.LIZLLL;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(downloadInfo.getSavePath());
                                    sb.append(downloadInfo.getName());
                                    StringBuilderCache.release(sb);
                                    c0rpk.LIZ();
                                    if (i2 == jSONArray2.length() - 1 && c0rpq2 != null) {
                                        c0rpq2.onSuccess();
                                    }
                                }
                            }

                            {
                                this.b = i;
                                this.c = jSONArray;
                                this.d = c0rpq;
                            }
                        });
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.eff15.eff16", "seefconim", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C699370ROq(AppCompatActivity activity, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext, C0RPF effectProcessor, C699380ROr effectConfigViewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(effectProcessor, "effectProcessor");
        Intrinsics.checkNotNullParameter(effectConfigViewModel, "effectConfigViewModel");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = effectProcessor;
        this.LJ = effectConfigViewModel;
    }
}
