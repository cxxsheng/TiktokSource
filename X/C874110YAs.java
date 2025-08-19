package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C874110YAs {
    public static String LIZ(HotListStruct hotListStruct) {
        int rank;
        String header;
        Intrinsics.checkNotNullParameter(hotListStruct, "hotListStruct");
        int rank2 = hotListStruct.getRank();
        if (1 <= rank2 && rank2 < 21) {
            rank = hotListStruct.getRank();
        } else {
            rank = -1;
        }
        String header2 = hotListStruct.getHeader();
        if (header2 != null && !StringsKt__StringsKt.isBlank(header2)) {
            header = hotListStruct.getHeader();
        } else {
            header = "热榜";
        }
        hotListStruct.setHeader(header);
        if (hotListStruct.getType() != 3) {
            if (rank > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hotListStruct.getHeader());
                sb.append("TOP");
                sb.append(rank);
                return StringBuilderCache.release(sb);
            }
            String header3 = hotListStruct.getHeader();
            Intrinsics.checkNotNull(header3);
            return header3;
        }
        return "";
    }
}
