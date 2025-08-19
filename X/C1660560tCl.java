package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.TagBean;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0tCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660560tCl implements InterfaceC1660550tCk {
    public static final String LIZIZ;
    public static final String LIZJ;
    public List<TagBean> LIZ = new CopyOnWriteArrayList();

    static {
        String name = C1660570tCm.class.getName();
        LIZIZ = name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append("_ready");
        LIZJ = StringBuilderCache.release(sb);
    }
}
