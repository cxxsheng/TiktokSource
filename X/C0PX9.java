package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PX9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PX9 {
    public String LIZ;
    public String LIZIZ;
    public IImageModel LIZJ;
    public boolean LIZLLL;
    public Boolean LJ;

    public C0PX9() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PX9)) {
            return false;
        }
        C0PX9 c0px9 = (C0PX9) obj;
        return Intrinsics.areEqual(this.LIZ, c0px9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0px9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0px9.LIZJ) && this.LIZLLL == c0px9.LIZLLL && Intrinsics.areEqual(this.LJ, c0px9.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        IImageModel iImageModel = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Boolean bool = this.LJ;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvStageUIState(singerName=");
        sb.append(this.LIZ);
        sb.append(", singSongName=");
        sb.append(this.LIZIZ);
        sb.append(", singerImageModel=");
        sb.append(this.LIZJ);
        sb.append(", avatarAnimShow=");
        sb.append(this.LIZLLL);
        sb.append(", singEndFeedBackVisible=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0PX9(int i) {
        this(null, null, null, false, null);
    }

    public C0PX9(String str, String str2, IImageModel iImageModel, boolean z, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = iImageModel;
        this.LIZLLL = z;
        this.LJ = bool;
    }

    public static C0PX9 LIZ(C0PX9 c0px9, String str, String str2, IImageModel iImageModel, boolean z, Boolean bool, int i) {
        Boolean bool2 = bool;
        boolean z2 = z;
        IImageModel iImageModel2 = iImageModel;
        String str3 = str2;
        String str4 = str;
        if ((i & 1) != 0) {
            str4 = c0px9.LIZ;
        }
        if ((i & 2) != 0) {
            str3 = c0px9.LIZIZ;
        }
        if ((i & 4) != 0) {
            iImageModel2 = c0px9.LIZJ;
        }
        if ((i & 8) != 0) {
            z2 = c0px9.LIZLLL;
        }
        if ((i & 16) != 0) {
            bool2 = c0px9.LJ;
        }
        c0px9.getClass();
        return new C0PX9(str4, str3, iImageModel2, z2, bool2);
    }
}
