package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FSQ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FSQ {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static boolean LIZ(IMUser iMUser) {
        String enterpriseVerifyReason;
        String uid;
        if (StringExtKt.isNotNullOrEmpty(C0FQE.LIZIZ().getEnterpriseVerifyReason())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前用户为蓝v账号 enterpriseVerifyReason = ");
            sb.append(C0FQE.LIZIZ().getEnterpriseVerifyReason());
            IMLog.i(StringBuilderCache.release(sb));
            return true;
        }
        String enterpriseVerifyReason2 = null;
        if (iMUser != null) {
            enterpriseVerifyReason = iMUser.getEnterpriseVerifyReason();
        } else {
            enterpriseVerifyReason = null;
        }
        if (StringExtKt.isNotNullOrEmpty(enterpriseVerifyReason)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("userid = ");
            if (iMUser != null) {
                uid = iMUser.getUid();
            } else {
                uid = null;
            }
            sb2.append(uid);
            sb2.append(" enterpriseVerifyReason = ");
            if (iMUser != null) {
                enterpriseVerifyReason2 = iMUser.getEnterpriseVerifyReason();
            }
            sb2.append(enterpriseVerifyReason2);
            IMLog.i(StringBuilderCache.release(sb2));
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append("exchange_shoot");
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, Boolean> map = LIZ;
        Boolean bool = map.get(strRelease);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJIJJLI(C1754620veT.LJ(str), "to_user_id");
        c1849320y7D.LJJIFFI("shoot_type", "exchange_shoot");
        C1866710yZG.LJFF("chatcell_exchange_shoot_show", c1849320y7D.builder());
        map.put(strRelease, bool2);
    }

    @JvmStatic
    public static final void LIZJ(String str, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_show_");
        sb.append(enterMethod);
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, Boolean> map = LIZ;
        Boolean bool = map.get(strRelease);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("chat_type", "private");
        c1849320y7D.LJJIFFI("enter_method", enterMethod);
        C1866710yZG.LJFF("chatcell_fast_media_show", c1849320y7D.builder());
        map.put(strRelease, bool2);
    }
}
