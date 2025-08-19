package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599770NXo {
    public final String LIZ;
    public final List<ECUrlModel> LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C599770NXo)) {
            return false;
        }
        C599770NXo c599770NXo = (C599770NXo) obj;
        return Intrinsics.areEqual(this.LIZ, c599770NXo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c599770NXo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c599770NXo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c599770NXo.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ECUrlModel> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiMarqueeBubbleItemVO(nickName=");
        sb.append(this.LIZ);
        sb.append(", userAvatars=");
        sb.append(this.LIZIZ);
        sb.append(", marqueeText=");
        sb.append(this.LIZJ);
        sb.append(", marqueeType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C599770NXo() {
        this(null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C599770NXo(String str, List<? extends ECUrlModel> list, String str2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
        this.LIZLLL = num;
    }
}
