package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabConfig;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabData;
import com.bytedance.android.shopping.store.repository.vo.TabEnum;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598120NRf {
    public static final /* synthetic */ int LJJIL = 0;
    public C598120NRf LIZ;
    public List<C598120NRf> LIZIZ;
    public Integer LIZJ;
    public int LIZLLL;
    public Integer LJI;
    public List<C598460NSn> LJII;
    public List<C0NR5> LJIIIIZZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Map<String, String> LJIILIIL;
    public Integer LJIILJJIL;
    public String LJIILL;
    public long LJIIZILJ;
    public Integer LJIJ;
    public Integer LJIJI;
    public String LJIJJ;
    public String LJIJJLI;
    public ECStoreDynamicTabData LJIL;
    public ECStoreDynamicTabConfig LJJ;
    public String LJJI;
    public Long LJJIFFI;
    public String LJJII;
    public C598020NQv LJJIII;
    public Integer LJJIIJ;
    public Map<String, ? extends Object> LJJIIJZLJL;
    public ECShopHeadInfoBlock LJJIIZ;
    public List<Object> LJJIIZI;
    public Map<String, String> LJJIJ;
    public ECHybridListDTO LJJIJIIJI;
    public ECHybridListVO LJJIJIIJIL;
    public ECShopHeadInfoBlock LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJ = "";
    public boolean LJFF = true;
    public List<? extends StoreV2ProductItemVO> LJIIIZ = CollectionsKt__CollectionsKt.emptyList();
    public String LJIILLIIL = "";

    public final boolean LJFF() {
        if (this.LIZLLL == TabEnum.HOMEPAGE_TAB.getType()) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        Integer num = this.LJIJI;
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LIZLLL == TabEnum.LIVE_TAB.getType()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (this.LIZLLL == TabEnum.SHEET_TAB.getType()) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (this.LIZLLL != TabEnum.BIGSALE_TAB.getType() && this.LIZLLL != TabEnum.BIGSALE_TAB_WHITE.getType()) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        Intrinsics.checkNotNullParameter(this, "tabVO");
        Integer num = this.LJIJI;
        ECStoreDynamicTabDTO.Companion.getClass();
        return C598150NRi.LIZ(num, C598140NRh.LIZ(this));
    }

    public final String LIZJ() {
        String eventName;
        if (LJ()) {
            ECStoreDynamicTabConfig eCStoreDynamicTabConfig = this.LJJ;
            if (eCStoreDynamicTabConfig == null || (eventName = eCStoreDynamicTabConfig.getEventName()) == null) {
                return "";
            }
            return eventName;
        }
        if (LJIIIIZZ()) {
            return "products";
        }
        int i = this.LIZLLL;
        if (i == TabEnum.HOMEPAGE_TAB.getType()) {
            return "homepage";
        }
        if (i == TabEnum.MOMENTS_TAB.getType()) {
            return "moments";
        }
        if (i != TabEnum.CUSTOM_SERVICE_TAB.getType()) {
            return "";
        }
        return "Bservice";
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZLLL != TabEnum.PRODUCT_TAB.getType() && this.LIZLLL != TabEnum.PRODUCT_NESTED_TAB.getType() && this.LIZLLL != TabEnum.PRODUCT_WHITE_BRAND.getType()) {
            return false;
        }
        return true;
    }

    public final String LIZIZ() {
        String str = this.LJJII;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            String eventName = null;
            if (LJ()) {
                ECStoreDynamicTabConfig eCStoreDynamicTabConfig = this.LJJ;
                if (eCStoreDynamicTabConfig != null) {
                    eventName = eCStoreDynamicTabConfig.getEventName();
                }
            } else if (LJIIIIZZ()) {
                eventName = "products";
            } else {
                int i = this.LIZLLL;
                if (i == TabEnum.HOMEPAGE_TAB.getType()) {
                    eventName = "homepage";
                } else if (i == TabEnum.MOMENTS_TAB.getType()) {
                    eventName = "moments";
                } else if (i == TabEnum.CUSTOM_SERVICE_TAB.getType()) {
                    eventName = "Bservice";
                } else if (i == TabEnum.SHEET_TAB.getType()) {
                    eventName = "shop_live_ing";
                } else if (i == TabEnum.LIVE_TAB.getType()) {
                    eventName = "shop_live_tab";
                }
            }
            this.LJJII = eventName;
        }
        String str2 = this.LJJII;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public final String LIZ(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        int i = this.LIZLLL;
        if (i != TabEnum.SELECTION_TAB.getType() && i != TabEnum.ISV_TAB.getType() && i != TabEnum.ISV_PLUS_TAB.getType()) {
            if (i != TabEnum.PRODUCT_TAB.getType() && i != TabEnum.PRODUCT_NESTED_TAB.getType()) {
                if (i == TabEnum.CATEGORY_TAB.getType()) {
                    str = "a1.b6269.c45075.d6413";
                } else if (i == TabEnum.BIGSALE_TAB.getType()) {
                    str = "a1.b6269.c45075.d8395";
                } else if (i == TabEnum.MEMBER_TAB.getType()) {
                    str = "a1.b6269.c45075.d0113";
                } else if (i == TabEnum.CUSTOM_SERVICE_TAB.getType()) {
                    str = "a1.b6269.c45075.d50039";
                } else if (i == TabEnum.MOMENTS_TAB.getType()) {
                    str = "a1.b6269.c45075.d9370";
                } else if (i == TabEnum.HOMEPAGE_TAB.getType()) {
                    str = "a1.b6269.c45075.d585832";
                } else if (i == TabEnum.NEW_PRODUCT.getType()) {
                    str = "a1.b6269.c45075.d429332";
                } else {
                    str = "";
                }
            } else {
                str = "a1.b6269.c45075.d9124";
            }
        } else {
            str = "a1.b6269.c45075.d34426";
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, Boolean.FALSE);
        btmItemBuilder.withView(view);
        return btmSDK.createBtmId(btmItemBuilder.build());
    }
}
