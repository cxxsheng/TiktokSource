package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberTagColumn;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729950v0g {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        StringBuilder sb = new StringBuilder("create table if not exists FANS_GROUP_MEMBER_TAG_INFO (");
        for (GroupMemberTagColumn groupMemberTagColumn : GroupMemberTagColumn.values()) {
            sb.append(groupMemberTagColumn.getKey());
            sb.append(" ");
            sb.append(groupMemberTagColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.append(" primary key (");
        sb.append(GroupMemberTagColumn.COLUMN_GROUP_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(GroupMemberTagColumn.COLUMN_MEMBER_SEC_ID.getKey());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(GroupMemberTagColumn.COLUMN_TAG_TYPE.getKey());
        sb.append("),");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        StringBuilder sb2 = StringBuilderCache.get();
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append(");");
        return StringBuilderCache.release(sb2);
    }
}
