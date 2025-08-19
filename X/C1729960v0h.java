package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.db.DBFansGroupActiveColumn;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729960v0h {
    public static String LIZ() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create table if not exists ");
        sb2.append("FANS_GROUP_MEMBER_ACTIVE_INFO");
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        for (DBFansGroupActiveColumn dBFansGroupActiveColumn : DBFansGroupActiveColumn.values()) {
            sb.append(dBFansGroupActiveColumn.getKey());
            sb.append(" ");
            sb.append(dBFansGroupActiveColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append(" primary key (");
        sb.append(DBFansGroupActiveColumn.COLUMN_GROUP_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(DBFansGroupActiveColumn.COLUMN_MEMBER_SEC_ID.getKey());
        sb.append("),");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb3.append(strSubstring);
        sb3.append(");");
        return StringBuilderCache.release(sb3);
    }
}
