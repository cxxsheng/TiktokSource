package cn.ever.cloud.android.api;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes5.dex */
public interface SyncApi {
    Object triggerSync(Continuation<? super Unit> continuation);
}
