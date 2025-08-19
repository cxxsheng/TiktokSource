package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.16Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20800216Kv {
    public static void LJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.data.CollectionCardData", "com.ss.android.ugc.aweme.collection.data.CollectionCardData$Companion", "mobClickEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_goods");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "seed");
        eventMapBuilderNewBuilder.appendParam("seed_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.collection.data.CollectionCardData", "com.ss.android.ugc.aweme.collection.data.CollectionCardData$Companion", "mobClickCollectionSeed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static SimplePoiInfoStruct LIZ(C207535162w c207535162w) {
        AnonymousClass1633 anonymousClass1633LIZLLL;
        SimplePoiInfoStruct simplePoiInfoStructLIZLLL;
        if (c207535162w == null || c207535162w.LIZ() != 1) {
            UrlModel urlModel = null;
            if (0 != 0) {
                if (c207535162w == null) {
                    return null;
                }
            } else {
                if (c207535162w == null || (anonymousClass1633LIZLLL = c207535162w.LIZLLL()) == null || (simplePoiInfoStructLIZLLL = anonymousClass1633LIZLLL.LIZLLL()) == null) {
                    return null;
                }
                if (!CollectionUtils.isEmpty(anonymousClass1633LIZLLL.LIZ())) {
                    List<UrlModel> listLIZ = anonymousClass1633LIZLLL.LIZ();
                    if (listLIZ != null) {
                        urlModel = listLIZ.get(0);
                    }
                    simplePoiInfoStructLIZLLL.setCover(urlModel);
                }
                simplePoiInfoStructLIZLLL.setPoiSpuStatusDesc(anonymousClass1633LIZLLL.LJII());
                if (anonymousClass1633LIZLLL.LJI() == 2) {
                    simplePoiInfoStructLIZLLL.setPoiSpuOverDate(1);
                }
                if (!CollectionUtils.isEmpty(anonymousClass1633LIZLLL.LIZJ())) {
                    simplePoiInfoStructLIZLLL.setPoiServiceFlags(anonymousClass1633LIZLLL.LIZJ());
                }
                simplePoiInfoStructLIZLLL.setPoiName(anonymousClass1633LIZLLL.LJ());
                return simplePoiInfoStructLIZLLL;
            }
        }
        return c207535162w.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:413:0x03b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:432:0x04a7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:433:0x04a5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x05cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x05cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20800516Ky LIZIZ(X.C632702Sc r20, X.InterfaceC632602Sb r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 1822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20800216Kv.LIZIZ(X.02Sc, X.02Sb, java.lang.String):X.16Ky");
    }
}
