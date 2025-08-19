package X;

import com.bytedance.android.ec.hybrid.list.entity.ECExposureDataVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Mwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588930Mwa extends AbstractC588920MwZ {
    public final /* synthetic */ List<ECExposureDataVO> LIZIZ;
    public final /* synthetic */ int LIZJ;

    @Override // X.InterfaceC588970Mwe
    public final void onDestroy() {
        this.LIZ = null;
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ECHybridListItemVO eCHybridListItemVO = ((ECExposureDataVO) it.next()).e;
            if (eCHybridListItemVO != null) {
                eCHybridListItemVO.P = null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C588930Mwa(int i, ECMallFeed eCMallFeed, List list) {
        super(eCMallFeed);
        this.LIZIZ = list;
        this.LIZJ = i;
    }
}
