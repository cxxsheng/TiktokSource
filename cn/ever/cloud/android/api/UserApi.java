package cn.ever.cloud.android.api;

import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.network.auth.UserInconsistentEvent;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface UserApi {

    public static final class DefaultImpls {
    }

    Object storage(boolean z, Continuation<? super Storage> continuation);

    Flow<UserInconsistentEvent> userInconsistent();
}
