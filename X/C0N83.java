package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N83, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N83 {
    public final C0N84 LIZ;
    public final Map<String, C0N8G> LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0N84] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0N85] */
    public C0N83() {
        final ?? r2 = new C0N88() { // from class: X.0N85
            @Override // X.C0N88
            public final void LIZ(String tabId, C0N8G item) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(item, "item");
                item.wP();
                this.LIZ.LIZIZ.put(tabId, item);
            }
        };
        final int iLIZIZ = C017Y.LIZ().LIZIZ();
        this.LIZ = new LruCache<String, C0N8G>(iLIZIZ, r2) { // from class: X.0N84
            public final String LIZ;
            public final C0N88 LIZIZ;

            @Override // android.util.LruCache
            public final /* bridge */ /* synthetic */ int sizeOf(String str, C0N8G c0n8g) {
                return 1;
            }

            {
                Intrinsics.checkNotNullParameter(r2, "itemRemovedListener");
                this.LIZ = "ContentAttachedHolderLruCache";
                this.LIZIZ = r2;
            }

            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, C0N8G c0n8g, C0N8G c0n8g2) {
                String str2 = str;
                C0N8G c0n8g3 = c0n8g;
                super.entryRemoved(z, str2, c0n8g3, c0n8g2);
                if (z && c0n8g3 != null && str2 != null) {
                    this.LIZIZ.LIZ(str2, c0n8g3);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ);
                    sb.append(", entryRemoved, tabId=");
                    sb.append(str2);
                    sb.append(", holder=");
                    sb.append(c0n8g3);
                    C0N7Q.LIZ(StringBuilderCache.release(sb));
                }
            }
        };
        this.LIZIZ = new LinkedHashMap();
    }
}
