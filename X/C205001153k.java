package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.network.NetworkWrapper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.window.dialog.LuckyDogFlexibleDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.153k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C205001153k extends C153Z {
    public final /* synthetic */ LuckyDogFlexibleDialog b;

    @Override // X.C153Z
    public final void LIZ() throws JSONException {
        LuckyDogFlexibleDialog luckyDogFlexibleDialog = this.b;
        long j = luckyDogFlexibleDialog.r;
        String str = luckyDogFlexibleDialog.s;
        String str2 = luckyDogFlexibleDialog.u;
        long jCurrentTimeMillis = System.currentTimeMillis();
        LuckyDogFlexibleDialog luckyDogFlexibleDialog2 = this.b;
        AnonymousClass1535.LJFF((int) ((jCurrentTimeMillis - luckyDogFlexibleDialog2.w) / 1000), j, str, str2, luckyDogFlexibleDialog2.f8139t);
        final String str3 = this.b.v;
        synchronized (C204986152v.class) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ackSettingsPopupReq, callbackUrl = ");
            sb.append(str3);
            LuckyDogLogger.i("LuckyDogFlexibleDialogManager", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(str3)) {
                if (SystemClock.elapsedRealtime() - C204986152v.LIZ >= 5000) {
                    C204986152v.LIZ = SystemClock.elapsedRealtime();
                    LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                    Runnable runnable = new Runnable() { // from class: X.0fri
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                String strBody = NetworkWrapper.executePost(str3, (Map<String, String>) null).body();
                                if (TextUtils.isEmpty(strBody)) {
                                    LuckyDogLogger.i("LuckyDogFlexibleDialogManager", "callback response is null ");
                                    return;
                                }
                                JSONObject jSONObject = new JSONObject(strBody);
                                int iOptInt = jSONObject.optInt("err_no", -1);
                                String strOptString = jSONObject.optString("err_tips");
                                LuckyDogLogger.i("LuckyDogFlexibleDialogManager", "errNo = " + iOptInt + ", errTips = " + strOptString);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    C1146870fqE.LIZ.getClass();
                                    ToastUtil.showToast(LuckyDogSDKConfigManager.LIZIZ(), strOptString);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.di.LuckyDogFlexibleDialogManager$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                LuckyDogLogger.e("LuckyDogFlexibleDialogManager", "callback request exception:" + e);
                            }
                        }
                    };
                    luckyDogSDKConfigManager.getClass();
                    LuckyDogSDKConfigManager.LIZ(runnable);
                }
            }
        }
        C043B.LIZ(new AnimatorListenerAdapter() { // from class: X.153p
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C204986152v.LIZJ(this.a.b.q);
                this.a.b.finish();
            }
        }, this.b.c);
        C151E.LJFF(this.b.r, "", "native click open", "native click open", true);
    }

    public C205001153k(LuckyDogFlexibleDialog luckyDogFlexibleDialog) {
        this.b = luckyDogFlexibleDialog;
    }
}
