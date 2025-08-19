package X;

import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1525980phh extends BaseBulletService {
    public C1525970phg LJJLIIIJLLLLLLLZ(C1529320pn5 container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1525980phh c1525980phh = (C1525980phh) ServiceCenter.Companion.instance().get(C1525980phh.class);
        if (c1525980phh != null) {
            return c1525980phh.LJJLIIIJLLLLLLLZ(container);
        }
        return null;
    }

    public C1430510nDi LJJLIIJ(IContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1525980phh c1525980phh = (C1525980phh) ServiceCenter.Companion.instance().get(C1525980phh.class);
        if (c1525980phh != null) {
            return c1525980phh.LJJLIIJ(container);
        }
        return null;
    }

    public C1534970pwC LJJLIL(ContextProviderFactory contextProviderFactory, IContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1525980phh c1525980phh = (C1525980phh) ServiceCenter.Companion.instance().get(C1525980phh.class);
        if (c1525980phh != null) {
            return c1525980phh.LJJLIL(contextProviderFactory, container);
        }
        return null;
    }
}
