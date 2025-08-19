package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417080GGx {
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ai_creation_submit_task", 1);

    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CollectionsKt___CollectionsKt.toList(((ConcurrentHashMap) this.LIZ).keySet()));
        if (arrayList.isEmpty()) {
            arrayList.addAll(CollectionsKt___CollectionsKt.toList(this.LIZIZ.getAll().keySet()));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSubmitTask, result ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCSubmitTask", StringBuilderCache.release(sb));
        return arrayList;
    }

    public final void LIZJ(String tempTaskId) {
        Intrinsics.checkNotNullParameter(tempTaskId, "tempTaskId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeTask, tempTaskId ");
        sb.append(tempTaskId);
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCSubmitTask", StringBuilderCache.release(sb));
        if (tempTaskId.length() > 0) {
            ((ConcurrentHashMap) this.LIZ).remove(tempTaskId);
            this.LIZIZ.erase(tempTaskId);
        }
    }

    public final String LIZ(String tempTaskId) {
        Intrinsics.checkNotNullParameter(tempTaskId, "tempTaskId");
        String string = (String) ((ConcurrentHashMap) this.LIZ).get(tempTaskId);
        if ((string == null || string.length() == 0) && (string = this.LIZIZ.getString(tempTaskId, "")) != null && string.length() != 0) {
            ((ConcurrentHashMap) this.LIZ).put(tempTaskId, string);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDraftId, cacheDraftId ");
        sb.append(string);
        C1G59.LJIILJJIL(C0GGY.LIZIZ, "AIGCSubmitTask", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(string);
        return string;
    }
}
