package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBFriendsRelationColumn;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.14sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20446914sq {
    public static String LIZ() {
        StringBuilder sb = new StringBuilder("create table if not exists FRIENDS_RELATION (");
        for (DBFriendsRelationColumn dBFriendsRelationColumn : DBFriendsRelationColumn.values()) {
            sb.append(dBFriendsRelationColumn.key);
            sb.append(" ");
            sb.append(dBFriendsRelationColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }
}
