package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.UserExtra;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBUserExtraColumn;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0yIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856370yIa {
    public static C1856370yIa LIZ;

    public static String LIZIZ() {
        StringBuilder sb = new StringBuilder("create table if not exists USER_EXTRA (");
        for (DBUserExtraColumn dBUserExtraColumn : DBUserExtraColumn.values()) {
            sb.append(dBUserExtraColumn.key);
            sb.append(" ");
            sb.append(dBUserExtraColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(string.substring(0, string.length() - 1));
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }

    public static UserExtra LIZ(InterfaceC1729870v0Y interfaceC1729870v0Y) {
        boolean z;
        Integer columnIndex = interfaceC1729870v0Y.getColumnIndex(DBUserExtraColumn.COLUMN_UID.key);
        Integer columnIndex2 = interfaceC1729870v0Y.getColumnIndex(DBUserExtraColumn.COLUMN_IS_DISABLE_SHOW_FOLLOW_BAR.key);
        Integer columnIndex3 = interfaceC1729870v0Y.getColumnIndex(DBUserExtraColumn.COLUMN_IS_SAY_HELLO_LOGGER.key);
        if (columnIndex != null && columnIndex2 != null && columnIndex3 != null) {
            String string = interfaceC1729870v0Y.getString(columnIndex.intValue());
            Integer num = interfaceC1729870v0Y.getInt(columnIndex2.intValue());
            Integer num2 = interfaceC1729870v0Y.getInt(columnIndex3.intValue());
            UserExtra userExtra = new UserExtra();
            userExtra.setUid(string);
            boolean z2 = true;
            if (num != null && num.intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            userExtra.setIsDisableShowFollowBar(z);
            if (num2 == null || num2.intValue() <= 0) {
                z2 = false;
            }
            userExtra.setIsSayHelloLogger(z2);
            return userExtra;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uidIndex=");
        sb.append(columnIndex);
        sb.append(",isDisableShowFollowBarIndex=");
        sb.append(columnIndex2);
        sb.append(",isSayHelloLoggerIndex=");
        sb.append(columnIndex3);
        C559630LqQ.LJ(new NullPointerException(StringBuilderCache.release(sb)));
        return null;
    }
}
