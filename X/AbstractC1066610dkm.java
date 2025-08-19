package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1066610dkm extends QPresenter {
    public AbstractC1069140dor a;
    public C1069070dok b;

    public void T() {
    }

    public boolean U() {
        return true;
    }

    public boolean W() {
        return false;
    }

    public boolean X() {
        return true;
    }

    public abstract InterfaceC1081140e8D Y();

    public void b0() {
    }

    public final AbstractC1069140dor Z() {
        AbstractC1069140dor abstractC1069140dor = this.a;
        if (abstractC1069140dor != null) {
            return abstractC1069140dor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final C1069070dok a0() {
        C1069070dok c1069070dok = this.b;
        if (c1069070dok != null) {
            return c1069070dok;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootModel");
        return null;
    }

    public final void c0(AbstractC1069140dor abstractC1069140dor) {
        Intrinsics.checkNotNullParameter(abstractC1069140dor, "<set-?>");
        this.a = abstractC1069140dor;
    }

    public final void d0(C1069070dok c1069070dok) {
        Intrinsics.checkNotNullParameter(c1069070dok, "<set-?>");
        this.b = c1069070dok;
    }

    public void V(int i) {
        if (this.a != null && i == 0 && !Z().e) {
            new Rect();
            Z().e = true;
            b0();
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public void onBind(QModel qModel) {
        Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sharer.panelmodel.base.PanelModel");
        C1069070dok c1069070dok = (C1069070dok) qModel;
        QModel qModel2 = (QModel) ((LinkedHashMap) c1069070dok.j).get(this);
        d0(c1069070dok);
        if (!(qModel2 instanceof AbstractC1069140dor)) {
            return;
        }
        c0((AbstractC1069140dor) qModel2);
        T();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0100000_2(this, 3876));
    }
}
