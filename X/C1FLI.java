package X;

import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FLI extends C1FLH {
    public final ActivityTopicTabConfig LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FLI(String entryId, String resourceId, String cycleId, int i, ActivityTopicTabConfig channelInfo) {
        super(entryId, resourceId, cycleId, i);
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(resourceId, "resourceId");
        Intrinsics.checkNotNullParameter(cycleId, "cycleId");
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        this.LJ = channelInfo;
    }
}
