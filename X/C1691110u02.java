package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.exp.PlayletPerfExp;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691110u02 extends C03O2 {
    public final C1689110two LIZJ;

    @Override // X.C03O2
    public final Map<String, String> LIZIZ() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1689110two c1689110two = this.LIZJ;
        String str6 = "";
        if (c1689110two == null || (str = c1689110two.LIZ) == null) {
            str = "";
        }
        linkedHashMap.put("enter_from", str);
        C1689110two c1689110two2 = this.LIZJ;
        if (c1689110two2 == null || (str2 = c1689110two2.LIZIZ) == null) {
            str2 = "";
        }
        linkedHashMap.put("previous_page", str2);
        C1689110two c1689110two3 = this.LIZJ;
        if (c1689110two3 != null && (str5 = c1689110two3.LIZLLL) != null) {
            str6 = str5;
        }
        linkedHashMap.put("play_video_method", str6);
        linkedHashMap.put("is_landscape_status", ProfileManager.VERSION);
        String str7 = null;
        if (PlayletPerfExp.LIZ().LJII()) {
            C1689110two c1689110two4 = this.LIZJ;
            if (c1689110two4 != null) {
                str4 = c1689110two4.LIZ;
            } else {
                str4 = null;
            }
            String strLJIIIZ = C1697090u9g.LJIIIZ(str4, "from_ce_item_id");
            if (strLJIIIZ != null) {
                linkedHashMap.put("from_ce_item_id", strLJIIIZ);
            }
            C1689110two c1689110two5 = this.LIZJ;
            if (c1689110two5 != null) {
                str7 = c1689110two5.LIZ;
            }
            String strLJIIIZ2 = C1697090u9g.LJIIIZ(str7, "from_group_type");
            if (strLJIIIZ2 != null) {
                linkedHashMap.put("from_group_type", strLJIIIZ2);
            }
        } else {
            MobTracker mobTracker = MobTracker.INSTANCE;
            C1689110two c1689110two6 = this.LIZJ;
            if (c1689110two6 != null) {
                str3 = c1689110two6.LIZ;
            } else {
                str3 = null;
            }
            mobTracker.getClass();
            Map mapLJII = MobTracker.LJII(null, str3, false);
            if (mapLJII != null) {
                Object obj = mapLJII.get("from_ce_item_id");
                if (obj != null) {
                    linkedHashMap.put("from_ce_item_id", obj);
                }
                Object obj2 = mapLJII.get("from_group_type");
                if (obj2 != null) {
                    linkedHashMap.put("from_group_type", obj2);
                    return linkedHashMap;
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691110u02(String scene, C1689110two c1689110two) {
        super(scene, CollectionsKt__CollectionsKt.listOf((Object[]) new C03O3[]{new C03O5(SetsKt__SetsKt.setOf((Object[]) new String[]{"enter_from", "previous_page", "from_group_id", "is_landscape_status"})), new C03O4("is_landscape_status", SetsKt__SetsKt.setOf((Object[]) new String[]{ProfileManager.VERSION, "0"}))}));
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = c1689110two;
    }
}
