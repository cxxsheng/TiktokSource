package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1207230hPa<T> extends BaseAiWrapContentCard<T> {
    public final ViewGroup i;
    public C1207240hPb<T> j;

    public abstract void LJJLIIJ(C1207240hPb<T> c1207240hPb);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1207230hPa(CachalotContext context, ViewGroup parent) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.i = parent;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(T t2, JSONObject jSONObject) {
        Fragment fragment;
        InterfaceC1208490hRc interfaceC1208490hRc;
        super.onBindData(t2, jSONObject);
        Context context = getContext().LIZJ;
        C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
        if (c0zhl != null) {
            fragment = c0zhl.LIZIZ;
        } else {
            fragment = null;
        }
        Intrinsics.checkNotNull(fragment);
        FeedStructModel model = getModel();
        C896600Yzf c896600Yzf = (C896600Yzf) getContext().LIZLLL(C896600Yzf.class);
        InterfaceC1206880hP1 interfaceC1206880hP1 = (InterfaceC1206880hP1) getContext().LIZLLL(InterfaceC1206880hP1.class);
        InterfaceC1207480hPz interfaceC1207480hPz = (InterfaceC1207480hPz) getContext().LIZLLL(InterfaceC1207480hPz.class);
        InterfaceC1205450hMi interfaceC1205450hMi = (InterfaceC1205450hMi) getContext().LIZLLL(InterfaceC1205450hMi.class);
        InterfaceC1207410hPs interfaceC1207410hPs = (InterfaceC1207410hPs) getContext().LIZLLL(InterfaceC1207410hPs.class);
        C0Z6V c0z6v = (C0Z6V) getContext().LIZLLL(C0Z6V.class);
        InterfaceC1208200hR9 interfaceC1208200hR9 = (InterfaceC1208200hR9) getContext().LIZLLL(InterfaceC1208200hR9.class);
        InterfaceC1208540hRh interfaceC1208540hRh = (InterfaceC1208540hRh) getContext().LIZLLL(InterfaceC1208540hRh.class);
        Object objLIZLLL = getContext().LIZLLL(InterfaceC1208490hRc.class);
        if (objLIZLLL instanceof InterfaceC1208490hRc) {
            interfaceC1208490hRc = (InterfaceC1208490hRc) objLIZLLL;
        } else {
            interfaceC1208490hRc = null;
        }
        C1207240hPb<T> c1207240hPb = new C1207240hPb<>(context, fragment, t2, model, c896600Yzf, interfaceC1206880hP1, interfaceC1207480hPz, interfaceC1205450hMi, interfaceC1207410hPs, c0z6v, interfaceC1208200hR9, interfaceC1208540hRh, interfaceC1208490hRc, (InterfaceC1203140hIz) getContext().LIZLLL(InterfaceC1203140hIz.class), (InterfaceC1209360hT1) getContext().LIZLLL(InterfaceC1209360hT1.class), jSONObject);
        this.j = c1207240hPb;
        LJJLIIJ(c1207240hPb);
    }
}
