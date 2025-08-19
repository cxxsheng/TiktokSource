package X;

import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270690AcS implements InterfaceC655430PgY {
    public final Map<Long, Boolean> LIZ;
    public final FirstLevelTab LIZIZ;
    public final InterfaceC655600Pgp LIZJ;
    public final InterfaceC655010Pfs LIZLLL;

    @Override // X.InterfaceC655430PgY
    public final void LJI(int i, boolean z) {
        List<MusicPanel> listCD;
        String str;
        C270770Aca c270770AcaFC;
        InterfaceC655600Pgp interfaceC655600Pgp = this.LIZJ;
        if (interfaceC655600Pgp != null && (listCD = interfaceC655600Pgp.cD()) != null && i >= 0 && i < listCD.size()) {
            MusicPanel musicPanel = listCD.get(i);
            if (!this.LIZ.containsKey(Long.valueOf(musicPanel.getMusic().LJIILIIL()))) {
                this.LIZ.put(Long.valueOf(musicPanel.getMusic().LJIILIIL()), Boolean.TRUE);
                String fromRequestType = musicPanel.getFromRequestType();
                InterfaceC655010Pfs interfaceC655010Pfs = this.LIZLLL;
                if (interfaceC655010Pfs == null || (c270770AcaFC = interfaceC655010Pfs.FC()) == null || (str = c270770AcaFC.LIZ) == null) {
                    str = "";
                }
                C651350PZy.LIZJ(musicPanel, fromRequestType, str, C271340AdV.LIZIZ(this.LIZIZ));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("position == ");
                sb.append(i);
                sb.append(" ;; id == ");
                sb.append(musicPanel.getMusic().LJIILIIL());
                sb.append(" ;; fromRequestType == ");
                sb.append(musicPanel.getFromRequestType());
                C270760AcZ.LJIIIZ("SearchItemExposureListener", StringBuilderCache.release(sb));
            }
        }
    }

    public C270690AcS(Map<Long, Boolean> lastExposureItemMap, FirstLevelTab firstLevelTab, InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC655010Pfs interfaceC655010Pfs) {
        Intrinsics.checkNotNullParameter(lastExposureItemMap, "lastExposureItemMap");
        Intrinsics.checkNotNullParameter(firstLevelTab, "firstLevelTab");
        this.LIZ = lastExposureItemMap;
        this.LIZIZ = firstLevelTab;
        this.LIZJ = interfaceC655600Pgp;
        this.LIZLLL = interfaceC655010Pfs;
    }
}
