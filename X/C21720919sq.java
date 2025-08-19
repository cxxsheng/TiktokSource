package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19sq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21720919sq {
    public static final List<WeakReference<InterfaceC21721119ss>> LIZ = Collections.synchronizedList(new ArrayList());

    public static boolean LIZIZ() {
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null && iZlinkDependLIZ.settingsRefactorEnable()) {
            Application applicationLIZ = C21722719t8.LIZ();
            if (C21720719so.LIZ.get() || C20341814bt.LIZIZ(applicationLIZ).length() > 0) {
                return true;
            }
            return false;
        }
        return C21720719so.LIZ.get();
    }

    public static boolean LIZ(Context context) {
        boolean zIsForbiddenCheckClipBoard;
        boolean zOptBoolean = C20341814bt.LIZIZ(context).optBoolean("deeplink_forbid_check_clipboard", true);
        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
        if (zlinkDependAbility == null) {
            zIsForbiddenCheckClipBoard = false;
        } else {
            zIsForbiddenCheckClipBoard = zlinkDependAbility.isForbiddenCheckClipBoard();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forbiddenBySettings= ");
        sb.append(zOptBoolean);
        sb.append(", forbiddenByHost= ");
        sb.append(zIsForbiddenCheckClipBoard);
        C462740HyX.LIZJ("ZlinkSettingsApi", StringBuilderCache.release(sb));
        if (zOptBoolean || zIsForbiddenCheckClipBoard) {
            return true;
        }
        return false;
    }

    public static void LIZJ(InterfaceC21721119ss interfaceC21721119ss) {
        if (interfaceC21721119ss != null) {
            Iterator<WeakReference<InterfaceC21721119ss>> it = LIZ.iterator();
            while (it.hasNext()) {
                WeakReference<InterfaceC21721119ss> next = it.next();
                if (next != null && next.get() == interfaceC21721119ss) {
                    it.remove();
                }
            }
        }
    }
}
