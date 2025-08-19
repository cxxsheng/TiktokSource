package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.mira.plugin.trip.opt.Turbo;
import dalvik.system.BaseDexClassLoader;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ttwebview_class_load_opt_ab")
/* renamed from: X.19pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702919pw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ() {
        C21702819pv c21702819pv;
        BaseDexClassLoader baseDexClassLoader;
        if ((TTWebContext.LJJJJ & 1) != 0 && (c21702819pv = LibraryLoader.LJIILL) != null && c21702819pv.LJFF() > 99) {
            String str = c21702819pv.b;
            Intrinsics.checkNotNullExpressionValue(str, "getCoreMd5(...)");
            if (!TextUtils.isEmpty(str)) {
                LibraryLoader libraryLoader = TTWebContext.getInstance().LIZIZ;
                ClassLoader classLoader = null;
                if (libraryLoader != null) {
                    classLoader = libraryLoader.LJIIL;
                }
                if ((classLoader instanceof BaseDexClassLoader) && (baseDexClassLoader = (BaseDexClassLoader) classLoader) != null) {
                    Turbo.init(new C458780Hs9());
                    String strLIZIZ = C21702719pu.LIZIZ(str);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getContainerPath(...)");
                    String strSubstring = strLIZIZ.substring(0, strLIZIZ.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    Turbo.optClassDef(baseDexClassLoader, strSubstring);
                }
            }
        }
    }
}
