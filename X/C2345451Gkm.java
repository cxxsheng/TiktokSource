package X;

import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.model.live.ECPromotionListTopData;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionListABConfig;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageBottomData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageCategoryData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageDynamicOpenRegion;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageHeaderData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageHintData;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageListTop;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageRoomInfo;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.1Gkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345451Gkm extends ECApiData {

    @SerializedName("promotions")
    public List<? extends ECPromotion> a;

    @SerializedName("promotions_v2")
    public List<C0OPG> b;

    @SerializedName("target_promotions")
    public List<? extends ECPromotion> c;

    @SerializedName("target_promotions_v2")
    public List<C0OPG> d;

    @SerializedName("top_promotion")
    public ECPromotion e;

    @SerializedName("top_promotion_v2")
    public C0OPG f;

    @SerializedName("related_promotion")
    public ECPromotion g;

    @SerializedName("related_promotion_v2")
    public C0OPG h;

    @SerializedName("recommend_promotions")
    public List<? extends ECPromotion> i;

    @SerializedName("recommend_promotions_v2")
    public List<C0OPG> j;

    @SerializedName("dynamic_slots")
    public final List<C624140OTh> k;

    @SerializedName("total")
    public int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("next_offset")
    public int f4920m;

    @SerializedName("page_room_info")
    public LivePromotionPageRoomInfo n;

    @SerializedName("page_skin")
    public C1FA4 o;

    @SerializedName("page_ab_config")
    public LivePromotionListABConfig p;

    @SerializedName("page_vibe")
    public ECPromotionListTopData q;

    @SerializedName("page_header")
    public LivePromotionPageHeaderData r;

    @SerializedName("page_hint")
    public LivePromotionPageHintData s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("page_category")
    public LivePromotionPageCategoryData f4921t;

    @SerializedName("page_bottom")
    public LivePromotionPageBottomData u;

    @SerializedName("list_top")
    public LivePromotionPageListTop v;

    @SerializedName("list_dynamic_open_region")
    public LivePromotionPageDynamicOpenRegion w;

    @SerializedName("promotion_layout")
    public C1919170zvs x;

    @SerializedName("log_id")
    public String y;

    @SerializedName("server_time")
    public long z;

    public final LivePromotionListABConfig LIZ() {
        return this.p;
    }

    public final LivePromotionPageBottomData LIZIZ() {
        return this.u;
    }

    public final LivePromotionPageCategoryData LIZJ() {
        return this.f4921t;
    }

    public final LivePromotionPageDynamicOpenRegion LIZLLL() {
        return this.w;
    }

    public final List<C624140OTh> LJ() {
        return this.k;
    }

    public final LivePromotionPageHeaderData LJFF() {
        return this.r;
    }

    public final LivePromotionPageHintData LJI() {
        return this.s;
    }

    public final LivePromotionPageListTop LJII() {
        return this.v;
    }

    public final int LJIIIIZZ() {
        return this.f4920m;
    }

    public final C1FA4 LJIIIZ() {
        return this.o;
    }

    public final C1919170zvs LJIIJ() {
        return this.x;
    }

    public final List<ECPromotion> LJIIJJI() {
        return this.a;
    }

    public final List<C0OPG> LJIIL() {
        return this.b;
    }

    public final List<ECPromotion> LJIILIIL() {
        return this.i;
    }

    public final List<C0OPG> LJIILJJIL() {
        return this.j;
    }

    public final ECPromotion LJIILL() {
        return this.g;
    }

    public final C0OPG LJIILLIIL() {
        return this.h;
    }

    public final LivePromotionPageRoomInfo LJIIZILJ() {
        return this.n;
    }

    public final List<ECPromotion> LJIJ() {
        return this.c;
    }

    public final List<C0OPG> LJIJI() {
        return this.d;
    }

    public final ECPromotion LJIJJ() {
        return this.e;
    }

    public final C0OPG LJIJJLI() {
        return this.f;
    }

    public final int LJIL() {
        return this.l;
    }

    public final ECPromotionListTopData LJJ() {
        return this.q;
    }

    public final long getServerTime() {
        return this.z;
    }

    @Override // com.bytedance.android.ec.model.ECApiData
    public final String getLogId() {
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(this.y);
        if (strTakeIfNotEmpty == null) {
            return super.getLogId();
        }
        return strTakeIfNotEmpty;
    }

    public final boolean LJJI() {
        if (!ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
            List<? extends ECPromotion> list = this.a;
            if (list != null && !list.isEmpty()) {
                return false;
            }
        } else {
            List<C0OPG> list2 = this.b;
            if (list2 != null && !list2.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public final void LJJIFFI(C2345451Gkm c2345451Gkm) {
        if (c2345451Gkm != null) {
            this.a = c2345451Gkm.a;
            this.b = c2345451Gkm.b;
            this.f4920m = c2345451Gkm.f4920m;
        }
    }
}
