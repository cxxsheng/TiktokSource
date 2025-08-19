package com.bytedance.android.ec.host.api.hybrid;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IECForestHostService {
    void fetchLiveResourceAsync(String str, Function1<? super byte[], Unit> function1);
}
