package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AfT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272560AfT {
    public static final C274880AjD LIZ = new SettingKey<C274880AjD>() { // from class: X.0AgM
        {
            new C274880AjD();
            new C274880AjD();
        }
    }.getValue();
    public static final C272590AfW LIZIZ = new SettingKey<C272590AfW>() { // from class: X.0AgI
        {
            new C272590AfW();
            new C272590AfW();
        }
    }.getValue();

    public static boolean LIZ() {
        if (LIZ.LIZIZ() == 1 && LIZIZ.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(String str, String str2, boolean z) {
        List<String> listLJII;
        if (z || str == null || str2 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        if (LIZ.LIZIZ() == 0 || (listLJII = LIZIZ.LJII()) == null || !listLJII.contains(strRelease)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ(String str, String str2, boolean z) {
        if (z || str == null || str2 == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        C274880AjD c274880AjD = LIZ;
        if (c274880AjD.LIZIZ() == 0 || !c274880AjD.LJ().contains(strRelease)) {
            return false;
        }
        return true;
    }
}
