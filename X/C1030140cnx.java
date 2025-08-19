package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.service.models.BaseDetailPromotion;
import com.ss.android.ugc.aweme.commerce.service.models.PromotionPreSale;
import com.ss.android.ugc.aweme.commerce.service.models.PromotionToutiao;
import com.ss.android.ugc.aweme.commerce.service.models.SeckillInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030140cnx {
    public static final <T extends BaseDetailPromotion> boolean LIZ(T t2) {
        PromotionToutiao toutiao;
        SeckillInfo secKillInfo;
        Intrinsics.checkNotNullParameter(t2, "<this>");
        if (!LIZIZ(t2) || (toutiao = t2.getToutiao()) == null || (secKillInfo = toutiao.getSecKillInfo()) == null) {
            return false;
        }
        long beginTime = secKillInfo.getBeginTime();
        long endTime = secKillInfo.getEndTime();
        long currentTime = secKillInfo.getCurrentTime();
        if (beginTime > currentTime || currentTime > endTime) {
            return false;
        }
        return true;
    }

    public static final <T extends BaseDetailPromotion> boolean LIZIZ(T t2) {
        PromotionToutiao toutiao;
        PromotionToutiao toutiao2;
        SeckillInfo secKillInfo;
        Intrinsics.checkNotNullParameter(t2, "<this>");
        PromotionToutiao toutiao3 = t2.getToutiao();
        PromotionPreSale preSale = null;
        if (toutiao3 != null) {
            preSale = toutiao3.getPreSale();
        }
        if (preSale == null && (((toutiao = t2.getToutiao()) == null || toutiao.getAppointment() == null) && (toutiao2 = t2.getToutiao()) != null && (secKillInfo = toutiao2.getSecKillInfo()) != null && secKillInfo.getCurrentTime() != 0)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(long j) {
        if (j != BaseDetailPromotion.SourceType.GAME.getType() && j != BaseDetailPromotion.SourceType.EASY_GO.getType() && j != BaseDetailPromotion.SourceType.EASY_GO_SELECTED.getType() && j != BaseDetailPromotion.SourceType.XIAO_DIAN.getType()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(long j) {
        if (j != BaseDetailPromotion.SourceType.TAOBAO.getType() && j != BaseDetailPromotion.SourceType.TAOBAO_PHONE.getType() && j != BaseDetailPromotion.SourceType.TAOBAO_COMMAND.getType()) {
            return false;
        }
        return true;
    }

    public static final <T extends BaseDetailPromotion> List<UrlModel> LJFF(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        if (t2.getElasticImages() != null && (!r0.isEmpty())) {
            return t2.getElasticImages();
        }
        if (t2.getImages() != null && (!r0.isEmpty())) {
            return t2.getImages();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final <T extends BaseDetailPromotion> String LJI(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        if (!TextUtils.isEmpty(t2.getElasticTitle())) {
            String elasticTitle = t2.getElasticTitle();
            Intrinsics.checkNotNull(elasticTitle);
            return elasticTitle;
        }
        if (!TextUtils.isEmpty(t2.getTitle())) {
            String title = t2.getTitle();
            Intrinsics.checkNotNull(title);
            return title;
        }
        return "";
    }

    public static final <T extends BaseDetailPromotion> boolean LJ(T t2) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(t2, "<this>");
        long promotionSource = t2.getPromotionSource();
        if (LIZLLL(promotionSource) || promotionSource == BaseDetailPromotion.SourceType.JINGDONG.getType() || promotionSource == BaseDetailPromotion.SourceType.KAOLA.getType() || (lValueOf = Long.valueOf(promotionSource)) == null) {
            return true;
        }
        for (BaseDetailPromotion.SourceType sourceType : BaseDetailPromotion.SourceType.values()) {
            if (sourceType.getType() == lValueOf.longValue()) {
                return false;
            }
        }
        return true;
    }
}
