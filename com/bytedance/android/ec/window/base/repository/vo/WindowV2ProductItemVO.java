package com.bytedance.android.ec.window.base.repository.vo;

import X.C337620D5h;
import X.C598770NTs;
import X.C601050Nb2;
import X.C604970NhM;
import X.C605200Nhj;
import X.C606080Nj9;
import X.C609010Nns;
import X.C609020Nnt;
import X.C609290NoK;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class WindowV2ProductItemVO implements QModel {
    public static final /* synthetic */ int N = 0;
    public Boolean A;
    public String D;
    public String E;
    public int F;
    public boolean G;
    public String H;
    public C605200Nhj I;
    public Map<String, ECWindowTagListDTO> K;
    public List<String> L;
    public final Lazy M;
    public String b;
    public Long c;
    public String e;
    public int f;
    public String i;
    public long j;
    public Long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public String f5334m;
    public List<PromotionDiscountLabel> n;
    public boolean o;
    public List<? extends ECUrlModel> p;
    public Map<String, String> q;
    public String r;
    public Map<String, ? extends List<ECRitTag>> s;
    public Integer u;
    public C604970NhM v;
    public C601050Nb2 w;
    public ECUrlModel x;
    public int y;
    public C609010Nns z;
    public String a = "";
    public String d = "";
    public String g = "";
    public List<String> h = CollectionsKt__CollectionsKt.emptyList();

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<C598770NTs> f5335t = new QLiveData<>();
    public List<String> B = CollectionsKt__CollectionsKt.emptyList();
    public final C606080Nj9 C = new C606080Nj9();

    /* renamed from: J, reason: collision with root package name */
    public ScrollStatus f5333J = ScrollStatus.CANT_SCROLL;

    static {
        new C609020Nnt();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final List<ECRitTag> LIZIZ() {
        return LJ("ecom_shop_product_recommend");
    }

    public final List<ECRitTag> LIZJ() {
        return LJ("ecom_shop_product_shop_sellpoint");
    }

    public final List<ECRitTag> LIZLLL() {
        return LJ("ecom_shop_product_below");
    }

    public WindowV2ProductItemVO() {
        C609290NoK c609290NoK = ProductCardType.Companion;
        this.M = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 93));
    }

    public final List<ECRitTag> LJ(String str) {
        List<ECRitTag> list;
        Map<String, ? extends List<ECRitTag>> map = this.s;
        if (map != null && (list = map.get(str)) != null && (!list.isEmpty())) {
            return list;
        }
        return null;
    }

    public final ECRitTag LIZ(List<ECRitTag>[] lists, boolean z) {
        List<String> text;
        Intrinsics.checkNotNullParameter(lists, "lists");
        int length = lists.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i >= length) {
                return null;
            }
            List<ECRitTag> list = lists[i];
            if (list != null && !list.isEmpty()) {
                if (!z) {
                    return (ECRitTag) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                }
                ECRitTag eCRitTag = (ECRitTag) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                if (eCRitTag != null && (text = eCRitTag.getText()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) text);
                }
                if (C337620D5h.LIZJ(str)) {
                    return (ECRitTag) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                }
            }
            i++;
        }
    }
}
