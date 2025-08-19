package X;

import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.ugc.aweme.creative.ChapterDetail;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897830zNS {
    public final ChapterDetailEditScene.EditType LIZ;
    public final int LIZIZ;
    public final UIEvent<ChapterDetail> LIZJ;
    public final UIEvent<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1897830zNS)) {
            return false;
        }
        C1897830zNS c1897830zNS = (C1897830zNS) obj;
        return this.LIZ == c1897830zNS.LIZ && this.LIZIZ == c1897830zNS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1897830zNS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1897830zNS.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        UIEvent<ChapterDetail> uIEvent = this.LIZJ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<String> uIEvent2 = this.LIZLLL;
        return iHashCode2 + (uIEvent2 != null ? uIEvent2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterEditStates(editType=");
        sb.append(this.LIZ);
        sb.append(", maxNumBer=");
        sb.append(this.LIZIZ);
        sb.append(", editDetailEvent=");
        sb.append(this.LIZJ);
        sb.append(", editAbstractEvent=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1897830zNS(ChapterDetailEditScene.EditType editType, int i, UIEvent<ChapterDetail> uIEvent, UIEvent<String> uIEvent2) {
        Intrinsics.checkNotNullParameter(editType, "editType");
        this.LIZ = editType;
        this.LIZIZ = i;
        this.LIZJ = uIEvent;
        this.LIZLLL = uIEvent2;
    }

    public static C1897830zNS LIZ(C1897830zNS c1897830zNS, ChapterDetailEditScene.EditType editType, UIEvent uIEvent, UIEvent uIEvent2, int i) {
        int i2;
        if ((i & 1) != 0) {
            editType = c1897830zNS.LIZ;
        }
        if ((i & 2) != 0) {
            i2 = c1897830zNS.LIZIZ;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            uIEvent = c1897830zNS.LIZJ;
        }
        if ((i & 8) != 0) {
            uIEvent2 = c1897830zNS.LIZLLL;
        }
        c1897830zNS.getClass();
        Intrinsics.checkNotNullParameter(editType, "editType");
        return new C1897830zNS(editType, i2, uIEvent, uIEvent2);
    }
}
