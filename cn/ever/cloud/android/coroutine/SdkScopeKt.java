package cn.ever.cloud.android.coroutine;

import kotlinx.coroutines.CoroutineExceptionHandler;

/* loaded from: classes6.dex */
public final class SdkScopeKt {
    public static final CoroutineExceptionHandler sdkCoroutineExceptionHandler = new SdkScopeKt$$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key);

    public static final CoroutineExceptionHandler getSdkCoroutineExceptionHandler() {
        return sdkCoroutineExceptionHandler;
    }
}
