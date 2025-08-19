package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0gub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188020gub extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public List<RenderItem> a = new ArrayList();
    public int b;

    public static List Zk1(FilterViewModel filterViewModel) {
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        BaseSelectItemView renderView;
        if (filterViewModel == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        SelectInfo selectInfo = filterViewModel.a;
        if (selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = (RenderLine) CollectionsKt___CollectionsKt.getOrNull(renderInfo, 1)) != null && (renderItemList = renderLine.getRenderItemList()) != null) {
            int i = 0;
            for (Object obj : renderItemList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                if (renderItem.getFixedPosition() != 1 && (renderView = renderItem.getRenderView()) != null && renderView.LIZIZ()) {
                    List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                    if (childrenComponent != null && childrenComponent.size() > 0) {
                        List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
                        if (childrenComponent2 != null) {
                            for (RenderItem renderItem2 : childrenComponent2) {
                                BaseSelectItemView renderView2 = renderItem2.getRenderView();
                                if (renderView2 != null && renderView2.LIZIZ() && renderItem2.getDataId() != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(renderItem.getDataId());
                                    sb.append('-');
                                    sb.append(renderItem2.getDataId());
                                    arrayList.add(StringBuilderCache.release(sb));
                                }
                            }
                        }
                    } else {
                        String dataId = renderItem.getDataId();
                        if (dataId != null) {
                            arrayList.add(dataId);
                        }
                    }
                }
                i = i2;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x0284, code lost:
    
        if (r10.getFixedPosition() == 1) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0286, code lost:
    
        r0 = r10.getPinToTop();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x028a, code lost:
    
        if (r0 == null) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0291, code lost:
    
        if (r0.intValue() == 2) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0293, code lost:
    
        r12.add(r10);
        r0 = r10.getRenderView();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x029a, code lost:
    
        if (r0 == null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02a0, code lost:
    
        if (r0.LIZIZ() != true) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02a3, code lost:
    
        r2.add(r10);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(android.view.ViewGroup r20, com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r21, X.InterfaceC1188440gvH r22) {
        /*
            Method dump skipped, instructions count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1188020gub.Yk1(android.view.ViewGroup, com.ss.android.ugc.aweme.search.components.filter.FilterViewModel, X.0gvH):void");
    }
}
