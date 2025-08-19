package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146340fpN {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final List<String> LJI;
    public final String LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1146340fpN() {
        String str = null;
        this(str, str, str, str, 255);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ), Long.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1146340fpN) {
            return CheckNpe.checkEqual(((C1146340fpN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1146340fpN(String str, String str2, String str3, String str4, int i) {
        List listEmptyList;
        String str5 = str4;
        String str6 = str3;
        String str7 = str2;
        String str8 = (i & 1) != 0 ? "" : str;
        str7 = (i & 2) != 0 ? "" : str7;
        str6 = (i & 4) != 0 ? "" : str6;
        str5 = (i & 8) != 0 ? "" : str5;
        if ((i & 64) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        this(str8, str7, str6, str5, 0L, 0L, listEmptyList, (i & 128) == 0 ? null : "");
    }

    public C1146340fpN(String taskId, String token, String taskKey, String mark, long j, long j2, List<String> consumeScenes, String uploadUrl) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(taskKey, "taskKey");
        Intrinsics.checkNotNullParameter(mark, "mark");
        Intrinsics.checkNotNullParameter(consumeScenes, "consumeScenes");
        Intrinsics.checkNotNullParameter(uploadUrl, "uploadUrl");
        this.LIZ = taskId;
        this.LIZIZ = token;
        this.LIZJ = taskKey;
        this.LIZLLL = mark;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = consumeScenes;
        this.LJII = uploadUrl;
    }
}
