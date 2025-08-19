package X;

import com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295630Bba {
    public final IListSearchUser LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C295630Bba) {
            return CheckNpe.checkEqual(((C295630Bba) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TalkRoomSearchResultViewBinder$ResultData:%s,%s,%s", LIZ());
    }

    public C295630Bba(IListSearchUser data, String queryWord, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(queryWord, "queryWord");
        this.LIZ = data;
        this.LIZIZ = queryWord;
        this.LIZJ = z;
    }
}
