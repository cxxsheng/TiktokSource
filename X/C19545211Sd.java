package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Sd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19545211Sd {
    public boolean LJ;
    public boolean LJIIIZ;
    public List<String> LJIIJJI;
    public int LJIIL;
    public int LJIILLIIL;
    public C19546011Sl LJJIJIIJIL;
    public Map<String, String> LJJJI;
    public String LJJJJJ;
    public long LJJJJZ;
    public double LJJLIIIJ;
    public int LJJLIIIJILLIZJL;
    public boolean LJJLIL;
    public boolean LJJLJ;
    public boolean LJJLJLI;
    public String LJJLL;
    public String LJJZ;
    public boolean LJJZZI;
    public int LJJZZIII;
    public long LJL;
    public long LJLIIIL;
    public JSONArray LJLJI;
    public List<PlatformSupportPkg> LIZ = new ArrayList();
    public HashMap<String, String> LIZIZ = new HashMap<>();
    public HashMap<String, String> LIZJ = new HashMap<>();
    public final HashMap<String, String> LIZLLL = new HashMap<>();
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "0";
    public String LJIIIIZZ = "";
    public String LJIIJ = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public Boolean LJIILL = Boolean.FALSE;
    public String LJIIZILJ = "";
    public String LJIJ = "";
    public Integer LJIJI = 0;
    public String LJIJJ = "";
    public String LJIJJLI = "";
    public String LJIL = "";
    public String LJJ = "";
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public String LJJIII = "";
    public String LJJIIJ = "";
    public String LJJIIJZLJL = "";
    public String LJJIIZ = "";
    public String LJJIIZI = "";
    public String LJJIJ = "";
    public String LJJIJIIJI = "0";
    public String LJJIJIL = "";
    public Integer LJJIJL = 0;
    public String LJJIJLIJ = "";
    public String LJJIL = "";
    public Integer LJJIZ = 0;
    public String LJJJ = "";
    public Long LJJJIL = 2L;
    public String LJJJJ = "0";
    public String LJJJJI = "0";
    public String LJJJJIZL = "";
    public String LJJJJJL = "";
    public String LJJJJL = "";
    public String LJJJJLI = "";
    public String LJJJJLL = "";
    public String LJJJJZI = "";
    public String LJJJLIIL = "";
    public String LJJJLL = "";
    public String LJJJLZIJ = "";
    public String LJJJZ = "";
    public String LJJL = "";
    public String LJJLI = "";
    public String LJJLIIIIJ = "";
    public String LJJLIIIJJI = "";
    public String LJJLIIIJJIZ = "";
    public String LJJLIIIJL = "";
    public String LJJLIIIJLJLI = "";
    public String LJJLIIIJLLLLLLLZ = "";
    public String LJJLIIJ = "";
    public int LJLI = -1;
    public String LJLIIL = "";
    public String LJLIL = "";
    public String LJLILLLLZI = "";
    public int LJLJJI = 1;
    public String LJLJJL = "";
    public final C19542011Qx LJLJJLL = new C19542011Qx();
    public final C11MH LJLJL = new C11MH();

    public final boolean LIZIZ() {
        if (TextUtils.isEmpty(this.LJJLIIIJLJLI)) {
            return false;
        }
        try {
            if (new JSONObject(this.LJJLIIIJLJLI).optInt("gamecp_is_ad", 0) != 1) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.DownloadInfo", "isAdGame", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("DownloadInfo", String.valueOf(e.getMessage()));
            return false;
        }
    }

    public final Map<String, String> LIZ() {
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("install_game_name", this.LJJJJZI);
        String str = this.LJJLIIIJJIZ;
        if (str != null) {
            linkedHashMap.put("install_pkg_name", str);
        }
        linkedHashMap.put("back_url_config", "false");
        String str2 = this.LJIJ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return linkedHashMap;
        }
        try {
            String str3 = this.LJIJ;
            if (str3 != null) {
                String strOptString = new JSONObject(str3).optString("backup_urls");
                if (new JSONArray(strOptString).length() > 0) {
                    linkedHashMap.put("back_url_config", "true");
                }
                linkedHashMap.put("g_back_url_list", strOptString);
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.DownloadInfo", "buildBackUpUrlsMap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return linkedHashMap;
        }
    }

    public final void LIZJ(JSONObject jSONObject) {
        String openGameUrl;
        Object next;
        if (jSONObject == null) {
            return;
        }
        this.LIZ = C19543711Ro.LJIIJ(jSONObject);
        if (TextUtils.isEmpty(this.LJJIJ)) {
            Iterator<T> it = this.LIZ.iterator();
            while (true) {
                openGameUrl = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((PlatformSupportPkg) next).getName(), this.LJJLIIIJJIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            PlatformSupportPkg platformSupportPkg = (PlatformSupportPkg) next;
            if (platformSupportPkg != null) {
                openGameUrl = platformSupportPkg.getOpenGameUrl();
            }
            this.LJJIJ = openGameUrl;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("allChannelPkgList:");
        sb.append(this.LIZ);
        GameCPLogger.LIZ("AllChannelGameOpener", StringBuilderCache.release(sb));
    }
}
