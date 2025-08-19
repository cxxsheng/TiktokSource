package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPK, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPK {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GPK) {
            return CheckNpe.checkEqual(((C0GPK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIProfilePortraitHomepageAction:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0GPK(Function0 onClickBackBtn, Function0 onGeneratePortrait, Function0 toPortraitPage, Function0 toLoraUgcPage, Function0 toArchivesPage, Function0 sceneOnViewCreated, C419140GOv loraWallFirstShow, Function0 getUnreadRecordList, Function0 cancelGetUnreadRecordList) {
        Intrinsics.checkNotNullParameter(onClickBackBtn, "onClickBackBtn");
        Intrinsics.checkNotNullParameter(onGeneratePortrait, "onGeneratePortrait");
        Intrinsics.checkNotNullParameter(toPortraitPage, "toPortraitPage");
        Intrinsics.checkNotNullParameter(toLoraUgcPage, "toLoraUgcPage");
        Intrinsics.checkNotNullParameter(toArchivesPage, "toArchivesPage");
        Intrinsics.checkNotNullParameter(sceneOnViewCreated, "sceneOnViewCreated");
        Intrinsics.checkNotNullParameter(loraWallFirstShow, "loraWallFirstShow");
        Intrinsics.checkNotNullParameter(getUnreadRecordList, "getUnreadRecordList");
        Intrinsics.checkNotNullParameter(cancelGetUnreadRecordList, "cancelGetUnreadRecordList");
        this.LIZ = onClickBackBtn;
        this.LIZIZ = onGeneratePortrait;
        this.LIZJ = toPortraitPage;
        this.LIZLLL = toLoraUgcPage;
        this.LJ = toArchivesPage;
        this.LJFF = sceneOnViewCreated;
        this.LJI = loraWallFirstShow;
        this.LJII = getUnreadRecordList;
        this.LJIIIIZZ = cancelGetUnreadRecordList;
    }
}
