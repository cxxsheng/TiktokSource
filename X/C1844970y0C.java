package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMRecommendGroupConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.group.recommend.NormalGroupRecommendManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionExposureManager;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844970y0C extends AbstractC1861480yQp implements InterfaceC1844990y0E {
    public static final Set<Integer> n = new LinkedHashSet();
    public final GetGroupNormalRecommendResponse.RecommendNormalGroupStruct l;

    /* renamed from: m, reason: collision with root package name */
    public String f3817m;

    @Override // X.InterfaceC1844990y0E
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1844990y0E
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1844990y0E
    public final void LIZ() {
        LJIJJLI();
    }

    public final void LJIJJLI() {
        String recommendId;
        long jLongValue;
        if (!this.f || (recommendId = this.l.getRecommendId()) == null) {
            return;
        }
        IMKevaConfig.Companion.getClass();
        Map<String, Long> messageCellExposedTimestamp = C1750190vXK.LIZ().getMessageCellExposedTimestamp();
        if (messageCellExposedTimestamp == null) {
            messageCellExposedTimestamp = MapsKt__MapsKt.emptyMap();
        }
        Long l = messageCellExposedTimestamp.get(recommendId);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jLongValue <= ((Number) IMRecommendGroupConfigSetting.LIZJ.getValue()).longValue() * 1000) {
            IMLog2.LIZ(IMModuleTag.RECOMMEND_GROUP_CELL, "checkAndReportDisplay block for time", null);
            return;
        }
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        Map<String, Long> mutableMap = MapsKt__MapsKt.toMutableMap(messageCellExposedTimestamp);
        mutableMap.put(recommendId, Long.valueOf(jCurrentTimeMillis));
        iMKevaConfigLIZ.setMessageCellExposedTimestamp(mutableMap);
        NormalGroupRecommendManager normalGroupRecommendManager = NormalGroupRecommendManager.LIZ;
        String uniqueIdentifier = this.l.getUniqueIdentifier();
        normalGroupRecommendManager.getClass();
        if (uniqueIdentifier != null && uniqueIdentifier.length() != 0) {
            IMModuleTag iMModuleTag = IMModuleTag.RECOMMEND_GROUP_CELL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markDisplay with id: ");
            sb.append(uniqueIdentifier);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            NormalGroupRecommendManager.LJIIIIZZ(4, uniqueIdentifier);
            return;
        }
        IMLog.i("id is empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0058  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1857730yKm LJII() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1844970y0C.LJII():X.0yKm");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1844970y0C(GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendStruct) {
        Intrinsics.checkNotNullParameter(recommendStruct, "recommendStruct");
        String uniqueIdentifier = recommendStruct.getUniqueIdentifier();
        super(uniqueIdentifier == null ? "" : uniqueIdentifier, 50, recommendStruct.getRecommendTimeMs(), 0);
        this.l = recommendStruct;
        SessionExposureManager.a.LIZJ(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0124  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C1860220yOn r11) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1844970y0C.LJIILLIIL(X.0yOn):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILIIL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILIIL(vh, i, mobContext);
        LJIJJLI();
    }
}
