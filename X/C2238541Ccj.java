package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendDataStrategy;
import com.ss.android.ugc.aweme.interaction.api.mention.userlist.AtFriendType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ccj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238541Ccj {
    public final AtFriendType LIZ;
    public final AtFriendDataStrategy LIZIZ;
    public final String LIZJ;
    public final UserActiveFetchScene LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2238541Ccj)) {
            return false;
        }
        C2238541Ccj c2238541Ccj = (C2238541Ccj) obj;
        return this.LIZ == c2238541Ccj.LIZ && this.LIZIZ == c2238541Ccj.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2238541Ccj.LIZJ) && this.LIZLLL == c2238541Ccj.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        UserActiveFetchScene userActiveFetchScene = this.LIZLLL;
        return iHashCode + (userActiveFetchScene == null ? 0 : userActiveFetchScene.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtFriendParam(type=");
        sb.append(this.LIZ);
        sb.append(", strategy=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(", activeScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2238541Ccj(AtFriendType type, AtFriendDataStrategy strategy, UserActiveFetchScene userActiveFetchScene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = type;
        this.LIZIZ = strategy;
        this.LIZJ = "";
        this.LIZLLL = userActiveFetchScene;
    }
}
