package com.bytedance.android.ec.window.base.repository.dto;

import X.C2062807vr;
import X.C409530Fuu;
import X.C601050Nb2;
import X.C604970NhM;
import X.C604980NhN;
import X.C605200Nhj;
import X.C609080Nnz;
import X.C613850Nvg;
import X.C616120NzL;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes7.dex */
public class WindowV2ProductItemDTO {
    public static final /* synthetic */ int LJJJLZIJ = 0;

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("promotion_id")
    public final String LIZIZ;

    @SerializedName("promotion_source")
    public final Long LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("middle_title")
    public final String LJ;

    @SerializedName("short_title")
    public final String LJFF;

    @SerializedName("good_type")
    public final Integer LJI;

    @SerializedName("source")
    public final String LJII;

    @SerializedName("img_url_list")
    public final List<String> LJIIIIZZ;

    @SerializedName("scroll_ctrl")
    public final boolean LJIIIZ;

    @SerializedName("price")
    public final Long LJIIJ;

    @SerializedName("market_price")
    public final Long LJIIJJI;

    @SerializedName("sell_num")
    public final Long LJIIL;

    @SerializedName("video_id")
    public final String LJIILIIL;

    @SerializedName("main_video_url")
    public final String LJIILJJIL;

    @SerializedName("main_video_duration")
    public final Float LJIILL;

    @SerializedName("discount_label")
    public final List<PromotionDiscountLabel> LJIILLIIL;

    @SerializedName("is_sec_kill")
    public final Boolean LJIIZILJ;

    @SerializedName("platform_text_activity")
    public final List<ECUrlModel> LJIJ;

    @SerializedName("status")
    public final Integer LJIJI;

    @SerializedName("store_url")
    public final String LJIJJ;

    @SerializedName("stock_status")
    public final Integer LJIJJLI;

    @SerializedName("rit_tag")
    public final Map<String, List<ECRitTag>> LJIL;

    @SerializedName("log_extra")
    public final Map<String, String> LJJ;

    @SerializedName("sku_type")
    public final Integer LJJI;

    @SerializedName("price_header")
    public final String LJJIFFI;

    @SerializedName("price_header_type")
    public final Integer LJJII;

    @SerializedName("recommend_infos")
    public final List<Object> LJJIII;

    @SerializedName("current_status")
    public final C604970NhM LJJIIJ;

    @SerializedName("jump_url")
    public final String LJJIIJZLJL;

    @SerializedName("live_info")
    public final C601050Nb2 LJJIIZ;

    @SerializedName("shop_icon")
    public final ECUrlModel LJJIIZI;

    @SerializedName("hide_sales")
    public final Boolean LJJIJ;

    @SerializedName("sale_text")
    public final String LJJIJIIJI;

    @SerializedName(alternate = {"good_detail_schema"}, value = "detail_url")
    public final String LJJIJIIJIL;

    @SerializedName("vertical_img_url_list")
    public final List<String> LJJIJIL;

    @SerializedName("cart_ctrl")
    public final C609080Nnz LJJIJL;

    @SerializedName("buyin_track")
    public final String LJJIJLIJ;

    @SerializedName("c_biz_combo")
    public final String LJJIL;

    @SerializedName("show_type")
    public final Integer LJJIZ;

    @SerializedName("marketing_data")
    public final WindowMarketingDataDTO LJJJ;

    @SerializedName("card_label_info")
    public final List<WindowCardHeaderLabelInfo> LJJJI;

    @SerializedName("channel_id")
    public final String LJJJIL;

    @SerializedName("channel_type")
    public final String LJJJJ;

    @SerializedName("pre_product_info")
    public final String LJJJJI;

    @SerializedName("refresh_param")
    public final String LJJJJIZL;

    @SerializedName("video_info")
    public final C605200Nhj LJJJJJ;

    @SerializedName("tag_list_map")
    public final Map<String, ECWindowTagListDTO> LJJJJJL;

    @SerializedName("sku_info")
    public final C2062807vr LJJJJL;

    @SerializedName("divider_line")
    public final C409530Fuu LJJJJLI;

    @SerializedName("product_card_background_color")
    public final List<String> LJJJJLL;

    @SerializedName("schema")
    public final String LJJJJZ;

    @SerializedName("timing_sale")
    public final C616120NzL LJJJJZI;

    @SerializedName("product_card_type")
    public final Long LJJJLIIL;

    @SerializedName("extend_info")
    public C604980NhN LJJJLL;

    public static final class WindowCardHeaderLabelInfo {

        @SerializedName("type")
        public final Integer LIZ;

        @SerializedName("label")
        public final String LIZIZ;

        @SerializedName("image_info")
        public final ImageLabel LIZJ;

        @SerializedName("jump_url")
        public final String LIZLLL;

        @SerializedName("ui_element_id")
        public final String LJ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WindowCardHeaderLabelInfo)) {
                return false;
            }
            WindowCardHeaderLabelInfo windowCardHeaderLabelInfo = (WindowCardHeaderLabelInfo) obj;
            return Intrinsics.areEqual(this.LIZ, windowCardHeaderLabelInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, windowCardHeaderLabelInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, windowCardHeaderLabelInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, windowCardHeaderLabelInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, windowCardHeaderLabelInfo.LJ);
        }

        public final int hashCode() {
            Integer num = this.LIZ;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.LIZIZ;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            ImageLabel imageLabel = this.LIZJ;
            int iHashCode3 = (iHashCode2 + (imageLabel == null ? 0 : imageLabel.hashCode())) * 31;
            String str2 = this.LIZLLL;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.LJ;
            return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WindowCardHeaderLabelInfo(type=");
            sb.append(this.LIZ);
            sb.append(", label=");
            sb.append(this.LIZIZ);
            sb.append(", imageLabel=");
            sb.append(this.LIZJ);
            sb.append(", schema=");
            sb.append(this.LIZLLL);
            sb.append(", elementId=");
            sb.append(this.LJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class ImageLabel {
            public static final Map<String, Integer> LIZLLL = MapsKt__MapsKt.mapOf(TuplesKt.to("left", 3), TuplesKt.to("top", 48), TuplesKt.to("right", 5), TuplesKt.to("bottom", 80), TuplesKt.to("center_vertical", 16), TuplesKt.to("center_horizontal", 1));

            @SerializedName("gravity")
            public final List<String> LIZ;

            @SerializedName("margin")
            public final C613850Nvg LIZIZ;

            @SerializedName("image")
            public final ECUrlModel LIZJ;

            public final ECUrlModel LIZIZ() {
                return this.LIZJ;
            }

            public final C613850Nvg LIZJ() {
                return this.LIZIZ;
            }

            public final int LIZ() {
                List<String> list = this.LIZ;
                if (list != null && !list.isEmpty()) {
                    Iterator it = SequencesKt___SequencesKt.mapNotNull(CollectionsKt___CollectionsKt.asSequence(this.LIZ), AFLambdaS368S0000000_14.get$arr$(27)).iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        while (it.hasNext()) {
                            next = Integer.valueOf(((Number) next).intValue() | ((Number) it.next()).intValue());
                        }
                        return ((Number) next).intValue();
                    }
                    throw new UnsupportedOperationException("Empty sequence can't be reduced.");
                }
                return 51;
            }

            public ImageLabel(List<String> list, C613850Nvg c613850Nvg, ECUrlModel eCUrlModel) {
                this.LIZ = list;
                this.LIZIZ = c613850Nvg;
                this.LIZJ = eCUrlModel;
            }
        }

        public final String LIZ() {
            return this.LJ;
        }

        public final ImageLabel LIZIZ() {
            return this.LIZJ;
        }

        public final String LIZJ() {
            return this.LIZIZ;
        }

        public final String LIZLLL() {
            return this.LIZLLL;
        }

        public final Integer LJ() {
            return this.LIZ;
        }

        public WindowCardHeaderLabelInfo() {
            this(null, null, null, null, null);
        }

        public WindowCardHeaderLabelInfo(Integer num, String str, ImageLabel imageLabel, String str2, String str3) {
            this.LIZ = num;
            this.LIZIZ = str;
            this.LIZJ = imageLabel;
            this.LIZLLL = str2;
            this.LJ = str3;
        }
    }

    public final String LIZ() {
        return this.LJJIJLIJ;
    }

    public final String LIZIZ() {
        return this.LJJIL;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final List<WindowCardHeaderLabelInfo> LIZLLL() {
        return this.LJJJI;
    }

    public final C609080Nnz LJ() {
        return this.LJJIJL;
    }

    public final String LJFF() {
        return this.LJJJIL;
    }

    public final String LJI() {
        return this.LJJJJ;
    }

    public final C604970NhM LJII() {
        return this.LJJIIJ;
    }

    public final String LJIIIIZZ() {
        return this.LJJIJIIJIL;
    }

    public final List<PromotionDiscountLabel> LJIIIZ() {
        return this.LJIILLIIL;
    }

    public final C604980NhN LJIIJ() {
        return this.LJJJLL;
    }

    public final Integer LJIIJJI() {
        return this.LJI;
    }

    public final Boolean LJIIL() {
        return this.LJJIJ;
    }

    public final List<String> LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final C601050Nb2 LJIILJJIL() {
        return this.LJJIIZ;
    }

    public final Map<String, String> LJIILL() {
        return this.LJJ;
    }

    public final Long LJIILLIIL() {
        return this.LJIIJJI;
    }

    public final String LJIIZILJ() {
        return this.LIZLLL;
    }

    public final List<ECUrlModel> LJIJ() {
        return this.LJIJ;
    }

    public final Long LJIJI() {
        return this.LJIIJ;
    }

    public final String LJIJJ() {
        return this.LJJIFFI;
    }

    public final List<String> LJIJJLI() {
        return this.LJJJJLL;
    }

    public final Long LJIL() {
        return this.LJJJLIIL;
    }

    public final String LJJ() {
        return this.LIZ;
    }

    public final String LJJI() {
        return this.LIZIZ;
    }

    public final Long LJJIFFI() {
        return this.LIZJ;
    }

    public final String LJJII() {
        return this.LJJJJIZL;
    }

    public final Map<String, List<ECRitTag>> LJJIII() {
        return this.LJIL;
    }

    public final String LJJIIJ() {
        return this.LJJIJIIJI;
    }

    public final Long LJJIIJZLJL() {
        return this.LJIIL;
    }

    public final String LJJIIZ() {
        return this.LJFF;
    }

    public final Integer LJJIIZI() {
        return this.LJJIZ;
    }

    public final Integer LJJIJ() {
        return this.LJJI;
    }

    public final String LJJIJIIJI() {
        return this.LJII;
    }

    public final Integer LJJIJIIJIL() {
        return this.LJIJI;
    }

    public final Integer LJJIJIL() {
        return this.LJIJJLI;
    }

    public final ECUrlModel LJJIJL() {
        return this.LJJIIZI;
    }

    public final String LJJIJLIJ() {
        return this.LJIJJ;
    }

    public final Map<String, ECWindowTagListDTO> LJJIL() {
        return this.LJJJJJL;
    }

    public final List<String> LJJIZ() {
        return this.LJJIJIL;
    }

    public final String LJJJ() {
        return this.LJIILIIL;
    }

    public final C605200Nhj LJJJI() {
        return this.LJJJJJ;
    }

    public final Boolean LJJJIL() {
        return this.LJIIZILJ;
    }

    public WindowV2ProductItemDTO() {
        this("", null, null, "", "", "", 0, "", CollectionsKt__CollectionsKt.emptyList(), false, 0L, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowV2ProductItemDTO(String str, String str2, Long l, String str3, String str4, String str5, Integer num, String str6, List<String> list, boolean z, Long l2, Long l3, Long l4, String str7, String str8, Float f, List<PromotionDiscountLabel> list2, Boolean bool, List<? extends ECUrlModel> list3, Integer num2, String str9, Integer num3, Map<String, ? extends List<ECRitTag>> map, Map<String, String> map2, Integer num4, String str10, Integer num5, List<Object> list4, C604970NhM c604970NhM, String str11, C601050Nb2 c601050Nb2, ECUrlModel eCUrlModel, Boolean bool2, String str12, String str13, List<String> list5, C609080Nnz c609080Nnz, String str14, String str15, Integer num6, WindowMarketingDataDTO windowMarketingDataDTO, List<WindowCardHeaderLabelInfo> list6, String str16, String str17, String str18, String str19, C605200Nhj c605200Nhj, Map<String, ECWindowTagListDTO> map3, C2062807vr c2062807vr, C409530Fuu c409530Fuu, List<String> list7, String str20, C616120NzL c616120NzL, Long l5, C604980NhN c604980NhN) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = num;
        this.LJII = str6;
        this.LJIIIIZZ = list;
        this.LJIIIZ = z;
        this.LJIIJ = l2;
        this.LJIIJJI = l3;
        this.LJIIL = l4;
        this.LJIILIIL = str7;
        this.LJIILJJIL = str8;
        this.LJIILL = f;
        this.LJIILLIIL = list2;
        this.LJIIZILJ = bool;
        this.LJIJ = list3;
        this.LJIJI = num2;
        this.LJIJJ = str9;
        this.LJIJJLI = num3;
        this.LJIL = map;
        this.LJJ = map2;
        this.LJJI = num4;
        this.LJJIFFI = str10;
        this.LJJII = num5;
        this.LJJIII = list4;
        this.LJJIIJ = c604970NhM;
        this.LJJIIJZLJL = str11;
        this.LJJIIZ = c601050Nb2;
        this.LJJIIZI = eCUrlModel;
        this.LJJIJ = bool2;
        this.LJJIJIIJI = str12;
        this.LJJIJIIJIL = str13;
        this.LJJIJIL = list5;
        this.LJJIJL = c609080Nnz;
        this.LJJIJLIJ = str14;
        this.LJJIL = str15;
        this.LJJIZ = num6;
        this.LJJJ = windowMarketingDataDTO;
        this.LJJJI = list6;
        this.LJJJIL = str16;
        this.LJJJJ = str17;
        this.LJJJJI = str18;
        this.LJJJJIZL = str19;
        this.LJJJJJ = c605200Nhj;
        this.LJJJJJL = map3;
        this.LJJJJL = c2062807vr;
        this.LJJJJLI = c409530Fuu;
        this.LJJJJLL = list7;
        this.LJJJJZ = str20;
        this.LJJJJZI = c616120NzL;
        this.LJJJLIIL = l5;
        this.LJJJLL = c604980NhN;
    }
}
