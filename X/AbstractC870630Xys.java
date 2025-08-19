package X;

import androidx.fragment.app.Fragment;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC870630Xys<S, T> extends QPresenter {
    public final InterfaceC864550Xp4<S, T> a;
    public T b;
    public Observer<C1I11> c;

    public abstract void T(T t2);

    public void U(int i) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onUnBind() {
        super.onUnBind();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.c;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
    }

    public AbstractC870630Xys(InterfaceC864550Xp4<S, T> modelProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.a = modelProvider;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1227850hwq c1227850hwq;
        T tLIZ = this.a.LIZ(qModel);
        if (tLIZ != null) {
            this.b = tLIZ;
            T(tLIZ);
        }
        Fragment fragment = getQContext().getFragment();
        if (fragment != null) {
            c1227850hwq = new C1227850hwq(fragment);
        } else {
            c1227850hwq = new C1227850hwq(getQContext().activity());
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke(this) { // from class: X.0Xyv
            public final /* synthetic */ AbstractC870630Xys<Object, Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                this.LIZ.U(windowSizeUpdate.LIZIZ.LIZJ);
            }
        };
        duxWindowAdaptManager.getClass();
        this.c = DuxWindowAdaptManager.LJ(c1227850hwq, true, interfaceC1297170jke);
    }
}
