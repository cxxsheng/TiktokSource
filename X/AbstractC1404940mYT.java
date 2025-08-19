package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1404940mYT extends FakeMomentAweme {
    public abstract void LJJII(Aweme aweme, IMomentPublishModel iMomentPublishModel);

    public abstract String LJJIII();

    public abstract IMomentPublishModel getPublishModel();

    public final Aweme LJII() {
        return LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final String LJJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJJIII());
        sb.append(getPublishModel().getPublishId());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final void LJJI(Aweme aweme) {
        long j;
        int iIntValue;
        int iIntValue2;
        List<String> list;
        int iValueOf;
        int iValueOf2;
        ImageUrlStruct imageUrlStruct;
        ImageUrlStruct imageUrlStruct2;
        ImageUrlStruct imageUrlStruct3;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        IMomentPublishModel publishModel = getPublishModel();
        String filePath = publishModel.getFilePath();
        String str = "";
        if (filePath == null) {
            filePath = "";
        }
        aweme.cfItemType = 0;
        aweme.setAuthor(AccountProxyService.userService().getCurUser());
        aweme.setCreateTime(publishModel.getUpdateTime());
        aweme.putOtherParams("is_moment_draft", Boolean.TRUE);
        aweme.putOtherParams("moment_draft_state", publishModel.getState());
        aweme.putOtherParams("publish_id", publishModel.getPublishId());
        AwemeStatus awemeStatus = new AwemeStatus();
        aweme.setStatus(awemeStatus);
        int permissionType = publishModel.getPermissionType();
        if (permissionType != 2) {
            if (permissionType != 3) {
                if (permissionType != 4) {
                    if (permissionType == 5) {
                        awemeStatus.setCloseFriends(true);
                    }
                } else {
                    awemeStatus.setPartSee(true);
                }
            } else {
                awemeStatus.setPrivateStatus(3);
            }
        } else {
            awemeStatus.setPrivateStatus(2);
        }
        if (Intrinsics.areEqual(publishModel.getSourceType(), "upload")) {
            j = 0;
        } else {
            j = 1;
        }
        aweme.original = j;
        aweme.nowPostType = 0;
        ArrayList arrayList = new ArrayList();
        ImageUrlStruct imageUrlStruct4 = new ImageUrlStruct();
        ArrayList arrayList2 = new ArrayList();
        String string = Uri.fromFile(new File(filePath)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        arrayList2.add(string);
        imageUrlStruct4.urlList = arrayList2;
        Integer canvasWidth = publishModel.getCanvasWidth();
        if (canvasWidth != null) {
            iIntValue = canvasWidth.intValue();
        } else {
            iIntValue = 0;
        }
        imageUrlStruct4.width = iIntValue;
        Integer canvasHeight = publishModel.getCanvasHeight();
        if (canvasHeight != null) {
            iIntValue2 = canvasHeight.intValue();
        } else {
            iIntValue2 = 0;
        }
        imageUrlStruct4.height = iIntValue2;
        arrayList.add(imageUrlStruct4);
        aweme.images = arrayList;
        UrlModel urlModel = new UrlModel();
        List<ImageUrlStruct> list2 = aweme.images;
        String str2 = null;
        if (list2 != null && (imageUrlStruct3 = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            list = imageUrlStruct3.urlList;
        } else {
            list = null;
        }
        urlModel.setUrlList(list);
        List<ImageUrlStruct> list3 = aweme.images;
        if (list3 != null && (imageUrlStruct2 = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
            iValueOf = Integer.valueOf(imageUrlStruct2.width);
        } else {
            iValueOf = 0;
        }
        urlModel.setWidth(iValueOf);
        List<ImageUrlStruct> list4 = aweme.images;
        if (list4 != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
            iValueOf2 = Integer.valueOf(imageUrlStruct.height);
        } else {
            iValueOf2 = 0;
        }
        urlModel.setHeight(iValueOf2);
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setCodecType(0);
        String[] strArr = new String[1];
        String filePath2 = publishModel.getFilePath();
        if (filePath2 != null) {
            str = filePath2;
        }
        strArr[0] = str;
        videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
        videoUrlModel.setSourceId(publishModel.getPublishId());
        videoUrlModel.setUrlKey(publishModel.getPublishId());
        List<String> urlList = videoUrlModel.getUrlList();
        if (urlList != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        videoUrlModel.setUri(str2);
        videoUrlModel.setWidth(urlModel.getWidth());
        videoUrlModel.setHeight(urlModel.getHeight());
        video.setCover(urlModel);
        video.setOriginCover(urlModel);
        video.setPlayAddr(videoUrlModel);
        aweme.setVideo(video);
        LJJII(aweme, publishModel);
        AwemeService.LJIJI().LLIIIZ(aweme);
    }
}
