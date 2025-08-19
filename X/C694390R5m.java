package X;

import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;

/* renamed from: X.0R5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694390R5m extends ViewModel {
    public ShortVideoContext a;
    public final RenamedArrayMap<String, Object> b = new RenamedArrayMap<>();

    public final boolean Yk1() {
        Boolean bool = (Boolean) this.b.get("has_go_next");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void Zk1(String str, boolean z) {
        C0RXM c0rxm = C0RXM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preValue: ");
        sb.append(Yk1());
        sb.append(", nextValue: ");
        sb.append(z);
        sb.append(", fromScene: ");
        sb.append(str);
        C1G59.LJIILJJIL(c0rxm, "setHasGoNext", StringBuilderCache.release(sb));
        this.b.put("has_go_next", Boolean.valueOf(z));
    }
}
