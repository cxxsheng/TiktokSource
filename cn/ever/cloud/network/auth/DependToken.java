package cn.ever.cloud.network.auth;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public interface DependToken {
    SessionToken getNewToken();

    /* loaded from: classes6.dex */
    public static final class SessionToken {
        public final String newSessionToken;
        public final UserId userId;

        public final String getNewSessionToken() {
            return this.newSessionToken;
        }

        public final UserId getUserId() {
            return this.userId;
        }

        public SessionToken(UserId userId, String newSessionToken) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            Intrinsics.checkNotNullParameter(newSessionToken, "newSessionToken");
            this.userId = userId;
            this.newSessionToken = newSessionToken;
        }
    }
}
