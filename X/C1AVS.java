package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.UserVirtualEmotionStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVS {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public UserVirtualEmotionStruct LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloneXVirtualLocalModel(filePath='");
        sb.append(this.LIZ);
        sb.append("', avatarID='");
        sb.append(this.LIZIZ);
        sb.append("', version=");
        sb.append(this.LIZJ);
        sb.append(", emotionModel=");
        sb.append(this.LIZLLL);
        sb.append(", isFirstCreate=");
        sb.append(this.LJ);
        sb.append(", submitTime=");
        sb.append(this.LJFF);
        sb.append(", hasUploadMonitor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1AVS(String filePath, String avatarID, int i) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(avatarID, "avatarID");
        this.LIZ = filePath;
        this.LIZIZ = avatarID;
        this.LIZJ = i;
    }
}
