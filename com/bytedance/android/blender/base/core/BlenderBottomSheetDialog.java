package com.bytedance.android.blender.base.core;

import X.C1EC0;
import X.C1EC1;
import X.C1EC2;
import X.C2296041EnH;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatDialog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BlenderBottomSheetDialog extends AppCompatDialog {
    public BlenderBottomSheetBehavior<?> behavior;
    public final C1EC1 bottomSheetCallback;
    public FrameLayout bottomSheetView;
    public boolean cancelable;
    public boolean canceledOnTouchOutside;
    public boolean canceledOnTouchOutsideSet;
    public C1EC1 containerStateCallback;
    public boolean disablePullDown;
    public boolean enablePullUp;
    public int peekHeight;
    public final boolean shouldTransStatusBar;

    public final void closeSheet() {
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior;
        INVOKESPECIAL_com_bytedance_android_blender_base_core_BlenderBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior2 = this.behavior;
        if (blenderBottomSheetBehavior2 != null) {
            blenderBottomSheetBehavior2.setState(3);
            if (this.enablePullUp && (blenderBottomSheetBehavior = this.behavior) != null) {
                blenderBottomSheetBehavior.setState(4);
            }
        }
    }

    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.canceledOnTouchOutsideSet) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.canceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.canceledOnTouchOutsideSet = true;
        }
        return this.canceledOnTouchOutside;
    }

    public final void setDisablePullDown(boolean z) {
        this.disablePullDown = z;
    }

    public final void setEnablePullUp(boolean z) {
        this.enablePullUp = z;
    }

    public final void setPeekHeight(int i) {
        BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior = this.behavior;
        if (blenderBottomSheetBehavior != null) {
            blenderBottomSheetBehavior.setPeekHeight(i);
        }
    }

    public final void setStateCallback(C1EC1 stateCallback) {
        Intrinsics.checkNotNullParameter(stateCallback, "stateCallback");
        this.containerStateCallback = stateCallback;
    }

    public static void INVOKESPECIAL_com_bytedance_android_blender_base_core_BlenderBottomSheetDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.cancelable != z) {
            this.cancelable = z;
            BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior = this.behavior;
            if (blenderBottomSheetBehavior != null) {
                blenderBottomSheetBehavior.a = z;
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    public final void setPullUpProcessor(C1EC0 processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior = this.behavior;
        if (blenderBottomSheetBehavior != null) {
            blenderBottomSheetBehavior.C = processor;
        }
    }

    public final void setSlideProcessor(C1EC2 processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        BlenderBottomSheetBehavior<?> blenderBottomSheetBehavior = this.behavior;
        if (blenderBottomSheetBehavior != null) {
            blenderBottomSheetBehavior.B = processor;
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.cancelable) {
            this.cancelable = true;
        }
        this.canceledOnTouchOutside = z;
        this.canceledOnTouchOutsideSet = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    public final void setRadius(int i) {
        RadiusFrameLayout radiusFrameLayout = (RadiusFrameLayout) this.bottomSheetView;
        if (radiusFrameLayout != null) {
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            radiusFrameLayout.setRadius(C2296041EnH.LIZ(r1, i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderBottomSheetDialog(Context context, boolean z) {
        super(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12060e);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shouldTransStatusBar = z;
        this.cancelable = true;
        this.canceledOnTouchOutside = true;
        this.disablePullDown = true;
        this.enablePullUp = true;
        this.bottomSheetCallback = new C1EC1() { // from class: X.1EC6
            @Override // X.C1EC1
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                C1EC1 c1ec1 = this.LIZ.containerStateCallback;
                if (c1ec1 != null) {
                    c1ec1.LIZ(bottomSheet, f);
                }
            }

            @Override // X.C1EC1
            public final void onStateChanged(View bottomSheet, int i) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (i == 5) {
                    this.LIZ.cancel();
                }
                C1EC1 c1ec1 = this.LIZ.containerStateCallback;
                if (c1ec1 != null) {
                    c1ec1.onStateChanged(bottomSheet, i);
                }
            }
        };
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.view.View wrapInBottomSheet(int r10, android.view.View r11, android.view.ViewGroup.LayoutParams r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.BlenderBottomSheetDialog.wrapInBottomSheet(int, android.view.View, android.view.ViewGroup$LayoutParams):android.view.View");
    }

    public final void setRadius(int i, int i2, int i3, int i4) {
        RadiusFrameLayout radiusFrameLayout = (RadiusFrameLayout) this.bottomSheetView;
        if (radiusFrameLayout != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            float fLIZ = C2296041EnH.LIZ(context, i);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            float fLIZ2 = C2296041EnH.LIZ(context2, i2);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            float fLIZ3 = C2296041EnH.LIZ(context3, i3);
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            float fLIZ4 = C2296041EnH.LIZ(context4, i4);
            if (fLIZ > 0.0f || fLIZ2 > 0.0f || fLIZ4 > 0.0f || fLIZ3 > 0.0f) {
                radiusFrameLayout.a = new float[]{fLIZ, fLIZ, fLIZ2, fLIZ2, fLIZ3, fLIZ3, fLIZ4, fLIZ4};
                radiusFrameLayout.invalidate();
            }
        }
    }
}
