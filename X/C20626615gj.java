package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.15gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20626615gj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_goods");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "goods");
        eventMapBuilderNewBuilder.appendParam("commodity_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils", "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils", "mobClickCollectionGoods", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.Boolean r6, java.lang.Integer r7, java.lang.Integer r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r5 = "collect_list_delete_click"
            java.lang.String r1 = "EVENT_ORIGIN_FEATURE"
            java.lang.String r0 = "TEMAI"
            r2.appendParam(r1, r0)
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "collect_list_page"
            r2.appendParam(r1, r0)
            X.C20626715gk.LIZ(r2, r10, r7)
            r3 = 0
            if (r9 == 0) goto L20
            int r0 = r9.length()
            if (r0 != 0) goto L22
        L20:
            java.lang.String r9 = "personal_homepage"
        L22:
            java.lang.String r0 = "previous_page"
            r2.appendParam(r0, r9)
            r4 = 5
            if (r7 == 0) goto L6b
            int r1 = r7.intValue()
            r0 = 3
            if (r1 == r0) goto L68
            int r1 = r7.intValue()
            r0 = 4
            if (r1 == r0) goto L68
            int r0 = r7.intValue()
            if (r0 != r4) goto L6b
            java.lang.String r1 = "ecom_tag"
        L40:
            java.lang.String r0 = "product_type"
            r2.appendParam(r0, r1)
            if (r7 == 0) goto L4e
            int r0 = r7.intValue()
            if (r0 != r4) goto L4e
            r3 = 1
        L4e:
            X.C20626715gk.LIZIZ(r2, r6, r8, r3)
            java.lang.String r0 = "click_type"
            r2.appendParam(r0, r11)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils"
            java.lang.String r8 = "com.ss.android.ugc.aweme.commerce.sdk.collection.MobUtils"
            java.lang.String r9 = "mobDeleteCollectionBoardClick"
            java.lang.String r10 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        L68:
            java.lang.String r1 = "group_buy"
            goto L40
        L6b:
            java.lang.String r1 = "product"
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20626615gj.LIZIZ(java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.Integer r15, java.lang.Boolean r16, java.lang.Integer r17, java.lang.String r18, com.bytedance.android.btm.api.model.PageFinder r19, java.lang.String r20, java.lang.String r21, java.util.List r22, java.lang.String r23, java.util.Map r24) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20626615gj.LIZJ(java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.String, com.bytedance.android.btm.api.model.PageFinder, java.lang.String, java.lang.String, java.util.List, java.lang.String, java.util.Map):void");
    }
}
