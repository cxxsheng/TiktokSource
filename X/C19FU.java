package X;

import android.util.LongSparseArray;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.19FU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19FU {
    public static final /* synthetic */ int LIZIZ = 0;
    public final LongSparseArray<LiveAdItem> LIZ = new LongSparseArray<>();

    public final LiveAdItem LIZIZ(long j) {
        return this.LIZ.get(j);
    }

    public final String LIZ(long j) {
        String actionExtra;
        LiveAdItem liveAdItem = this.LIZ.get(j);
        if (liveAdItem == null || (actionExtra = liveAdItem.getActionExtra()) == null) {
            return "";
        }
        return actionExtra;
    }

    public final void LIZJ(long j, LiveAdItem liveAdItem) {
        boolean z;
        Collection<C19FN> collectionValues;
        C1484910odS clickTrackUrlList;
        List<String> listLIZIZ;
        LiveAdItem liveAdItem2;
        if (liveAdItem == null) {
            this.LIZ.remove(j);
            return;
        }
        List<C21551219Fr> liveComponent = liveAdItem.getLiveComponent();
        boolean z2 = liveComponent != null ? !liveComponent.isEmpty() : false;
        Map<String, C19FN> cardsInfo = liveAdItem.getCardsInfo();
        if (cardsInfo != null && !cardsInfo.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z2 && z && (liveAdItem2 = this.LIZ.get(j)) != null) {
            liveAdItem2.setLiveComponent(liveAdItem.getLiveComponent());
            liveAdItem = liveAdItem2;
        }
        LiveAdItem liveAdItem3 = this.LIZ.get(j);
        if (liveAdItem3 != null) {
            if (StringUtilKt.isNotNullOrEmpty(liveAdItem3.getActionExtra())) {
                liveAdItem.setActionExtra(liveAdItem3.getActionExtra());
            }
            if (liveAdItem3.getCreativeId() != 0) {
                liveAdItem.setCreativeId(liveAdItem3.getCreativeId());
            }
            if (liveAdItem3.getGroupId() != 0) {
                liveAdItem.setGroupId(liveAdItem3.getGroupId());
            }
            if (liveAdItem3.getClickTrackUrlList() != null && (clickTrackUrlList = liveAdItem3.getClickTrackUrlList()) != null && (listLIZIZ = clickTrackUrlList.LIZIZ()) != null && (!listLIZIZ.isEmpty())) {
                liveAdItem.setClickTrackUrlList(liveAdItem3.getClickTrackUrlList());
            }
            if ((C21551419Ft.LIZ instanceof C21550519Fk) && liveAdItem3.getLiveComponent() != null) {
                liveAdItem.setLiveComponent(liveAdItem3.getLiveComponent());
            }
        }
        Map<String, C19FN> cardsInfo2 = liveAdItem.getCardsInfo();
        if (cardsInfo2 != null && (collectionValues = cardsInfo2.values()) != null) {
            for (C19FN c19fn : collectionValues) {
                if (c19fn.LJIIIIZZ() == 0) {
                    c19fn.LJIIZILJ(liveAdItem.getCreativeId());
                }
                String strLJIILIIL = c19fn.LJIILIIL();
                if (strLJIILIIL == null || strLJIILIIL.length() == 0) {
                    c19fn.LJIJI(liveAdItem.getLogExtra());
                }
                if (c19fn.LJIIIZ() == 0) {
                    c19fn.LJIJ(liveAdItem.getGroupId());
                }
                if (c19fn.LJ() == null) {
                    c19fn.LJIILLIIL(liveAdItem.getClickTrackUrlList());
                }
            }
        }
        this.LIZ.put(j, liveAdItem);
    }
}
