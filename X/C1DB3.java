package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DB3, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DB3 {
    public static final /* synthetic */ int LIZLLL = 0;
    public C2255861DBd LIZ;
    public String LIZIZ = "unknown";
    public C1DBH LIZJ;

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetSelect from ");
        sb.append(this.LIZIZ);
        C1DBT.LIZ(StringBuilderCache.release(sb));
        InterfaceC2255841DBb interfaceC2255841DBbLIZ = LIZ(this.LIZIZ);
        if (interfaceC2255841DBbLIZ != null) {
            interfaceC2255841DBbLIZ.LIZ(false);
        }
        this.LIZIZ = "unknown";
    }

    public final InterfaceC2255841DBb LIZ(String type) {
        C2255861DBd c2255861DBd = this.LIZ;
        if (c2255861DBd != null) {
            Intrinsics.checkNotNullParameter(type, "type");
            return (InterfaceC2255841DBb) ((LinkedHashMap) c2255861DBd.b).get(type);
        }
        return null;
    }

    public final void LIZIZ(String itemType, Function1<? super View, Unit> onClick) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC2255841DBb interfaceC2255841DBbLIZ = LIZ(itemType);
        if (interfaceC2255841DBbLIZ != null) {
            interfaceC2255841DBbLIZ.LIZIZ(onClick);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r5, boolean r6) {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "selectPermissionItem to value: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1DBT.LIZ(r0)
            java.lang.String r2 = "unknown"
            r1 = 1
            if (r5 == r1) goto L4c
            r0 = 5
            if (r5 == r0) goto L49
            switch(r5) {
                case 161: goto L49;
                case 162: goto L49;
                case 163: goto L43;
                case 164: goto L46;
                default: goto L1e;
            }
        L1e:
            r3 = r2
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 == 0) goto L4f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "selectPermissionItem to: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " not found"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1DBT.LIZ(r0)
            if (r6 == 0) goto L42
            r4.LIZJ()
        L42:
            return
        L43:
            java.lang.String r3 = "mate"
            goto L1f
        L46:
            java.lang.String r3 = "mate_not_share"
            goto L1f
        L49:
            java.lang.String r3 = "close_friend"
            goto L1f
        L4c:
            java.lang.String r3 = "private"
            goto L1f
        L4f:
            r4.LIZJ()
            X.1DBb r0 = r4.LIZ(r3)
            if (r0 == 0) goto L5b
            r0.LIZ(r1)
        L5b:
            r4.LIZIZ = r3
            java.lang.String r2 = "selectPermissionItem to "
            if (r0 == 0) goto L73
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            X.C1DBT.LIZ(r0)
            return
        L73:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r1.append(r3)
            java.lang.String r0 = ", itemView not found"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1DBT.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DB3.LIZLLL(int, boolean):void");
    }
}
