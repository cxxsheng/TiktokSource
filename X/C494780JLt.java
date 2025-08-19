package X;

import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0JLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494780JLt {
    @JvmStatic
    public static final SubscribeMsgError LIZ(int i) {
        switch (i) {
            case 1001:
            case 1002:
                return SubscribeMsgError.TEMPLATE_INVALID;
            case 1003:
                return SubscribeMsgError.TEMPLATE_TYPE_MIXED;
            case 1004:
                return SubscribeMsgError.LOGIN_DENY;
            case 1005:
                return SubscribeMsgError.UNSUPPORTED;
            case 1006:
            case 1007:
                return SubscribeMsgError.SERVER_ERROR;
            case 1008:
            default:
                return SubscribeMsgError.SERVER_ERROR;
            case 1009:
                return SubscribeMsgError.FORBIDDEN;
        }
    }
}
