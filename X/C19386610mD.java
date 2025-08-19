package X;

import android.util.ArrayMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.10mD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19386610mD implements InterfaceC19330310d8 {
    public static final C19386610mD LIZ = new C19386610mD();
    public static final ArrayMap<String, Integer> LIZIZ = new ArrayMap<>();
    public static final ArrayMap<String, String> LIZJ = new ArrayMap<>();

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_familiar_new_recommend_count_");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_new_recommend_users_");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        sb.append(curUserId);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19330310d8
    public final String LIZ() {
        String str = LIZJ.get(LJ());
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC19330310d8
    public final int LIZJ() {
        Integer num = LIZIZ.get(LIZLLL());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC19330310d8
    public final void LIZIZ(int i, String str) {
        LIZIZ.put(LIZLLL(), Integer.valueOf(RangesKt___RangesKt.coerceAtLeast(i, 0)));
        ArrayMap<String, String> arrayMap = LIZJ;
        String strLJ = LJ();
        if (str == null) {
            str = "";
        }
        arrayMap.put(strLJ, str);
    }
}
