package X;

import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Mzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC590930Mzo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0NMQ a;

    public RunnableC590930Mzo(C0NMQ c0nmq) {
        this.a = c0nmq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ECHybridListVO data;
        ArrayList<ECHybridListSectionVO> sections;
        ECHybridRecyclerView recyclerView;
        VirtualLayoutManager layoutManager;
        ECHybridListEngine eCHybridListEngine = this.a.j;
        if (eCHybridListEngine != null && (recyclerView = eCHybridListEngine.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            layoutManager.scrollToPositionWithOffset(0, 0);
        }
        this.a.u.addAll(C590940Mzp.LIZ);
        ECHybridListEngine eCHybridListEngine2 = this.a.j;
        if (eCHybridListEngine2 != null && (data = eCHybridListEngine2.getData()) != null && (sections = data.getSections()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (it.hasNext()) {
                ECHybridListSectionVO next = it.next();
                if (CollectionsKt___CollectionsKt.contains(this.a.u, next.getSectionId())) {
                    arrayList.add(next);
                }
            }
            ECHybridListEngine eCHybridListEngine3 = this.a.j;
            if (eCHybridListEngine3 != null) {
                ECHybridListVO eCHybridListVO = new ECHybridListVO();
                eCHybridListVO.setSections(new ArrayList<>(arrayList));
                eCHybridListVO.setListStyle(data.getListStyle());
                eCHybridListVO.setItemConfigs(data.getItemConfigs());
                eCHybridListVO.setExtra(data.getExtra());
                eCHybridListEngine3.setData(eCHybridListVO, true, "default");
            }
        }
    }
}
