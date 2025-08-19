package X;

import android.content.SharedPreferences;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.19qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21705219qJ {
    public static volatile C21705219qJ LIZIZ;
    public final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(TTWebContext.getInstance().LIZ, "LibraryPreparerNG_Prefs", 0);

    public static C21705219qJ LIZ() {
        if (LIZIZ == null) {
            synchronized (C21705219qJ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C21705219qJ();
                }
            }
        }
        return LIZIZ;
    }
}
