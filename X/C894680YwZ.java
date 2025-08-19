package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894680YwZ {

    @SerializedName("challenge_publish_config")
    public final BottomBarConfig LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C894680YwZ) && Intrinsics.areEqual(this.LIZ, ((C894680YwZ) obj).LIZ);
    }

    public final int hashCode() {
        BottomBarConfig bottomBarConfig = this.LIZ;
        if (bottomBarConfig == null) {
            return 0;
        }
        return bottomBarConfig.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterestIntentionConfig(challengePublishConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BottomBarConfig LIZ() {
        return this.LIZ;
    }

    public C894680YwZ(BottomBarConfig bottomBarConfig) {
        this.LIZ = bottomBarConfig;
    }
}
