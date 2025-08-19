package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SeckillInfo;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardLiveStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardProductStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.ItemCardUserStruct;
import com.bytedance.android.shopping.anchorv3.guessulike.model.LynxCommonCard;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332620Cu9 extends VOIdentifier {

    @SerializedName("type")
    public final Integer b;

    @SerializedName("live")
    public final ItemCardLiveStruct c;

    @SerializedName("product")
    public final ItemCardProductStruct d;

    @SerializedName("sec_kill_activity")
    public final SeckillInfo e;

    @SerializedName("user")
    public final ItemCardUserStruct f;

    @SerializedName("request_id")
    public String g;

    @SerializedName("promotion")
    public final PromotionProductStruct h;

    @SerializedName("ad")
    public final AdInfoStruct i;

    @SerializedName("lynx_common_card")
    public final LynxCommonCard j;
    public int k;

    public final AdInfoStruct LIZ() {
        return this.i;
    }

    public final ItemCardLiveStruct LIZIZ() {
        return this.c;
    }

    public final LynxCommonCard LIZJ() {
        return this.j;
    }

    public final ItemCardProductStruct LJFF() {
        return this.d;
    }

    public final PromotionProductStruct LJII() {
        return this.h;
    }

    public final SeckillInfo LJIIIZ() {
        return this.e;
    }

    public final Integer LJIIJJI() {
        return this.b;
    }

    public final String getRequestId() {
        return this.g;
    }

    static {
        new Object() { // from class: X.0CQV
        };
    }

    public final String LJIILIIL() {
        ECUrlModel coverRecommend;
        ECUrlModel eCUrlModelLJIIIIZZ = LJIIIIZZ();
        ItemCardProductStruct itemCardProductStruct = this.d;
        if (itemCardProductStruct != null) {
            coverRecommend = itemCardProductStruct.getCoverRecommend();
        } else {
            coverRecommend = null;
        }
        if (Intrinsics.areEqual(eCUrlModelLJIIIIZZ, coverRecommend)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public final ECUrlModel LJIIIIZZ() {
        ECUrlModel coverRecommend;
        List<String> urlList;
        Integer num = this.b;
        if (num != null && num.intValue() == 2) {
            ItemCardProductStruct itemCardProductStruct = this.d;
            if (itemCardProductStruct != null && (coverRecommend = itemCardProductStruct.getCoverRecommend()) != null && (urlList = coverRecommend.getUrlList()) != null && !urlList.isEmpty()) {
                return coverRecommend;
            }
            ItemCardProductStruct itemCardProductStruct2 = this.d;
            if (itemCardProductStruct2 != null) {
                return itemCardProductStruct2.getCover();
            }
        } else {
            ItemCardProductStruct itemCardProductStruct3 = this.d;
            if (itemCardProductStruct3 != null) {
                return itemCardProductStruct3.getCover();
            }
        }
        return null;
    }

    public final void setRequestId(String str) {
        this.g = str;
    }
}
