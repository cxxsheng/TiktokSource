package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529820pnt {
    public static final C1529820pnt LIZ = new C1529820pnt();
    public static final List<Class<? extends IXResourceLoader>> LIZIZ = new ArrayList();
    public static final List<InterfaceC1529840pnv> LIZJ = new ArrayList();

    public static Uri LIZ(String url, TaskConfig config) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            Uri uriLIZIZ = ((InterfaceC1529840pnv) it.next()).LIZIZ(url, config);
            if (uriLIZIZ != null) {
                return uriLIZIZ;
            }
        }
        return null;
    }

    public static void LIZJ(ResourceInfo resInfo, TaskConfig taskConfig) {
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1529840pnv) it.next()).LIZJ(resInfo, taskConfig);
        }
    }

    public static void LIZLLL(ResourceInfo resInfo, TaskConfig taskConfig) {
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1529840pnv) it.next()).LIZ(resInfo, taskConfig);
        }
    }

    public static void LIZIZ(ResourceInfo resInfo, TaskConfig taskConfig, Throwable e) {
        Intrinsics.checkNotNullParameter(resInfo, "resInfo");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(e, "e");
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1529840pnv) it.next()).LIZLLL(resInfo, taskConfig, e);
        }
    }
}
