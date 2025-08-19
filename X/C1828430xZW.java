package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0xZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828430xZW {
    public static final String LIZ(int i) {
        String str;
        if (i != 2) {
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 32) {
                            if (i != 64) {
                                if (i != 128) {
                                    if (i != 256) {
                                        str = "TYPE_UNKNOWN";
                                    } else {
                                        str = "TYPE_UNREAD_MESSAGE_FINISHED";
                                    }
                                } else {
                                    str = "TYPE_RECENT_LINK_REQUEST";
                                }
                            } else {
                                str = "TYPE_ROUTE_MESSAGE_ACTIVITY_ENTER";
                            }
                        } else {
                            str = "TYPE_TAB_MESSAGE_SHOW";
                        }
                    } else {
                        str = "TYPE_TAB_MESSAGE_CLICK";
                    }
                } else {
                    str = "TYPE_FIRST_FRAME";
                }
            } else {
                str = "TYPE_BOOT_FINISH";
            }
        } else {
            str = "TYPE_INIT";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('(');
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
