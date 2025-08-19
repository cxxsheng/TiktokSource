package com.bytedance.android.live.soloktv.karaokestation.view;

import X.C270760AcZ;
import X.C271340AdV;
import X.C651350PZy;
import X.InterfaceC270890Acm;
import X.InterfaceC655430PgY;
import X.InterfaceC655600Pgp;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SoloKtvSearchItemExposureListener implements InterfaceC655430PgY {
    public final Map<Long, Boolean> LIZ;
    public final Lazy LIZIZ;

    public SoloKtvSearchItemExposureListener(Map<Long, Boolean> lastExposureItemMap) {
        Intrinsics.checkNotNullParameter(lastExposureItemMap, "lastExposureItemMap");
        this.LIZ = lastExposureItemMap;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(682));
    }

    @Override // X.InterfaceC655430PgY
    public final void LJI(int i, boolean z) {
        List<MusicPanel> listCD;
        String strWz;
        InterfaceC655600Pgp interfaceC655600Pgp = (InterfaceC655600Pgp) this.LIZIZ.getValue();
        if (interfaceC655600Pgp != null && (listCD = interfaceC655600Pgp.cD()) != null && i >= 0 && i < listCD.size()) {
            MusicPanel musicPanel = listCD.get(i);
            if (!this.LIZ.containsKey(Long.valueOf(musicPanel.getMusic().LJIILIIL()))) {
                this.LIZ.put(Long.valueOf(musicPanel.getMusic().LJIILIIL()), Boolean.TRUE);
                String fromRequestType = musicPanel.getFromRequestType();
                SoloKtvOrderSongDataContext.e.getClass();
                InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                if (interfaceC270890AcmLIZ == null || (strWz = interfaceC270890AcmLIZ.Wz()) == null) {
                    strWz = "";
                }
                C651350PZy.LIZJ(musicPanel, fromRequestType, strWz, C271340AdV.LIZIZ(FirstLevelTab.OrderSongTab));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("position == ");
                sb.append(i);
                sb.append(" ;; id == ");
                sb.append(musicPanel.getMusic().LJIILIIL());
                sb.append(" ;; fromRequestType == ");
                sb.append(musicPanel.getFromRequestType());
                C270760AcZ.LJIIIZ("SoloKtvSearchItemExposureListener", StringBuilderCache.release(sb));
            }
        }
    }
}
