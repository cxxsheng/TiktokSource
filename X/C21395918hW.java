package X;

import Y.AObjectS181S0100000_44;
import Y.ATListenerS649S0100000_44;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21395918hW implements InterfaceC21394818hL {
    public final C21396218hZ LIZ;
    public C21395318hQ LIZIZ;
    public SimpleDraweeView LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final RunnableC21396418hb LJIIJ;
    public final RunnableC21396318ha LJIIJJI;
    public final TransmitHandler LJIIL;
    public final AObjectS181S0100000_44 LJIILIIL;
    public final AObjectS181S0100000_44 LJIILJJIL;
    public final AObjectS181S0100000_44 LJIILL;
    public final AObjectS181S0100000_44 LJIILLIIL;
    public final AObjectS181S0100000_44 LJIIZILJ;

    @Override // X.InterfaceC21394818hL
    public final void LIZ() {
        this.LJ = true;
    }

    public final void LIZIZ() {
        QArchLiveData<Boolean> qArchLiveData;
        if (!this.LJ) {
            this.LJ = true;
            this.LJFF = true;
            C21395318hQ c21395318hQ = this.LIZIZ;
            if (c21395318hQ != null && (qArchLiveData = c21395318hQ.h) != null) {
                qArchLiveData.setValue(Boolean.TRUE);
            }
            this.LIZ.LJIILL.invoke(Integer.valueOf(this.LIZLLL));
        }
    }

    public final void LIZLLL() {
        QArchLiveData<Object> qArchLiveData;
        DraweeController controller;
        Animatable animatable;
        QArchLiveData<Boolean> qArchLiveData2;
        if (this.LJFF) {
            LJ(8);
            this.LIZ.LJIILL.invoke(Integer.valueOf(this.LIZLLL));
            C21395318hQ c21395318hQ = this.LIZIZ;
            if (c21395318hQ != null && (qArchLiveData2 = c21395318hQ.h) != null) {
                qArchLiveData2.setValue(Boolean.FALSE);
                return;
            }
            return;
        }
        if (!this.LJIIIIZZ || this.LJII) {
            LIZJ("img file not exists");
        }
        SimpleDraweeView simpleDraweeView = this.LIZJ;
        if (simpleDraweeView != null && simpleDraweeView.getVisibility() == 0 && this.LJI) {
            SimpleDraweeView simpleDraweeView2 = this.LIZJ;
            if (simpleDraweeView2 != null && (controller = simpleDraweeView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                animatable.start();
            }
            C21395318hQ c21395318hQ2 = this.LIZIZ;
            if (c21395318hQ2 != null && (qArchLiveData = c21395318hQ2.g) != null) {
                qArchLiveData.setValue(null);
            }
        }
    }

    @Override // X.InterfaceC21394818hL
    public final void init() {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Object> qArchLiveData3;
        QArchLiveData<Object> qArchLiveData4;
        QArchLiveData<Boolean> qArchLiveData5;
        C21396218hZ c21396218hZ = this.LIZ;
        this.LIZJ = c21396218hZ.LIZ;
        if (c21396218hZ.LJIIJJI.length() > 0) {
            C21393218h5 c21393218h5 = C21393218h5.LIZ;
            String str = this.LIZ.LJIIJ;
            c21393218h5.getClass();
            C21393218h5.LJ(str);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZ.LIZIZ, new ATListenerS649S0100000_44(this, 1));
        }
        Fragment fragment = this.LIZ.LIZJ;
        C21395318hQ c21395318hQ = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c21395318hQ = (C21395318hQ) viewModelProviderLIZ.get(C21395318hQ.class);
        }
        this.LIZIZ = c21395318hQ;
        if (c21395318hQ != null && (qArchLiveData5 = c21395318hQ.a) != null) {
            qArchLiveData5.observe(fragment, this.LJIILIIL);
        }
        C21395318hQ c21395318hQ2 = this.LIZIZ;
        if (c21395318hQ2 != null && (qArchLiveData4 = c21395318hQ2.b) != null) {
            qArchLiveData4.observe(fragment, this.LJIILJJIL);
        }
        C21395318hQ c21395318hQ3 = this.LIZIZ;
        if (c21395318hQ3 != null && (qArchLiveData3 = c21395318hQ3.c) != null) {
            qArchLiveData3.observe(fragment, this.LJIILL);
        }
        C21395318hQ c21395318hQ4 = this.LIZIZ;
        if (c21395318hQ4 != null && (qArchLiveData2 = c21395318hQ4.d) != null) {
            qArchLiveData2.observe(fragment, this.LJIILLIIL);
        }
        C21395318hQ c21395318hQ5 = this.LIZIZ;
        if (c21395318hQ5 != null && (qArchLiveData = c21395318hQ5.f) != null) {
            qArchLiveData.observe(fragment, this.LJIIZILJ);
        }
    }

    @Override // X.InterfaceC21394818hL
    public final void release() {
        QArchLiveData<Object> qArchLiveData;
        QArchLiveData<Boolean> qArchLiveData2;
        QArchLiveData<Object> qArchLiveData3;
        QArchLiveData<Object> qArchLiveData4;
        QArchLiveData<Boolean> qArchLiveData5;
        C21395318hQ c21395318hQ = this.LIZIZ;
        if (c21395318hQ != null && (qArchLiveData5 = c21395318hQ.a) != null) {
            qArchLiveData5.removeObserver(this.LJIILIIL);
        }
        C21395318hQ c21395318hQ2 = this.LIZIZ;
        if (c21395318hQ2 != null && (qArchLiveData4 = c21395318hQ2.b) != null) {
            qArchLiveData4.removeObserver(this.LJIILJJIL);
        }
        C21395318hQ c21395318hQ3 = this.LIZIZ;
        if (c21395318hQ3 != null && (qArchLiveData3 = c21395318hQ3.c) != null) {
            qArchLiveData3.removeObserver(this.LJIILL);
        }
        C21395318hQ c21395318hQ4 = this.LIZIZ;
        if (c21395318hQ4 != null && (qArchLiveData2 = c21395318hQ4.d) != null) {
            qArchLiveData2.removeObserver(this.LJIILLIIL);
        }
        C21395318hQ c21395318hQ5 = this.LIZIZ;
        if (c21395318hQ5 != null && (qArchLiveData = c21395318hQ5.f) != null) {
            qArchLiveData.removeObserver(this.LJIIZILJ);
        }
    }

    public final void LIZJ(String str) {
        C21395318hQ c21395318hQ;
        QArchLiveData<C21394918hM> qArchLiveData;
        LJ(8);
        if (this.LIZ.LJIIJJI.length() > 0 && (c21395318hQ = this.LIZIZ) != null && (qArchLiveData = c21395318hQ.i) != null) {
            qArchLiveData.setValue(new C21394918hM(0, str));
        }
        this.LIZLLL = 0;
        this.LIZ.LJIILL.invoke(0);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.18hb] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.18ha] */
    public C21395918hW(C21396218hZ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LJIIIZ = true;
        this.LJIIJ = new Runnable() { // from class: X.18hb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        this.LJIIJJI = new Runnable() { // from class: X.18ha
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DraweeController controller;
                Animatable animatable;
                SimpleDraweeView simpleDraweeView;
                DraweeController controller2;
                Animatable animatable2;
                C21395918hW c21395918hW = this.a;
                SimpleDraweeView simpleDraweeView2 = c21395918hW.LIZJ;
                if (simpleDraweeView2 != null && (controller = simpleDraweeView2.getController()) != null && (animatable = controller.getAnimatable()) != null && animatable.isRunning() && (simpleDraweeView = c21395918hW.LIZJ) != null && (controller2 = simpleDraweeView.getController()) != null && (animatable2 = controller2.getAnimatable()) != null) {
                    animatable2.stop();
                }
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdCNYTurnaroundsPresenter_<init>_handler");
        this.LJIIL = transmitHandler;
        this.LJIILIIL = new AObjectS181S0100000_44(this, 52);
        this.LJIILJJIL = new AObjectS181S0100000_44(this, 48);
        this.LJIILL = new AObjectS181S0100000_44(this, 49);
        this.LJIILLIIL = new AObjectS181S0100000_44(this, 51);
        this.LJIIZILJ = new AObjectS181S0100000_44(this, 50);
    }

    public final void LJ(int i) {
        DraweeController controller;
        Animatable animatable;
        SimpleDraweeView simpleDraweeView = this.LIZJ;
        if (simpleDraweeView != null) {
            simpleDraweeView.setVisibility(i);
        }
        this.LIZ.LIZIZ.setVisibility(i);
        if (i != 0) {
            if (i == 8) {
                SimpleDraweeView simpleDraweeView2 = this.LIZJ;
                if (simpleDraweeView2 != null && (controller = simpleDraweeView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                    animatable.stop();
                }
                QmiHandler.removeCallbacks2(this.LJIIL, this.LJIIJ);
                return;
            }
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.LIZIZ, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        this.LIZ.LIZIZ.setVisibility(0);
        objectAnimatorOfFloat.start();
    }
}
