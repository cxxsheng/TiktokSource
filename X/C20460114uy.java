package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeColumn;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460114uy {
    public static String LIZ() {
        StringBuilder sb = new StringBuilder("create table if not exists GENERAL_NOTICE (");
        for (GeneralNoticeColumn generalNoticeColumn : GeneralNoticeColumn.values()) {
            sb.append(generalNoticeColumn.getKey());
            sb.append(" ");
            sb.append(generalNoticeColumn.getType());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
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
