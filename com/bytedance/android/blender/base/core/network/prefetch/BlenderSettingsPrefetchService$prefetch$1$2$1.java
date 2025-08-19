package com.bytedance.android.blender.base.core.network.prefetch;

import X.C1EGM;
import X.C1EGN;
import com.bytedance.android.ec.model.BlenderResponse;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final /* synthetic */ class BlenderSettingsPrefetchService$prefetch$1$2$1 extends FunctionReferenceImpl implements Function1<C1EGM, Observable<BlenderResponse>> {
    public BlenderSettingsPrefetchService$prefetch$1$2$1(Object obj) {
        super(1, obj, C1EGN.class, "handlePrefetch", "handlePrefetch(Lcom/bytedance/android/blender/base/core/basic/RequestApiConfig;)Lio/reactivex/Observable;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Observable<BlenderResponse> invoke(C1EGM p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return C1EGN.LIZIZ(p0);
    }
}
