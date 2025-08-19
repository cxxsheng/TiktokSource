package com.bytedance.android.ec.yata.store.core;

import X.C0E6P;
import X.InterfaceC363090E5g;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class YataState {
    public static final /* synthetic */ KProperty[] LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 103));
    public final InterfaceC363090E5g LIZIZ;
    public final List<RenderTreeStruct> LIZJ;
    public final List<C0E6P> LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataState.class), "renderObjectMap", "getRenderObjectMap()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LJ = new KProperty[]{propertyReference1Impl};
    }

    public final YataProtocol LIZIZ() {
        InterfaceC363090E5g interfaceC363090E5g = this.LIZIZ;
        if (interfaceC363090E5g != null) {
            return interfaceC363090E5g.LIZIZ();
        }
        return null;
    }

    public final void LIZ() {
        YaTaLog.INSTANCE.d("YataState", AFLambdaS303S0000000_7.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        YataProtocol yataProtocolLIZIZ = LIZIZ();
        if (yataProtocolLIZIZ != null) {
            yataProtocolLIZIZ.LIZIZ();
        }
    }

    public YataState(InterfaceC363090E5g interfaceC363090E5g, List list, List list2) {
        this.LIZIZ = interfaceC363090E5g;
        this.LIZJ = list;
        this.LIZLLL = list2;
    }
}
