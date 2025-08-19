package com.bytedance.android.live.revlink.link.biz.component;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class AutoStartPKComponent$attach$1 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public AutoStartPKComponent$attach$1(Object obj) {
        super(2, obj, AutoStartPKComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AutoStartPKComponent autoStartPKComponent = (AutoStartPKComponent) this.receiver;
        autoStartPKComponent.getClass();
        if (p0.size() >= 2 && !autoStartPKComponent.f) {
            autoStartPKComponent.f = true;
            autoStartPKComponent.LIZ();
        }
    }
}
