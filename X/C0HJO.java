package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HJO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HJO {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(C0HI4.LIZ()), "version");
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.har5", "ghar1osve", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static boolean LIZIZ(List list, List list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) list2;
            if (i >= arrayList.size()) {
                return true;
            }
            ArrayList arrayList2 = (ArrayList) list;
            if (((Number) arrayList2.get(i)).intValue() > ((Number) arrayList.get(i)).intValue()) {
                return true;
            }
            if (((Number) arrayList2.get(i)).intValue() < ((Number) arrayList.get(i)).intValue()) {
                return false;
            }
        }
        if (((ArrayList) list).size() < ((ArrayList) list2).size()) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(List list, List list2) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList = (ArrayList) list2;
            if (i >= arrayList.size()) {
                return false;
            }
            ArrayList arrayList2 = (ArrayList) list;
            if (((Number) arrayList2.get(i)).intValue() < ((Number) arrayList.get(i)).intValue()) {
                return true;
            }
            if (((Number) arrayList2.get(i)).intValue() > ((Number) arrayList.get(i)).intValue()) {
                return false;
            }
        }
        if (((ArrayList) list).size() > ((ArrayList) list2).size()) {
            return false;
        }
        return true;
    }
}
