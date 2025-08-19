package com.bytedance.android.ec.store.repository.vo;

import X.C1886380z4z;
import X.C2062907vs;
import X.C337620D5h;
import X.C409540Fuv;
import X.C598730NTo;
import X.C600670NaQ;
import X.C604890NhE;
import X.C604960NhL;
import X.C605070NhW;
import X.C605190Nhi;
import X.C605550NiI;
import X.C616110NzK;
import X.InterfaceC597130NNk;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.store.repository.dto.MarketingDataDTO;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public class StoreV2ProductItemVO implements InterfaceC597130NNk {
    public static final C604890NhE R = new C604890NhE();
    public String C;
    public String D;
    public MarketingDataDTO E;
    public boolean F;
    public String G;
    public C605190Nhi H;

    /* renamed from: J, reason: collision with root package name */
    public Map<String, ECTagListDTO> f5325J;
    public C2062907vs K;
    public C409540Fuv L;
    public List<String> M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5326O;
    public String b;
    public Long c;
    public String e;
    public Pair<? extends C1886380z4z, ImageRequest[]> g;
    public String h;
    public Integer i;
    public long j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public List<PromotionDiscountLabel> f5327m;
    public List<? extends ECUrlModel> n;
    public Map<String, String> o;
    public String p;
    public Map<String, ? extends List<ECRitTag>> q;
    public Integer s;

    /* renamed from: t, reason: collision with root package name */
    public C604960NhL f5328t;
    public C616110NzK u;
    public C600670NaQ v;
    public int w;
    public int x;
    public C605550NiI y;
    public Boolean z;
    public String a = "";
    public String d = "";
    public List<String> f = CollectionsKt__CollectionsKt.emptyList();
    public final QLiveData<C598730NTo> r = new QLiveData<>();
    public List<String> A = CollectionsKt__CollectionsKt.emptyList();
    public final C605070NhW B = new C605070NhW();
    public ScrollStatus I = ScrollStatus.CANT_SCROLL;
    public ProductCardType P = ProductCardType.UNKNOW;
    public final Lazy Q = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 57));

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public final List<ECRitTag> LIZIZ() {
        return LIZLLL("ecom_shop_product_recommend");
    }

    public final List<ECRitTag> LIZJ() {
        return LIZLLL("ecom_shop_product_below");
    }

    public final String LIZ() {
        if ((!this.A.isEmpty()) && C337620D5h.LIZJ((String) CollectionsKt___CollectionsKt.first((List) this.A))) {
            return ProductRatio.FOURRATIONTHREE.getType();
        }
        return ProductRatio.ONERATIOONE.getType();
    }

    public final List<ECRitTag> LIZLLL(String str) {
        List<ECRitTag> list;
        Map<String, ? extends List<ECRitTag>> map = this.q;
        if (map != null && (list = map.get(str)) != null && (!list.isEmpty())) {
            return list;
        }
        return null;
    }
}
