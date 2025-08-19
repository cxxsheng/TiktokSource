package X;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.ies.safemode.v3.LaunchInfo;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0I7R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7R {
    public final Keva LIZ;
    public final List<LaunchInfo> LIZIZ;

    public final void LIZ() {
        synchronized (this.LIZIZ) {
            ((ArrayList) this.LIZIZ).clear();
        }
        LIZJ(Collections.emptyList());
        this.LIZ.storeInt("setup_failed_flag_name", 0);
    }

    public final List<LaunchInfo> LIZIZ() {
        synchronized (this.LIZIZ) {
            if (!((ArrayList) this.LIZIZ).isEmpty()) {
                return this.LIZIZ;
            }
            List listEmptyList = Collections.emptyList();
            String string = this.LIZ.getString("launch_info_list", "");
            if (!TextUtils.isEmpty(string)) {
                listEmptyList = (List) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<ArrayList<LaunchInfo>>() { // from class: X.0I7Q
                }.getType());
            }
            ((ArrayList) this.LIZIZ).clear();
            ((ArrayList) this.LIZIZ).addAll(listEmptyList);
            return this.LIZIZ;
        }
    }

    public final void LIZJ(List<LaunchInfo> list) {
        this.LIZ.storeString("launch_info_list", GsonProtectorUtils.toJson(new Gson(), list));
    }

    public C0I7R(long j, Keva keva) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZ = keva;
        ArrayList arrayList2 = new ArrayList(LIZIZ());
        LaunchInfo launchInfo = new LaunchInfo();
        launchInfo.timestamp = j;
        launchInfo.pid = Process.myPid();
        arrayList2.add(launchInfo);
        if (arrayList2.size() > 10) {
            arrayList2.remove(0);
        }
        synchronized (arrayList) {
            arrayList.clear();
            arrayList.addAll(arrayList2);
        }
        LIZJ(arrayList2);
    }
}
