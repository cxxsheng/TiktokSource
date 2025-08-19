package X;

import Y.AComparatorS72S0000000_19;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.dcard.poi.feedcard.experiment.MsgPullSetting;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002570c5U {
    public static final C1002570c5U LIZ = new C1002570c5U();

    public static List LIZ() {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "recent_received_reaching_poi_messages.data");
        Object objFromJson = null;
        try {
            if (file.exists()) {
                boolean z = true;
                String text$default = FilesKt__FileReadWriteKt.readText$default(file, null, 1, null);
                if (text$default.length() <= 0) {
                    z = false;
                }
                if (!z) {
                    text$default = null;
                }
                if (text$default != null) {
                    objFromJson = GsonUtil.getGson().fromJson(text$default, new TypeToken<ArrayList<C1005570cAK>>() { // from class: X.0FfX
                    }.getType());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.byt3.pul.msg14", "reamesinfi", "java/lang/Exception", ProfileManager.VERSION);
        }
        List list = (List) objFromJson;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public static void LIZIZ(List list, C1005570cAK c1005570cAK) {
        List listMutableListOf;
        if (c1005570cAK == null) {
            listMutableListOf = new ArrayList();
        } else {
            listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1005570cAK);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS72S0000000_19(0));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1005570cAK c1005570cAK2 = (C1005570cAK) it.next();
            int size = listMutableListOf.size();
            Lazy lazy = MsgPullSetting.LIZIZ;
            if (size < ((MsgPullSetting.Config) lazy.getValue()).getMaxMsgCount() && jCurrentTimeMillis - c1005570cAK2.LIZLLL() < TimeUnit.DAYS.toMillis(((MsgPullSetting.Config) lazy.getValue()).getMaxValidityTime())) {
                listMutableListOf.add(c1005570cAK2);
            }
        }
        if (c1005570cAK == null) {
            try {
                if (listMutableListOf.size() == list.size()) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.byt3.pul.msg14", "wrmestfi", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        C0LQI.LIZ("update saved msg, count is: " + listMutableListOf.size() + ",max msg count: " + ((MsgPullSetting.Config) MsgPullSetting.LIZIZ.getValue()).getMaxMsgCount());
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(AppContextManager.INSTANCE.getApplicationContext()), "recent_received_reaching_poi_messages.data");
        if (listMutableListOf.size() > 0) {
            String json = GsonUtil.toJson(listMutableListOf);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            FilesKt__FileReadWriteKt.writeText$default(file, json, null, 2, null);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
    }
}
