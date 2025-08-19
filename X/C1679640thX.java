package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679640thX {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final int LJI;
    public final List<C2210608eb> LJII;
    public final JsonObject LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final JsonObject LJIILJJIL;
    public long LJIILL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, Integer.valueOf(this.LJIIJJI), this.LJIIL, Integer.valueOf(this.LJIILIIL), this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1679640thX) {
            return CheckNpe.checkEqual(((C1679640thX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleFeQuestionnaire:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1679640thX(String questionId, String title, int i, boolean z, boolean z2, int i2, int i3, List<C2210608eb> options, JsonObject submitForm, Map<String, String> mobExtra, String taskId, int i4, String projectId, int i5, JsonObject showMobExtras) {
        Intrinsics.checkNotNullParameter(questionId, "questionId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(submitForm, "submitForm");
        Intrinsics.checkNotNullParameter(mobExtra, "mobExtra");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(projectId, "projectId");
        Intrinsics.checkNotNullParameter(showMobExtras, "showMobExtras");
        this.LIZ = questionId;
        this.LIZIZ = title;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = options;
        this.LJIIIIZZ = submitForm;
        this.LJIIIZ = mobExtra;
        this.LJIIJ = taskId;
        this.LJIIJJI = i4;
        this.LJIIL = projectId;
        this.LJIILIIL = i5;
        this.LJIILJJIL = showMobExtras;
        this.LJIILL = -1L;
    }
}
