package X;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.widget.TintTypedArray;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WHE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WHE extends PopupWindow {
    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2);
            return;
        }
        ModalEventMonitor.record(2, C0WHE.class.getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ(this, view);
        }
        LIZ(this, view, i, i2);
    }

    public C0WHE(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, new int[]{R.attr.popupBackground, R.attr.popupAnimationStyle, com.ss.android.ugc.aweme.R.attr.__res_0x7f040980}, i, i2);
        if (tintTypedArrayObtainStyledAttributes.hasValue(2)) {
            C1CK2.LIZJ(this, tintTypedArrayObtainStyledAttributes.getBoolean(2, false));
        }
        setBackgroundDrawable(tintTypedArrayObtainStyledAttributes.getDrawable(0));
        tintTypedArrayObtainStyledAttributes.recycle();
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, C0WHE.class.getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZIZ(this, view);
        }
        LIZIZ(this, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
    }

    @Override // android.widget.PopupWindow
    public final void update(View view, int i, int i2, int i3, int i4) {
        super.update(view, i, i2, i3, i4);
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
