package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463470Hzi {
    public static boolean LIZ(C0I03 c0i03) {
        Intrinsics.checkNotNullParameter(c0i03, "this");
        List<Integer> listLIZ = SettingsServiceImpl.LIZ.LIZIZ().LJZI().LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            boolean zContains = listLIZ.contains(Integer.valueOf(c0i03.getSuggestionType().getValue()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isAvailable]");
            sb.append(c0i03.getSuggestionType());
            sb.append(" available status is ");
            sb.append(zContains);
            sb.append(",allow3rdSysSuggestionList:");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            C463080Hz5.LIZ("ISysSuggestionAdapter", StringBuilderCache.release(sb));
            return zContains;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[isAvailable]");
        sb2.append(c0i03.getSuggestionType());
        sb2.append(" is not available because  allow3rdSysSuggestionList is empty");
        C463080Hz5.LIZ("ISysSuggestionAdapter", StringBuilderCache.release(sb2));
        return false;
    }
}
