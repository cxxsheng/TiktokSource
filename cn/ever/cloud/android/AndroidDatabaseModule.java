package cn.ever.cloud.android;

import cn.ever.cloud.android.persistence.SdkDatabase;
import cn.ever.cloud.network.auth.UserId;
import dagger.Module;
import dagger.Provides;
import kotlin.jvm.internal.Intrinsics;

@Module
/* loaded from: classes6.dex */
public final class AndroidDatabaseModule {
    @Provides
    public final SdkDatabase provideSdkDatabase(UserId userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return SdkDatabase.Companion.newInstance(userId);
    }
}
