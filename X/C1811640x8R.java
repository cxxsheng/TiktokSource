package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1811640x8R {
    public static final /* synthetic */ int LJFF = 0;
    public C0OA2 LIZ;
    public C0OA2 LIZIZ;
    public final HashMap<String, Boolean> LIZJ = new HashMap<>();
    public IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback LIZLLL;
    public IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo LJ;

    public final void LIZIZ(View parent, boolean z, final Function0<Unit> onclick) {
        int i;
        float fLJII;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onclick, "onclick");
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        C1815710xF0 c1815710xF0 = C1815710xF0.LIZJ;
        int i2 = 0;
        if (c1815710xF0.LJ().getBoolean("long_video_tag", false)) {
            return;
        }
        View view = View.inflate(XQContextImpl.LJIIIIZZ().getCurrentActivity(), R.layout.__res_0x7f0d4539, null);
        XrRtcLogger.LIZ.LJI("XrFeedShareGuideController", "showLongVideoGuide");
        C0OA4 c0oa4 = new C0OA4(currentActivity);
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        c0oa4.LJIIIZ = view;
        c0oa4.LIZLLL = false;
        c0oa4.LJ = true;
        c0oa4.LJIIIIZZ = false;
        c0oa4.LJIJ = false;
        c0oa4.LJII = 5000L;
        if (z) {
            i = 10;
        } else {
            i = 65;
        }
        c0oa4.LJFF = -C1814130xCS.LIZ(i).intValue();
        if (z) {
            i2 = -C1814130xCS.LIZ(10).intValue();
        }
        c0oa4.LJI = i2;
        if (z) {
            fLJII = 0.0f;
        } else {
            fLJII = C1822360xPj.LJII(60);
        }
        c0oa4.LIZIZ = fLJII;
        c0oa4.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(currentActivity.getResources(), R.color.__res_0x7f06253d);
        c0oa4.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(currentActivity.getResources(), R.color.ConstTextInverse);
        c0oa4.LJIILJJIL = new C05CJ() { // from class: X.0x8U
            @Override // X.C05CJ
            public final void clickBubble() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - C1811700x8X.LIZ;
                if (j > 800) {
                    C1811700x8X.LIZ = jElapsedRealtime;
                    C0OA2 c0oa2 = this.LIZ.LIZ;
                    if (c0oa2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0oa2);
                    }
                    onclick.invoke();
                    return;
                }
                if (j >= 0) {
                    return;
                }
                C1811700x8X.LIZ = 0L;
            }
        };
        C0OA2 c0oa2 = new C0OA2(c0oa4);
        this.LIZ = c0oa2;
        C1811010x7Q.LIZ(c0oa2, 250, parent, 48);
        c1815710xF0.LJ().LIZ(Boolean.TRUE, "long_video_tag");
    }

    public final void LIZ(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback, View parent, Context context) {
        String aweme_id;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = xrTogetherFeedActivityInfo;
        if (xrTogetherFeedActivityInfo != null && (aweme_id = xrTogetherFeedActivityInfo.getAweme_id()) != null) {
            Boolean bool = this.LIZJ.get(aweme_id);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2) && xrTogetherFeedActivityInfo.getText() != null) {
                this.LIZLLL = xrTogetherFeedActivityCallback;
                XQContext.INSTANCE.getMainHandler().postDelayed(new RunnableC1811650x8S(context, this, xrTogetherFeedActivityInfo.getText(), xrTogetherFeedActivityInfo.getTag(), parent), ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                this.LIZJ.put(aweme_id, bool2);
            }
        }
    }
}
