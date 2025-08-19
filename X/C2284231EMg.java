package X;

import Y.AObjectS184S0100000_49;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284231EMg {
    public static long LJIIL;
    public static long LJIILIIL;
    public static long LJIILL;
    public static boolean LJIILLIIL;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public boolean LJI;
    public int LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public static int LJIIJJI = 4;
    public static String LJIILJJIL = "";

    public final void LIZ() {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIJ;
        int i = LJIIJJI;
        String str2 = "tab";
        if (i == 5) {
            str = "click";
        } else if (i == 6) {
            str = "draw";
        } else {
            str = "";
            str2 = "afmp";
        }
        long j = this.LJIIIIZZ;
        long j2 = this.LJIIIZ;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("init", String.valueOf(j));
        linkedHashMap.put("fetch", String.valueOf(j2));
        linkedHashMap.put("render", String.valueOf(jElapsedRealtime));
        linkedHashMap.put("all", String.valueOf(j + j2 + jElapsedRealtime));
        linkedHashMap.put("type", str2);
        if (str.length() > 0) {
            linkedHashMap.put("action_type", str);
        }
        iLiveLoggerLIZLLL.sendLog("livesdk_drawer_afmp", linkedHashMap, Room.class);
    }

    public final void LIZIZ() {
        String str;
        if (this.LJFF > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJFF;
            String drawerPage = this.LIZJ;
            String enterFromMerge = this.LIZ;
            String enterMethod = this.LIZIZ;
            if (LJIIJJI == 5) {
                str = "click";
            } else {
                str = "draw";
            }
            Intrinsics.checkNotNullParameter(drawerPage, "drawerPage");
            Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            HashMap map = new HashMap();
            map.put("action_type", str);
            map.put("drawer_page", drawerPage);
            map.put("enter_from_merge", enterFromMerge);
            map.put("enter_method", enterMethod);
            map.put("duration", String.valueOf(jElapsedRealtime));
            C2359291HGy.LIZLLL().sendLog("livesdk_drawer_tab_stay_duration", map, new Object[0]);
            this.LJFF = 0L;
        }
    }

    public final void LIZJ(int i) {
        this.LJII = i;
        if (i == 3 || i == 1) {
            this.LIZLLL = SystemClock.elapsedRealtime();
        }
    }

    public C2284231EMg(C04YA fragment, MutableLiveData refreshApiStatus, MutableLiveData loadMoreApiStatus, String enterFromMerge, String drawerPage) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(refreshApiStatus, "refreshApiStatus");
        Intrinsics.checkNotNullParameter(loadMoreApiStatus, "loadMoreApiStatus");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(drawerPage, "drawerPage");
        this.LIZ = enterFromMerge;
        this.LIZIZ = "drawer_cover";
        this.LIZJ = drawerPage;
        this.LJII = 0;
        refreshApiStatus.observe(fragment, new AObjectS184S0100000_49(this, 7));
        loadMoreApiStatus.observe(fragment, new AObjectS184S0100000_49(this, 8));
    }
}
