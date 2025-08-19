package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20782316Dy {
    public final boolean LIZ;
    public final C20299414Of LIZIZ;
    public final String LIZJ;
    public final Type LIZLLL;

    public /* synthetic */ C20782316Dy(boolean z, C20299414Of c20299414Of, Type type, int i) {
        this(z, c20299414Of, (String) null, (i & 8) != 0 ? Type.VERIFY : type);
    }

    public C20782316Dy(boolean z, C20299414Of checkMsg, String str, Type type) {
        Intrinsics.checkNotNullParameter(checkMsg, "checkMsg");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = z;
        this.LIZIZ = checkMsg;
        this.LIZJ = str;
        this.LIZLLL = type;
    }
}
