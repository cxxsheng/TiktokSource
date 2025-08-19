package X;

import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.aweme.book.book.comment.presenter.BaseCommentPresenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10Ek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19254710Ek extends BaseCommentPresenter {
    public DmtEditText e;
    public FrameLayout f;
    public ViewTreeObserverOnGlobalLayoutListenerC19265510Io g;
    public View h;
    public boolean i;
    public C19254610Ej j = new InterfaceC19255310Eq() { // from class: X.10Ej
        @Override // X.InterfaceC19255310Eq
        public final void onClosed() {
            Boolean value = this.LIZ.a0().e.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                this.LIZ.a0().b.setValue(new Pair<>(bool, Boolean.FALSE));
            }
        }

        @Override // X.InterfaceC19255310Eq
        public final void onOpened(int i) {
            this.LIZ.i = true;
            KeyboardUtils.saveKeyBoardHeightInPx(i);
            this.LIZ.a0().e.setValue(Boolean.FALSE);
            FrameLayout frameLayout = this.LIZ.f;
            FrameLayout frameLayout2 = null;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomView");
                frameLayout = null;
            }
            if (frameLayout.getHeight() != i) {
                FrameLayout frameLayout3 = this.LIZ.f;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomView");
                } else {
                    frameLayout2 = frameLayout3;
                }
                C1044620dBJ.LJJJLL(frameLayout2, i + C817760Vvn.LIZJ(R.dimen.__res_0x7f070709));
            }
        }
    };

    @Override // X.C10FX
    public final void X() {
        ViewTreeObserverOnGlobalLayoutListenerC19265510Io viewTreeObserverOnGlobalLayoutListenerC19265510Io = this.g;
        if (viewTreeObserverOnGlobalLayoutListenerC19265510Io != null) {
            viewTreeObserverOnGlobalLayoutListenerC19265510Io.h = this.j;
        }
        a0().d.observe(getFragment(), new C1165004aL(new ALambdaS922S0100000_38(this, 16)));
        DmtEditText dmtEditText = this.e;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText = null;
        }
        TimonTransmit.android_view_View_postDelayed(dmtEditText, new RunnableC19254810El(this, true), 100L);
    }

    @Override // X.C10FX, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ViewTreeObserverOnGlobalLayoutListenerC19265510Io viewTreeObserverOnGlobalLayoutListenerC19265510Io = this.g;
        if (viewTreeObserverOnGlobalLayoutListenerC19265510Io != null) {
            viewTreeObserverOnGlobalLayoutListenerC19265510Io.e = 0;
            viewTreeObserverOnGlobalLayoutListenerC19265510Io.d = false;
            QmiHandler.removeMessages2(viewTreeObserverOnGlobalLayoutListenerC19265510Io.g, viewTreeObserverOnGlobalLayoutListenerC19265510Io.i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC19265510Io.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC19265510Io);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewTreeObserverOnGlobalLayoutListenerC19265510Io);
        }
        ViewTreeObserverOnGlobalLayoutListenerC19265510Io viewTreeObserverOnGlobalLayoutListenerC19265510Io2 = this.g;
        if (viewTreeObserverOnGlobalLayoutListenerC19265510Io2 != null) {
            viewTreeObserverOnGlobalLayoutListenerC19265510Io2.h = null;
        }
        this.j = null;
        this.h = null;
    }

    public final void b0() {
        BottomSheetDialog bottomSheetDialog;
        Window window;
        DmtEditText dmtEditText = this.e;
        DmtEditText dmtEditText2 = null;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText = null;
        }
        dmtEditText.setFocusableInTouchMode(true);
        DmtEditText dmtEditText3 = this.e;
        if (dmtEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText3 = null;
        }
        dmtEditText3.setFocusable(true);
        DmtEditText dmtEditText4 = this.e;
        if (dmtEditText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText4 = null;
        }
        dmtEditText4.requestFocus();
        C19254110Ee c19254110Ee = this.d;
        if (c19254110Ee != null && (bottomSheetDialog = c19254110Ee.a) != null && (window = bottomSheetDialog.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
        DmtEditText dmtEditText5 = this.e;
        if (dmtEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
        } else {
            dmtEditText2 = dmtEditText5;
        }
        KeyboardUtils.openKeyboardImplicit(dmtEditText2);
    }

    @Override // X.C10FX
    public final void W() {
        ViewTreeObserverOnGlobalLayoutListenerC19265510Io viewTreeObserverOnGlobalLayoutListenerC19265510Io;
        C10EI c10ei;
        String strLJFF;
        C10EA c10ea;
        C10EF c10ef;
        C10EA c10ea2;
        this.e = (DmtEditText) V(R.id.b2v);
        this.f = (FrameLayout) U(R.id.b2n);
        View view = getView();
        this.h = view;
        String str = null;
        if (view != null) {
            viewTreeObserverOnGlobalLayoutListenerC19265510Io = new ViewTreeObserverOnGlobalLayoutListenerC19265510Io(getQContext().context(), view);
        } else {
            viewTreeObserverOnGlobalLayoutListenerC19265510Io = null;
        }
        this.g = viewTreeObserverOnGlobalLayoutListenerC19265510Io;
        DmtEditText dmtEditText = this.e;
        if (dmtEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            dmtEditText = null;
        }
        C19254110Ee c19254110Ee = this.d;
        if (c19254110Ee != null && (c10ea2 = c19254110Ee.b) != null) {
            c10ei = c10ea2.LIZLLL;
        } else {
            c10ei = null;
        }
        if (Intrinsics.areEqual(c10ei, C10E8.LIZIZ)) {
            C19254110Ee c19254110Ee2 = this.d;
            if (c19254110Ee2 != null && (c10ea = c19254110Ee2.b) != null && (c10ef = c10ea.LIZJ) != null) {
                str = c10ef.LIZLLL;
            }
            String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f115048);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
            strLJFF = String.format(strLJFF2, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(strLJFF, "format(...)");
        } else if (Intrinsics.areEqual(c10ei, C10E7.LIZIZ)) {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115046);
            Intrinsics.checkNotNull(strLJFF);
        } else {
            strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115046);
            Intrinsics.checkNotNull(strLJFF);
        }
        dmtEditText.setHint(strLJFF);
    }
}
