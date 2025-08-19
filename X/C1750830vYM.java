package X;

import android.os.Bundle;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.im.sdk.share.model.LocalVideoSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.NowPostInfo;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750830vYM {
    public static final int LIZ;

    static {
        AhaUtil.Companion.getClass();
        LIZ = C1865690yXc.LIZ(168.0f);
    }

    public static SharePackage LIZ(C1401530mSy params) {
        ImageUrlStruct imageUrlStruct;
        List<String> list;
        String str;
        int i;
        int i2;
        NowPostInfo nowPostInfo;
        ImageUrlStruct imageUrlStruct2;
        int iIntValue;
        int iIntValue2;
        UrlModel cover;
        Integer height;
        UrlModel cover2;
        Integer width;
        String str2;
        Intrinsics.checkNotNullParameter(params, "params");
        int i3 = params.LIZIZ;
        UrlModel cover3 = null;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3 || (str2 = params.LIZJ) == null) {
                        return null;
                    }
                    SharePackage.Builder builder = new SharePackage.Builder();
                    builder.itemType("story_video");
                    builder.LIZJ("enter_method", "");
                    builder.LIZJ("enter_from", params.LJ);
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    builder.LIZJ("process_id", string);
                    builder.LIZLLL("key_no_read_external_storage", true);
                    Bundle bundle = builder.LJIIJ;
                    UrlModel urlModel = new UrlModel();
                    urlModel.setUri(str2);
                    bundle.putSerializable("video_cover", urlModel);
                    if (Intrinsics.areEqual("close_friends_moment_share", params.LJ)) {
                        builder.LJIIJ.putSerializable("biz_report_params", new HashMap(params.LJFF));
                    }
                    return new LocalVideoSharePackage(builder);
                }
                final String strSubstring = params.LIZJ;
                if (strSubstring == null) {
                    return null;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(strSubstring, "file://", false, 2, null)) {
                    strSubstring = strSubstring.substring(7);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else if (!StringsKt__StringsJVMKt.startsWith$default(strSubstring, "/", false, 2, null)) {
                    return null;
                }
                SharePackage.Builder builder2 = new SharePackage.Builder(strSubstring) { // from class: X.0vYP
                    {
                        Intrinsics.checkNotNullParameter(strSubstring, "imagePath");
                        itemType("pic");
                        this.LJIIJ.putBoolean("is_fast_show_tips", true);
                        Bundle bundle2 = this.LJIIJ;
                        UrlModel urlModel2 = new UrlModel();
                        urlModel2.setUri(strSubstring);
                        bundle2.putSerializable("video_cover", urlModel2);
                    }
                };
                String enterFrom = params.LJ;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                builder2.LIZJ("enter_from", enterFrom);
                builder2.LIZJ("enter_method", "");
                builder2.LJIIJ.putSerializable("biz_report_params", new HashMap(params.LJFF));
                builder2.LIZLLL("key_enable_fake_msg_opt", true);
                builder2.LIZLLL("key_no_read_external_storage", true);
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                builder2.LIZJ("process_id", string2);
                return new SharePackage(builder2);
            }
            Aweme aweme = params.LIZLLL;
            if (aweme == null) {
                return null;
            }
            SharePackage.Builder builder3 = new SharePackage.Builder();
            builder3.itemType("close_friend");
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            builder3.LIZJ("aid", aid);
            builder3.LIZJ("enter_method", "");
            builder3.LIZJ("enter_from", params.LJ);
            String string3 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            builder3.LIZJ("process_id", string3);
            String authorUid = aweme.getAuthorUid();
            Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
            builder3.LIZJ("user_id", authorUid);
            String secAuthorUid = aweme.getSecAuthorUid();
            Intrinsics.checkNotNullExpressionValue(secAuthorUid, "getSecAuthorUid(...)");
            builder3.LIZJ("sec_user_id", secAuthorUid);
            Bundle bundle2 = builder3.LJIIJ;
            bundle2.putInt("moment_aweme_type", 10801);
            bundle2.putSerializable("close_friend_extra", new HashMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cf_item_type", String.valueOf(aweme.cfItemType)))));
            Video video = aweme.getVideo();
            if (video != null) {
                cover3 = video.getCover();
            }
            bundle2.putSerializable("video_cover", cover3);
            Video video2 = aweme.getVideo();
            if (video2 != null && (cover2 = video2.getCover()) != null && (width = cover2.getWidth()) != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = LIZ;
            }
            bundle2.putInt("aweme_width", iIntValue);
            Video video3 = aweme.getVideo();
            if (video3 != null && (cover = video3.getCover()) != null && (height = cover.getHeight()) != null) {
                iIntValue2 = height.intValue();
            } else {
                iIntValue2 = LIZ;
            }
            bundle2.putInt("aweme_height", iIntValue2);
            bundle2.putSerializable("biz_report_params", new HashMap(params.LJFF));
            return new SharePackage(builder3);
        }
        Aweme aweme2 = params.LIZLLL;
        if (aweme2 == null) {
            return null;
        }
        SharePackage.Builder builder4 = new SharePackage.Builder();
        builder4.itemType("close_friend");
        String aid2 = aweme2.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        builder4.LIZJ("aid", aid2);
        String authorUid2 = aweme2.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid2, "getAuthorUid(...)");
        builder4.LIZJ("user_id", authorUid2);
        builder4.LIZJ("enter_method", "");
        builder4.LIZJ("enter_from", params.LJ);
        String string4 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        builder4.LIZJ("process_id", string4);
        String secAuthorUid2 = aweme2.getSecAuthorUid();
        Intrinsics.checkNotNullExpressionValue(secAuthorUid2, "getSecAuthorUid(...)");
        builder4.LIZJ("sec_user_id", secAuthorUid2);
        Bundle bundle3 = builder4.LJIIJ;
        List<ImageUrlStruct> list2 = aweme2.images;
        if (list2 != null) {
            imageUrlStruct = list2.get(0);
        } else {
            imageUrlStruct = null;
        }
        if (aweme2.nowPostType == 1 && (nowPostInfo = aweme2.nowPostInfo) != null && (imageUrlStruct2 = nowPostInfo.imageCompositeEnlargeFront) != null) {
            imageUrlStruct = imageUrlStruct2;
        }
        UrlModel urlModel2 = new UrlModel();
        if (imageUrlStruct != null) {
            list = imageUrlStruct.urlList;
        } else {
            list = null;
        }
        urlModel2.setUrlList(list);
        if (imageUrlStruct != null) {
            str = imageUrlStruct.uri;
        } else {
            str = null;
        }
        urlModel2.setUri(str);
        if (imageUrlStruct != null) {
            i = imageUrlStruct.height;
        } else {
            i = LIZ;
        }
        urlModel2.setHeight(Integer.valueOf(i));
        if (imageUrlStruct != null) {
            i2 = imageUrlStruct.width;
        } else {
            i2 = LIZ;
        }
        urlModel2.setWidth(Integer.valueOf(i2));
        bundle3.putSerializable("biz_report_params", new HashMap(params.LJFF));
        bundle3.putInt("moment_aweme_type", 10800);
        bundle3.putSerializable("video_cover", urlModel2);
        Integer width2 = urlModel2.getWidth();
        Intrinsics.checkNotNullExpressionValue(width2, "getWidth(...)");
        bundle3.putInt("aweme_width", width2.intValue());
        Integer height2 = urlModel2.getHeight();
        Intrinsics.checkNotNullExpressionValue(height2, "getHeight(...)");
        bundle3.putInt("aweme_height", height2.intValue());
        bundle3.putInt("now_post_type", aweme2.nowPostType);
        bundle3.putSerializable("close_friend_extra", new HashMap(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cf_item_type", String.valueOf(aweme2.cfItemType)))));
        return new SharePackage(builder4);
    }
}
