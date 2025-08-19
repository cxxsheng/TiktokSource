package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import X.C1GTQ;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;

/* loaded from: classes48.dex */
public final class StatusPanelProxy extends AbstractC1154104Wq {
    public final C1GTQ LIZ = new C1GTQ();
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("open", new ALambdaS1033S0100000_51(this, 1)));
    public final Map<String, Function1<Object, Unit>> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("AnchorStatusPanel", new ALambdaS935S0100000_51(this, 29)));

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function1<Object, Unit>> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1154104Wq
    public final void LIZJ() {
        this.LIZ.LIZ = null;
    }
}
