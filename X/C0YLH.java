package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0YLH, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YLH<DATA> extends AbstractCachalotCard<DATA> {
    public final InterfaceC872300Y3t e;
    public final C871010XzU f;
    public final a0 g;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> h;

    public abstract void LJJLIIIJJIZ(int i, SearchAggregateCommodity searchAggregateCommodity, JSONObject jSONObject);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindData(DATA data, JSONObject jSONObject) {
        int bindPosition = getBindPosition();
        Intrinsics.checkNotNull(data);
        SearchAggregateCommodity data2 = (SearchAggregateCommodity) data;
        Intrinsics.checkNotNullParameter(data2, "data");
        LJJLIIIJJIZ(bindPosition, data2, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YLH(ViewGroup parent, CachalotContext context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objLJFF = context.LJFF("IContainerStatusProvider");
        if (objLJFF instanceof InterfaceC872300Y3t) {
            interfaceC872300Y3t = (InterfaceC872300Y3t) objLJFF;
        } else {
            interfaceC872300Y3t = null;
        }
        this.e = interfaceC872300Y3t;
        this.f = C871010XzU.a;
        Object objLJFF2 = context.LJFF("ScrollStateManager");
        if (objLJFF2 instanceof a0) {
            a0Var = (a0) objLJFF2;
        } else {
            a0Var = null;
        }
        this.g = a0Var;
        Object objLJFF3 = context.LJFF("CB");
        this.h = TypeIntrinsics.isFunctionOfArity(objLJFF3, 2) ? (Function2) objLJFF3 : null;
    }
}
