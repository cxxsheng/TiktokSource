package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import com.bytedance.android.livesdk.dispatch.instance.impl.DislikeInstance;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS991S0100000_2;

/* loaded from: classes23.dex */
public final class DislikeProxy extends AbstractC1154104Wq {
    public final DislikeInstance LIZ = new DislikeInstance();
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("dislike", new ALambdaS991S0100000_2(this, 1)));
    public final Map<String, Function1<Object, Unit>> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("LiveRoomLogger", new ALambdaS886S0100000_2(this, 114)), TuplesKt.to("FragmentBundle", new ALambdaS886S0100000_2(this, 115)), TuplesKt.to("enterRoomTimeStamp", new ALambdaS886S0100000_2(this, 116)));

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
        Disposable disposable = this.LIZ.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
    }
}
