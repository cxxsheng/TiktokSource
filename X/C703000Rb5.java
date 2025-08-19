package X;

import android.app.Application;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Rb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703000Rb5 {
    public static final C703000Rb5 LIZLLL = new C703000Rb5();
    public C0GU1 LIZ;
    public Effect LIZIZ;
    public int LIZJ = -1;

    public static C0GU1 LIZIZ(C703000Rb5 c703000Rb5) {
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        if (c703000Rb5.LIZ == null) {
            c703000Rb5.LIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
        }
        C0GU1 c0gu1 = c703000Rb5.LIZ;
        Intrinsics.checkNotNull(c0gu1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.effectplatform.IEffectPlatform");
        return c0gu1;
    }

    public static String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("live_sticker_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.l.liv131", "gsclivefid", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final MutableLiveData LIZ(String str) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        if (str != null && str.length() != 0) {
            LIZIZ(this).LIZJ(CollectionsKt__CollectionsKt.mutableListOf(str), false, null, new IFetchEffectListListener() { // from class: X.0Rb4
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> list2 = list;
                    if (ListUtils.isEmpty(list2)) {
                        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                        return;
                    }
                    Intrinsics.checkNotNull(list2);
                    boolean z = false;
                    if (list2.get(0) == null) {
                        mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.ERROR, null));
                        return;
                    }
                    this.LIZIZ = list2.get(0);
                    C703000Rb5 c703000Rb5 = this;
                    c703000Rb5.LIZJ = 2;
                    if (c703000Rb5.LIZIZ != null) {
                        z = true;
                    }
                    mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, new Pair(Boolean.valueOf(z), 2)));
                    C703000Rb5.LIZIZ(this).fetchEffect(this.LIZIZ, new IFetchEffectListener() { // from class: X.0Rb9
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Effect effect) {
                        }
                    });
                }
            });
            return mutableLiveData;
        }
        return mutableLiveData;
    }
}
