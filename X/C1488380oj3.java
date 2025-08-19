package X;

import com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oj3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488380oj3 {
    public final long LIZ;
    public final long LIZIZ;
    public final C182W LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final List<AnnouncementFanGroupInfo> LJII;

    public C1488380oj3(long j, String scheduledTimeText, long j2, C182W announceDateInfo, boolean z, String fullDateStr, String str, int i, List allFanGroupList) {
        Intrinsics.checkNotNullParameter(scheduledTimeText, "scheduledTimeText");
        Intrinsics.checkNotNullParameter(announceDateInfo, "announceDateInfo");
        Intrinsics.checkNotNullParameter(fullDateStr, "fullDateStr");
        Intrinsics.checkNotNullParameter(allFanGroupList, "allFanGroupList");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = announceDateInfo;
        this.LIZLLL = z;
        this.LJ = fullDateStr;
        this.LJFF = str;
        this.LJI = i;
        this.LJII = allFanGroupList;
    }
}
