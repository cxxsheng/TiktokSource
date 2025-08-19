package X;

import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.folder.step.StepChooseFavorites;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19266210Iv extends C10GH {
    public static boolean LJII;
    public static final C19266210Iv LJFF = new C19266210Iv();
    public static String LJI = "favourite_folder";
    public static C10GH LJIIIIZZ = StepChooseFavorites.LJFF;

    @Override // X.C10GH
    public final C10GH LIZIZ() {
        return LJIIIIZZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.String] */
    @Override // X.C10GH
    public final void LJ() {
        String string;
        FragmentActivity fragmentActivity;
        Object parent;
        LJII = false;
        Activity activityLIZ = C10GH.LIZ();
        View view = null;
        if (activityLIZ == null && (activityLIZ = AppMonitor.INSTANCE.getTopResumeActivity()) == null) {
            CrashlyticsWrapper.log(6, "FStepAfterVideoFavored", "create popView failed because the context is null");
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = LJI;
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activityLIZ, C19267210Jf.LIZIZ);
            builder.setLeftTitle("收藏成功");
            builder.setLeftIcon(R.drawable.__res_0x7f082b89);
            if (C19252910Ds.LIZ().LJIIZILJ.getBoolean("no_extra_height", false)) {
                builder.setUseDefaultAnchorView(false);
                builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 46, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (C19252910Ds.LIZ().LJJIFFI) {
                LJI = "play_later";
                objectRef.element = "play_later";
                string = "加入“稍后再看”";
            } else {
                string = ResUtilKt.getString(R.string.__res_0x7f117b1f);
            }
            builder.setRightTitle(string);
            builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(159));
            builder.setPopViewClickAction(new ALambdaS922S0100000_38(objectRef, (Ref.ObjectRef<String>) 303));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.10Iw
                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    if (!C19266210Iv.LJII) {
                        C19266210Iv.LJFF.LIZLLL.LJ();
                    }
                }
            });
            builder.setOutsideTouchable(true);
            if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null && IPadMultiScreenDelegate.INSTANCE.isMultiSplitScreenOpen(fragmentActivity)) {
                View viewLJIILL = C1068910doU.LIZIZ.LJIILL(fragmentActivity);
                if (viewLJIILL != null) {
                    parent = viewLJIILL.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof ViewGroup) {
                    view = (View) parent;
                }
                builder.setAnchorView(view);
            }
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            if (duxPopupNoticeBuild != null) {
                duxPopupNoticeBuild.show();
            }
        }
        C10H8.LJIIJ(LJI, C19252910Ds.LIZ().LJIJJ);
        LJI = "favourite_folder";
    }

    @Override // X.C10GH
    public final void LJFF(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJIIIIZZ = c10gh;
    }
}
