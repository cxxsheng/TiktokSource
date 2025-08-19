package X;

import android.graphics.Rect;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C270910Aco implements InterfaceC655430PgY {
    public final C270930Acq LIZ;
    public final Map<String, CopyOnWriteArrayList<Integer>> LIZIZ;
    public final C270860Acj LIZJ;
    public final CommonSongListView LIZLLL;
    public final Map<Long, Boolean> LJ;
    public boolean LJFF;

    @Override // X.InterfaceC655430PgY
    public final void LJI(int i, boolean z) {
        String strWz;
        if (!this.LIZ.LIZ) {
            CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.LIZIZ.get(this.LIZJ.LIZ);
            if (copyOnWriteArrayList != null && copyOnWriteArrayList.contains(Integer.valueOf(i))) {
                this.LJFF = false;
            }
            if (this.LJFF) {
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList2 = this.LIZIZ.get(this.LIZJ.LIZ);
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.add(Integer.valueOf(i));
                    return;
                }
                Map<String, CopyOnWriteArrayList<Integer>> map = this.LIZIZ;
                String str = this.LIZJ.LIZ;
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList3.add(Integer.valueOf(i));
                map.put(str, copyOnWriteArrayList3);
                return;
            }
            return;
        }
        CommonSongListView commonSongListView = this.LIZLLL;
        if (((commonSongListView == null || !commonSongListView.getGlobalVisibleRect(new Rect())) && z) || i < 0 || i >= this.LIZJ.LJFF.size()) {
            return;
        }
        MusicPanel musicPanel = this.LIZJ.LJFF.get(i);
        if (this.LJ.containsKey(Long.valueOf(musicPanel.getMusic().LJIILIIL()))) {
            return;
        }
        this.LJ.put(Long.valueOf(musicPanel.getMusic().LJIILIIL()), Boolean.TRUE);
        String fromRequestType = musicPanel.getFromRequestType();
        SoloKtvOrderSongDataContext.e.getClass();
        InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
        if (interfaceC270890AcmLIZ == null || (strWz = interfaceC270890AcmLIZ.Wz()) == null) {
            strWz = "";
        }
        C651350PZy.LIZJ(musicPanel, fromRequestType, strWz, C271340AdV.LIZIZ(C271340AdV.LIZ(this.LIZJ.LJIIIIZZ)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("position == ");
        sb.append(i);
        sb.append(" ;; id == ");
        sb.append(musicPanel.getMusic().LJIILIIL());
        sb.append(" ;; secondLevelTabData.name == ");
        sb.append(this.LIZJ.LIZ);
        C270760AcZ.LJIIIZ("SoloKtvSongListItemExposureListener", StringBuilderCache.release(sb));
    }

    public C270910Aco(C270930Acq pendingEventsData, Map<String, CopyOnWriteArrayList<Integer>> pendingExposureItemList, C270860Acj secondLevelTabData, CommonSongListView commonSongListView) {
        Intrinsics.checkNotNullParameter(pendingEventsData, "pendingEventsData");
        Intrinsics.checkNotNullParameter(pendingExposureItemList, "pendingExposureItemList");
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.LIZ = pendingEventsData;
        this.LIZIZ = pendingExposureItemList;
        this.LIZJ = secondLevelTabData;
        this.LIZLLL = commonSongListView;
        this.LJ = new LinkedHashMap();
        this.LJFF = true;
    }
}
