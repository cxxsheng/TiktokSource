package androidx.compose.ui.window;

import X.AbstractC2386651IOe;
import X.C0F5S;
import X.C385950Exy;
import X.C390080FBb;
import X.C393290FNk;
import X.C393300FNl;
import X.C393310FNm;
import X.InterfaceC371120Ea3;
import android.content.Context;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.unit.LayoutDirection;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class DialogWrapper extends ComponentDialog {
    public final View composeView;
    public final int defaultSoftInputMode;
    public final C393300FNl dialogLayout;
    public final float maxSupportedElevation;
    public Function0<Unit> onDismissRequest;
    public C393310FNm properties;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void disposeComposition() {
        throw null;
    }

    public AbstractComposeView getSubCompositionView() {
        return this.dialogLayout;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!zOnTouchEvent) {
            return zOnTouchEvent;
        }
        throw null;
    }

    private final void setLayoutDirection(LayoutDirection layoutDirection) {
        C393300FNl c393300FNl = this.dialogLayout;
        int i = C390080FBb.LIZ[layoutDirection.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i2 = 0;
        }
        c393300FNl.setLayoutDirection(i2);
    }

    public static final void _init_$disableClipping(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof C393300FNl) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof ViewGroup) && (viewGroup2 = (ViewGroup) childAt) != null) {
                _init_$disableClipping(viewGroup2);
            }
        }
    }

    private final void setSecurePolicy(SecureFlagPolicy secureFlagPolicy) {
        WindowManager.LayoutParams layoutParams;
        boolean z;
        int i;
        View view = this.composeView;
        C385950Exy c385950Exy = AndroidPopup_androidKt.LIZ;
        ViewGroup.LayoutParams layoutParams2 = view.getRootView().getLayoutParams();
        if (layoutParams2 instanceof WindowManager.LayoutParams) {
            layoutParams = (WindowManager.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        boolean z2 = true;
        if (layoutParams != null && (layoutParams.flags & 8192) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i2 = C393290FNk.LIZ[secureFlagPolicy.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    z2 = z;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        } else {
            z2 = false;
        }
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        if (z2) {
            i = 8192;
        } else {
            i = -8193;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, i, 8192);
    }

    public final void setContent(AbstractC2386651IOe abstractC2386651IOe, Function2<? super C0F5S, ? super Integer, Unit> function2) {
        throw null;
    }

    public final void updateParameters(Function0<Unit> function0, C393310FNm c393310FNm, LayoutDirection layoutDirection) {
        this.onDismissRequest = function0;
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DialogWrapper(Function0<Unit> function0, C393310FNm c393310FNm, View view, LayoutDirection layoutDirection, InterfaceC371120Ea3 interfaceC371120Ea3, UUID uuid) {
        Context context = view.getContext();
        if (Build.VERSION.SDK_INT >= 31) {
            super(new ContextThemeWrapper(context, R.style.__res_0x7f120329), 0);
            this.onDismissRequest = function0;
            this.composeView = view;
            this.maxSupportedElevation = 8;
            Window window = getWindow();
            if (window == null) {
                "Dialog has no window".toString();
                throw new IllegalStateException("Dialog has no window");
            }
            this.defaultSoftInputMode = window.getAttributes().softInputMode & ReportExperiment.MASK_REPORT;
            window.requestFeature(1);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            throw null;
        }
        throw null;
    }
}
