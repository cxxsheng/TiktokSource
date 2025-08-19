package X;

import android.app.Activity;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintSet;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.RecordPageEnableAndInflater;
import com.ss.android.ugc.aweme.toolbar.TouchSensitiveConstraintLayout;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Qj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682520Qj9 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(AbstractC682440Qj1 abstractC682440Qj1) {
        RecordDockBarSlotItemStyle recordDockBarSlotItemStyleLJI = abstractC682440Qj1.LJI();
        if (recordDockBarSlotItemStyleLJI instanceof RecordDockBarSlotItemStyle.SingleSlotItemStyle) {
            return R.layout.__res_0x7f0d4444;
        }
        if (recordDockBarSlotItemStyleLJI instanceof InterfaceC682530QjA) {
            return R.layout.__res_0x7f0d4442;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewGroup LIZ(AbstractC682440Qj1 slotItem, Activity activity, LayoutInflater layoutInflater, TouchSensitiveConstraintLayout dockBarRoot) {
        ViewGroup viewGroup;
        float f;
        Intrinsics.checkNotNullParameter(slotItem, "slotItem");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(dockBarRoot, "dockBarRoot");
        if (ToolsPreloadConfig.LIZIZ(false, false) && C687690QrU.LIZJ()) {
            View viewLIZIZ = C687690QrU.LIZIZ(LIZIZ(slotItem), activity);
            Intrinsics.checkNotNull(viewLIZIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZIZ;
        } else if ((activity instanceof C0QLV) && (RecordPageEnableAndInflater.LIZIZ() || RecordPageEnableAndInflater.LIZ())) {
            View viewLIZ = ((C0QLV) activity).getInflater().LIZ(LIZIZ(slotItem));
            Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewLIZ;
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, LIZIZ(slotItem), null, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        viewGroup.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarLayoutUtils.addSlotItemView()");
        dockBarRoot.addView(viewGroup);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(dockBarRoot);
        RecordDockBarSlotItemStyle.LOCATION location = slotItem.LJI().getLocation();
        RecordDockBarSlotItemStyle.LOCATION location2 = RecordDockBarSlotItemStyle.LOCATION.LEFT;
        if (location == location2) {
            constraintSet.connect(viewGroup.getId(), 3, 0, 3);
            constraintSet.connect(viewGroup.getId(), 4, R.id.yqt, 3);
            constraintSet.connect(viewGroup.getId(), 6, 0, 6);
            constraintSet.connect(viewGroup.getId(), 7, R.id.yq4, 6);
        } else {
            constraintSet.connect(viewGroup.getId(), 3, 0, 3);
            constraintSet.connect(viewGroup.getId(), 4, R.id.yqt, 3);
            constraintSet.connect(viewGroup.getId(), 6, R.id.yq4, 7);
            constraintSet.connect(viewGroup.getId(), 7, 0, 7);
        }
        constraintSet.constrainHeight(viewGroup.getId(), 0);
        constraintSet.constrainWidth(viewGroup.getId(), 0);
        constraintSet.LJFF(viewGroup.getId(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 154, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int id = viewGroup.getId();
        if (slotItem.LJI().getLocation() == location2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        constraintSet.setHorizontalBias(id, f);
        constraintSet.applyTo(dockBarRoot);
        dockBarRoot.requestLayout();
        RecordDockBarSlotItemStyle recordDockBarSlotItemStyleLJI = slotItem.LJI();
        if (recordDockBarSlotItemStyleLJI instanceof RecordDockBarSlotItemStyle.SingleSlotItemStyle) {
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.d0e);
            RecordDockBarSlotItemStyle.SingleSlotItemStyle singleSlotItemStyle = (RecordDockBarSlotItemStyle.SingleSlotItemStyle) recordDockBarSlotItemStyleLJI;
            Intrinsics.checkNotNull(simpleDraweeView);
            int i = C681700Qhp.LIZ[singleSlotItemStyle.getSize().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    float f2 = 58;
                    C421580GYf.LIZIZ(simpleDraweeView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    C421580GYf.LIZ(simpleDraweeView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            } else {
                float f3 = 56;
                C421580GYf.LIZIZ(simpleDraweeView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                C421580GYf.LIZ(simpleDraweeView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            singleSlotItemStyle.LIZ(simpleDraweeView);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._104_res_0x7f0ab603);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            singleSlotItemStyle.LJFF((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else if (recordDockBarSlotItemStyleLJI instanceof InterfaceC682530QjA) {
            InterfaceC682530QjA interfaceC682530QjA = (InterfaceC682530QjA) recordDockBarSlotItemStyleLJI;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e6f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            interfaceC682530QjA.LIZIZ((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e6j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            interfaceC682530QjA.LJ((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        slotItem.LJI().LIZLLL(viewGroup);
        return viewGroup;
    }
}
