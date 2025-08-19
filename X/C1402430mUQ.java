package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentV2Settings;
import com.ss.android.ugc.aweme.closefriends.moment.api.VisitorListForVideo;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.model.aweme.MomentPostImpByAweme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.io.File;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@Deprecated(message = "use momentAweme 替代")
/* renamed from: X.0mUQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1402430mUQ {
    public static final /* synthetic */ int LIZLLL = 0;
    public Aweme LIZ;
    public VisitorListForVideo LIZIZ;
    public IMomentPublishModel LIZJ;

    public final boolean LJIIJJI() {
        Aweme aweme = this.LIZ;
        if (aweme == null || aweme.cfItemType != 8) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL() {
        IMomentPublishModel iMomentPublishModel = this.LIZJ;
        if (iMomentPublishModel != null) {
            return iMomentPublishModel.isIdleOrFailed();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r1 = this;
            boolean r0 = r1.LJIIIIZZ()
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel r0 = r1.LIZJ
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getPublishId()
        Le:
            if (r0 != 0) goto L12
        L10:
            java.lang.String r0 = ""
        L12:
            return r0
        L13:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LIZ
            if (r0 == 0) goto L10
            java.lang.String r0 = r0.getAid()
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402430mUQ.LIZJ():java.lang.String");
    }

    @Deprecated(message = "由于聚合页未重构临时用这个方法获取新架构力的TransitionName")
    public final String LIZLLL() {
        Aweme aweme = this.LIZ;
        IMomentPublishModel iMomentPublishModel = this.LIZJ;
        if (aweme != null) {
            return new MomentPostImpByAweme(null, aweme).LJIIZILJ();
        }
        if (iMomentPublishModel == null) {
            return null;
        }
        return new C1G2B(iMomentPublishModel).LJIIZILJ();
    }

    public final String LJ() {
        String momentType;
        if (LJIIIIZZ()) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel == null || (momentType = iMomentPublishModel.getMomentType()) == null) {
                return "";
            }
            return momentType;
        }
        String strLJI = C21629519e6.LJI(this.LIZ);
        Intrinsics.checkNotNull(strLJI);
        return strLJI;
    }

    public final String LJFF() {
        RelationDynamicLabel relationLabel;
        String labelInfo;
        Aweme aweme = this.LIZ;
        if (aweme == null || (relationLabel = aweme.getRelationLabel()) == null || (labelInfo = relationLabel.getLabelInfo()) == null) {
            return "";
        }
        return labelInfo;
    }

    public final boolean LJII() {
        Aweme aweme;
        if (MomentV2Settings.LIZ() || (aweme = this.LIZ) == null || aweme.nowPostType != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJIIJ() {
        String sourceType;
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel != null) {
                sourceType = iMomentPublishModel.getSourceType();
            } else {
                sourceType = null;
            }
            return Intrinsics.areEqual(sourceType, "voice");
        }
        if (aweme.cfItemType == 9) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        String sourceType;
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel != null) {
                sourceType = iMomentPublishModel.getSourceType();
            } else {
                sourceType = null;
            }
            return Intrinsics.areEqual(sourceType, "notes");
        }
        if (aweme.cfItemType == 7) {
            return true;
        }
        return false;
    }

    public final String LJIILL() {
        if (LJIIIIZZ()) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel == null) {
                return null;
            }
            return iMomentPublishModel.getPublishId();
        }
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            return null;
        }
        return aweme.getAid();
    }

    public final boolean LJIIIIZZ() {
        String filePath;
        String filePath2;
        IMomentPublishModel iMomentPublishModel = this.LIZJ;
        if (iMomentPublishModel != null) {
            filePath = iMomentPublishModel.getFilePath();
        } else {
            filePath = null;
        }
        if (filePath == null || StringsKt__StringsKt.isBlank(filePath)) {
            return false;
        }
        IMomentPublishModel iMomentPublishModel2 = this.LIZJ;
        if (iMomentPublishModel2 == null || (filePath2 = iMomentPublishModel2.getFilePath()) == null) {
            filePath2 = "";
        }
        return new File(filePath2).exists();
    }

    public final boolean LJIIIZ() {
        String uid;
        User author;
        if (this.LIZJ == null) {
            Aweme aweme = this.LIZ;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean LJIILJJIL() {
        String sourceType;
        if (LJIIIIZZ()) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel != null && iMomentPublishModel.getVideoType() == 0) {
                IMomentPublishModel iMomentPublishModel2 = this.LIZJ;
                if (iMomentPublishModel2 != null) {
                    sourceType = iMomentPublishModel2.getSourceType();
                } else {
                    sourceType = null;
                }
                if (!Intrinsics.areEqual(sourceType, "voice")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        Aweme aweme = this.LIZ;
        if ((aweme != null && aweme.cfItemType == 1) || C21629519e6.LJJLIIIJL(aweme)) {
            return true;
        }
        return false;
    }

    public final String LIZIZ() {
        Video video;
        UrlModel maskCover;
        List<String> urlList;
        List<ImageUrlStruct> list;
        ImageUrlStruct imageUrlStruct;
        List<String> list2;
        if (!LJIILJJIL() && !LJIIJJI() && !LJIIJ()) {
            Aweme aweme = this.LIZ;
            if (aweme == null || (list = aweme.images) == null || (imageUrlStruct = (ImageUrlStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (list2 = imageUrlStruct.maskUrlList) == null) {
                return null;
            }
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
        }
        Aweme aweme2 = this.LIZ;
        if (aweme2 == null || (video = aweme2.getVideo()) == null || (maskCover = video.getMaskCover()) == null || (urlList = maskCover.getUrlList()) == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
    }

    public final boolean LJI() {
        Integer canvasHeight;
        int iIntValue;
        int iIntValue2;
        Integer canvasHeight2;
        Integer canvasWidth;
        boolean z = false;
        if (LJIIIIZZ()) {
            IMomentPublishModel iMomentPublishModel = this.LIZJ;
            if (iMomentPublishModel == null || ((canvasHeight = iMomentPublishModel.getCanvasHeight()) != null && canvasHeight.intValue() == 0)) {
                return false;
            }
            IMomentPublishModel iMomentPublishModel2 = this.LIZJ;
            if (iMomentPublishModel2 != null && (canvasWidth = iMomentPublishModel2.getCanvasWidth()) != null) {
                iIntValue = canvasWidth.intValue();
            } else {
                iIntValue = 0;
            }
            float f = iIntValue * 1.0f;
            IMomentPublishModel iMomentPublishModel3 = this.LIZJ;
            if (iMomentPublishModel3 != null && (canvasHeight2 = iMomentPublishModel3.getCanvasHeight()) != null) {
                iIntValue2 = canvasHeight2.intValue();
            } else {
                iIntValue2 = 1;
            }
            if (f / iIntValue2 == 1.0f) {
                z = true;
            }
            return !z;
        }
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            return false;
        }
        return C1402420mUP.LJ(aweme);
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00dc, code lost:
    
        r0 = (java.lang.String) kotlin.collections.CollectionsKt___CollectionsKt.firstOrNull((java.util.List) r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fa A[PHI: r0
      0x00fa: PHI (r0v15 java.lang.String) = (r0v13 java.lang.String), (r0v33 java.lang.String), (r0v54 java.lang.String) binds: [B:45:0x007f, B:66:0x00c2, B:35:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.net.Uri LIZ(int r7) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1402430mUQ.LIZ(int):android.net.Uri");
    }
}
