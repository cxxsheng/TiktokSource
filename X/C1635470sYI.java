package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.CleanDataSource;
import com.bytedance.android.livesdk.gift.platform.business.effect.delete.CleanOpportunity;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1635470sYI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, long j2, String md5, String source, CleanDataSource cleanDataSource, CleanOpportunity cleanOpportunity, String assetPoolType, int i) {
        if ((i & 16) != 0) {
            cleanDataSource = CleanDataSource.DEFAULT;
        }
        if ((i & 32) != 0) {
            cleanOpportunity = CleanOpportunity.UNKNOWN;
        }
        if ((i & 64) != 0) {
            assetPoolType = "";
        }
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(cleanDataSource, "cleanDataSource");
        Intrinsics.checkNotNullParameter(cleanOpportunity, "cleanOpportunity");
        Intrinsics.checkNotNullParameter(assetPoolType, "assetPoolType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("effect_id", String.valueOf(j));
        linkedHashMap.put("live_duration", String.valueOf(j2));
        linkedHashMap.put("source", source);
        linkedHashMap.put("delete_md5", md5);
        linkedHashMap.put("clean_data_source", String.valueOf(cleanDataSource.getSource()));
        linkedHashMap.put("clean_moment", String.valueOf(cleanOpportunity.getValue()));
        linkedHashMap.put("asset_pool_type", assetPoolType);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_gift_resource_delete", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
