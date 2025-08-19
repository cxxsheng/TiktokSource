package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148560fsx {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        return ((C17O1) C658270Pl8.LIZ(C17O1.class)).kT();
    }

    public static String LIZIZ() {
        return ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
    }

    public static void LIZJ(String requestPage, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("request_page", requestPage);
        if (z) {
            str = UGCMonitor.TYPE_PHOTO;
        } else {
            str = "album";
        }
        pairArr[1] = TuplesKt.to("click_type", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!LIZ()) {
            mapMutableMapOf.put("anchor_id", LIZIZ());
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_livevip_sample_emoji_photo_upload_page_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
