package cn.everphohto.template_base.textedit.controller;

import X.C1113820eyv;
import X.C1362440lRv;
import X.C1378210lrM;
import X.C1378250lrQ;
import X.C1378270lrS;
import X.C1378280lrT;
import X.C19777612Jn;
import X.C915603bD;
import X.C973010bJo;
import X.InterfaceC1378060lr7;
import X.InterfaceC1378230lrO;
import Y.ACListenerS553S0100000_29;
import Y.AUListenerS1S0101001_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import cn.everphohto.template_base.textedit.view.PlayerTextEditView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class PlayerTextEditController extends C1378270lrS {
    public PlayerTextEditView LIZ;
    public View LIZIZ;
    public View LIZJ;
    public FragmentActivity LIZLLL;
    public C1362440lRv LJ;
    public InterfaceC1378230lrO LJFF;
    public InterfaceC1378060lr7 LJI;
    public float LJII;
    public float LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public List<C1113820eyv> LJIIL;
    public C973010bJo LJIILIIL;
    public final C1378250lrQ LJIILJJIL = new C1378250lrQ();
    public boolean LJIILL;
    public ICutReporter LJIILLIIL;
    public Function1<? super C1378280lrT, Unit> LJIIZILJ;

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final boolean LJIIIIZZ() {
        String str;
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null && interfaceC1378230lrO.LJIIIIZZ()) {
            InterfaceC1378230lrO interfaceC1378230lrO2 = this.LJFF;
            PlayerTextEditView playerTextEditView = null;
            if (interfaceC1378230lrO2 != null) {
                PlayerTextEditView playerTextEditView2 = this.LIZ;
                if (playerTextEditView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                    playerTextEditView2 = null;
                }
                C1113820eyv curSelectItemData = playerTextEditView2.getCurSelectItemData();
                if (curSelectItemData != null) {
                    str = curSelectItemData.LIZIZ;
                } else {
                    str = null;
                }
                interfaceC1378230lrO2.LJI(str, true);
            }
            this.LJIILJJIL.LIZIZ();
            PlayerTextEditView playerTextEditView3 = this.LIZ;
            if (playerTextEditView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            } else {
                playerTextEditView = playerTextEditView3;
            }
            playerTextEditView.LIZ(-1);
            return true;
        }
        return false;
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LJIIIZ() {
        LJIILIIL();
        ICutReporter iCutReporter = this.LJIILLIIL;
        String str = null;
        if (iCutReporter != null) {
            PlayerTextEditView playerTextEditView = this.LIZ;
            if (playerTextEditView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView = null;
            }
            iCutReporter.report(1014, String.valueOf(playerTextEditView.getCurSelectPos() + 1), null, null, null, null, null);
        }
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            PlayerTextEditView playerTextEditView2 = this.LIZ;
            if (playerTextEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView2 = null;
            }
            C1113820eyv curSelectItemData = playerTextEditView2.getCurSelectItemData();
            if (curSelectItemData != null) {
                str = curSelectItemData.LIZIZ;
            }
            interfaceC1378230lrO.LJI(str, true);
        }
    }

    public final boolean LJIILJJIL() {
        List<C1113820eyv> list = this.LJIIL;
        if (list == null || list.isEmpty()) {
            return false;
        }
        List<C1113820eyv> list2 = this.LJIIL;
        Intrinsics.checkNotNull(list2);
        for (C1113820eyv c1113820eyv : list2) {
            if (!TextUtils.equals(c1113820eyv.LIZJ, c1113820eyv.LIZLLL)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LIZJ() {
        String str = null;
        if (LJIILJJIL()) {
            C19777612Jn c19777612Jn = C19777612Jn.LIZ;
            FragmentActivity fragmentActivity = this.LIZLLL;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentActivity");
                fragmentActivity = null;
            }
            ACListenerS553S0100000_29 aCListenerS553S0100000_29 = new ACListenerS553S0100000_29(this, 0);
            c19777612Jn.getClass();
            C19777612Jn.LIZ(fragmentActivity, aCListenerS553S0100000_29);
        } else {
            ICutReporter iCutReporter = this.LJIILLIIL;
            if (iCutReporter != null) {
                PlayerTextEditView playerTextEditView = this.LIZ;
                if (playerTextEditView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                    playerTextEditView = null;
                }
                iCutReporter.report(1015, String.valueOf(playerTextEditView.getCurSelectPos() + 1), "0", null, null, null, null);
            }
            LJIIL();
        }
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            PlayerTextEditView playerTextEditView2 = this.LIZ;
            if (playerTextEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView2 = null;
            }
            C1113820eyv curSelectItemData = playerTextEditView2.getCurSelectItemData();
            if (curSelectItemData != null) {
                str = curSelectItemData.LIZIZ;
            }
            interfaceC1378230lrO.LJI(str, true);
        }
    }

    public final void LJIIL() {
        List<C1113820eyv> list = this.LJIIL;
        if (list != null && !list.isEmpty()) {
            List<C1113820eyv> list2 = this.LJIIL;
            Intrinsics.checkNotNull(list2);
            for (C1113820eyv c1113820eyv : list2) {
                String str = c1113820eyv.LIZLLL;
                c1113820eyv.LIZJ = str;
                TextItem textItem = c1113820eyv.LIZ;
                if (textItem != null) {
                    if (str == null) {
                        str = "";
                    }
                    textItem.setText(str);
                }
                InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
                if (interfaceC1378230lrO != null) {
                    interfaceC1378230lrO.LIZLLL(c1113820eyv, c1113820eyv.LIZJ);
                }
            }
        }
        InterfaceC1378230lrO interfaceC1378230lrO2 = this.LJFF;
        if (interfaceC1378230lrO2 != null) {
            interfaceC1378230lrO2.LIZJ();
        }
        LJIILIIL();
        PlayerTextEditView playerTextEditView = this.LIZ;
        C1378210lrM c1378210lrM = null;
        if (playerTextEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView = null;
        }
        C1378210lrM c1378210lrM2 = playerTextEditView.c;
        if (c1378210lrM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
        } else {
            c1378210lrM = c1378210lrM2;
        }
        c1378210lrM.notifyDataSetChanged();
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0lrd, java.lang.Object] */
    public final void LJIILIIL() {
        View view = this.LIZIZ;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoListView");
            view = null;
        }
        final PlayerTextEditView playerTextEditView = this.LIZ;
        if (playerTextEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView = null;
        }
        final ?? r9 = new InterfaceC1378060lr7() { // from class: X.0lrd
            @Override // X.InterfaceC1378060lr7
            public final void LIZ(float f, float f2, int i, boolean z) {
                InterfaceC1378060lr7 interfaceC1378060lr7 = this.LIZ.LJI;
                if (interfaceC1378060lr7 != null) {
                    interfaceC1378060lr7.LIZ(f, f2, i, z);
                }
            }

            @Override // X.InterfaceC1378060lr7
            public final void LIZIZ(float f, float f2, float f3, int i, boolean z) {
                InterfaceC1378060lr7 interfaceC1378060lr7 = this.LIZ.LJI;
                if (interfaceC1378060lr7 != null) {
                    interfaceC1378060lr7.LIZIZ(f, f2, f3, i / 2, z);
                }
            }
        };
        if (view != null && playerTextEditView != null) {
            int i = C915603bD.LIZIZ;
            final int i2 = i - C915603bD.LIZ;
            final float f = ((r1 - i2) * 1.0f) / C915603bD.LIZLLL;
            AnimatorSet animatorSetLIZJ = C915603bD.LIZJ(playerTextEditView, i, false, false);
            AnimatorSet animatorSetLIZJ2 = C915603bD.LIZJ(view, C915603bD.LIZ, true, true);
            TimonTransmit.android_animation_Animator_addListener(animatorSetLIZJ, new AnimatorListenerAdapter() { // from class: X.0lrb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    playerTextEditView.setVisibility(8);
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSetLIZJ2, new AnimatorListenerAdapter() { // from class: X.0lrU
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    InterfaceC1378060lr7 interfaceC1378060lr7 = r9;
                    if (interfaceC1378060lr7 != null) {
                        float f2 = f;
                        interfaceC1378060lr7.LIZ(f2, f2, i2, false);
                    }
                }
            });
            Animator animator = animatorSetLIZJ.getChildAnimations().get(0);
            if (animator != null) {
                ((ValueAnimator) animator).addUpdateListener(new AUListenerS1S0101001_29(f, i2, r9, 1));
                animatorSetLIZJ.start();
                animatorSetLIZJ2.start();
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.animation.ObjectAnimator");
            }
        }
        PlayerTextEditExtraView playerTextEditExtraView = this.LJIILJJIL.LIZ;
        if (playerTextEditExtraView != null) {
            playerTextEditExtraView.setVisibility(8);
        }
        this.LJIILJJIL.LIZ(false);
        this.LJIILJJIL.LIZIZ();
        View view2 = this.LIZJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            view2 = null;
        }
        C915603bD.LIZ(view2, true);
        C1362440lRv c1362440lRv = this.LJ;
        if (c1362440lRv != null) {
            Intrinsics.checkNotNull(c1362440lRv);
            c1362440lRv.LJFF = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1362440lRv.LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c1362440lRv.LIZJ);
            this.LJ = null;
        }
        this.LJIILL = false;
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LJFF(C1113820eyv c1113820eyv) {
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            interfaceC1378230lrO.LJFF(c1113820eyv);
        }
        ICutReporter iCutReporter = this.LJIILLIIL;
        if (iCutReporter != null) {
            PlayerTextEditView playerTextEditView = this.LIZ;
            if (playerTextEditView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView = null;
            }
            iCutReporter.report(1013, String.valueOf(playerTextEditView.getCurSelectPos() + 1), null, null, null, null, null);
        }
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LJII(boolean z) {
        int i;
        String str;
        String str2;
        PlayerTextEditView playerTextEditView = null;
        if (!z) {
            PlayerTextEditView playerTextEditView2 = this.LIZ;
            if (playerTextEditView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView2 = null;
            }
            C1113820eyv curSelectItemData = playerTextEditView2.getCurSelectItemData();
            if (curSelectItemData != null) {
                PlayerTextEditExtraView playerTextEditExtraView = this.LJIILJJIL.LIZ;
                if (playerTextEditExtraView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
                    playerTextEditExtraView = null;
                }
                String editTextContent = playerTextEditExtraView.getEditTextContent();
                if (editTextContent != null) {
                    curSelectItemData.LIZJ = editTextContent;
                    TextItem textItem = curSelectItemData.LIZ;
                    if (textItem != null) {
                        textItem.setText(editTextContent);
                    }
                }
            }
            PlayerTextEditView playerTextEditView3 = this.LIZ;
            if (playerTextEditView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView3 = null;
            }
            PlayerTextEditView playerTextEditView4 = this.LIZ;
            if (playerTextEditView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView4 = null;
            }
            C1113820eyv curSelectItemData2 = playerTextEditView4.getCurSelectItemData();
            if (curSelectItemData2 != null) {
                str = curSelectItemData2.LIZJ;
            } else {
                str = null;
            }
            C1378210lrM c1378210lrM = playerTextEditView3.c;
            if (c1378210lrM == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textEditRecyleViewAdapter");
                c1378210lrM = null;
            }
            int i2 = c1378210lrM.c;
            if (i2 >= 0 && i2 < c1378210lrM.getItemCount() && str != null) {
                C1113820eyv c1113820eyv = c1378210lrM.b.get(c1378210lrM.c);
                c1113820eyv.LIZJ = str;
                TextItem textItem2 = c1113820eyv.LIZ;
                if (textItem2 != null) {
                    textItem2.setText(str);
                }
                c1378210lrM.notifyItemChanged(c1378210lrM.c);
            }
            PlayerTextEditView playerTextEditView5 = this.LIZ;
            if (playerTextEditView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView5 = null;
            }
            C1113820eyv curSelectItemData3 = playerTextEditView5.getCurSelectItemData();
            PlayerTextEditView playerTextEditView6 = this.LIZ;
            if (playerTextEditView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView6 = null;
            }
            C1113820eyv curSelectItemData4 = playerTextEditView6.getCurSelectItemData();
            if (curSelectItemData4 != null) {
                str2 = curSelectItemData4.LIZJ;
            } else {
                str2 = null;
            }
            LIZLLL(curSelectItemData3, str2);
        }
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            interfaceC1378230lrO.LJII(z);
        }
        PlayerTextEditView playerTextEditView7 = this.LIZ;
        if (playerTextEditView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
        } else {
            playerTextEditView = playerTextEditView7;
        }
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        playerTextEditView.setVisibility(i);
        this.LJIILJJIL.LIZ(!z);
    }

    public final void LJIILL(boolean z) {
        InterfaceC1378230lrO interfaceC1378230lrO;
        C1378280lrT c1378280lrTLJ;
        this.LJIILJJIL.LIZIZ();
        PlayerTextEditView playerTextEditView = this.LIZ;
        View view = null;
        if (playerTextEditView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
            playerTextEditView = null;
        }
        C1113820eyv curSelectItemData = playerTextEditView.getCurSelectItemData();
        if (curSelectItemData != null && z && (interfaceC1378230lrO = this.LJFF) != null && (c1378280lrTLJ = interfaceC1378230lrO.LJ(curSelectItemData)) != null) {
            c1378280lrTLJ.LIZ = this.LJIIIZ;
            c1378280lrTLJ.LIZIZ = this.LJIIJ;
            c1378280lrTLJ.LIZJ = C915603bD.LJ;
            c1378280lrTLJ.LIZLLL = C915603bD.LIZLLL;
            c1378280lrTLJ.LJIIIIZZ = C915603bD.LIZJ;
            c1378280lrTLJ.LJII = C915603bD.LJFF;
            c1378280lrTLJ.LJ = this.LJII;
            c1378280lrTLJ.LJFF = this.LJIIIIZZ;
            c1378280lrTLJ.LJI = this.LJIIJJI;
            Function1<? super C1378280lrT, Unit> function1 = this.LJIIZILJ;
            if (function1 != null) {
                function1.invoke(c1378280lrTLJ);
            }
            PlayerTextEditExtraView playerTextEditExtraView = this.LJIILJJIL.LIZ;
            if (playerTextEditExtraView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
                playerTextEditExtraView = null;
            }
            playerTextEditExtraView.getClass();
            float f = c1378280lrTLJ.LJIIIZ;
            View view2 = playerTextEditExtraView.h;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBoxView");
                view2 = null;
            }
            view2.setRotation(f);
            playerTextEditExtraView.LIZJ(true);
            View view3 = playerTextEditExtraView.h;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBoxView");
                view3 = null;
            }
            ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            int i = c1378280lrTLJ.LIZJ;
            int i2 = c1378280lrTLJ.LIZ;
            int i3 = c1378280lrTLJ.LIZLLL;
            int i4 = c1378280lrTLJ.LIZIZ;
            int i5 = i3 - i4;
            int i6 = c1378280lrTLJ.LJII;
            float f2 = i2;
            float f3 = 1;
            float f4 = c1378280lrTLJ.LJ;
            float f5 = 2;
            int i7 = i6 + ((int) (((f3 - f4) * f2) / f5)) + ((i - i2) / 2);
            int i8 = c1378280lrTLJ.LJIIIIZZ;
            float f6 = i4;
            float f7 = c1378280lrTLJ.LJFF;
            int i9 = ((i8 + ((int) (((f3 - f7) * f6) / f5))) + (i5 / 2)) - ((int) (c1378280lrTLJ.LJI / f5));
            int i10 = (int) (f2 * f4);
            int i11 = (int) (f6 * f7);
            float f8 = i10;
            int i12 = (int) (c1378280lrTLJ.LJIIL * f8);
            float f9 = i11;
            int i13 = (int) (c1378280lrTLJ.LJIILIIL * f9);
            if (i12 < 0) {
                layoutParams2.leftMargin = i7;
            } else {
                layoutParams2.leftMargin = (i12 + i7) - playerTextEditExtraView.i;
            }
            if (i13 < 0) {
                layoutParams2.topMargin = i9;
            } else {
                layoutParams2.topMargin = (i13 + i9) - playerTextEditExtraView.j;
            }
            int i14 = ((int) (f8 * c1378280lrTLJ.LJIIJ)) + (playerTextEditExtraView.i * 2);
            layoutParams2.width = i14;
            int i15 = ((int) (f9 * c1378280lrTLJ.LJIIJJI)) + (playerTextEditExtraView.j * 2);
            layoutParams2.height = i15;
            if (i14 > i10) {
                layoutParams2.leftMargin = i7;
                layoutParams2.width = i10;
            }
            if (i15 > i11) {
                layoutParams2.topMargin = i9;
                layoutParams2.height = i11;
            }
            View view4 = playerTextEditExtraView.h;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textBoxView");
            } else {
                view = view4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            PlayerTextEditExtraView playerTextEditExtraView2 = this.LJIILJJIL.LIZ;
            if (playerTextEditExtraView2 != null) {
                playerTextEditExtraView2.LIZ(false);
            }
            InterfaceC1378230lrO interfaceC1378230lrO2 = this.LJFF;
            if (interfaceC1378230lrO2 != null) {
                interfaceC1378230lrO2.LIZIZ();
            }
        }
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LIZLLL(C1113820eyv c1113820eyv, String str) {
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            interfaceC1378230lrO.LIZLLL(c1113820eyv, str);
        }
        if (TextUtils.isEmpty(str)) {
            this.LJIILJJIL.LIZIZ();
        } else {
            LJIILL(true);
        }
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LIZ(C1113820eyv c1113820eyv, int i) {
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            interfaceC1378230lrO.LIZ(c1113820eyv, i);
        }
        if (this.LJ == null) {
            FragmentActivity fragmentActivity = this.LIZLLL;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentActivity");
                fragmentActivity = null;
            }
            C1362440lRv c1362440lRv = new C1362440lRv(fragmentActivity);
            this.LJ = c1362440lRv;
            Intrinsics.checkNotNull(c1362440lRv);
            c1362440lRv.LJFF = new ALambdaS966S0100000_29(this, 0);
            C1362440lRv c1362440lRv2 = this.LJ;
            Intrinsics.checkNotNull(c1362440lRv2);
            if (c1362440lRv2.LIZIZ.getWindowToken() != null) {
                if (!c1362440lRv2.LIZLLL.isShowing()) {
                    c1362440lRv2.LIZLLL.setBackgroundDrawable(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1362440lRv2.LIZLLL, c1362440lRv2.LIZIZ, 0, 0, 0);
                }
                if (!c1362440lRv2.LIZJ.isShowing()) {
                    c1362440lRv2.LIZJ.setBackgroundDrawable(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c1362440lRv2.LIZJ, c1362440lRv2.LIZIZ, 0, 0, 0);
                }
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayerTextEditController_clickEditTextItem");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0lQA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1378250lrQ c1378250lrQ = this.a.LJIILJJIL;
                PlayerTextEditExtraView playerTextEditExtraView = c1378250lrQ.LIZ;
                EditText editText = null;
                if (playerTextEditExtraView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
                    playerTextEditExtraView = null;
                }
                playerTextEditExtraView.LIZIZ(true, c1378250lrQ.LIZIZ);
                C1378250lrQ c1378250lrQ2 = this.a.LJIILJJIL;
                C1113820eyv c1113820eyv2 = c1378250lrQ2.LJ;
                if (c1113820eyv2 != null) {
                    Intrinsics.checkNotNull(c1113820eyv2);
                    if (c1113820eyv2.LIZJ != null) {
                        PlayerTextEditExtraView playerTextEditExtraView2 = c1378250lrQ2.LIZ;
                        if (playerTextEditExtraView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
                            playerTextEditExtraView2 = null;
                        }
                        C1113820eyv c1113820eyv3 = c1378250lrQ2.LJ;
                        Intrinsics.checkNotNull(c1113820eyv3);
                        String text = c1113820eyv3.LIZJ;
                        Intrinsics.checkNotNull(text);
                        playerTextEditExtraView2.getClass();
                        Intrinsics.checkNotNullParameter(text, "text");
                        EditText editText2 = playerTextEditExtraView2.e;
                        if (editText2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
                            editText2 = null;
                        }
                        editText2.setText(text);
                        EditText editText3 = playerTextEditExtraView2.e;
                        if (editText3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("editTextView");
                        } else {
                            editText = editText3;
                        }
                        editText.setSelection(text.length());
                    }
                }
            }
        }, 200L);
        ICutReporter iCutReporter = this.LJIILLIIL;
        if (iCutReporter != null) {
            iCutReporter.report(1012, String.valueOf(i + 1), null, null, null, null, null);
        }
    }

    @Override // X.C1378270lrS, X.InterfaceC1378230lrO
    public final void LJIIJJI(C1113820eyv c1113820eyv, int i, Function1<? super Integer, Unit> function1) {
        String str;
        InterfaceC1378230lrO interfaceC1378230lrO = this.LJFF;
        if (interfaceC1378230lrO != null) {
            if (c1113820eyv != null) {
                str = c1113820eyv.LIZIZ;
            } else {
                str = null;
            }
            interfaceC1378230lrO.LJI(str, false);
        }
        InterfaceC1378230lrO interfaceC1378230lrO2 = this.LJFF;
        if (interfaceC1378230lrO2 != null) {
            interfaceC1378230lrO2.LJIIJJI(c1113820eyv, i, new ALambdaS502S0200000_29(this, c1113820eyv, 0));
        }
        this.LJIILJJIL.LJ = c1113820eyv;
        ICutReporter iCutReporter = this.LJIILLIIL;
        if (iCutReporter != null) {
            iCutReporter.report(1011, String.valueOf(i + 1), null, null, null, null, null);
        }
    }
}
