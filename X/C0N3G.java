package X;

import com.bytedance.android.shopping.mall.homepage.card.common.CommonData;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CommonColorStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$CusTextStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$LayoutStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$MaskStyle;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$Price;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$Product;
import com.bytedance.android.shopping.mall.homepage.card.common.CommonModel$User;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.card.live.LiveCardData;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardData;
import com.bytedance.android.shopping.mall.homepage.card.video.VideoCardModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3G, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3G {
    public static final VideoCardModel LIZ(VideoCardData videoCardData) {
        String str;
        String title;
        String typeText;
        String title2;
        String typeText2;
        String str2;
        String nickname;
        String id;
        String str3;
        String str4;
        String str5;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue2;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue3;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue4;
        Integer feedUIStyle;
        Integer feedUIStyle2;
        Integer feedUIStyle3;
        Integer feedUIStyle4;
        String colorFrom;
        String colorTo;
        CommonData.ElementStyle.LayoutStyle coinIconLayout;
        Double right;
        CommonData.ElementStyle.LayoutStyle coinIconLayout2;
        Double height;
        CommonData.ElementStyle.LayoutStyle coinIconLayout3;
        Double width;
        CommonData.ElementStyle.CusTextStyle coinStyle;
        CommonData.ElementStyle.CusTextStyle coinStyle2;
        CommonData.ElementStyle.CusTextStyle coinStyle3;
        CommonData.ElementStyle.CusTextStyle coinStyle4;
        CommonData.ElementStyle.CusTextStyle coinStyle5;
        CommonData.ElementStyle.LayoutStyle coinLayout;
        CommonData.ElementStyle.LayoutStyle coinLayout2;
        Double height2;
        CommonData.ElementStyle.LayoutStyle coinLayout3;
        Double top;
        CommonData.ElementStyle.LayoutStyle liveHeaderEnterIconLayout;
        Double height3;
        CommonData.ElementStyle.LayoutStyle liveHeaderEnterIconLayout2;
        Double width2;
        CommonData.ElementStyle.CusTextStyle liveHeaderStateStyle;
        CommonData.ElementStyle.CommonColorStyle viewStyle;
        CommonData.ElementStyle.CommonColorStyle viewStyle2;
        CommonData.ElementStyle.CommonColorStyle hotIconStyle;
        CommonData.ElementStyle.CommonColorStyle hotIconStyle2;
        CommonData.ElementStyle.MaskStyle maskStyle;
        CommonData.ElementStyle.MaskStyle maskStyle2;
        CommonData.ElementStyle.MaskStyle maskStyle3;
        Double height4;
        CommonData.ElementStyle.CusTextStyle videoTitleStyle;
        CommonData.ElementStyle.CusTextStyle videoTitleStyle2;
        CommonData.ElementStyle.LayoutStyle videoTitleLayout;
        Double height5;
        CommonData.ElementStyle.LayoutStyle videoTitleLayout2;
        Double right2;
        CommonData.ElementStyle.LayoutStyle videoTitleLayout3;
        Double bottom;
        CommonData.ElementStyle.LayoutStyle videoTitleLayout4;
        Double left;
        CommonData.ElementStyle.LayoutStyle logoLayout;
        Double height6;
        CommonData.ElementStyle.LayoutStyle logoLayout2;
        Double width3;
        CommonData.ElementStyle.LayoutStyle logoLayout3;
        Double left2;
        CommonData.ElementStyle.LayoutStyle logoLayout4;
        Double top2;
        CommonData.ElementStyle.CusTextStyle userTextStyle;
        CommonData.ElementStyle.CusTextStyle userTextStyle2;
        CommonData.ElementStyle.CusTextStyle userTextStyle3;
        CommonData.ElementStyle.LayoutStyle avatarLayout;
        Double height7;
        CommonData.ElementStyle.LayoutStyle avatarLayout2;
        Double width4;
        CommonData.ElementStyle.LayoutStyle avatarLayout3;
        Double right3;
        CommonData.ElementStyle.LayoutStyle infoLayout;
        Double bottom2;
        CommonData.ElementStyle.LayoutStyle infoLayout2;
        Double right4;
        CommonData.ElementStyle.LayoutStyle infoLayout3;
        Double left3;
        CommonData.ElementStyle.LayoutStyle infoLayout4;
        Double top3;
        LiveCardData.TTFavoriteLiveCardABParam ttABParam;
        Integer coinLabelStyle;
        Boolean uiCompact;
        Boolean hideVideoDesc;
        Boolean hideVideoTime;
        Boolean newPadding;
        Integer feedUIStyle5;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue5;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue6;
        Integer feedUIStyle6;
        Integer feedUIStyle7;
        Integer feedUIStyle8;
        String desc;
        VideoCardData.Video.Addr addr;
        Integer height8;
        VideoCardData.Video.Addr addr2;
        Integer width5;
        VideoCardData.Video.AddrH265 addrH265;
        List<String> urlList;
        VideoCardData.Video.Addr addr3;
        List<String> urlList2;
        VideoCardData.Video.Cover cover;
        List<String> urlList3;
        Integer seconds;
        CommonData.User.Avatar avatar;
        List<String> urlList4;
        CommonData.Product.Price price;
        Integer minPrice;
        CommonData.Product.Price price2;
        Integer sales;
        CommonData.Product.Price price3;
        CommonData.Product.Price price4;
        Integer maxPrice;
        CommonData.Product.Price price5;
        Integer minPrice2;
        CommonData.UrlStruct cover2;
        List<String> urlList5;
        Intrinsics.checkNotNullParameter(videoCardData, "<this>");
        CommonData.Product product = videoCardData.getProduct();
        String str6 = "";
        if (product == null || (cover2 = product.getCover()) == null || (urlList5 = cover2.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList5, 0)) == null) {
            str = "";
        }
        CommonData.Product product2 = videoCardData.getProduct();
        if (product2 == null || (title = product2.getTitle()) == null) {
            title = "";
        }
        CommonData.Product product3 = videoCardData.getProduct();
        long jIntValue = (product3 == null || (price5 = product3.getPrice()) == null || (minPrice2 = price5.getMinPrice()) == null) ? 0 : minPrice2.intValue();
        CommonData.Product product4 = videoCardData.getProduct();
        Long lValueOf = Long.valueOf((product4 == null || (price4 = product4.getPrice()) == null || (maxPrice = price4.getMaxPrice()) == null) ? 0 : maxPrice.intValue());
        CommonData.Product product5 = videoCardData.getProduct();
        if (product5 == null || (price3 = product5.getPrice()) == null || (typeText = price3.getTypeText()) == null) {
            typeText = "";
        }
        CommonModel$Price commonModel$PriceLJIIZILJ = ToolsKt.LJIIZILJ(jIntValue, lValueOf, typeText);
        CommonData.Product product6 = videoCardData.getProduct();
        int iIntValue = (product6 == null || (sales = product6.getSales()) == null) ? 0 : sales.intValue();
        StringBuilder sb = StringBuilderCache.get();
        CommonData.Product product7 = videoCardData.getProduct();
        if (product7 == null || (title2 = product7.getTitle()) == null) {
            title2 = "";
        }
        sb.append(title2);
        sb.append(',');
        CommonData.Product product8 = videoCardData.getProduct();
        if (product8 == null || (price2 = product8.getPrice()) == null || (typeText2 = price2.getTypeText()) == null) {
            typeText2 = "";
        }
        sb.append(typeText2);
        sb.append(',');
        CommonData.Product product9 = videoCardData.getProduct();
        sb.append(((product9 == null || (price = product9.getPrice()) == null || (minPrice = price.getMinPrice()) == null) ? 0 : minPrice.intValue()) / 100);
        sb.append((char) 20803);
        CommonModel$Product commonModel$Product = new CommonModel$Product(str, title, commonModel$PriceLJIIZILJ, iIntValue, StringBuilderCache.release(sb), "", videoCardData.getMarketingData());
        VideoCardData.Companion.LiveHeader liveHeader = videoCardData.getLiveHeader();
        CommonData.User user = videoCardData.getUser();
        if (user == null || (avatar = user.getAvatar()) == null || (urlList4 = avatar.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList4, 0)) == null) {
            str2 = "";
        }
        CommonData.User user2 = videoCardData.getUser();
        if (user2 == null || (nickname = user2.getNickname()) == null) {
            nickname = "";
        }
        CommonModel$User commonModel$User = new CommonModel$User(str2, nickname);
        VideoCardData.Video video = videoCardData.getVideo();
        if (video == null || (id = video.getId()) == null) {
            id = "";
        }
        VideoCardData.Video video2 = videoCardData.getVideo();
        int iIntValue2 = (video2 == null || (seconds = video2.getSeconds()) == null) ? 0 : seconds.intValue();
        VideoCardData.Video video3 = videoCardData.getVideo();
        if (video3 == null || (cover = video3.getCover()) == null || (urlList3 = cover.getUrlList()) == null || (str3 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList3, 0)) == null) {
            str3 = "";
        }
        VideoCardData.Video video4 = videoCardData.getVideo();
        if (video4 == null || (addr3 = video4.getAddr()) == null || (urlList2 = addr3.getUrlList()) == null || (str4 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList2, 0)) == null) {
            str4 = "";
        }
        VideoCardData.Video video5 = videoCardData.getVideo();
        if (video5 == null || (addrH265 = video5.getAddrH265()) == null || (urlList = addrH265.getUrlList()) == null || (str5 = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null) {
            str5 = "";
        }
        VideoCardData.Video video6 = videoCardData.getVideo();
        int iIntValue3 = (video6 == null || (addr2 = video6.getAddr()) == null || (width5 = addr2.getWidth()) == null) ? 0 : width5.intValue();
        VideoCardData.Video video7 = videoCardData.getVideo();
        int iIntValue4 = (video7 == null || (addr = video7.getAddr()) == null || (height8 = addr.getHeight()) == null) ? 0 : height8.intValue();
        String accessibilityLabel = videoCardData.getAccessibilityLabel();
        if (accessibilityLabel == null) {
            accessibilityLabel = "";
        }
        VideoCardData.Video video8 = videoCardData.getVideo();
        if (video8 != null && (desc = video8.getDesc()) != null) {
            str6 = desc;
        }
        VideoCardModel.Video video9 = new VideoCardModel.Video(id, iIntValue2, str3, str4, str5, iIntValue3, iIntValue4, accessibilityLabel, str6);
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue7 = videoCardData.getFavoriteVideoCardABValue();
        boolean z = (favoriteVideoCardABValue7 != null && (feedUIStyle8 = favoriteVideoCardABValue7.getFeedUIStyle()) != null && feedUIStyle8.intValue() == 3) || !(((favoriteVideoCardABValue5 = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle7 = favoriteVideoCardABValue5.getFeedUIStyle()) == null || feedUIStyle7.intValue() != 5) && ((favoriteVideoCardABValue6 = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle6 = favoriteVideoCardABValue6.getFeedUIStyle()) == null || feedUIStyle6.intValue() != 6));
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue8 = videoCardData.getFavoriteVideoCardABValue();
        boolean z2 = ((favoriteVideoCardABValue8 == null || (feedUIStyle5 = favoriteVideoCardABValue8.getFeedUIStyle()) == null || feedUIStyle5.intValue() != 2) && ((favoriteVideoCardABValue = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle4 = favoriteVideoCardABValue.getFeedUIStyle()) == null || feedUIStyle4.intValue() != 3) && (((favoriteVideoCardABValue2 = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle3 = favoriteVideoCardABValue2.getFeedUIStyle()) == null || feedUIStyle3.intValue() != 4) && (((favoriteVideoCardABValue3 = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle2 = favoriteVideoCardABValue3.getFeedUIStyle()) == null || feedUIStyle2.intValue() != 5) && ((favoriteVideoCardABValue4 = videoCardData.getFavoriteVideoCardABValue()) == null || (feedUIStyle = favoriteVideoCardABValue4.getFeedUIStyle()) == null || feedUIStyle.intValue() != 6)))) ? false : true;
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues = videoCardData.getFavoriteVideoCardABValues();
        boolean zBooleanValue = (favoriteVideoCardABValues == null || (newPadding = favoriteVideoCardABValues.getNewPadding()) == null) ? false : newPadding.booleanValue();
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues2 = videoCardData.getFavoriteVideoCardABValues();
        boolean zBooleanValue2 = (favoriteVideoCardABValues2 == null || (hideVideoTime = favoriteVideoCardABValues2.getHideVideoTime()) == null) ? false : hideVideoTime.booleanValue();
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues3 = videoCardData.getFavoriteVideoCardABValues();
        boolean zBooleanValue3 = (favoriteVideoCardABValues3 == null || (hideVideoDesc = favoriteVideoCardABValues3.getHideVideoDesc()) == null) ? false : hideVideoDesc.booleanValue();
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues4 = videoCardData.getFavoriteVideoCardABValues();
        boolean zBooleanValue4 = (favoriteVideoCardABValues4 == null || (uiCompact = favoriteVideoCardABValues4.getUiCompact()) == null) ? false : uiCompact.booleanValue();
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues5 = videoCardData.getFavoriteVideoCardABValues();
        VideoCardModel.Experiment experiment = new VideoCardModel.Experiment(z, z2, zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, (favoriteVideoCardABValues5 == null || (coinLabelStyle = favoriteVideoCardABValues5.getCoinLabelStyle()) == null) ? 0 : coinLabelStyle.intValue());
        VideoCardData.FavoriteVideoCardABValues favoriteVideoCardABValues6 = videoCardData.getFavoriteVideoCardABValues();
        VideoCardModel.TTExperiment tTExperiment = new VideoCardModel.TTExperiment((favoriteVideoCardABValues6 == null || (ttABParam = favoriteVideoCardABValues6.getTtABParam()) == null) ? null : ttABParam.getTaskExpGroup());
        VideoCardData.FavoriteItemStyle itemStyle = videoCardData.getItemStyle();
        Boolean showJustNowUI = videoCardData.getShowJustNowUI();
        CommonData.WindVaneEventData windVaneData = videoCardData.getWindVaneData();
        CommonData.CoinData coinData = videoCardData.getCoinData();
        CommonData.ElementStyle elementStyle = videoCardData.getElementStyle();
        Integer numValueOf = (elementStyle == null || (infoLayout4 = elementStyle.getInfoLayout()) == null || (top3 = infoLayout4.getTop()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(top3));
        CommonData.ElementStyle elementStyle2 = videoCardData.getElementStyle();
        Integer numValueOf2 = (elementStyle2 == null || (infoLayout3 = elementStyle2.getInfoLayout()) == null || (left3 = infoLayout3.getLeft()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(left3));
        CommonData.ElementStyle elementStyle3 = videoCardData.getElementStyle();
        Integer numValueOf3 = (elementStyle3 == null || (infoLayout2 = elementStyle3.getInfoLayout()) == null || (right4 = infoLayout2.getRight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(right4));
        CommonData.ElementStyle elementStyle4 = videoCardData.getElementStyle();
        Integer fontSize = null;
        String colorDark = null;
        CommonModel$LayoutStyle commonModel$LayoutStyle = new CommonModel$LayoutStyle(numValueOf, (elementStyle4 == null || (infoLayout = elementStyle4.getInfoLayout()) == null || (bottom2 = infoLayout.getBottom()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(bottom2)), numValueOf2, numValueOf3, null, null, null);
        Integer numValueOf4 = null;
        Integer numValueOf5 = null;
        Integer numValueOf6 = null;
        CommonData.ElementStyle elementStyle5 = videoCardData.getElementStyle();
        Integer numValueOf7 = (elementStyle5 == null || (avatarLayout3 = elementStyle5.getAvatarLayout()) == null || (right3 = avatarLayout3.getRight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(right3));
        CommonData.ElementStyle elementStyle6 = videoCardData.getElementStyle();
        Integer numValueOf8 = (elementStyle6 == null || (avatarLayout2 = elementStyle6.getAvatarLayout()) == null || (width4 = avatarLayout2.getWidth()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(width4));
        CommonData.ElementStyle elementStyle7 = videoCardData.getElementStyle();
        String color = null;
        CommonModel$LayoutStyle commonModel$LayoutStyle2 = new CommonModel$LayoutStyle(null, null, null, numValueOf7, numValueOf8, (elementStyle7 == null || (avatarLayout = elementStyle7.getAvatarLayout()) == null || (height7 = avatarLayout.getHeight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(height7)), null);
        CommonData.ElementStyle elementStyle8 = videoCardData.getElementStyle();
        String color2 = (elementStyle8 == null || (userTextStyle3 = elementStyle8.getUserTextStyle()) == null) ? null : userTextStyle3.getColor();
        CommonData.ElementStyle elementStyle9 = videoCardData.getElementStyle();
        if (elementStyle9 != null && (userTextStyle2 = elementStyle9.getUserTextStyle()) != null) {
            fontSize = userTextStyle2.getFontSize();
        }
        CommonData.ElementStyle elementStyle10 = videoCardData.getElementStyle();
        if (elementStyle10 != null && (userTextStyle = elementStyle10.getUserTextStyle()) != null) {
            colorDark = userTextStyle.getColorDark();
        }
        CommonModel$CusTextStyle commonModel$CusTextStyle = new CommonModel$CusTextStyle(color2, fontSize, null, colorDark, null, null);
        CommonData.ElementStyle elementStyle11 = videoCardData.getElementStyle();
        if (elementStyle11 != null && (logoLayout4 = elementStyle11.getLogoLayout()) != null && (top2 = logoLayout4.getTop()) != null) {
            numValueOf4 = Integer.valueOf(C589700Mxp.LIZLLL(top2));
        }
        CommonData.ElementStyle elementStyle12 = videoCardData.getElementStyle();
        if (elementStyle12 != null && (logoLayout3 = elementStyle12.getLogoLayout()) != null && (left2 = logoLayout3.getLeft()) != null) {
            numValueOf6 = Integer.valueOf(C589700Mxp.LIZLLL(left2));
        }
        Integer numValueOf9 = null;
        CommonData.ElementStyle elementStyle13 = videoCardData.getElementStyle();
        Integer numValueOf10 = (elementStyle13 == null || (logoLayout2 = elementStyle13.getLogoLayout()) == null || (width3 = logoLayout2.getWidth()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(width3));
        CommonData.ElementStyle elementStyle14 = videoCardData.getElementStyle();
        CommonModel$LayoutStyle commonModel$LayoutStyle3 = new CommonModel$LayoutStyle(numValueOf4, null, numValueOf6, null, numValueOf10, (elementStyle14 == null || (logoLayout = elementStyle14.getLogoLayout()) == null || (height6 = logoLayout.getHeight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(height6)), null);
        CommonData.ElementStyle elementStyle15 = videoCardData.getElementStyle();
        Integer numValueOf11 = (elementStyle15 == null || (videoTitleLayout4 = elementStyle15.getVideoTitleLayout()) == null || (left = videoTitleLayout4.getLeft()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(left));
        CommonData.ElementStyle elementStyle16 = videoCardData.getElementStyle();
        if (elementStyle16 != null && (videoTitleLayout3 = elementStyle16.getVideoTitleLayout()) != null && (bottom = videoTitleLayout3.getBottom()) != null) {
            numValueOf5 = Integer.valueOf(C589700Mxp.LIZLLL(bottom));
        }
        CommonData.ElementStyle elementStyle17 = videoCardData.getElementStyle();
        if (elementStyle17 != null && (videoTitleLayout2 = elementStyle17.getVideoTitleLayout()) != null && (right2 = videoTitleLayout2.getRight()) != null) {
            numValueOf9 = Integer.valueOf(C589700Mxp.LIZLLL(right2));
        }
        CommonData.ElementStyle elementStyle18 = videoCardData.getElementStyle();
        String color3 = null;
        Integer numValueOf12 = null;
        CommonModel$LayoutStyle commonModel$LayoutStyle4 = new CommonModel$LayoutStyle(null, numValueOf5, numValueOf11, numValueOf9, null, (elementStyle18 == null || (videoTitleLayout = elementStyle18.getVideoTitleLayout()) == null || (height5 = videoTitleLayout.getHeight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(height5)), null);
        CommonData.ElementStyle elementStyle19 = videoCardData.getElementStyle();
        String color4 = (elementStyle19 == null || (videoTitleStyle2 = elementStyle19.getVideoTitleStyle()) == null) ? null : videoTitleStyle2.getColor();
        CommonData.ElementStyle elementStyle20 = videoCardData.getElementStyle();
        Integer fontWeight = null;
        Integer numValueOf13 = null;
        Integer numValueOf14 = null;
        String backgroundColorTo = null;
        CommonModel$CusTextStyle commonModel$CusTextStyle2 = new CommonModel$CusTextStyle(color4, (elementStyle20 == null || (videoTitleStyle = elementStyle20.getVideoTitleStyle()) == null) ? null : videoTitleStyle.getFontSize(), null, null, null, null);
        CommonData.ElementStyle elementStyle21 = videoCardData.getElementStyle();
        Integer numValueOf15 = (elementStyle21 == null || (maskStyle3 = elementStyle21.getMaskStyle()) == null || (height4 = maskStyle3.getHeight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(height4));
        CommonData.ElementStyle elementStyle22 = videoCardData.getElementStyle();
        if (elementStyle22 == null || (maskStyle2 = elementStyle22.getMaskStyle()) == null || (colorFrom = maskStyle2.getColorFrom()) == null) {
            colorFrom = "#00000000";
        }
        CommonData.ElementStyle elementStyle23 = videoCardData.getElementStyle();
        if (elementStyle23 == null || (maskStyle = elementStyle23.getMaskStyle()) == null || (colorTo = maskStyle.getColorTo()) == null) {
            colorTo = "#56000000";
        }
        CommonModel$MaskStyle commonModel$MaskStyle = new CommonModel$MaskStyle(numValueOf15, colorFrom, colorTo);
        CommonData.ElementStyle elementStyle24 = videoCardData.getElementStyle();
        if (elementStyle24 != null && (hotIconStyle2 = elementStyle24.getHotIconStyle()) != null) {
            color3 = hotIconStyle2.getColor();
        }
        CommonData.ElementStyle elementStyle25 = videoCardData.getElementStyle();
        CommonModel$CommonColorStyle commonModel$CommonColorStyle = new CommonModel$CommonColorStyle(color3, (elementStyle25 == null || (hotIconStyle = elementStyle25.getHotIconStyle()) == null) ? null : hotIconStyle.getColorDark(), null);
        CommonData.ElementStyle elementStyle26 = videoCardData.getElementStyle();
        if (elementStyle26 != null && (viewStyle2 = elementStyle26.getViewStyle()) != null) {
            color = viewStyle2.getColor();
        }
        CommonData.ElementStyle elementStyle27 = videoCardData.getElementStyle();
        String color5 = null;
        CommonModel$CommonColorStyle commonModel$CommonColorStyle2 = new CommonModel$CommonColorStyle(color, (elementStyle27 == null || (viewStyle = elementStyle27.getViewStyle()) == null) ? null : viewStyle.getColorDark(), null);
        CommonData.ElementStyle elementStyle28 = videoCardData.getElementStyle();
        boolean darkModeEnable = elementStyle28 != null ? elementStyle28.getDarkModeEnable() : false;
        CommonData.ElementStyle elementStyle29 = videoCardData.getElementStyle();
        Double height9 = elementStyle29 != null ? elementStyle29.getHeight() : null;
        VideoCardData.FavoriteVideoCardABValue favoriteVideoCardABValue9 = videoCardData.getFavoriteVideoCardABValue();
        Float feedCardScale = favoriteVideoCardABValue9 != null ? favoriteVideoCardABValue9.getFeedCardScale() : null;
        Integer numValueOf16 = null;
        CommonData.ElementStyle elementStyle30 = videoCardData.getElementStyle();
        Integer numValueOf17 = null;
        Integer numValueOf18 = null;
        CommonModel$CusTextStyle commonModel$CusTextStyle3 = new CommonModel$CusTextStyle(null, (elementStyle30 == null || (liveHeaderStateStyle = elementStyle30.getLiveHeaderStateStyle()) == null) ? null : liveHeaderStateStyle.getFontSize(), null, null, null, null);
        Integer fontSize2 = null;
        CommonData.ElementStyle elementStyle31 = videoCardData.getElementStyle();
        if (elementStyle31 != null && (liveHeaderEnterIconLayout2 = elementStyle31.getLiveHeaderEnterIconLayout()) != null && (width2 = liveHeaderEnterIconLayout2.getWidth()) != null) {
            numValueOf13 = Integer.valueOf(C589700Mxp.LIZLLL(width2));
        }
        CommonData.ElementStyle elementStyle32 = videoCardData.getElementStyle();
        if (elementStyle32 != null && (liveHeaderEnterIconLayout = elementStyle32.getLiveHeaderEnterIconLayout()) != null && (height3 = liveHeaderEnterIconLayout.getHeight()) != null) {
            numValueOf14 = Integer.valueOf(C589700Mxp.LIZLLL(height3));
        }
        CommonModel$LayoutStyle commonModel$LayoutStyle5 = new CommonModel$LayoutStyle(null, null, null, null, numValueOf13, numValueOf14, null);
        CommonData.ElementStyle elementStyle33 = videoCardData.getElementStyle();
        if (elementStyle33 != null && (coinLayout3 = elementStyle33.getCoinLayout()) != null && (top = coinLayout3.getTop()) != null) {
            numValueOf16 = Integer.valueOf(C589700Mxp.LIZLLL(top));
        }
        CommonData.ElementStyle elementStyle34 = videoCardData.getElementStyle();
        if (elementStyle34 != null && (coinLayout2 = elementStyle34.getCoinLayout()) != null && (height2 = coinLayout2.getHeight()) != null) {
            numValueOf18 = Integer.valueOf(C589700Mxp.LIZLLL(height2));
        }
        CommonData.ElementStyle elementStyle35 = videoCardData.getElementStyle();
        CommonModel$LayoutStyle commonModel$LayoutStyle6 = new CommonModel$LayoutStyle(numValueOf16, null, null, null, null, numValueOf18, (elementStyle35 == null || (coinLayout = elementStyle35.getCoinLayout()) == null) ? null : coinLayout.getRadius());
        CommonData.ElementStyle elementStyle36 = videoCardData.getElementStyle();
        if (elementStyle36 != null && (coinStyle5 = elementStyle36.getCoinStyle()) != null) {
            color5 = coinStyle5.getColor();
        }
        CommonData.ElementStyle elementStyle37 = videoCardData.getElementStyle();
        if (elementStyle37 != null && (coinStyle4 = elementStyle37.getCoinStyle()) != null) {
            fontSize2 = coinStyle4.getFontSize();
        }
        CommonData.ElementStyle elementStyle38 = videoCardData.getElementStyle();
        if (elementStyle38 != null && (coinStyle3 = elementStyle38.getCoinStyle()) != null) {
            fontWeight = coinStyle3.getFontWeight();
        }
        CommonData.ElementStyle elementStyle39 = videoCardData.getElementStyle();
        String backgroundColor = (elementStyle39 == null || (coinStyle2 = elementStyle39.getCoinStyle()) == null) ? null : coinStyle2.getBackgroundColor();
        CommonData.ElementStyle elementStyle40 = videoCardData.getElementStyle();
        if (elementStyle40 != null && (coinStyle = elementStyle40.getCoinStyle()) != null) {
            backgroundColorTo = coinStyle.getBackgroundColorTo();
        }
        CommonModel$CusTextStyle commonModel$CusTextStyle4 = new CommonModel$CusTextStyle(color5, fontSize2, fontWeight, null, backgroundColor, backgroundColorTo);
        CommonData.ElementStyle elementStyle41 = videoCardData.getElementStyle();
        if (elementStyle41 != null && (coinIconLayout3 = elementStyle41.getCoinIconLayout()) != null && (width = coinIconLayout3.getWidth()) != null) {
            numValueOf12 = Integer.valueOf(C589700Mxp.LIZLLL(width));
        }
        CommonData.ElementStyle elementStyle42 = videoCardData.getElementStyle();
        Integer numValueOf19 = (elementStyle42 == null || (coinIconLayout2 = elementStyle42.getCoinIconLayout()) == null || (height = coinIconLayout2.getHeight()) == null) ? null : Integer.valueOf(C589700Mxp.LIZLLL(height));
        CommonData.ElementStyle elementStyle43 = videoCardData.getElementStyle();
        if (elementStyle43 != null && (coinIconLayout = elementStyle43.getCoinIconLayout()) != null && (right = coinIconLayout.getRight()) != null) {
            numValueOf17 = Integer.valueOf(C589700Mxp.LIZLLL(right));
        }
        return new VideoCardModel(commonModel$Product, commonModel$User, video9, liveHeader, experiment, itemStyle, showJustNowUI, windVaneData, coinData, new VideoCardModel.ElementStyle(commonModel$LayoutStyle, commonModel$LayoutStyle2, commonModel$CusTextStyle, commonModel$LayoutStyle3, commonModel$LayoutStyle4, commonModel$CusTextStyle2, commonModel$MaskStyle, commonModel$CommonColorStyle, commonModel$CommonColorStyle2, darkModeEnable, height9, feedCardScale, commonModel$CusTextStyle3, commonModel$LayoutStyle5, commonModel$LayoutStyle6, commonModel$CusTextStyle4, new CommonModel$LayoutStyle(null, null, null, numValueOf17, numValueOf12, numValueOf19, null)), tTExperiment);
    }
}
