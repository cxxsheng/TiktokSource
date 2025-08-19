package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20020413Ex {
    public static String LIZ() {
        String uid = AccountProxyService.userService().getCurUser().getUid();
        if (uid == null) {
            uid = "";
        }
        if (uid.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_guest_timestamp_");
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }

    public static List LIZIZ() {
        Keva repo = Keva.getRepo("vip_card_entry_store");
        String strLIZ = LIZ();
        if (strLIZ.length() == 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        String[] stringArray = repo.getStringArray(strLIZ, new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt___ArraysKt.toList(stringArray);
    }

    public static String LIZJ() {
        String uid = AccountProxyService.userService().getCurUser().getUid();
        if (uid == null) {
            uid = "";
        }
        if (uid.length() == 0) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_main_timestamp_");
        sb.append(uid);
        return StringBuilderCache.release(sb);
    }
}
