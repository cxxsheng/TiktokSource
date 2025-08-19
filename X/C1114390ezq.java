package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import kotlin.jvm.internal.ALambdaS233S0300000_10;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0ezq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114390ezq {
    public static final C1114390ezq LIZ = new C1114390ezq();

    /* JADX WARN: Type inference failed for: r0v15, types: [T, com.bytedance.dux.popupNotice.DuxPopupNotice] */
    public static DuxPopupNotice LIZ(FragmentActivity activity, final IPushPermissionGuideData pushPermissionGuideData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(activity, new NoticeBiz() { // from class: X.18Ol
        });
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(activity);
        simpleDraweeView.setActualImageResource(R.drawable.__res_0x7f0851c9);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new ViewGroup.LayoutParams(DuxUnitExtensionKt.dp2px(40), DuxUnitExtensionKt.dp2px(40)));
        builder.setLeftView(simpleDraweeView);
        builder.setLeftTitle("开启消息通知");
        builder.setLeftSubTitle("及时收到关注的人更新提醒");
        builder.setUseButtonStyleAtEnd(true);
        builder.setRightTitle("去开启");
        builder.setRightTextAttrs(new ALambdaS248S0300000_25(objectRef, (Ref.ObjectRef<DuxPopupNotice>) pushPermissionGuideData, (IPushPermissionGuideData) activity, (FragmentActivity) 25));
        builder.setRightIconAttrs(new ALambdaS233S0300000_10(objectRef, (Ref.ObjectRef<DuxPopupNotice>) activity, (FragmentActivity) pushPermissionGuideData, (IPushPermissionGuideData) 4));
        builder.setDuration(5000L);
        builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0IJG
            @Override // X.InterfaceC2285111EPq
            public final void LIZJ(DuxPopupNotice obj) {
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
            public final void LIZLLL(DuxPopupNotice obj) {
                Intrinsics.checkNotNullParameter(obj, "obj");
                C15GE.LIZ(pushPermissionGuideData.getEnterFrom(), "bottom_banner", "show", "popup_notice", null);
            }
        });
        ?? Build = builder.build();
        Build.show();
        objectRef.element = Build;
        return Build;
    }
}
