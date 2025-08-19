package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import X.C1GTO;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;

/* loaded from: classes48.dex */
public final class TestProxy extends AbstractC1154104Wq {
    public final C1GTO LIZ = new Object() { // from class: X.1GTO
    };
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("test", new ALambdaS1033S0100000_51(this, 2)));

    @Override // X.AbstractC1154104Wq
    public final void LIZJ() {
    }

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZ() {
        return this.LIZIZ;
    }
}
