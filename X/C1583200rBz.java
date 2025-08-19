package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.KeyboardShadowView;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583200rBz implements InterfaceC1582650rB6<C1583210rC0, Object> {
    public final InputSectionType LIZ = InputSectionType.SHADOW;
    public C1583210rC0 LIZIZ;
    public AbstractC281020At7 LIZJ;

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        View viewInflate = LayoutInflater.from(fragmentActivityLJJIJIIJIL).inflate(R.layout.__res_0x7f0d3c66, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        final C1583210rC0 c1583210rC0 = new C1583210rC0(this, viewInflate, panelBridge);
        c1583210rC0.c = (KeyboardShadowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1583210rC0.a, R.id.ly4);
        c1583210rC0.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1583210rC0.a, R.id.j0d);
        KeyboardShadowView keyboardShadowView = c1583210rC0.c;
        if (keyboardShadowView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(keyboardShadowView, new ACListenerS43S0100000_6(c1583210rC0, 271));
        }
        KeyboardShadowView keyboardShadowView2 = c1583210rC0.c;
        boolean z = false;
        if (keyboardShadowView2 != null) {
            keyboardShadowView2.e = false;
            keyboardShadowView2.setIsAnchor(c1583210rC0.b.LJJJLZIJ());
        }
        KeyboardShadowView keyboardShadowView3 = c1583210rC0.c;
        if (keyboardShadowView3 != null) {
            keyboardShadowView3.setIsPortrait(c1583210rC0.b.LJJLI());
        }
        KeyboardShadowView keyboardShadowView4 = c1583210rC0.c;
        if (keyboardShadowView4 != null) {
            keyboardShadowView4.setActivity(c1583210rC0.b.LJJIJIIJIL());
        }
        LiveAccessibilityHelper.LIZIZ(c1583210rC0.c, C1621630sBy.LJJIII(R.string.__res_0x7f118dbe), true);
        if (C1583420rCL.LIZ.getValue().LIZ()) {
            Context contextLJJIJL = c1583210rC0.b.LJJIJL();
            if (contextLJJIJL != null) {
                c1583210rC0.e.LIZJ = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getCommentGiftGuideView(contextLJJIJL);
                AbstractC281020At7 abstractC281020At7 = c1583210rC0.e.LIZJ;
                if (abstractC281020At7 != null) {
                    if (!c1583210rC0.b.LJJL() && (c1575450qzULJJJI = c1583210rC0.b.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null && !(!TextUtils.isEmpty(c1575360qzL.LJ))) {
                        z = true;
                    }
                    abstractC281020At7.setGuideEnable(z);
                    FrameLayout frameLayout = c1583210rC0.d;
                    if (frameLayout != null) {
                        frameLayout.addView(abstractC281020At7);
                    }
                }
                AbstractC1582200rAN abstractC1582200rAN = c1583210rC0.b;
                final C1583200rBz c1583200rBz = c1583210rC0.e;
                abstractC1582200rAN.LJIILL(new InterfaceC1582060rA9() { // from class: X.0rBy
                    @Override // X.InterfaceC1582060rA9
                    public final void onUpdate() {
                        C1575450qzU c1575450qzULJJJI2;
                        C1575360qzL c1575360qzL2;
                        AbstractC281020At7 abstractC281020At72 = this.LIZ.LIZJ;
                        if (abstractC281020At72 != null) {
                            C1583210rC0 c1583210rC02 = c1583210rC0;
                            boolean z2 = false;
                            if (!c1583210rC02.b.LJJL() && (c1575450qzULJJJI2 = c1583210rC02.b.LJJJI()) != null && (c1575360qzL2 = c1575450qzULJJJI2.LJI) != null && !(!TextUtils.isEmpty(c1575360qzL2.LJ))) {
                                z2 = true;
                            }
                            abstractC281020At72.setGuideEnable(z2);
                        }
                    }
                });
                AbstractC1582200rAN abstractC1582200rAN2 = c1583210rC0.b;
                final C1583200rBz c1583200rBz2 = c1583210rC0.e;
                abstractC1582200rAN2.LJIIJ(new TextWatcher() { // from class: X.0rC1
                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    }

                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        String string;
                        if (editable == null || (string = editable.toString()) == null) {
                            string = "";
                        }
                        AbstractC281020At7 abstractC281020At72 = this.a.LIZJ;
                        if (abstractC281020At72 != null) {
                            final C1583210rC0 c1583210rC02 = c1583210rC0;
                            abstractC281020At72.LIZ(string);
                            abstractC281020At72.LIZIZ(new Runnable() { // from class: X.0rC2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c1583210rC02.b.LJJIII();
                                }
                            });
                        }
                    }
                });
            }
        } else {
            AbstractC1582200rAN abstractC1582200rAN22 = c1583210rC0.b;
            final C1583200rBz c1583200rBz22 = c1583210rC0.e;
            abstractC1582200rAN22.LJIIJ(new TextWatcher() { // from class: X.0rC1
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    AbstractC281020At7 abstractC281020At72 = this.a.LIZJ;
                    if (abstractC281020At72 != null) {
                        final C1583210rC0 c1583210rC02 = c1583210rC0;
                        abstractC281020At72.LIZ(string);
                        abstractC281020At72.LIZIZ(new Runnable() { // from class: X.0rC2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c1583210rC02.b.LJJIII();
                            }
                        });
                    }
                }
            });
        }
        this.LIZIZ = c1583210rC0;
        return viewInflate;
    }
}
