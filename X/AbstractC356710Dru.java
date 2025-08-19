package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import android.view.View;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC356710Dru<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> {
    public final C355550Dq2<STATE, PROPS> LIZ;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public void LIZJ(C356100Dqv response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public void LIZLLL(C355940Dqf response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public void LJ(C358600Dux model, C356100Dqv response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public void LJFF(C358600Dux model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public void LJI(C358600Dux model, C355940Dqf response) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public abstract String LJII();

    public void LJIIL(int i, int i2) {
    }

    public void LJIILIIL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    public void LJIILJJIL(InterfaceC354600DoV root, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    public void LJIILL(InterfaceC354600DoV interfaceC354600DoV, Map<String, ? extends View> containerMap) {
        Intrinsics.checkNotNullParameter(containerMap, "containerMap");
    }

    public void LJIILLIIL(InterfaceC354600DoV interfaceC354600DoV, IPopupConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public void LJIIZILJ() {
    }

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    public C356950DsI LJIIIIZZ() {
        return new C356950DsI(false);
    }

    public AbstractC356710Dru(C355550Dq2<STATE, PROPS> containerContext) {
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZ = containerContext;
    }

    public C356950DsI LJIIJ(C355960Dqh info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return new C356950DsI(false);
    }

    public C356950DsI LJIIJJI(C356170Dr2 triggerInfo) {
        Intrinsics.checkNotNullParameter(triggerInfo, "triggerInfo");
        return new C356950DsI(false);
    }

    public C355820DqT LJIIIZ(String nodeKey, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        return new C355820DqT();
    }
}
