package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1CgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240811CgO {
    @JvmStatic
    public static final String LIZ(BaseNotice baseNotice, String str) {
        C2242301Cin c2242301Cin;
        if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null) {
            int iLJJIIZ = c2242301Cin.LJJIIZ();
            if (baseNotice.getType() == 41) {
                if (iLJJIIZ == 0 || iLJJIIZ == 1 || iLJJIIZ == 4 || iLJJIIZ == 7 || iLJJIIZ == 9 || iLJJIIZ == 17) {
                    return LIZIZ(c2242301Cin.getAweme(), str);
                }
            } else if (baseNotice.getType() == 31) {
                if (iLJJIIZ != 0 && iLJJIIZ != 1 && iLJJIIZ != 5 && iLJJIIZ != 9 && iLJJIIZ != 11 && iLJJIIZ != 16 && iLJJIIZ != 13 && iLJJIIZ != 14) {
                    return str;
                }
                return LIZIZ(c2242301Cin.getAweme(), str);
            }
            return str;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0090  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, java.lang.String r9) {
        /*
            r4 = r9
            if (r4 != 0) goto L6
            java.lang.String r0 = ""
            return r0
        L6:
            if (r8 == 0) goto L90
            boolean r0 = r8.isStory()
            r3 = 1
            if (r0 != 0) goto L8e
            int r0 = r8.is24Story
            if (r0 == r3) goto L8e
            r0 = 0
        L14:
            java.lang.String r2 = "{social_brand}"
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.familiar.service.BrandService r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            java.lang.String r6 = r0.getString(r2)
        L1e:
            java.lang.String r5 = "作品"
            r7 = 0
            r8 = 4
            r9 = 0
            java.lang.String r0 = kotlin.text.StringsKt.replace$default(r4, r5, r6, r7, r8, r9)
            return r0
        L28:
            int r1 = r8.getAwemeType()
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 != r0) goto L3c
            com.ss.android.ugc.aweme.familiar.service.BrandService r1 = com.ss.android.ugc.aweme.familiar.service.BrandService.INSTANCE
            r1.getClass()
            java.util.Map<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.familiar.service.BrandService.LIZIZ
            java.lang.String r6 = r1.getString(r2, r0)
            goto L1e
        L3c:
            int r1 = r8.getAwemeType()
            r0 = 68
            if (r1 != r0) goto L90
            com.bytedance.ies.ugc.aweme.photos.service.PhotosService r1 = com.bytedance.ies.ugc.aweme.photos.service.PhotosService.LIZIZ
            com.bytedance.ies.ugc.aweme.photos.service.ISlidesService r0 = r1.LJJJ()
            boolean r0 = r0.isSlides(r8)
            if (r0 == 0) goto L53
            java.lang.String r6 = "作品"
            goto L1e
        L53:
            boolean r0 = X.C21629519e6.LJJIIZ(r8)
            if (r0 == 0) goto L71
            boolean r0 = com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment.getEnable()
            if (r0 == 0) goto L88
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment.TagType.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L88
        L6e:
            java.lang.String r6 = "笔记"
            goto L1e
        L71:
            boolean r0 = com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment.getEnable()
            if (r0 == 0) goto L8b
            boolean r0 = com.ss.android.ugc.aweme.util.AwemeUtilKt.isFromNotes(r8)
            if (r0 != r3) goto L8b
            com.bytedance.ies.ugc.aweme.photos.service.ISlidesService r0 = r1.LJJJ()
            boolean r0 = r0.isNoteRemoveExperimentEnable()
            if (r0 != 0) goto L8b
            goto L6e
        L88:
            java.lang.String r6 = "评价图文"
            goto L1e
        L8b:
            java.lang.String r6 = "图文"
            goto L1e
        L8e:
            r0 = 1
            goto L14
        L90:
            java.lang.String r6 = "视频"
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2240811CgO.LIZIZ(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):java.lang.String");
    }
}
