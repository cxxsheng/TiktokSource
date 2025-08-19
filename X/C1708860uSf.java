package X;

import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;

/* renamed from: X.0uSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708860uSf {
    public static final /* synthetic */ int LIZ = 0;

    public static C1724620us5 LIZ(SessionInfo sessionInfo, String str, String str2, String str3) {
        C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LIZIZ = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PushMessageHelper.MESSAGE_TYPE, str2);
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("emoji_source", "system_provided");
        if (str3 != null) {
            linkedHashMap.put("emoji_name", str3);
        }
        c1724620us5.LJJIFFI = linkedHashMap;
        c1724620us5.LJJII = linkedHashMap;
        if (sessionInfo != null) {
            C1724530urw.LIZIZ(c1724620us5, sessionInfo);
        }
        return c1724620us5;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.AbstractC1707310uQA r14, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r15, java.lang.String r16, com.bytedance.im.core.model.Message r17) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1708860uSf.LIZIZ(X.0uQA, com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, java.lang.String, com.bytedance.im.core.model.Message):void");
    }
}
