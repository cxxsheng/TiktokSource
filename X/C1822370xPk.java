package X;

import android.content.Context;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822370xPk {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        return C0W46.LIZIZ(XQContext.INSTANCE.getContextSecurity()) + C1814130xCS.LIZ(5).intValue();
    }

    public static int LIZIZ() {
        return ScreenUtils.getStatusBarHeight() + C1814130xCS.LIZ(5).intValue();
    }

    public static int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.max(C1822360xPj.LIZIZ(context), C1822360xPj.LIZJ(context));
    }

    public static int LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Math.min(C1822360xPj.LIZIZ(context), C1822360xPj.LIZJ(context));
    }

    public static float LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("scale");
        return interfaceC1815200xEBLIZJ.getFloat(StringBuilderCache.release(sb));
    }

    public static int LJFF(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("pointX");
        return interfaceC1815200xEBLIZJ.getInt(StringBuilderCache.release(sb), i);
    }

    public static int LJI(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("pointY");
        return interfaceC1815200xEBLIZJ.getInt(StringBuilderCache.release(sb), i);
    }

    public static void LJII(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("pointX");
        interfaceC1815200xEBLIZJ.LIZ(Integer.valueOf(i), StringBuilderCache.release(sb));
    }

    public static void LJIIIIZZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("pointY");
        interfaceC1815200xEBLIZJ.LIZ(Integer.valueOf(i), StringBuilderCache.release(sb));
    }

    public static void LJIIIZ(float f, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1815200xEB interfaceC1815200xEBLIZJ = C1815710xF0.LIZJ.LIZJ("xr_sp_normal");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("scale");
        interfaceC1815200xEBLIZJ.LIZ(Float.valueOf(f), StringBuilderCache.release(sb));
    }
}
