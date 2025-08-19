package X;

import Y.AObjectS181S0100000_44;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21395618hT implements InterfaceC21394818hL {
    public final C21396218hZ LIZ;
    public C21395318hQ LIZIZ;
    public SimpleDraweeView LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final AObjectS181S0100000_44 LJI;
    public final AObjectS181S0100000_44 LJII;
    public final AObjectS181S0100000_44 LJIIIIZZ;
    public final AObjectS181S0100000_44 LJIIIZ;

    @Override // X.InterfaceC21394818hL
    public final void LIZ() {
    }

    public final void LIZJ() {
        QArchLiveData<Object> qArchLiveData;
        DraweeController controller;
        Animatable animatable;
        if (!this.LJFF || this.LJ) {
            LIZIZ("img file not exists");
        }
        SimpleDraweeView simpleDraweeView = this.LIZJ;
        if (simpleDraweeView != null && simpleDraweeView.getVisibility() == 0 && this.LIZLLL) {
            SimpleDraweeView simpleDraweeView2 = this.LIZJ;
            if (simpleDraweeView2 != null && (controller = simpleDraweeView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                animatable.start();
            }
            C21395318hQ c21395318hQ = this.LIZIZ;
            if (c21395318hQ != null && (qArchLiveData = c21395318hQ.g) != null) {
                qArchLiveData.setValue(null);
            }
        }
    }

    @Override // X.InterfaceC21394818hL
    public final void release() {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        QArchLiveData<Object> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        C21395318hQ c21395318hQ = this.LIZIZ;
        if (c21395318hQ != null && (qArchLiveData4 = c21395318hQ.a) != null) {
            qArchLiveData4.removeObserver(this.LJI);
        }
        C21395318hQ c21395318hQ2 = this.LIZIZ;
        if (c21395318hQ2 != null && (qArchLiveData3 = c21395318hQ2.b) != null) {
            qArchLiveData3.removeObserver(this.LJII);
        }
        C21395318hQ c21395318hQ3 = this.LIZIZ;
        if (c21395318hQ3 != null && (qArchLiveData2 = c21395318hQ3.c) != null) {
            qArchLiveData2.removeObserver(this.LJIIIIZZ);
        }
        C21395318hQ c21395318hQ4 = this.LIZIZ;
        if (c21395318hQ4 != null && (qArchLiveData = c21395318hQ4.d) != null) {
            qArchLiveData.removeObserver(this.LJIIIZ);
        }
    }

    @Override // X.InterfaceC21394818hL
    public final void init() {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Object> qArchLiveData2;
        QArchLiveData<Object> qArchLiveData3;
        QArchLiveData<Boolean> qArchLiveData4;
        C21396218hZ c21396218hZ = this.LIZ;
        this.LIZJ = c21396218hZ.LIZ;
        if (c21396218hZ.LJIIJJI.length() > 0) {
            C21393218h5 c21393218h5 = C21393218h5.LIZ;
            String str = this.LIZ.LJIIJ;
            c21393218h5.getClass();
            C21393218h5.LJ(str);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZ.LIZIZ, new View.OnTouchListener() { // from class: X.0lVT
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            });
        }
        Fragment fragment = this.LIZ.LIZJ;
        C21395318hQ c21395318hQ = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c21395318hQ = (C21395318hQ) viewModelProviderLIZ.get(C21395318hQ.class);
        }
        this.LIZIZ = c21395318hQ;
        if (c21395318hQ != null && (qArchLiveData4 = c21395318hQ.a) != null) {
            qArchLiveData4.observe(fragment, this.LJI);
        }
        C21395318hQ c21395318hQ2 = this.LIZIZ;
        if (c21395318hQ2 != null && (qArchLiveData3 = c21395318hQ2.b) != null) {
            qArchLiveData3.observe(fragment, this.LJII);
        }
        C21395318hQ c21395318hQ3 = this.LIZIZ;
        if (c21395318hQ3 != null && (qArchLiveData2 = c21395318hQ3.c) != null) {
            qArchLiveData2.observe(fragment, this.LJIIIIZZ);
        }
        C21395318hQ c21395318hQ4 = this.LIZIZ;
        if (c21395318hQ4 != null && (qArchLiveData = c21395318hQ4.d) != null) {
            qArchLiveData.observe(fragment, this.LJIIIZ);
        }
    }

    public C21395618hT(C21396218hZ model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AdMoreTurnaroundsPresenter_<init>_handler");
        this.LJI = new AObjectS181S0100000_44(this, 56);
        this.LJII = new AObjectS181S0100000_44(this, 53);
        this.LJIIIIZZ = new AObjectS181S0100000_44(this, 54);
        this.LJIIIZ = new AObjectS181S0100000_44(this, 55);
    }

    public final void LIZIZ(String str) {
        C21395318hQ c21395318hQ;
        QArchLiveData<C21394918hM> qArchLiveData;
        LIZLLL(8);
        if (this.LIZ.LJIIJJI.length() > 0 && (c21395318hQ = this.LIZIZ) != null && (qArchLiveData = c21395318hQ.i) != null) {
            qArchLiveData.setValue(new C21394918hM(0, str));
        }
        this.LIZ.LJIILL.invoke(0);
    }

    public final void LIZLLL(int i) {
        SimpleDraweeView simpleDraweeView;
        DraweeController controller;
        Animatable animatable;
        SimpleDraweeView simpleDraweeView2;
        C21395318hQ c21395318hQ;
        C1673830tYA<Object> c1673830tYA;
        if (i == 8 && (simpleDraweeView2 = this.LIZJ) != null && simpleDraweeView2.getVisibility() != 8 && (c21395318hQ = this.LIZIZ) != null && (c1673830tYA = c21395318hQ.k) != null) {
            c1673830tYA.setValue(null);
        }
        SimpleDraweeView simpleDraweeView3 = this.LIZJ;
        if (simpleDraweeView3 != null) {
            simpleDraweeView3.setVisibility(i);
        }
        this.LIZ.LIZIZ.setVisibility(i);
        if (i != 0) {
            if (i == 8 && (simpleDraweeView = this.LIZJ) != null && (controller = simpleDraweeView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                animatable.stop();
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
