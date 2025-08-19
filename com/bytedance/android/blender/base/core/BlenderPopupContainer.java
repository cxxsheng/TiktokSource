package com.bytedance.android.blender.base.core;

import X.C1EC0;
import X.C1EC1;
import X.C1EC2;
import X.C1ECA;
import X.C1ECZ;
import X.C2296041EnH;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class BlenderPopupContainer extends BottomSheetDialogFragment {
    public static final C1ECA Companion = new Object() { // from class: X.1ECA
    };
    public C1ECZ blenderContainerModel;
    public Dialog dialog;
    public ViewGroup rootView;
    public final C1EC1 sheetStateCallback = new C1EC1() { // from class: X.1EC7
        @Override // X.C1EC1
        public final void LIZ(View bottomSheet, float f) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // X.C1EC1
        public final void onStateChanged(View bottomSheet, int i) throws JSONException {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        this.LIZ.sendStateChangeEvent(3);
                        return;
                    }
                    return;
                } else {
                    if (this.LIZ.shouldShowMask()) {
                        this.LIZ.showMask();
                    }
                    this.LIZ.sendStateChangeEvent(1);
                    return;
                }
            }
            if (this.LIZ.shouldShowMask()) {
                this.LIZ.hideMask();
            }
            this.LIZ.sendStateChangeEvent(2);
        }
    };

    private final void setPullUpProcessor() {
        BlenderBottomSheetDialog blenderBottomSheetDialog = (BlenderBottomSheetDialog) this.dialog;
        if (blenderBottomSheetDialog != null) {
            blenderBottomSheetDialog.setPullUpProcessor(new C1EC0() { // from class: X.1EC8
                @Override // X.C1EC0
                public final void inIgnoreArea(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }

                @Override // X.C1EC0
                public final boolean LIZ() {
                    C1ECZ c1ecz = this.LIZ.blenderContainerModel;
                    if (c1ecz == null || !c1ecz.LJII) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1EC0
                public final boolean LIZIZ() {
                    C1ECZ c1ecz = this.LIZ.blenderContainerModel;
                    if (c1ecz == null || !c1ecz.LJIJ) {
                        return false;
                    }
                    return true;
                }
            });
        }
    }

    private final void setSlideProcessor() {
        BlenderBottomSheetDialog blenderBottomSheetDialog = (BlenderBottomSheetDialog) this.dialog;
        if (blenderBottomSheetDialog != null) {
            blenderBottomSheetDialog.setSlideProcessor(new C1EC2() { // from class: X.1EC9
                @Override // X.C1EC2
                public final boolean LIZ() {
                    C1ECZ c1ecz = this.LIZ.blenderContainerModel;
                    if (c1ecz == null || !c1ecz.LJIJI) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C1EC2
                public final void LIZJ(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                }
            });
        }
    }

    private final boolean shouldTransStatusBar() {
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz == null || !c1ecz.LJIIZILJ) {
            return false;
        }
        return true;
    }

    public final boolean shouldShowMask() {
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz == null || c1ecz.LJIIJ <= 0.0f) {
            return false;
        }
        return true;
    }

    private final void configDialogRadius() {
        C1ECZ c1ecz;
        BlenderBottomSheetDialog blenderBottomSheetDialog = (BlenderBottomSheetDialog) this.dialog;
        if (blenderBottomSheetDialog != null && (c1ecz = this.blenderContainerModel) != null) {
            int i = c1ecz.LJIIL;
            if (i > 0) {
                blenderBottomSheetDialog.setRadius(i);
            } else {
                blenderBottomSheetDialog.setRadius(c1ecz.LJIILIIL, c1ecz.LJIILJJIL, c1ecz.LJIILLIIL, c1ecz.LJIILL);
            }
        }
    }

    private final boolean isFullScreen() {
        int i;
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz != null) {
            if (c1ecz.LJII) {
                return true;
            }
            i = c1ecz.LJIIIIZZ;
        } else {
            i = 0;
        }
        if (RangesKt___RangesKt.coerceAtMost(i / 100.0f, 1.0f) >= 1.0f) {
            return true;
        }
        return false;
    }

    private final void adjustStatusBar() {
        Dialog dialog;
        if (shouldTransStatusBar() && (dialog = this.dialog) != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            }
            Window window2 = dialog.getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
            }
            Window window3 = dialog.getWindow();
            if (window3 != null) {
                window3.setStatusBarColor(0);
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window4, 1024);
            }
        }
    }

    private final void configPullUp() {
        BlenderBottomSheetDialog blenderBottomSheetDialog;
        int i;
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz != null && (blenderBottomSheetDialog = (BlenderBottomSheetDialog) this.dialog) != null) {
            blenderBottomSheetDialog.setEnablePullUp(c1ecz.LJII);
            if (c1ecz.LJII && (i = c1ecz.LJIIIIZZ) > 0) {
                blenderBottomSheetDialog.setPeekHeight((int) (C2296041EnH.LIZLLL(requireContext()) * RangesKt___RangesKt.coerceAtMost(i / 100.0f, 1.0f)));
            }
        }
    }

    public final void hideMask() {
        Window window;
        Window window2;
        if (this.blenderContainerModel != null) {
            Dialog dialog = this.dialog;
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 2);
            }
            Dialog dialog2 = this.dialog;
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setDimAmount(0.0f);
            }
        }
    }

    public final void showMask() {
        Window window;
        Window window2;
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz != null) {
            Dialog dialog = this.dialog;
            if (dialog != null && (window2 = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
            }
            Dialog dialog2 = this.dialog;
            if (dialog2 != null && (window = dialog2.getWindow()) != null) {
                window.setDimAmount(c1ecz.LJIIJ);
            }
        }
    }

    private final void configContainerSize() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            return;
        }
        Intrinsics.checkNotNull(viewGroup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.b0y);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz != null) {
            if (isFullScreen()) {
                layoutParams.height = C2296041EnH.LIZLLL(requireContext());
            } else {
                int i = c1ecz.LJIIIIZZ;
                if (i > 0) {
                    layoutParams.height = (int) (C2296041EnH.LIZLLL(requireContext()) * RangesKt___RangesKt.coerceAtMost(i / 100.0f, 1.0f));
                }
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
    }

    public final void setContainerModel(C1ECZ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.blenderContainerModel = model;
    }

    public final void sendStateChangeEvent(int i) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("code", 1);
        Event event = new Event("ec.blender.popup_status_change", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject));
        event.setBroadcast(true);
        EventCenter.enqueueEvent(event);
    }

    private final void configDialogWindow(Bundle bundle) {
        Window window;
        int i;
        int i2;
        Dialog dialog = this.dialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            C1ECZ c1ecz = this.blenderContainerModel;
            if (c1ecz != null) {
                i = c1ecz.LJIIIZ;
            } else {
                i = 80;
            }
            attributes.gravity = i;
            Context context = getContext();
            if (context == null) {
                i2 = 0;
            } else {
                i2 = C2296041EnH.LIZJ(context).widthPixels;
            }
            attributes.width = i2;
            if (shouldShowMask()) {
                showMask();
            }
            try {
                window.setAttributes(attributes);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.BlenderPopupContainer", "condiwi", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        boolean z;
        boolean z2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        BlenderBottomSheetDialog blenderBottomSheetDialog = new BlenderBottomSheetDialog(fragmentActivityRequireActivity, shouldTransStatusBar());
        C1ECZ c1ecz = this.blenderContainerModel;
        if (c1ecz != null) {
            z = c1ecz.LJIIJJI;
        } else {
            z = true;
        }
        blenderBottomSheetDialog.setCanceledOnTouchOutside(z);
        C1ECZ c1ecz2 = this.blenderContainerModel;
        if (c1ecz2 != null && !c1ecz2.LJIJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        blenderBottomSheetDialog.setDisablePullDown(z2);
        C1ECZ c1ecz3 = this.blenderContainerModel;
        if (c1ecz3 != null && c1ecz3.LJII) {
            blenderBottomSheetDialog.setStateCallback(this.sheetStateCallback);
        }
        Window window = blenderBottomSheetDialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
        }
        this.dialog = blenderBottomSheetDialog;
        setCancelable(true);
        adjustStatusBar();
        Dialog dialog = this.dialog;
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        configPullUp();
        setPullUpProcessor();
        setSlideProcessor();
        configContainerSize();
        configDialogRadius();
        configDialogWindow(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public ViewGroup onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            View viewInflate = PluginResourcesKt.inflate(contextRequireContext, R.layout.__res_0x7f0d00f0, viewGroup, false);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            objCreateFailure = (ViewGroup) viewInflate;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.BlenderPopupContainer", "ocv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) objCreateFailure;
        this.rootView = viewGroup2;
        Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type android.view.ViewGroup");
        return viewGroup2;
    }
}
