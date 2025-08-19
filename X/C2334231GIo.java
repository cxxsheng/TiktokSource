package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.1GIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334231GIo implements InterfaceC1416960mrr, C1GJ6 {
    public final boolean LIZ;
    public final InterfaceC2334291GIu LIZIZ;
    public final LruCache<String, Object> LIZJ;

    public C2334231GIo() {
        this.LIZJ = new LruCache<>(UserPublishActiveness.INVALID_VALUE);
        this.LIZIZ = new InterfaceC2334291GIu() { // from class: X.1GIz
            @Override // X.InterfaceC2334291GIu
            public final void LIZ() {
            }

            @Override // X.InterfaceC2334291GIu
            public final int LIZIZ(String str, List<String> list) {
                return 1;
            }

            @Override // X.InterfaceC2334291GIu
            public final C2334161GIh get(String str) {
                return null;
            }

            @Override // X.InterfaceC2334291GIu
            public final int put(String str, String str2) {
                return 1;
            }

            @Override // X.InterfaceC2334291GIu
            public final void release() {
            }

            @Override // X.InterfaceC2334291GIu
            public final void remove(String str) {
            }
        };
    }

    @Override // X.InterfaceC1416960mrr
    public final void remove(String str) {
        this.LIZIZ.remove(str);
        this.LIZJ.remove(str);
    }

    @Override // X.InterfaceC1416960mrr
    public final List<String> LIZ(String str) {
        if (this.LIZ) {
            this.LIZIZ.LIZ();
        }
        Object obj = this.LIZJ.get(str);
        if (obj != null) {
            return (List) obj;
        }
        C2334161GIh c2334161GIhLIZJ = LIZJ(10, str);
        if (c2334161GIhLIZJ == null) {
            return null;
        }
        return c2334161GIhLIZJ.LJIIJ;
    }

    @Override // X.InterfaceC1416960mrr
    public final String getString(String str) {
        if (this.LIZ) {
            this.LIZIZ.LIZ();
        }
        Object obj = this.LIZJ.get(str);
        if (obj != null) {
            return (String) obj;
        }
        C2334161GIh c2334161GIhLIZJ = LIZJ(8, str);
        if (c2334161GIhLIZJ == null) {
            return null;
        }
        return c2334161GIhLIZJ.LJIIIIZZ;
    }

    @Override // X.InterfaceC1416960mrr
    public final void LIZIZ(String str, Collection<String> collection) {
        this.LIZIZ.LIZIZ(str, new ArrayList(collection));
        this.LIZJ.put(str, collection);
    }

    @Override // X.InterfaceC1416960mrr
    public final void putString(String str, String str2) {
        this.LIZIZ.put(str, str2);
        this.LIZJ.put(str, str2);
    }

    public C2334231GIo(String str, int i) {
        this.LIZ = false;
        this.LIZJ = new LruCache<>(i);
        this.LIZIZ = new C2334221GIn(str, this);
    }

    public final C2334161GIh LIZJ(int i, String str) {
        C2334161GIh c2334161GIh = this.LIZIZ.get(str);
        if (c2334161GIh == null) {
            return null;
        }
        if (c2334161GIh.LIZJ == i) {
            return c2334161GIh;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Wrong type with key: ");
        sb.append(str);
        sb.append(", expected: ");
        sb.append(C2334161GIh.LIZIZ(Integer.valueOf(i)));
        sb.append(", found: ");
        sb.append(C2334161GIh.LIZIZ(Integer.valueOf(c2334161GIh.LIZJ)));
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
