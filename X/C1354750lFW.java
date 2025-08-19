package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354750lFW extends AbstractC1354770lFY {
    public final String LIZJ;
    public final String LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1354750lFW(String panel, String str) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        sb.append(':');
        sb.append("");
        super(StringBuilderCache.release(sb), str == null ? "" : str);
        this.LIZJ = panel;
        this.LIZLLL = null;
    }
}
