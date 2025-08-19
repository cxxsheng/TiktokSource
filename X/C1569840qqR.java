package X;

import com.bytedance.android.ad.preload.GsonHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569840qqR {
    public static final List<String> LJIIIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channel_name", "deny_reason", "land_page_opened", "resource_info", "checking", "web_url"});

    @SerializedName("channel_name")
    public final String LIZ;

    @SerializedName("web_url")
    public final String LIZIZ;

    @SerializedName("deny_reason")
    public int LIZJ;

    @SerializedName("land_page_opened")
    public int LIZLLL;

    @SerializedName("resource_info")
    public C1569970qqe LJ;

    @SerializedName("preload_item_result")
    public C1570010qqi LJFF;

    @SerializedName("checking")
    public int LJI;

    @SerializedName("is_lynx")
    public int LJII;
    public final HashMap<String, String> LJIIIIZZ;

    public final void LJ() {
        this.LJII = 1;
    }

    public final void LJFF() {
        if (this.LIZLLL != 1) {
            this.LIZLLL = 1;
        }
    }

    public final void LIZ() {
        C1569970qqe c1569970qqe = this.LJ;
        c1569970qqe.LJ(c1569970qqe.LIZ() + 1);
    }

    public final void LIZIZ() {
        C1569970qqe c1569970qqe = this.LJ;
        c1569970qqe.LJFF(c1569970qqe.LIZIZ() + 1);
    }

    public final void LIZJ() {
        C1569970qqe c1569970qqe = this.LJ;
        c1569970qqe.LJI(c1569970qqe.LIZJ() + 1);
    }

    public final void LIZLLL() {
        C1569970qqe c1569970qqe = this.LJ;
        c1569970qqe.LJII(c1569970qqe.LIZLLL() + 1);
    }

    public final Map<String, String> LJIIIZ() {
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("deny_reason", String.valueOf(this.LIZJ));
        pairArr[1] = TuplesKt.to("land_page_opened", String.valueOf(this.LIZLLL));
        pairArr[2] = TuplesKt.to("channel_name", this.LIZ);
        Lazy lazy = GsonHolder.LIZ;
        pairArr[3] = TuplesKt.to("resource_info", GsonProtectorUtils.toJson((Gson) lazy.getValue(), this.LJ));
        pairArr[4] = TuplesKt.to("preload_item_result", GsonProtectorUtils.toJson((Gson) lazy.getValue(), this.LJFF));
        pairArr[5] = TuplesKt.to("checking", String.valueOf(this.LJI));
        String str = this.LIZIZ;
        if (str == null) {
            str = "";
        }
        pairArr[6] = TuplesKt.to("web_url", str);
        pairArr[7] = TuplesKt.to("is_lynx", String.valueOf(this.LJII));
        return MapsKt__MapsKt.plus(MapsKt__MapsKt.mapOf(pairArr), this.LJIIIIZZ);
    }

    public final void LJI(int i) {
        this.LJI = i;
    }

    public final void LJII(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIIZZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (LJIIIZ.contains(name)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recordExtra ");
            sb.append(name);
            sb.append(" is reserved");
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            ALog.LogInstance logInstance = C1561240qcZ.LIZIZ;
            if (logInstance != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C1561240qcZ.LIZJ);
                sb2.append('.');
                sb2.append("AdPreload");
                logInstance.i(StringBuilderCache.release(sb2), message);
                return;
            }
            return;
        }
        this.LJIIIIZZ.put(name, ProfileManager.VERSION);
    }

    public C1569840qqR(String channelName, String str) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.LIZ = channelName;
        this.LIZIZ = str;
        this.LJ = new C1569970qqe(0, 0, 0, 0, 0);
        this.LJFF = new C1570010qqi(0, 0, 0, false);
        this.LJIIIIZZ = new HashMap<>();
    }

    public static void LJIIJ(C1569840qqR c1569840qqR, Integer num, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) != 0) {
            bool3 = null;
        }
        c1569840qqR.getClass();
        if (num != null) {
            num.intValue();
            c1569840qqR.LJFF.LJFF(num.intValue());
        }
        if (bool != null) {
            bool.booleanValue();
            C1570010qqi c1570010qqi = c1569840qqR.LJFF;
            c1570010qqi.LJ(c1570010qqi.LIZIZ() + 1);
        }
        if (bool2 != null) {
            bool2.booleanValue();
            C1570010qqi c1570010qqi2 = c1569840qqR.LJFF;
            c1570010qqi2.LIZJ(c1570010qqi2.LIZ() + 1);
        }
        if (bool3 != null) {
            c1569840qqR.LJFF.LIZLLL(bool3.booleanValue());
        }
    }
}
