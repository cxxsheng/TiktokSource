package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.ugc.aweme.BrandTagInteractionStickerStruct;
import com.ss.ugc.aweme.PoiTagInteractionStickerStruct;
import com.ss.ugc.aweme.ProductTagInteractionStickerStruct;
import com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct;
import com.ss.ugc.aweme.TagBean;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import com.ss.ugc.aweme.UserTagInteractionStickerStruct;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666520tMN {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 1) {
                return "custom";
            }
            if (num.intValue() == 2) {
                return "user";
            }
            if (num.intValue() == 3) {
                return "poi";
            }
            if (num.intValue() == 4) {
                return "goods";
            }
            if (num.intValue() == 5) {
                return Constants.PHONE_BRAND;
            }
            if (num.intValue() == 8) {
                return "shoot_position";
            }
            return "";
        }
        return "";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(EventMapBuilder builder, String type, TagBean bean) {
        ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct;
        ProductTagInteractionStickerStruct productTagInteractionStickerStruct;
        BrandTagInteractionStickerStruct brandTagInteractionStickerStruct;
        UserTagInteractionStickerStruct userTagInteractionStickerStruct;
        PoiTagInteractionStickerStruct poiTagInteractionStickerStruct;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(bean, "bean");
        String str = null;
        switch (type.hashCode()) {
            case -1349088399:
                if (type.equals("custom")) {
                    TagInteractionStickerStruct tagInteractStruct = bean.getTagInteractStruct();
                    if (tagInteractStruct != null) {
                        str = tagInteractStruct.title;
                    }
                    builder.appendParam("tag_id", str);
                    break;
                }
                break;
            case 111178:
                if (type.equals("poi")) {
                    TagInteractionStickerStruct tagInteractStruct2 = bean.getTagInteractStruct();
                    if (tagInteractStruct2 != null && (poiTagInteractionStickerStruct = tagInteractStruct2.poiTag) != null) {
                        str = poiTagInteractionStickerStruct.poiId;
                    }
                    builder.appendParam("tag_id", str);
                    break;
                }
                break;
            case 3599307:
                if (type.equals("user")) {
                    TagInteractionStickerStruct tagInteractStruct3 = bean.getTagInteractStruct();
                    if (tagInteractStruct3 != null && (userTagInteractionStickerStruct = tagInteractStruct3.userTag) != null) {
                        str = userTagInteractionStickerStruct.userId;
                    }
                    builder.appendParam("tag_id", str);
                    break;
                }
                break;
            case 93997959:
                if (type.equals(Constants.PHONE_BRAND)) {
                    TagInteractionStickerStruct tagInteractStruct4 = bean.getTagInteractStruct();
                    if (tagInteractStruct4 != null && (brandTagInteractionStickerStruct = tagInteractStruct4.brandTag) != null) {
                        str = brandTagInteractionStickerStruct.brandId;
                    }
                    builder.appendParam("tag_id", str);
                    break;
                }
                break;
            case 98539350:
                if (type.equals("goods")) {
                    TagInteractionStickerStruct tagInteractStruct5 = bean.getTagInteractStruct();
                    if (tagInteractStruct5 != null && (productTagInteractionStickerStruct = tagInteractStruct5.productTag) != null) {
                        str = productTagInteractionStickerStruct.productId;
                    }
                    builder.appendParam("tag_id", str);
                    break;
                }
                break;
            case 608926025:
                if (type.equals("shoot_position")) {
                    TagInteractionStickerStruct tagInteractStruct6 = bean.getTagInteractStruct();
                    if (tagInteractStruct6 != null && (shootPositionTagInteractionStickerStruct = tagInteractStruct6.shootPositionTag) != null) {
                        str = shootPositionTagInteractionStickerStruct.shootPositionId;
                    }
                    builder.appendParam("tag_id", str);
                    builder.appendParam("qingyan_item_upload_source", "aweme_user_add");
                    break;
                }
                break;
        }
    }
}
