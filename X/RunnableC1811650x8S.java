package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1811650x8S implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ C1811640x8R b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ View e;

    public RunnableC1811650x8S(Context context, C1811640x8R c1811640x8R, String str, String str2, View view) {
        this.a = context;
        this.b = c1811640x8R;
        this.c = str;
        this.d = str2;
        this.e = view;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i;
        int i2;
        float fLJII;
        if (Intrinsics.areEqual(XQContextImpl.LJIIIIZZ().getCurrentActivity(), this.a)) {
            XrFeedShareSceneManager.a.getClass();
            if (XrFeedShareSceneManager.LJJI()) {
                final C1811640x8R c1811640x8R = this.b;
                final String str = this.c;
                View view = this.e;
                c1811640x8R.getClass();
                Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
                if (currentActivity != null) {
                    View view2 = View.inflate(XQContextImpl.LJIIIIZZ().getCurrentActivity(), R.layout.__res_0x7f0d452f, null);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.kc3);
                    if (textView != null) {
                        textView.setText(str);
                    }
                    final LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ic8);
                    lottieAnimationView.setRepeatCount(-1);
                    lottieAnimationView.playAnimation();
                    C0OA4 c0oa4 = new C0OA4(currentActivity);
                    Intrinsics.checkNotNull(view2);
                    Intrinsics.checkNotNullParameter(view2, "view");
                    c0oa4.LJIIIZ = view2;
                    c0oa4.LIZLLL = false;
                    c0oa4.LJ = true;
                    c0oa4.LJIJ = false;
                    c0oa4.LJII = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
                    if (XrFeedShareSceneManager.LJJIIJ()) {
                        i = 10;
                    } else {
                        i = 65;
                    }
                    c0oa4.LJFF = -C1814130xCS.LIZ(i).intValue();
                    if (XrFeedShareSceneManager.LJJIIJ()) {
                        i2 = -C1814130xCS.LIZ(10).intValue();
                    } else {
                        i2 = 0;
                    }
                    c0oa4.LJI = i2;
                    if (XrFeedShareSceneManager.LJJIIJ()) {
                        fLJII = 0.0f;
                    } else {
                        fLJII = C1822360xPj.LJII(60);
                    }
                    c0oa4.LIZIZ = fLJII;
                    c0oa4.LJIIIIZZ = false;
                    c0oa4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(currentActivity.getResources(), R.color.__res_0x7f06253d);
                    c0oa4.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(currentActivity.getResources(), R.color.ConstTextInverse);
                    c0oa4.LJIILJJIL = new C05CJ() { // from class: X.0x8T
                        @Override // X.C05CJ
                        public final void clickBubble() throws JSONException {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            long j = jElapsedRealtime - C1811700x8X.LIZ;
                            if (j > 800) {
                                C1811700x8X.LIZ = jElapsedRealtime;
                                String str2 = C1817500xHt.LIZ;
                                String str3 = str;
                                JSONObject jSONObject = new JSONObject();
                                if (str3 != null) {
                                    try {
                                        jSONObject.put("name", str3);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplaccle", "org/json/JSONException", ProfileManager.VERSION);
                                    }
                                }
                                C1817500xHt.LJJIIZI("livesdk_coplay_share_video_bubble_click", jSONObject);
                                C0OA2 c0oa2 = c1811640x8R.LIZIZ;
                                if (c0oa2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa2);
                                }
                                IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback = c1811640x8R.LIZLLL;
                                if (xrTogetherFeedActivityCallback != null) {
                                    xrTogetherFeedActivityCallback.onConsumed();
                                    return;
                                }
                                return;
                            }
                            if (j < 0) {
                                C1811700x8X.LIZ = 0L;
                            }
                        }
                    };
                    c0oa4.LJIILL = new C0OA7() { // from class: X.0x8V
                        @Override // X.C0OA7
                        public final void bubbleDismiss() {
                            lottieAnimationView.cancelAnimation();
                        }
                    };
                    C0OA2 c0oa2 = new C0OA2(c0oa4);
                    c1811640x8R.LIZIZ = c0oa2;
                    C1811010x7Q.LIZ(c0oa2, 300, view, 48);
                    String str2 = C1817500xHt.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    if (str != null) {
                        try {
                            jSONObject.put("name", str);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplacse", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                    C1817500xHt.LJJIIZI("livesdk_coplay_share_video_bubble_show", jSONObject);
                    return;
                }
                return;
            }
        }
        C1811640x8R c1811640x8R2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        View view3 = this.e;
        Context context = this.a;
        c1811640x8R2.getClass();
        XQContext.INSTANCE.getMainHandler().postDelayed(new RunnableC1811650x8S(context, c1811640x8R2, str3, str4, view3), 1000L);
    }
}
