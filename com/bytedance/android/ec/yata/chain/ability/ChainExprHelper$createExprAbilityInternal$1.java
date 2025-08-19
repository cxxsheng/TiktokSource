package com.bytedance.android.ec.yata.chain.ability;

import com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility;
import com.bytedance.android.ec.yata.common.expr.IYataExprFunction;
import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;
import com.bytedance.android.ecom.arch.expr.ISlcExprFunc;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class ChainExprHelper$createExprAbilityInternal$1 implements IExprFunctionAbility {
    public final /* synthetic */ SlcExprContext LIZ;

    public ChainExprHelper$createExprAbilityInternal$1(SlcExprContext slcExprContext) {
        this.LIZ = slcExprContext;
    }

    @Override // com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility
    public final void register(String str, final IYataExprFunction iYataExprFunction) {
        this.LIZ.registerFunction(str, new ISlcExprFunc() { // from class: X.0E7r
            @Override // com.bytedance.android.ecom.arch.expr.ISlcExprFunc
            public final Object execute(ISlcExprEnv iSlcExprEnv, List<? extends Object> list) {
                return iYataExprFunction.execute(list);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.yata.common.expr.IExprFunctionAbility
    public final YataExprResult evaluate(String str, Map<String, ? extends Object> map) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = null;
        Object objEvaluate = this.LIZ.evaluate(str, map, new ALambdaS114S0400000_37(objectRef, objectRef2, objectRef3, booleanRef, 1));
        return new YataExprResult(booleanRef.element, str, objEvaluate, (String) objectRef.element, (Throwable) objectRef2.element, (Integer) objectRef3.element);
    }
}
