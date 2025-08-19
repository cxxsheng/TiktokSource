package X;

import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1618406Ff {
    public final String LIZ;
    public final String LIZIZ;
    public final Element<?> LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1618406Ff(String str, String str2, Element element, int i) {
        boolean z;
        element = (i & 4) != 0 ? null : element;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str, str2, (Element<?>) element, z);
    }

    public C1618406Ff(String state, String tag, Element<?> element, boolean z) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = state;
        this.LIZIZ = tag;
        this.LIZJ = element;
        this.LIZLLL = z;
    }
}
