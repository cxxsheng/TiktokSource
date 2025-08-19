package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.PhotoSearchServiceImpl;
import com.bytedance.ies.ugc.aweme.photos.ab.FlowPageOpenOpt4AB;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.module.detailcommonbar.CommonBarUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.IPhotoDetailService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWords;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071730dt2 {
    public static final /* synthetic */ int LIZ = 0;

    public static SuggestWord LIZIZ(Aweme aweme) {
        List<SuggestWord> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SuggestWords suggestWords = aweme.getSuggestWords();
        Object obj = null;
        if (suggestWords == null || (list = suggestWords.suggestWords) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual("image_relate_rec_v2", ((SuggestWord) next).scene)) {
                obj = next;
                break;
            }
        }
        return (SuggestWord) obj;
    }

    public static boolean LIZJ(Aweme aweme) {
        IPhotoDetailService iPhotoDetailServiceLIZIZ;
        if (PhotosService.LIZIZ.LJJJI()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPhotoDetailService.class, false);
            if (serviceFromMap != null) {
                iPhotoDetailServiceLIZIZ = (IPhotoDetailService) serviceFromMap;
            } else {
                iPhotoDetailServiceLIZIZ = PhotoSearchServiceImpl.LIZIZ();
            }
            if (!iPhotoDetailServiceLIZIZ.LIZ()) {
                return false;
            }
        }
        if (aweme.imageInsCreationInfo == null) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(Aweme aweme) {
        List<SuggestWord> list;
        Object next;
        List<SuggestOneWord> list2;
        Object next2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (LIZJ(aweme)) {
            return false;
        }
        SuggestWords suggestWords = aweme.getSuggestWords();
        String str = null;
        if (suggestWords != null && (list = suggestWords.suggestWords) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((SuggestWord) next).scene, "image_detail_related_search")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            SuggestWord suggestWord = (SuggestWord) next;
            if (suggestWord != null && (list2 = suggestWord.words) != null) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        SuggestOneWord suggestOneWord = (SuggestOneWord) next2;
                        if (StringUtilsKt.isNonNullOrEmpty(suggestOneWord.word)) {
                            String str2 = suggestOneWord.info;
                            if (str2 == null || str2.length() == 0) {
                                break;
                            }
                            try {
                                String strOptString = new JSONObject(str2).optString("type");
                                if (strOptString == null || strOptString.length() == 0 || !Intrinsics.areEqual(strOptString, "common_bar")) {
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ut.RelateSearchBarUtils", "shouldMatchOldStyle", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                SuggestOneWord suggestOneWord2 = (SuggestOneWord) next2;
                if (suggestOneWord2 != null) {
                    str = suggestOneWord2.word;
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    public static CommonBarUIModule LIZ(int i, Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        if (FlowPageOpenOpt4AB.LIZ.getCreativeViewOpt() && !LJ(i, aweme)) {
            return null;
        }
        return new CommonBarUIModule(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0071 A[EDGE_INSN: B:60:0x0071->B:32:0x0071 BREAK  A[LOOP:0: B:13:0x0026->B:61:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[LOOP:0: B:13:0x0026->B:61:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(int r10, com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = LIZJ(r11)
            r9 = 0
            if (r0 == 0) goto Ld
            return r9
        Ld:
            com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem r0 = com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem.COMMON_BAR_UNDER_TIME
            int r0 = r0.getPriority()
            r8 = 0
            if (r10 != r0) goto Lab
            java.lang.String r5 = "under_ts"
        L18:
            com.ss.ugc.aweme.SuggestWords r0 = r11.getSuggestWords()
            if (r0 == 0) goto La0
            java.util.List<com.ss.ugc.aweme.SuggestWord> r0 = r0.suggestWords
            if (r0 == 0) goto La0
            java.util.Iterator r7 = r0.iterator()
        L26:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r6 = r7.next()
            r0 = r6
            com.ss.ugc.aweme.SuggestWord r0 = (com.ss.ugc.aweme.SuggestWord) r0
            java.util.List<com.ss.ugc.aweme.SuggestOneWord> r1 = r0.words
            if (r1 == 0) goto L69
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L69
            java.util.Iterator r4 = r1.iterator()
            r3 = r8
        L42:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La6
            java.lang.Object r0 = r4.next()
            com.ss.ugc.aweme.SuggestOneWord r0 = (com.ss.ugc.aweme.SuggestOneWord) r0
            java.lang.String r0 = r0.info
            X.0dxd r2 = X.C1071740dt3.LIZ(r0)
            if (r2 == 0) goto L42
            java.lang.String r1 = r2.LJIILIIL()
            java.lang.String r0 = "common_bar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L42
            r3 = r2
        L63:
            java.lang.String r0 = r3.LJII()
            if (r0 != 0) goto L6b
        L69:
            java.lang.String r0 = ""
        L6b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L26
        L71:
            com.ss.ugc.aweme.SuggestWord r6 = (com.ss.ugc.aweme.SuggestWord) r6
            if (r6 == 0) goto La0
            java.util.List<com.ss.ugc.aweme.SuggestOneWord> r0 = r6.words
            if (r0 == 0) goto La0
            java.util.Iterator r2 = r0.iterator()
        L7d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La4
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.ugc.aweme.SuggestOneWord r0 = (com.ss.ugc.aweme.SuggestOneWord) r0
            java.lang.String r0 = r0.word
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L7d
        L92:
            com.ss.ugc.aweme.SuggestOneWord r1 = (com.ss.ugc.aweme.SuggestOneWord) r1
            if (r1 == 0) goto La0
            java.lang.String r0 = r1.word
            if (r0 == 0) goto La0
            int r0 = r0.length()
            if (r0 != 0) goto La1
        La0:
            r9 = 1
        La1:
            r0 = r9 ^ 1
            return r0
        La4:
            r1 = r8
            goto L92
        La6:
            if (r3 == 0) goto L69
            goto L63
        La9:
            r6 = r8
            goto L71
        Lab:
            com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem r0 = com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem.COMMON_BAR_UNDER_PIC
            int r0 = r0.getPriority()
            if (r10 == r0) goto Lbb
            com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem r0 = com.bytedance.ies.ugc.aweme.photos.detail.common.card.extras.PhotosExtrasItem.COMMON_BAR_UNDER_PIC_LARGE_PAGE
            int r0 = r0.getPriority()
            if (r10 != r0) goto La0
        Lbb:
            java.lang.String r5 = "under_pic"
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1071730dt2.LJ(int, com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }
}
