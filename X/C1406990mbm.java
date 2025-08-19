package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.closefriends.notes.UpdateOpType;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406990mbm {
    public final String LIZ;
    public final NotesInfo LIZIZ;
    public final IMomentPublishModel LIZJ;
    public final UpdateOpType LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1406990mbm() {
        this((String) null, (NotesInfo) (0 == true ? 1 : 0), (UpdateOpType) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1406990mbm)) {
            return false;
        }
        C1406990mbm c1406990mbm = (C1406990mbm) obj;
        return Intrinsics.areEqual(this.LIZ, c1406990mbm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1406990mbm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1406990mbm.LIZJ) && this.LIZLLL == c1406990mbm.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        NotesInfo notesInfo = this.LIZIZ;
        int iHashCode2 = (iHashCode + (notesInfo == null ? 0 : notesInfo.hashCode())) * 31;
        IMomentPublishModel iMomentPublishModel = this.LIZJ;
        return ((iHashCode2 + (iMomentPublishModel != null ? iMomentPublishModel.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotesUpdateStruct(uid=");
        sb.append(this.LIZ);
        sb.append(", info=");
        sb.append(this.LIZIZ);
        sb.append(", publishModel=");
        sb.append(this.LIZJ);
        sb.append(", opType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1406990mbm(String uid, NotesInfo notesInfo, IMomentPublishModel iMomentPublishModel, UpdateOpType opType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(opType, "opType");
        this.LIZ = uid;
        this.LIZIZ = notesInfo;
        this.LIZJ = iMomentPublishModel;
        this.LIZLLL = opType;
    }

    public /* synthetic */ C1406990mbm(String str, NotesInfo notesInfo, UpdateOpType updateOpType, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : notesInfo, (IMomentPublishModel) null, (i & 8) != 0 ? UpdateOpType.UPDATE : updateOpType);
    }
}
