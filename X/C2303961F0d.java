package X;

import android.view.View;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.BaseFilter;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1F0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303961F0d extends BaseFilter<View> {
    public static final String LJII;
    public static final String LJIIIIZZ;
    public static final C2303961F0d LJIIIZ = new C2303961F0d();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewFilter_");
        sb.append("onCreated");
        LJII = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ViewFilter_");
        sb2.append("buildPageTree");
        LJIIIIZZ = StringBuilderCache.release(sb2);
    }
}
