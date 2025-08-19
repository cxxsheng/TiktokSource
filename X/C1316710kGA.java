package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1316710kGA {
    public final RemindEvent LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1316730kGC LIZLLL;
    public final C1316730kGC LJ;
    public final C1318010kIG LJFF;
    public final boolean LJI;
    public final String LJII;

    public C1316710kGA(RemindEvent remindEvent, String relaxTipsTitle, String relaxTipsContent, C1316730kGC c1316730kGC, C1316730kGC c1316730kGC2, C1318010kIG c1318010kIG, boolean z, String downgradeInfo, int i) {
        c1318010kIG = (i & 32) != 0 ? null : c1318010kIG;
        z = (i & 64) != 0 ? false : z;
        downgradeInfo = (i & 128) != 0 ? "" : downgradeInfo;
        Intrinsics.checkNotNullParameter(relaxTipsTitle, "relaxTipsTitle");
        Intrinsics.checkNotNullParameter(relaxTipsContent, "relaxTipsContent");
        Intrinsics.checkNotNullParameter(downgradeInfo, "downgradeInfo");
        this.LIZ = remindEvent;
        this.LIZIZ = relaxTipsTitle;
        this.LIZJ = relaxTipsContent;
        this.LIZLLL = c1316730kGC;
        this.LJ = c1316730kGC2;
        this.LJFF = c1318010kIG;
        this.LJI = z;
        this.LJII = downgradeInfo;
    }
}
