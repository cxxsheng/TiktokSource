package X;

import X.C355810DqS;
import X.InterfaceC354840Dot;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.abscontainer.arch.core.starter.PageInfo;
import java.util.Set;

/* renamed from: X.0Drk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC356610Drk<STATE extends InterfaceC354840Dot, PROPS extends C355810DqS> {
    PROPS initCustomProps(PageInfo pageInfo);

    STATE initCustomState();

    C355560Dq3 initView(ConstraintLayout constraintLayout);

    C356660Drp<STATE, PROPS> injectBizModule(C355550Dq2<STATE, PROPS> c355550Dq2);

    C356390DrO injectCustomAbilities(YaTaInstance yaTaInstance);

    Set<AbstractC354900Doz<STATE, PROPS>> injectCustomEvents(C355550Dq2<STATE, PROPS> c355550Dq2);

    Set<Object> injectSliceCustomElements();

    AbstractC355830DqU<STATE, PROPS> injectUplinkApi();

    void preloadLayout(InterfaceC355980Dqj interfaceC355980Dqj);
}
