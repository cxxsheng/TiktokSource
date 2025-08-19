package com.bytedance.android.ec.core.address.api;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class AddressApi implements IAddressApi {
    public static final AddressApi LIZ = new AddressApi();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(209));

    @Override // com.bytedance.android.ec.core.address.api.IAddressApi
    public final Observable<ReportAddressResponse> reportAddress(String str, String str2, Integer num) {
        return ((IAddressApi) LIZIZ.getValue()).reportAddress(str, str2, num);
    }

    @Override // com.bytedance.android.ec.core.address.api.IAddressApi
    public final Observable<GetAddressResponse> getAddress(String requestTag, boolean z, String changeType, String str, Integer num, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(requestTag, "requestTag");
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        return ((IAddressApi) LIZIZ.getValue()).getAddress(requestTag, z, changeType, str, num, str2, str3, i);
    }
}
