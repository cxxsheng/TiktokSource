package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0j8J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273400j8J implements InterfaceC1273440j8N {
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1273430j8M LIZLLL;
    public C1273420j8L LJ;
    public C1273420j8L LJI;
    public int LJII;
    public C1273410j8K LJIIIZ;
    public int LJIIJ;
    public final Map<Integer, C1273420j8L> LJFF = new ConcurrentHashMap();
    public final HashMap<Integer, C1273410j8K> LJIIIIZZ = new HashMap<>();

    public final String LIZIZ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5 = "SETTLING";
        String str6 = null;
        if (this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            C1273420j8L c1273420j8L = this.LJ;
            if (c1273420j8L == null) {
                str3 = null;
            } else {
                str3 = c1273420j8L.LIZJ;
            }
            sb.append(Intrinsics.stringPlus("main:", str3));
            sb.append("|");
            C1273420j8L c1273420j8L2 = this.LJI;
            if (c1273420j8L2 == null) {
                str4 = null;
            } else {
                str4 = c1273420j8L2.LIZJ;
            }
            sb.append(Intrinsics.stringPlus("sub:", str4));
            sb.append("|");
            C1273410j8K c1273410j8K = this.LJIIIZ;
            if (c1273410j8K != null) {
                str6 = c1273410j8K.LIZJ;
            }
            sb.append(Intrinsics.stringPlus("dialog:", str6));
            sb.append("|");
            C1273450j8O c1273450j8O = InterfaceC1273440j8N.LIZ;
            int i = this.LJII;
            c1273450j8O.getClass();
            if (i == 0) {
                str5 = "IDLE";
            } else if (i == 1) {
                str5 = "DRAGGING";
            }
            sb.append(Intrinsics.stringPlus("scroll:", str5));
            String strRelease = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullExpressionValue(strRelease, "{\n            StringBuilder()\n                .append(\"main:${mainScene?.simpleName}\")\n                .append(SPLIT)\n                .append(\"sub:${lastSubScene?.simpleName}\")\n                .append(SPLIT)\n                .append(\"dialog:${currentDialogScene?.simpleName}\")\n                .append(SPLIT)\n                .append(\"scroll:${IScrollChangeListener.toScrollString(scrollState)}\")\n                .toString()\n        }");
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        C1273420j8L c1273420j8L3 = this.LJ;
        if (c1273420j8L3 == null) {
            str = null;
        } else {
            str = c1273420j8L3.LIZIZ;
        }
        sb2.append(Intrinsics.stringPlus("main:", str));
        sb2.append("|");
        C1273420j8L c1273420j8L4 = this.LJI;
        if (c1273420j8L4 == null) {
            str2 = null;
        } else {
            str2 = c1273420j8L4.LIZIZ;
        }
        sb2.append(Intrinsics.stringPlus("sub:", str2));
        sb2.append("|");
        C1273410j8K c1273410j8K2 = this.LJIIIZ;
        if (c1273410j8K2 != null) {
            str6 = c1273410j8K2.LIZIZ;
        }
        sb2.append(Intrinsics.stringPlus("dialog:", str6));
        sb2.append("|");
        C1273450j8O c1273450j8O2 = InterfaceC1273440j8N.LIZ;
        int i2 = this.LJII;
        c1273450j8O2.getClass();
        if (i2 == 0) {
            str5 = "IDLE";
        } else if (i2 == 1) {
            str5 = "DRAGGING";
        }
        sb2.append(Intrinsics.stringPlus("scroll:", str5));
        String strRelease2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullExpressionValue(strRelease2, "{\n            StringBuilder()\n                .append(\"main:${mainScene?.fullName}\")\n                .append(SPLIT)\n                .append(\"sub:${lastSubScene?.fullName}\")\n                .append(SPLIT)\n                .append(\"dialog:${currentDialogScene?.fullName}\")\n                .append(SPLIT)\n                .append(\"scroll:${IScrollChangeListener.toScrollString(scrollState)}\")\n                .toString()\n        }");
        return strRelease2;
    }

    public final String LIZ(String str, String str2) {
        if (this.LIZJ) {
            if (str == null) {
                return StringsKt__StringsJVMKt.replace$default("", str2, "", false, 4, (Object) null);
            }
            return str;
        }
        if (str != null) {
            return str;
        }
        return "";
    }

    public C1273400j8J(boolean z, boolean z2, InterfaceC1273430j8M interfaceC1273430j8M) {
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = interfaceC1273430j8M;
    }
}
