package X;

import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0DI4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DI4 {
    public static final C0DI4 LIZ = new C0DI4();

    public static List LIZ(int i) {
        ECSPService eCSPService = ECSPService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resource_card_click_freq_");
        sb.append(i);
        return CollectionsKt___CollectionsKt.toMutableList((Collection) eCSPService.getStringList(StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.emptyList()));
    }

    public static List LIZIZ(int i) {
        ECSPService eCSPService = ECSPService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resource_card_show_freq_");
        sb.append(i);
        return CollectionsKt___CollectionsKt.toMutableList((Collection) eCSPService.getStringList(StringBuilderCache.release(sb), CollectionsKt__CollectionsKt.emptyList()));
    }
}
