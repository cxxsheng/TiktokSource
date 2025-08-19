package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.BottomAnimatorOpt;
import com.ss.android.ugc.aweme.search.component.ui.input.keyboard.opt.view.KeyboardStatePopupWindow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204770hLc {
    public static int LJFF;
    public Context LIZ;
    public ViewGroup LIZIZ;
    public KeyboardStatePopupWindow LIZJ;
    public boolean LIZLLL;
    public InterfaceC1204820hLh LJ;

    static {
        Keva keva = C03UJ.LIZ;
        int i = 0;
        if (keva != null) {
            i = keva.getInt("key_searchaibase_keyboardheight", 0);
        }
        LJFF = i;
    }

    public final void LIZIZ() {
        KeyboardStatePopupWindow keyboardStatePopupWindow = this.LIZJ;
        if (keyboardStatePopupWindow != null) {
            Context context = keyboardStatePopupWindow.a;
            if (context instanceof Activity) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(keyboardStatePopupWindow);
                }
            }
            QmiHandler.removeMessages2(keyboardStatePopupWindow.n, keyboardStatePopupWindow.p);
        }
    }

    public final void LIZJ() {
        ViewGroup viewGroup;
        if (this.LIZLLL) {
            this.LIZLLL = false;
            InterfaceC1204820hLh interfaceC1204820hLh = this.LJ;
            if (interfaceC1204820hLh != null && interfaceC1204820hLh.getPanelType() == -2 && (viewGroup = this.LIZIZ) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0hLg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        KeyboardUtils.dismissKeyboard(this.a.LIZIZ);
                        InterfaceC1204820hLh interfaceC1204820hLh2 = this.a.LJ;
                        if (interfaceC1204820hLh2 != null) {
                            interfaceC1204820hLh2.switchPanel(-1, "onResume", true);
                        }
                    }
                });
            }
        }
        KeyboardStatePopupWindow keyboardStatePopupWindow = this.LIZJ;
        if (keyboardStatePopupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(keyboardStatePopupWindow.getContentView().getViewTreeObserver(), keyboardStatePopupWindow);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(keyboardStatePopupWindow.getContentView().getViewTreeObserver(), keyboardStatePopupWindow);
        }
    }

    public final void LIZ(final ViewGroup rootLayout, Window window, boolean z) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LIZIZ = rootLayout;
        boolean zLIZ = BottomAnimatorOpt.LIZ();
        Context context = this.LIZ;
        C1204750hLa c1204750hLaOnKeyBoardAnimator = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        KeyboardStatePopupWindow keyboardStatePopupWindow = new KeyboardStatePopupWindow(context, rootLayout, window, Boolean.valueOf(zLIZ), z);
        this.LIZJ = keyboardStatePopupWindow;
        keyboardStatePopupWindow.r = new InterfaceC1215460hcr() { // from class: X.0hLd
            @Override // X.InterfaceC1215460hcr
            public final void onClosed() {
                View viewFindFocus;
                ViewGroup viewGroup;
                View viewFindFocus2;
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClosed keyboardHeight=");
                sb.append(C1204770hLc.LJFF);
                C1181130gjU.LIZJ("KeyboardHelper", StringBuilderCache.release(sb));
                InterfaceC1204820hLh interfaceC1204820hLh = this.LIZ.LJ;
                if (interfaceC1204820hLh != null) {
                    interfaceC1204820hLh.interceptKeyboardListener();
                }
                ViewGroup viewGroup2 = rootLayout;
                if (viewGroup2 != null && (viewFindFocus = viewGroup2.findFocus()) != null && viewFindFocus.getId() != R.id.lwm && (viewGroup = rootLayout) != null && (viewFindFocus2 = viewGroup.findFocus()) != null) {
                    viewFindFocus2.clearFocus();
                }
                InterfaceC1204820hLh interfaceC1204820hLh2 = this.LIZ.LJ;
                if (interfaceC1204820hLh2 != null) {
                    interfaceC1204820hLh2.switchPanelNoneDependOnCurrentPanel();
                }
                EventBusWrapper.post(new Object() { // from class: X.07p7
                    public final boolean LIZ = false;

                    public final Object[] LIZ() {
                        return new Object[]{Boolean.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C2021007p7) {
                            return CheckNpe.checkEqual(((C2021007p7) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("KeyboardEvent:%s", LIZ());
                    }
                });
            }

            @Override // X.InterfaceC1215460hcr
            public final void onOpened(int i) {
                boolean z2;
                this.LIZ.getClass();
                this.LIZ.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpened keyboardHeight=");
                sb.append(i);
                sb.append("  keyboardHeightAfterOffset=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                View viewFindFocus = null;
                C1181130gjU.LIZIZ("KeyboardHelper", strRelease, null);
                InterfaceC1204820hLh interfaceC1204820hLh = this.LIZ.LJ;
                if (interfaceC1204820hLh != null) {
                    interfaceC1204820hLh.interceptKeyboardListener();
                }
                ViewGroup viewGroup = rootLayout;
                if (viewGroup != null) {
                    viewFindFocus = viewGroup.findFocus();
                }
                boolean z3 = true;
                if (viewFindFocus != null && viewFindFocus.getId() != R.id.lwm) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i != C1204770hLc.LJFF) {
                    Keva keva = C03UJ.LIZ;
                    if (keva != null) {
                        keva.storeInt("key_searchaibase_keyboardheight", i);
                    }
                    C1204770hLc.LJFF = i;
                } else {
                    z3 = false;
                }
                if (z2) {
                    InterfaceC1204820hLh interfaceC1204820hLh2 = this.LIZ.LJ;
                    if (interfaceC1204820hLh2 != null) {
                        interfaceC1204820hLh2.switchPanel(-1, "onOpened1", false);
                        return;
                    }
                    return;
                }
                if (z3) {
                    InterfaceC1204820hLh interfaceC1204820hLh3 = this.LIZ.LJ;
                    if (interfaceC1204820hLh3 == null) {
                        return;
                    }
                    interfaceC1204820hLh3.LIZ(i);
                    return;
                }
                InterfaceC1204820hLh interfaceC1204820hLh4 = this.LIZ.LJ;
                if (interfaceC1204820hLh4 == null) {
                    return;
                }
                interfaceC1204820hLh4.switchPanel(-2, "onOpened2", false);
            }
        };
        if (zLIZ) {
            InterfaceC1204820hLh interfaceC1204820hLh = this.LJ;
            if (interfaceC1204820hLh != null) {
                c1204750hLaOnKeyBoardAnimator = interfaceC1204820hLh.onKeyBoardAnimator();
            }
            keyboardStatePopupWindow.s = c1204750hLaOnKeyBoardAnimator;
        }
    }
}
