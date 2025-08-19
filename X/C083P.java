package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.landing.ToolsRecordTabConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083P, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083P {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String shootWay) {
        boolean z;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        try {
            String str = ToolsRecordTabConfig.LIZ().getTabLanding().getShootWay().get(shootWay);
            if (str != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                str = null;
            }
            String str2 = str;
            if (str2 != null) {
                return str2;
            }
            return ToolsRecordTabConfig.LIZ().getTabLanding().getDefault();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.lan2.tab13", "glantag", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static List LIZIZ(String shootWay) {
        boolean z;
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        try {
            List<String> list = ToolsRecordTabConfig.LIZ().getTabSort().getShootWay().get(shootWay);
            if (list != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                list = null;
            }
            List<String> list2 = list;
            if (list2 != null) {
                return list2;
            }
            return ToolsRecordTabConfig.LIZ().getTabSort().getDefault();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.lan2.tab13", "gtabsor", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public static boolean LIZJ(String tag, String shootWay) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        try {
            List<String> list = ToolsRecordTabConfig.LIZ().getTabList().getShootWay().get(shootWay);
            if (list == null) {
                list = null;
            }
            List<String> list2 = list;
            if (list2 != null) {
                return list2.contains(tag);
            }
            return ToolsRecordTabConfig.LIZ().getTabList().getDefault().contains(tag);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.cam1.lan2.tab13", "istabena", "java/lang/Exception", ProfileManager.VERSION);
            return true;
        }
    }
}
