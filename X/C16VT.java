package X;

import com.bytedance.locallife.biz.collect.guide.CollectGuideInfo;
import com.bytedance.locallife.biz.collect.guide.FrequencyInfo;
import com.bytedance.locallife.biz.collect.guide.SortRuleGuide;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16VT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16VT implements C16VV {
    public final String LIZ;
    public volatile int LIZIZ;
    public final HashMap<String, HashSet<String>> LIZJ;
    public final HashSet<String> LIZLLL;
    public InterfaceC1916930zsG<C16UE> LJ;
    public final LinkedList<InterfaceC1916930zsG<C16UE>> LJFF;

    @Override // X.C16VV
    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C16VT(String poiPageId) {
        Intrinsics.checkNotNullParameter(poiPageId, "poiPageId");
        this.LIZ = poiPageId;
        this.LIZJ = new HashMap<>();
        this.LIZLLL = new HashSet<>();
        this.LJFF = new LinkedList<>();
    }

    @Override // X.C16VV
    public final void LIZ(InterfaceC1916930zsG<C16UE> goodsView) {
        InterfaceC1916930zsG<C16UE> last;
        Intrinsics.checkNotNullParameter(goodsView, "goodsView");
        this.LJFF.remove(goodsView);
        if (this.LJFF.isEmpty()) {
            last = null;
        } else {
            last = this.LJFF.getLast();
        }
        this.LJ = last;
    }

    @Override // X.C16VV
    public final void LIZIZ(InterfaceC1916930zsG<C16UE> goodsView) {
        Intrinsics.checkNotNullParameter(goodsView, "goodsView");
        C16UE c16ueLIZJ = goodsView.LIZJ();
        if (c16ueLIZJ != null) {
            HashSet<String> hashSet = this.LIZJ.get(c16ueLIZJ.LIZIZ);
            if (hashSet == null) {
                hashSet = new HashSet<>();
            }
            String str = c16ueLIZJ.LIZ;
            if (str != null) {
                hashSet.add(str);
            }
            this.LIZJ.put(c16ueLIZJ.LIZIZ, hashSet);
            String str2 = c16ueLIZJ.LIZIZ;
            if (str2 != null) {
                this.LIZLLL.add(str2);
            }
            this.LJFF.add(goodsView);
            this.LJ = goodsView;
        }
    }

    @Override // X.C16VV
    public final void LIZJ(CollectGuideInfo collectInfo, String type) {
        SortRuleGuide sortRuleGuide;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(collectInfo, "collectInfo");
        FrequencyInfo frequencyInfo = collectInfo.getFrequencyInfo();
        if (frequencyInfo != null && (sortRuleGuide = frequencyInfo.getSortRuleGuide()) != null && sortRuleGuide.getCrossPoi() == 1) {
            this.LIZIZ++;
        }
    }

    @Override // X.C16VV
    public final String LJ(CollectGuideInfo collectGuideInfo, String str) {
        int size;
        if (collectGuideInfo == null) {
            return null;
        }
        if (this.LIZLLL.size() >= collectGuideInfo.getPoiTriggerTimes()) {
            return "repeat_show";
        }
        HashSet<String> hashSet = this.LIZJ.get(str);
        if (hashSet != null) {
            size = hashSet.size();
        } else {
            size = 0;
        }
        if (size < collectGuideInfo.getPoiTriggerTimes()) {
            return null;
        }
        return "multi_show";
    }
}
