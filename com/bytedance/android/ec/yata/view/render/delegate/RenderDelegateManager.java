package com.bytedance.android.ec.yata.view.render.delegate;

import X.InterfaceC1830010xc4;
import X.InterfaceC1830020xc5;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class RenderDelegateManager implements InterfaceC1830020xc5 {
    public final ConcurrentHashMap<KClass<?>, Object> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, InterfaceC1830010xc4> LIZIZ;

    @Override // X.InterfaceC1830020xc5
    public final void LIZ() {
        Iterator<Map.Entry<String, InterfaceC1830010xc4>> it = this.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().LIZ();
        }
    }

    @Override // X.InterfaceC1830020xc5
    public final void destroy() {
        for (Map.Entry<String, InterfaceC1830010xc4> entry : this.LIZIZ.entrySet()) {
            entry.getValue().destroy();
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS832S0100000_1 aLambdaS832S0100000_1 = new ALambdaS832S0100000_1(entry, 4);
            yaTaLog.getClass();
            YaTaLog.LJI("RenderDelegateManager", aLambdaS832S0100000_1);
        }
    }

    @Override // X.InterfaceC1830020xc5
    public final <T> T LIZIZ(KClass<T> kClass) {
        T t2 = (T) this.LIZ.get(kClass);
        if (!(t2 instanceof Object)) {
            return null;
        }
        return t2;
    }

    @Override // X.InterfaceC1830020xc5
    public final InterfaceC1830010xc4 LIZJ(String str) {
        return this.LIZIZ.get(str);
    }

    public RenderDelegateManager(YaTaInstance yaTaInstance) {
        InterfaceC1830010xc4 sliceYaTaRenderDelegate;
        ConcurrentHashMap<String, InterfaceC1830010xc4> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZIZ = concurrentHashMap;
        if (yaTaInstance.LJIILJJIL.LIZLLL) {
            sliceYaTaRenderDelegate = new SliceYaTaRenderDelegateV2(yaTaInstance, this);
        } else {
            sliceYaTaRenderDelegate = new SliceYaTaRenderDelegate(yaTaInstance, this);
        }
        concurrentHashMap.put("slice", sliceYaTaRenderDelegate);
        concurrentHashMap.put("___empty", new EmptyViewRenderDelegate(yaTaInstance));
    }

    @Override // X.InterfaceC1830020xc5
    public final void LIZLLL(KClass kClass, SlcRenderContext slcRenderContext) {
        this.LIZ.put(kClass, slcRenderContext);
    }
}
