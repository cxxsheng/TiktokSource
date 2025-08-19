package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.AnonymousClass0750;
import X.C1510005ot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS992S0100000_3;

/* loaded from: classes34.dex */
public final class UserProxy extends AbstractC1154104Wq {
    public final AnonymousClass0750 LIZ = new AnonymousClass0750();
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("follow", new ALambdaS992S0100000_3(this, 2)), TuplesKt.to("unfollow", new ALambdaS992S0100000_3(this, 3)));
    public final Map<String, Function1<Object, Unit>> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("LiveActivity", new ALambdaS887S0100000_3(this, 764)));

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
        AnonymousClass0750 anonymousClass0750 = this.LIZ;
        Disposable disposable = anonymousClass0750.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = anonymousClass0750.LIZIZ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }
}
