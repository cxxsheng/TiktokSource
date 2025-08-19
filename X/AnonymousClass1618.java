package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.apm.util.LogUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1618, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1618 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL(List list) {
        PoiTagRateCardExpGroupStruct poiTagRateCardExpGroupStruct = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (TextUtils.equals("life_rate_write_five_level_grade_entry_style", ((PoiTagRateCardExpGroupStruct) next).getExpName())) {
                    poiTagRateCardExpGroupStruct = next;
                    break;
                }
            }
            poiTagRateCardExpGroupStruct = poiTagRateCardExpGroupStruct;
        }
        if (poiTagRateCardExpGroupStruct == null || poiTagRateCardExpGroupStruct.getExpGroup() < 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJ(List list) {
        PoiTagRateCardExpGroupStruct poiTagRateCardExpGroupStruct = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (TextUtils.equals("life_rate_write_five_level_grade_entry_style", ((PoiTagRateCardExpGroupStruct) next).getExpName())) {
                    poiTagRateCardExpGroupStruct = next;
                    break;
                }
            }
            poiTagRateCardExpGroupStruct = poiTagRateCardExpGroupStruct;
        }
        if (poiTagRateCardExpGroupStruct == null || poiTagRateCardExpGroupStruct.getExpGroup() != 2) {
            return false;
        }
        return true;
    }

    public static ArrayList LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        int i;
        ArrayList arrayList = new ArrayList();
        if (aweme != null && (list = aweme.images) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ImageUrlStruct) next).imageType != 1) {
                    i = 1;
                }
                if (i != 0) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ImageUrlStruct imageUrlStruct = (ImageUrlStruct) next2;
                if (imageUrlStruct != null) {
                    try {
                        List<String> list2 = imageUrlStruct.urlList;
                        if (list2 != null) {
                            for (Object obj : list2) {
                                if (C931360aEd.LIZLLL((String) obj)) {
                                    String str = (String) obj;
                                    if (str != null) {
                                        if (!C931360aEd.LIZLLL(imageUrlStruct.uri)) {
                                            str = null;
                                        }
                                        if (str != null) {
                                            String str2 = imageUrlStruct.uri;
                                            Intrinsics.checkNotNull(str2);
                                            arrayList.add(new PoiCommentImage(str, str, str2, i));
                                        }
                                    }
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        continue;
                    } catch (NoSuchElementException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.uti.poi154", "gpoicom1imli", "java/util/NoSuchElementException", ProfileManager.VERSION);
                        LogUtils.d("PoiCommentHelper", "no image url");
                    }
                }
                i = i2;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct r7) {
        /*
            r6 = 0
            if (r7 != 0) goto L4
            return r6
        L4:
            java.util.List r0 = r7.getExpGroups()
            r5 = 0
            if (r0 == 0) goto L8c
            java.util.Iterator r3 = r0.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct r0 = (com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct) r0
            java.lang.String r1 = "life_rate_entry_highlight_grade_icon"
            java.lang.String r0 = r0.getExpName()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto Lf
        L28:
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct r2 = (com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct) r2
            if (r2 == 0) goto L8c
            int r0 = r2.getExpGroup()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L34:
            java.util.List r0 = r7.getExpGroups()
            if (r0 == 0) goto L63
            java.util.Iterator r3 = r0.iterator()
        L3e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L88
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct r0 = (com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct) r0
            java.lang.String r1 = "life_rate_entry_extend_click_area"
            java.lang.String r0 = r0.getExpName()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L3e
        L57:
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct r2 = (com.ss.android.ugc.aweme.poi.model.PoiTagRateCardExpGroupStruct) r2
            if (r2 == 0) goto L63
            int r0 = r2.getExpGroup()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L63:
            r1 = 1
            if (r4 == 0) goto L6c
            int r0 = r4.intValue()
            if (r0 == r1) goto L74
        L6c:
            if (r5 == 0) goto L87
            int r0 = r5.intValue()
            if (r0 != r1) goto L87
        L74:
            com.ss.android.ugc.aweme.poi.model.PoiTagRateCardClientConfig r0 = r7.getClientConfig()
            if (r0 == 0) goto L87
            java.lang.String r0 = r0.getTemplateUrl()
            if (r0 == 0) goto L87
            int r0 = r0.length()
            if (r0 == 0) goto L87
            r6 = 1
        L87:
            return r6
        L88:
            r2 = r5
            goto L57
        L8a:
            r2 = r5
            goto L28
        L8c:
            r4 = r5
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1618.LIZIZ(com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct):boolean");
    }

    public static void LIZJ(Context context, Aweme aweme, Integer num, String eventType, boolean z, boolean z2, String creationId) {
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        List<PoiTagRateCardExpGroupStruct> expGroups;
        String str;
        String backendTypeCode;
        String aid;
        String strRelease;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        String schemaUrl;
        PoiBizStruct poiBizStruct;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String groupId = null;
        if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null) {
            poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct();
        } else {
            poiAwemeTagRateCardStruct = null;
        }
        if (poiAwemeTagRateCardStruct != null) {
            expGroups = poiAwemeTagRateCardStruct.getExpGroups();
        } else {
            expGroups = null;
        }
        if (C2195808cD.LIZ(expGroups)) {
            ArrayList arrayListLIZ = LIZ(aweme);
            if (poiAwemeTagRateCardStruct != null && (schemaUrl = poiAwemeTagRateCardStruct.getSchemaUrl()) != null && schemaUrl.length() != 0) {
                StringBuilder sb = new StringBuilder(schemaUrl);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("&enter_from=");
                sb2.append(eventType);
                sb.append(StringBuilderCache.release(sb2));
                if (num != null) {
                    num.intValue();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("&rate_grade_type=");
                    sb3.append(num);
                    sb.append(StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("&creation_id=");
                sb4.append(creationId);
                sb.append(StringBuilderCache.release(sb4));
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, sb.toString());
                smartRouteBuildRoute.withParam("poi_comment_image_list", arrayListLIZ);
                smartRouteBuildRoute.withParam("key.open.poi.comment.page.time", jCurrentTimeMillis);
                smartRouteBuildRoute.open();
                return;
            }
            ALog.e("PoiCommentHelper", "jumpCommentDetail schemaUrl isNullOrEmpty");
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("//poi/comment?is_modal=1&grade_type=");
        sb5.append(num);
        sb5.append("&poi_id=");
        if (aweme != null && (poiStruct2 = aweme.getPoiStruct()) != null) {
            str = poiStruct2.poiId;
        } else {
            str = null;
        }
        sb5.append(str);
        sb5.append("&poi_backend_type=");
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null) {
            backendTypeCode = poiStruct.getBackendTypeCode();
        } else {
            backendTypeCode = null;
        }
        sb5.append(backendTypeCode);
        sb5.append("&enter_from=");
        sb5.append(eventType);
        sb5.append("&source_type=1&source_id=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb5.append(aid);
        if (z2) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("&group_id=");
            if (aweme != null) {
                groupId = aweme.getGroupId();
            }
            sb6.append(groupId);
            strRelease = StringBuilderCache.release(sb6);
        } else {
            strRelease = "";
        }
        sb5.append(strRelease);
        sb5.append("&has_reward=");
        sb5.append(z ? 1 : 0);
        sb5.append("&creation_id=");
        sb5.append(creationId);
        SmartRouter.buildRoute(context, StringBuilderCache.release(sb5)).open();
    }
}
