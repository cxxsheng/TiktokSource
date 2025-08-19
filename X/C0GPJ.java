package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* renamed from: X.0GPJ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GPJ {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<List<AigcGenerationStruct>, Deferred<Boolean>> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<String, Unit> LJI;
    public final Function1<AiPortraitModelStruct, Unit> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GPJ) {
            return CheckNpe.checkEqual(((C0GPJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIProfilePortraitArchivesAction:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GPJ(Function0<Unit> onClickBackBtn, Function0<Unit> onGeneratePortrait, Function0<Unit> toPortraitPage, Function1<? super List<AigcGenerationStruct>, ? extends Deferred<Boolean>> deleteLoraRecordList, Function1<? super Boolean, Unit> loadMoreLoraRecordData, Function0<Unit> sceneOnViewCreated, Function1<? super String, Unit> deletePortraitModel, Function1<? super AiPortraitModelStruct, Unit> retryPortraitModel) {
        Intrinsics.checkNotNullParameter(onClickBackBtn, "onClickBackBtn");
        Intrinsics.checkNotNullParameter(onGeneratePortrait, "onGeneratePortrait");
        Intrinsics.checkNotNullParameter(toPortraitPage, "toPortraitPage");
        Intrinsics.checkNotNullParameter(deleteLoraRecordList, "deleteLoraRecordList");
        Intrinsics.checkNotNullParameter(loadMoreLoraRecordData, "loadMoreLoraRecordData");
        Intrinsics.checkNotNullParameter(sceneOnViewCreated, "sceneOnViewCreated");
        Intrinsics.checkNotNullParameter(deletePortraitModel, "deletePortraitModel");
        Intrinsics.checkNotNullParameter(retryPortraitModel, "retryPortraitModel");
        this.LIZ = onClickBackBtn;
        this.LIZIZ = onGeneratePortrait;
        this.LIZJ = toPortraitPage;
        this.LIZLLL = deleteLoraRecordList;
        this.LJ = loadMoreLoraRecordData;
        this.LJFF = sceneOnViewCreated;
        this.LJI = deletePortraitModel;
        this.LJII = retryPortraitModel;
    }
}
