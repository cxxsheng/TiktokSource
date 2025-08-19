package X;

import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0q5Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540780q5Z {
    public static Long LIZ(File file) {
        file.getAbsolutePath().split("/");
        return LIZIZ(file);
    }

    public static Long LIZIZ(File file) {
        String str;
        String str2;
        ChannelMeta channelMetaLIZJ;
        String[] strArrSplit = file.getAbsolutePath().split("/");
        if (strArrSplit.length < 2 || (channelMetaLIZJ = C1560340qb7.LIZJ((str = strArrSplit[strArrSplit.length - 2]), (str2 = strArrSplit[strArrSplit.length - 1]))) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("channelDir: ");
        sb.append(file.getAbsolutePath());
        return C1560340qb7.LIZ(str, str2, channelMetaLIZJ, StringBuilderCache.release(sb));
    }
}
