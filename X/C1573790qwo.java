package X;

import Y.AUListenerS174S0300000_44;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.net.Uri;
import android.view.animation.AccelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1573790qwo {
    public final VideoItemParams LIZ;
    public Uri LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public Map<String, String> LJ;

    public final void LIZ() {
        float f = this.LIZJ;
        if (f <= 0.0f) {
            f = this.LIZLLL / 2;
        }
        C21588719Uc c21588719Uc = new C21588719Uc(0.0f, f, PanelType.UNKNOWN);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f - this.LIZLLL, f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS174S0300000_44(valueAnimatorOfFloat, c21588719Uc, this, 1));
        valueAnimatorOfFloat.start();
    }

    public final void LIZIZ() {
        if (this.LIZJ <= 0.0f || this.LIZLLL <= 0.0f) {
            return;
        }
        FragmentActivity activity = this.LIZ.fragment.getActivity();
        if (activity == null) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (!(currentActivity instanceof FragmentActivity) || (activity = (FragmentActivity) currentActivity) == null) {
                return;
            }
        }
        try {
            AnnieX annieX = AnnieX.INSTANCE;
            ALambdaS504S0200000_31 aLambdaS504S0200000_31 = new ALambdaS504S0200000_31(activity, this, 66);
            annieX.getClass();
            C1535710pxO c1535710pxOLIZ = AnnieX.LIZ(aLambdaS504S0200000_31);
            Map<String, String> map = this.LJ;
            if (map != null) {
                c1535710pxOLIZ.LIZ().updateGlobalProps(map);
            }
            String string = this.LIZIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c1535710pxOLIZ.LIZIZ(string);
            c1535710pxOLIZ.LIZLLL("annie_x_dialog");
            LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot13.AnniexBottomDialogDelegate", "s", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1573790qwo(com.ss.android.ugc.aweme.feed.model.VideoItemParams r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.<init>()
            r4.LIZ = r5
            android.net.Uri r0 = android.net.Uri.parse(r6)
            r4.LIZIZ = r0
            androidx.fragment.app.Fragment r0 = r5.fragment
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L23
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
        L23:
            int r3 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            android.net.Uri r1 = r4.LIZIZ
            java.lang.String r0 = "height_percent"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L62
            java.lang.Integer r0 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r0 == 0) goto L62
            int r0 = r0.intValue()
            r2 = 100
            if (r0 >= r2) goto L62
            float r1 = (float) r3
            float r0 = (float) r0
            float r1 = r1 * r0
            float r0 = (float) r2
        L43:
            float r1 = r1 / r0
        L44:
            r4.LIZJ = r1
            androidx.fragment.app.Fragment r0 = r5.fragment
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            if (r0 != 0) goto L54
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
        L54:
            int r0 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            float r0 = (float) r0
            r4.LIZLLL = r0
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()
            r4.LJ = r0
            return
        L62:
            android.net.Uri r1 = r4.LIZIZ
            java.lang.String r0 = "height"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto L89
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r0)
            if (r0 == 0) goto L89
            float r2 = r0.floatValue()
            float r0 = (float) r3
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L89
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r1 = android.util.TypedValue.applyDimension(r0, r2, r1)
            goto L44
        L89:
            float r1 = (float) r3
            r0 = 2
            float r0 = (float) r0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1573790qwo.<init>(com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):void");
    }
}
