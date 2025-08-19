package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDelegate;
import com.GlobalProxyLancet;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.model.ChallengeGuider;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10NB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10NB {
    public static final /* synthetic */ int LJIIL = 0;
    public final ViewGroup LIZ;
    public final WeakReference<Context> LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public SmartImageView LJ;
    public View LJFF;
    public TextView LJI;
    public TextView LJII;
    public View LJIIIIZZ;
    public String LJIIIZ;
    public ChallengeGuider LJIIJ;
    public int LJIIJJI;

    public final void LIZ() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view = this.LIZJ;
        if (view != null && (viewGroup2 = this.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
        }
        View view2 = this.LIZLLL;
        if (view2 != null && (viewGroup = this.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
        }
    }

    public final void LIZJ() throws Throwable {
        ViewGroup viewGroup;
        Context context = this.LIZIZ.get();
        if (context == null) {
            return;
        }
        View view = this.LIZLLL;
        if (view != null && (viewGroup = this.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            int i = C0XZV.LIZ;
            String string = context.getString(R.string.__res_0x7f112b55);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = context.getString(R.string.__res_0x7f116b78);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            DuxVacantView duxVacantViewLIZ = C0XZV.LIZ(context, string, string2, 0, false);
            this.LIZLLL = duxVacantViewLIZ;
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null) {
                viewGroup2.addView(duxVacantViewLIZ, new ViewGroup.LayoutParams(-1, -2));
            }
            View view2 = this.LIZLLL;
            if (view2 != null) {
                LayoutParamExtensionsKt.LJII(this.LJIIJJI + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), view2);
            }
            View view3 = this.LIZLLL;
            if (view3 != null) {
                view3.setVisibility(0);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a78, this.LIZ, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hoa);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            if (AppCompatDelegate.getDefaultNightMode() == 2) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084f99);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f084f98);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hn4);
            this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                LayoutParamExtensionsKt.LJII(this.LJIIJJI, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View view4 = this.LIZLLL;
            if (view4 != null) {
                view4.setVisibility(0);
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_empty_publish_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.ui.PostEmptyProfileGuideManager", "com.ss.android.ugc.aweme.profile.ui.PostEmptyProfileGuideManager", "showDefaultEmptyView", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10NB.LIZIZ():void");
    }

    public C10NB(Context context, ViewGroup viewGroup) {
        this.LIZ = viewGroup;
        this.LIZIZ = new WeakReference<>(context);
    }
}
