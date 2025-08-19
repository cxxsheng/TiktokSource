package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287540B8r {
    public static final /* synthetic */ int LJI = 0;
    public boolean LIZ;
    public final List<C747740TEr> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C287540B8r) {
            return CheckNpe.checkEqual(((C287540B8r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoSyncPanelData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C287540B8r(String syncHintText, boolean z, String syncAuthText, List videoSyncAppList, String syncAuthTitle, String textAlignment) {
        Intrinsics.checkNotNullParameter(videoSyncAppList, "videoSyncAppList");
        Intrinsics.checkNotNullParameter(syncHintText, "syncHintText");
        Intrinsics.checkNotNullParameter(syncAuthText, "syncAuthText");
        Intrinsics.checkNotNullParameter(syncAuthTitle, "syncAuthTitle");
        Intrinsics.checkNotNullParameter(textAlignment, "textAlignment");
        this.LIZ = z;
        this.LIZIZ = videoSyncAppList;
        this.LIZJ = syncHintText;
        this.LIZLLL = syncAuthText;
        this.LJ = syncAuthTitle;
        this.LJFF = textAlignment;
    }
}
