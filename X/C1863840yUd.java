package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863840yUd {
    public static void LIZ(C1863840yUd c1863840yUd, Context context, String method, String str, int i) {
        String str2;
        if ((i & 4) != 0) {
            str = null;
        }
        c1863840yUd.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(method, "method");
        if (str == null) {
            C1865600yXT.LIZJ(method);
        } else {
            C1865600yXT.LIZLLL(method, str);
        }
        boolean z = !Intrinsics.areEqual(str, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//im/halfScreenCreateChat?enter_from=");
        sb.append(str);
        sb.append("&enter_method=list&not_mob=1&group_create_source=9&enter_chat_float=");
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        sb.append(str2);
        C1726060uuP.LIZJ(StringBuilderCache.release(sb), "CREATE_GROUP_UI", "smart_router");
    }
}
