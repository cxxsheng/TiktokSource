package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.impl.gold_house.SmartGoldHouseConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.util.List;

/* renamed from: X.12zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19978012zP {
    public static final C130X LIZ = new C19968312xq() { // from class: X.130X
        public static final /* synthetic */ int n = 0;
        public SmartGoldHouseConfig l;

        /* renamed from: m, reason: collision with root package name */
        public List<Integer> f4032m;

        @Override // X.C19968312xq
        public final SmartSceneConfig LJIJI() {
            if (!C130Y.LIZIZ) {
                C130Y.LIZ = (SmartGoldHouseConfig) ABManager.getInstance().getValueSafely(true, "smart_gold_house_service", 31744, SmartGoldHouseConfig.class, null);
                C130Y.LIZIZ = true;
            }
            SmartGoldHouseConfig smartGoldHouseConfig = C130Y.LIZ;
            if (smartGoldHouseConfig == null) {
                return null;
            }
            this.l = smartGoldHouseConfig;
            this.f4032m = smartGoldHouseConfig.getDownloadCntList();
            return this.l;
        }

        @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
        public final SmartOutputData runSync(SmartInputData smartInputData) {
            long jCurrentTimeMillis;
            List<Integer> list = this.f4032m;
            SmartOutputData smartOutputDataRunSync = null;
            if (list != null && list.size() >= 2) {
                int iIntValue = list.get(0).intValue();
                int iIntValue2 = list.get(1).intValue();
                SmartOutputData smartOutputData = new SmartOutputData(smartOutputDataRunSync);
                smartOutputData.LJ = 0;
                smartOutputData.LIZLLL(Integer.valueOf(iIntValue), "download_min_cnt");
                smartOutputData.LIZLLL(Integer.valueOf(iIntValue2), "download_max_cnt");
                smartOutputData.LIZLLL(Double.valueOf(2.592E8d), "expire_time");
                return smartOutputData;
            }
            if (smartInputData != null && !LJIJ(smartInputData)) {
                boolean z = C20011013Bh.LIZ;
                if (z) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = 0;
                }
                SmartService smartService = this.g;
                if (smartService != null) {
                    smartOutputDataRunSync = smartService.runSync(smartInputData);
                }
                if (z) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("runSync dynamic end cost:");
                    sb.append(jCurrentTimeMillis2);
                    sb.append(" result:");
                    sb.append(smartOutputDataRunSync);
                    sb.append(" extInputs:");
                    sb.append(C199875132g.LJIIJ(smartInputData));
                    StringBuilderCache.release(sb);
                }
                return smartOutputDataRunSync;
            }
            SmartService smartService2 = this.g;
            if (smartService2 == null) {
                return null;
            }
            return smartService2.LJII();
        }
    };
}
