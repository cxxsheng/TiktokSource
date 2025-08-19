package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.io.File;

/* renamed from: X.0ErP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381880ErP {
    public static final /* synthetic */ int LIZ = 0;

    public static File LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fileOfCache called with create: ");
        sb.append(z);
        RelationLog.i("Social_Relation_MateIdListCache", StringBuilderCache.release(sb));
        File fileLIZLLL = C19362310iI.LIZIZ.LIZLLL();
        if (fileLIZLLL != null) {
            if (z) {
                C0HQ8.LJFF(fileLIZLLL);
            }
            return fileLIZLLL;
        }
        RelationLog.LIZ("Social_Relation_MateIdListCache", "fileOfCache returned null");
        return null;
    }
}
