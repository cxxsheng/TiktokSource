package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding;

/* renamed from: X.0SMK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMK {
    public static String LIZ(DataBinding dataBinding) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(dataBinding.getClass().getSimpleName());
        sb.append('(');
        sb.append(dataBinding.getBizType());
        sb.append('-');
        sb.append(dataBinding.hashCode());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
