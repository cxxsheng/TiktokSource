package X;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.enterprise.marketingtools.publish.view.EnterpriseMarketingToolPublishCardViewAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZD extends AbstractC20840516a8 {
    public final RecyclerView LIZ;
    public final ArrayList<C16ZF> LIZIZ;
    public final EnterpriseMarketingToolPublishCardViewAdapter LIZJ;

    public final void LIZ(List<C16ZF> list) {
        String strLJFF;
        EnterpriseMarketingToolPublishCardViewAdapter enterpriseMarketingToolPublishCardViewAdapter = this.LIZJ;
        ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).clear();
        if (list != null) {
            ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.j).addAll(list);
            for (C16ZF c16zf : list) {
                if (!enterpriseMarketingToolPublishCardViewAdapter.b.contains(c16zf)) {
                    enterpriseMarketingToolPublishCardViewAdapter.b.add(0, c16zf);
                }
                if (!CollectionsKt___CollectionsKt.contains(enterpriseMarketingToolPublishCardViewAdapter.k, c16zf.LJFF()) && (strLJFF = c16zf.LJFF()) != null) {
                    ((ArrayList) enterpriseMarketingToolPublishCardViewAdapter.k).add(strLJFF);
                }
            }
        }
        enterpriseMarketingToolPublishCardViewAdapter.notifyDataSetChanged();
        EnterpriseMarketingToolPublishCardViewAdapter enterpriseMarketingToolPublishCardViewAdapter2 = this.LIZJ;
        int size = enterpriseMarketingToolPublishCardViewAdapter2.b.size();
        for (int i = 0; i < size; i++) {
            C16ZF c16zf2 = enterpriseMarketingToolPublishCardViewAdapter2.b.get(i);
            Intrinsics.checkNotNullExpressionValue(c16zf2, "get(...)");
            if (((ArrayList) enterpriseMarketingToolPublishCardViewAdapter2.j).contains(c16zf2)) {
                if (i != -1) {
                    this.LIZ.scrollToPosition(i);
                    return;
                }
                return;
            }
        }
    }

    public C16ZD(C16ZW marketingToolsInjection, Context context, Function0<Boolean> isNotStarAtlasUser, Function1<? super List<C16ZF>, Unit> onCardSelectionChanged, Function0<Unit> onLookMoreClick, Function0<Boolean> onItemClickIntercept) {
        Intrinsics.checkNotNullParameter(marketingToolsInjection, "marketingToolsInjection");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(isNotStarAtlasUser, "isNotStarAtlasUser");
        Intrinsics.checkNotNullParameter(onCardSelectionChanged, "onCardSelectionChanged");
        Intrinsics.checkNotNullParameter(onLookMoreClick, "onLookMoreClick");
        Intrinsics.checkNotNullParameter(onItemClickIntercept, "onItemClickIntercept");
        RecyclerView recyclerView = new RecyclerView(context);
        this.LIZ = recyclerView;
        ArrayList<C16ZF> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        EnterpriseMarketingToolPublishCardViewAdapter enterpriseMarketingToolPublishCardViewAdapter = new EnterpriseMarketingToolPublishCardViewAdapter(marketingToolsInjection, arrayList, isNotStarAtlasUser, onCardSelectionChanged, onLookMoreClick, onItemClickIntercept);
        this.LIZJ = enterpriseMarketingToolPublishCardViewAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(enterpriseMarketingToolPublishCardViewAdapter);
        recyclerView.addItemDecoration(new C2250008kx((int) C931360aEd.LIZIZ(16), (int) C931360aEd.LIZIZ(8)));
    }
}
