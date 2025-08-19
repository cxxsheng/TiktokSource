package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836580xmf extends OtherPublicGroup {

    @SerializedName("group_owner_nickname")
    public final String LJIJI = "";
    public boolean LJIJJ;

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final int LIZJ() {
        return 51;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final int LJIJ() {
        return 2;
    }

    public final String LJJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupOwnerNickName  ");
        sb.append(this.LJIJI);
        sb.append(' ');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iIntValue;
        int iIntValue2;
        int iHashCode4;
        Long lLJIIIIZZ = LJIIIIZZ();
        int iHashCode5 = 0;
        if (lLJIIIIZZ != null) {
            iHashCode = lLJIIIIZZ.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String strLJIILLIIL = LJIILLIIL();
        if (strLJIILLIIL != null) {
            iHashCode2 = strLJIILLIIL.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String strLJIIL = LJIIL();
        if (strLJIIL != null) {
            iHashCode3 = strLJIIL.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        Integer numLJIIZILJ = LJIIZILJ();
        if (numLJIIZILJ != null) {
            iIntValue = numLJIIZILJ.intValue();
        } else {
            iIntValue = 0;
        }
        int i4 = (i3 + iIntValue) * 31;
        Integer numLJIILIIL = LJIILIIL();
        if (numLJIILIIL != null) {
            iIntValue2 = numLJIILIIL.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i5 = (i4 + iIntValue2) * 31;
        String strLIZLLL = LIZLLL();
        if (strLIZLLL != null) {
            iHashCode4 = strLIZLLL.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i6 = (i5 + iHashCode4) * 31;
        String strLJIIIZ = LJIIIZ();
        if (strLJIIIZ != null) {
            iHashCode5 = strLJIIIZ.hashCode();
        }
        return i6 + iHashCode5;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1836580xmf.class, cls) || !super.equals(obj)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendPublicGroup");
        if (this.LJIJJ == ((C1836580xmf) obj).LJIJJ) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup
    public final Map<String, String> LIZIZ(String str, String str2) {
        return C1836420xmP.LIZ(21, C568800MCl.LIZLLL(), null);
    }
}
