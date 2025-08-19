package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import X.C18B1;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;

/* loaded from: classes39.dex */
public final class StableModeContextProxy extends AbstractC1154104Wq {
    public final C18B1 LIZ = new Object() { // from class: X.18B1
    };
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("updateSwitch", new ALambdaS1027S0100000_43(this, 9)));

    @Override // X.AbstractC1154104Wq
    public final void LIZJ() {
    }

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZ() {
        return this.LIZIZ;
    }
}
