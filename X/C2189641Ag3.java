package X;

import com.ss.android.ugc.aweme.music.model.CollectDiversion;
import com.ss.android.ugc.aweme.music.model.CollectDiversionReportData;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ag3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189641Ag3 {
    public final List<Object> LIZ;
    public final long LIZIZ;
    public final PlayMode LIZJ;
    public final List<Object> LIZLLL;
    public final long LJ;
    public final CollectDiversion LJFF;
    public final CollectDiversionReportData LJI;

    public /* synthetic */ C2189641Ag3(List list, long j) {
        this(null, 0L, PlayMode.LIST_LOOP, list, j, null, null);
    }

    public C2189641Ag3(List list, long j, PlayMode songMode, List list2, long j2, CollectDiversion collectDiversion, CollectDiversionReportData collectDiversionReportData) {
        Intrinsics.checkNotNullParameter(songMode, "songMode");
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = songMode;
        this.LIZLLL = list2;
        this.LJ = j2;
        this.LJFF = collectDiversion;
        this.LJI = collectDiversionReportData;
    }
}
