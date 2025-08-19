package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ymP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874860ymP {
    public static InterfaceC1874870ymQ LIZ;

    @JvmStatic
    public static final void LIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1874870ymQ interfaceC1874870ymQ = LIZ;
        if (interfaceC1874870ymQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(' ');
            sb.append((Object) str);
            interfaceC1874870ymQ.d(StringBuilderCache.release(sb));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        Intrinsics.stringPlus(tag, str);
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1874870ymQ interfaceC1874870ymQ = LIZ;
        if (interfaceC1874870ymQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(' ');
            sb.append((Object) str);
            interfaceC1874870ymQ.e(StringBuilderCache.release(sb));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append(' ');
        sb2.append((Object) str);
        StringBuilderCache.release(sb2);
    }

    @JvmStatic
    public static final void LIZJ(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1874870ymQ interfaceC1874870ymQ = LIZ;
        if (interfaceC1874870ymQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(' ');
            sb.append((Object) str);
            interfaceC1874870ymQ.i(StringBuilderCache.release(sb));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append(' ');
        sb2.append((Object) str);
        StringBuilderCache.release(sb2);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        InterfaceC1874870ymQ interfaceC1874870ymQ = LIZ;
        if (interfaceC1874870ymQ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(' ');
            sb.append((Object) str);
            interfaceC1874870ymQ.w(StringBuilderCache.release(sb));
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(tag);
        sb2.append(' ');
        sb2.append((Object) str);
        StringBuilderCache.release(sb2);
    }
}
