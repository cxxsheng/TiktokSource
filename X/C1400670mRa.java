package X;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post.IMomentPost;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400670mRa extends FakeMomentAweme implements InterfaceC1400690mRc, InterfaceC1400710mRe, InterfaceC1400720mRf, InterfaceC1402750mUw {
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC1400590mRS
    public final int getHeight() {
        return 1440;
    }

    @Override // X.InterfaceC1400590mRS
    public final int getWidth() {
        return 1080;
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LIZJ() {
        return C1400580mRR.LIZIZ(this);
    }

    @Override // X.InterfaceC1400690mRc
    public final Aweme LJII() {
        return LJJIFFI();
    }

    @Override // X.InterfaceC1400690mRc
    public final String LJIIJJI() {
        return C1400680mRb.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final String LJJ() {
        String str = this.LIZJ;
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("moment_tutorial_");
            sb.append(this.LIZLLL);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // X.InterfaceC1402750mUw
    public final String LJIIZILJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId");
        sb.append(LJJIFFI().getAid());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    @Override // X.InterfaceC1400710mRe
    public final Uri LJIJI(IMomentPost.SCENE scene) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1400730mRg c1400730mRgLIZ = C1401140mSL.LIZ(this.LIZLLL);
        if (c1400730mRgLIZ == null || (strLIZLLL = c1400730mRgLIZ.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        Uri uri = Uri.parse(strLIZLLL);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.FakeMomentAweme
    public final void LJJI(Aweme aweme) {
        List<String> list;
        int iValueOf;
        int iValueOf2;
        String strLJII;
        ImageUrlStruct imageUrlStruct;
        ImageUrlStruct imageUrlStruct2;
        ImageUrlStruct imageUrlStruct3;
        String strLIZJ;
        List<String> listLIZ;
        String strLIZIZ;
        C0AD0 c0ad0LIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        User user = new User();
        C1400730mRg c1400730mRgLIZ = C1401140mSL.LIZ(this.LIZLLL);
        String str = null;
        if (c1400730mRgLIZ != null) {
            C266150AOk c266150AOkLIZ = c1400730mRgLIZ.LIZ();
            if (c266150AOkLIZ != null) {
                strLIZJ = c266150AOkLIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            user.setUid(strLIZJ);
            UrlModel urlModel = new UrlModel();
            C266150AOk c266150AOkLIZ2 = c1400730mRgLIZ.LIZ();
            if (c266150AOkLIZ2 != null && (c0ad0LIZ = c266150AOkLIZ2.LIZ()) != null) {
                listLIZ = c0ad0LIZ.LIZ();
            } else {
                listLIZ = null;
            }
            urlModel.setUrlList(listLIZ);
            user.setAvatarThumb(urlModel);
            C266150AOk c266150AOkLIZ3 = c1400730mRgLIZ.LIZ();
            if (c266150AOkLIZ3 != null) {
                strLIZIZ = c266150AOkLIZ3.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            user.setNickname(strLIZIZ);
        }
        aweme.setAuthor(user);
        ArrayList arrayList = new ArrayList();
        ImageUrlStruct imageUrlStruct4 = new ImageUrlStruct();
        ArrayList arrayList2 = new ArrayList();
        String string = LJIJI(IMomentPost.SCENE.HIGH_RES).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        arrayList2.add(string);
        imageUrlStruct4.urlList = arrayList2;
        imageUrlStruct4.width = 1080;
        imageUrlStruct4.height = 1440;
        arrayList.add(imageUrlStruct4);
        aweme.images = arrayList;
        UrlModel urlModel2 = new UrlModel();
        List<ImageUrlStruct> list2 = aweme.images;
        if (list2 != null && (imageUrlStruct3 = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
            list = imageUrlStruct3.urlList;
        } else {
            list = null;
        }
        urlModel2.setUrlList(list);
        List<ImageUrlStruct> list3 = aweme.images;
        if (list3 != null && (imageUrlStruct2 = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
            iValueOf = Integer.valueOf(imageUrlStruct2.width);
        } else {
            iValueOf = 0;
        }
        urlModel2.setWidth(iValueOf);
        List<ImageUrlStruct> list4 = aweme.images;
        if (list4 != null && (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) != null) {
            iValueOf2 = Integer.valueOf(imageUrlStruct.height);
        } else {
            iValueOf2 = 0;
        }
        urlModel2.setHeight(iValueOf2);
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setCodecType(0);
        String[] strArr = new String[1];
        C1400730mRg c1400730mRgLIZ2 = C1401140mSL.LIZ(this.LIZLLL);
        if (c1400730mRgLIZ2 != null) {
            strLJII = c1400730mRgLIZ2.LJII();
        } else {
            strLJII = null;
        }
        strArr[0] = strLJII;
        videoUrlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strArr));
        videoUrlModel.setSourceId(videoUrlModel.getAid());
        videoUrlModel.setUrlKey(videoUrlModel.getAid());
        List<String> urlList = videoUrlModel.getUrlList();
        if (urlList != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        videoUrlModel.setUri(str);
        videoUrlModel.setWidth(urlModel2.getWidth());
        videoUrlModel.setHeight(urlModel2.getHeight());
        video.setCover(urlModel2);
        video.setOriginCover(urlModel2);
        video.setPlayAddr(videoUrlModel);
        aweme.setVideo(video);
    }

    @Override // X.InterfaceC1400590mRS
    public final InterfaceC1400570mRQ LJIILLIIL(int i, int i2) {
        return C1400580mRR.LIZ(i, i2);
    }

    public C1400670mRa(String str, String str2, String str3) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
    }
}
