package X;

import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07DM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07DM {
    public static final Keva LIZJ = Keva.getRepo("BubbleShowRecord");
    public static final String LIZLLL = "BubbleShowRecord";

    @SerializedName("last_show_items")
    public Map<String, C07D8> LIZ = new LinkedHashMap();

    @SerializedName("items")
    public Map<String, Map<Integer, C07D8>> LIZIZ = new LinkedHashMap();

    public final C07D8 LIZJ() {
        return this.LIZ.get(LIZ());
    }

    public static String LIZ() {
        return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
    }

    public final Map<Integer, C07D8> LIZIZ() {
        Map<Integer, C07D8> map = this.LIZIZ.get(LIZ());
        if (map == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            this.LIZIZ.put(LIZ(), linkedHashMap);
            return linkedHashMap;
        }
        return map;
    }

    public final boolean LIZLLL() {
        C07D8 c07d8LIZJ = LIZJ();
        if (c07d8LIZJ == null) {
            return false;
        }
        if (Math.abs(System.currentTimeMillis() - c07d8LIZJ.LIZJ()) >= 86400000) {
            return false;
        }
        return true;
    }

    public final void LJ(C07D8 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ.put(LIZ(), item);
    }

    public final C07D8 LJFF(int i) {
        return LIZIZ().get(Integer.valueOf(i));
    }

    public final void LJI(C07D8 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        LIZIZ().put(Integer.valueOf(item.LIZIZ()), item);
        try {
            LIZJ.storeString(LIZLLL, JsonUtil.toJSONString(this));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.bub.bub6", "sabubsrec", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "BubbleShowRecord: 保存json失败");
        }
    }
}
