package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentElement;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorContentStruct;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.169k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207705169k {
    @JvmStatic
    public static final InterfaceC21562519Ka LJIIIIZZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr == null) {
            return null;
        }
        return (InterfaceC21562519Ka) C1328480kZ9.LIZ(c1025120cfr).getAbility(InterfaceC21562519Ka.class);
    }

    @JvmStatic
    public static final long LJII(Aweme aweme) {
        String str;
        Long lValueOf;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (str = commonAnchorBasicInfoStruct.extra) == null) {
            str = "";
        }
        try {
            PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class);
            if (poiTradeGoodsLifeComment != null && (lValueOf = Long.valueOf(poiTradeGoodsLifeComment.getMinorExtendTime())) != null) {
                return lValueOf.longValue();
            }
            return -1L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "ggoomin3tagext3ti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1L;
        }
    }

    @JvmStatic
    public static final String LJ(Aweme aweme) {
        String str;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment;
        List<PoiAnchorContentStruct> minorTags;
        boolean z;
        boolean z2;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (str = commonAnchorBasicInfoStruct.extra) == null) {
            str = "";
        }
        try {
            poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "bugoosubdes1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            poiTradeGoodsLifeComment = null;
        }
        if (poiTradeGoodsLifeComment != null) {
            minorTags = poiTradeGoodsLifeComment.getMinorTags();
        } else {
            minorTags = null;
        }
        if (minorTags != null && !minorTags.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = minorTags.iterator();
        while (it.hasNext()) {
            String strLJIIIZ = LJIIIZ((PoiAnchorContentStruct) it.next());
            if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                arrayList.add(strLJIIIZ);
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, " · ", null, null, 0, null, null, 62, null);
    }

    @JvmStatic
    public static final List<AnchorIntentionAction> LJI(Aweme aweme) {
        String str;
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment;
        List<Integer> minorExtendActions;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (str = commonAnchorBasicInfoStruct.extra) == null) {
            str = "";
        }
        try {
            poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) GsonUtil.fromJson(str, PoiTradeGoodsLifeComment.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "ggoomin3tagact5", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            poiTradeGoodsLifeComment = null;
        }
        if (poiTradeGoodsLifeComment != null && (minorExtendActions = poiTradeGoodsLifeComment.getMinorExtendActions()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(minorExtendActions, 10));
            Iterator<T> it = minorExtendActions.iterator();
            while (it.hasNext()) {
                arrayList.add(C16A8.LIZ(((Number) it.next()).intValue()));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @JvmStatic
    public static final String LJIIIZ(PoiAnchorContentStruct minorTag) {
        List<PoiAnchorContentElement> elements;
        Intrinsics.checkNotNullParameter(minorTag, "minorTag");
        if (minorTag.getStyle() != 0 && minorTag.getStyle() != 1) {
            return null;
        }
        if (minorTag.getElements() == null || ((elements = minorTag.getElements()) != null && elements.size() == 0)) {
            return minorTag.getContent();
        }
        List<PoiAnchorContentElement> elements2 = minorTag.getElements();
        String strRelease = "";
        if (elements2 == null) {
            return "";
        }
        for (PoiAnchorContentElement poiAnchorContentElement : elements2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(poiAnchorContentElement.getText());
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    @JvmStatic
    public static final long LJIIJJI(Aweme aweme) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        Integer numValueOf;
        String str = null;
        if (aweme != null) {
            try {
                CommonAnchorStruct commonAnchorStruct = aweme.commonAnchor;
                if (commonAnchorStruct != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null) {
                    str = commonAnchorBasicInfoStruct.extra;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "gpoimin3tagext3ti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return -1L;
            }
        }
        PoiStruct poiStruct = (PoiStruct) GsonUtil.fromJson(str, PoiStruct.class);
        if (poiStruct != null && (poiExtJsonStruct = poiStruct.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (numValueOf = Integer.valueOf(poiItemAnchorInfo.getExtendTime())) != null) {
            return numValueOf.intValue();
        }
        return -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r14) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207705169k.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction> LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L10
        L6:
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r6.commonAnchor     // Catch: java.lang.Exception -> L19
            if (r0 == 0) goto L4
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Exception -> L19
            if (r0 == 0) goto L4
            java.lang.String r1 = r0.extra     // Catch: java.lang.Exception -> L19
        L10:
            java.lang.Class<com.ss.android.ugc.aweme.poi.model.PoiStruct> r0 = com.ss.android.ugc.aweme.poi.model.PoiStruct.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L19
            com.ss.android.ugc.aweme.poi.model.PoiStruct r0 = (com.ss.android.ugc.aweme.poi.model.PoiStruct) r0     // Catch: java.lang.Exception -> L19
            goto L29
        L19:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.p.an.ut.fee23"
            java.lang.String r0 = "gpoimin3tagact5"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r0 = r5
        L29:
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct r0 = r0.poiJsonStruct
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct r0 = r0.getPoiItemExtStruct()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo r5 = r0.getPoiItemAnchorInfo()
        L39:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = 1
            if (r5 == 0) goto L97
            boolean r0 = r5.enableExpandForCloseComment()
            if (r0 != r1) goto L97
            r0 = 1
        L48:
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction r0 = com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction.CloseComment
            r2.add(r0)
        L4f:
            if (r5 == 0) goto L95
            boolean r0 = r5.enableExpandForCollectItem()
            if (r0 != r1) goto L95
            r0 = 1
        L58:
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction r0 = com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction.CollectItem
            r2.add(r0)
        L5f:
            if (r5 == 0) goto L93
            boolean r0 = r5.enableExpandForFocusOnAuthor()
            if (r0 != r1) goto L93
            r0 = 1
        L68:
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction r0 = com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction.FocusOnAuthor
            r2.add(r0)
        L6f:
            if (r5 == 0) goto L91
            boolean r0 = r5.enableExpandForLike()
            if (r0 != r1) goto L91
            r0 = 1
        L78:
            if (r0 == 0) goto L7f
            com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction r0 = com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction.Like
            r2.add(r0)
        L7f:
            if (r5 == 0) goto L8f
            boolean r0 = r5.enableExpandForShareItem()
            if (r0 != r1) goto L8f
        L87:
            if (r1 == 0) goto L8e
            com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction r0 = com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction.ShareItem
            r2.add(r0)
        L8e:
            return r2
        L8f:
            r1 = 0
            goto L87
        L91:
            r0 = 0
            goto L78
        L93:
            r0 = 0
            goto L68
        L95:
            r0 = 0
            goto L58
        L97:
            r0 = 0
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207705169k.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    @JvmStatic
    public static final float LJIIL(Aweme aweme, float f) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
        if (imageAlbumMusicInfo != null) {
            numValueOf = Integer.valueOf(imageAlbumMusicInfo.beginTime);
        } else {
            numValueOf = null;
        }
        float fLJI = f - C0G0D.LJI(numValueOf);
        if (fLJI > 0.0f) {
            return fLJI;
        }
        return f;
    }

    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next).toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "ajparfoj", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LIZIZ(String str, HashMap map) {
        if (!TextUtils.isEmpty(str) && str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.get(next).toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ut.fee23", "ajparfoma", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.util.Map r8, java.lang.Integer r9, org.json.JSONObject r10, int r11) {
        /*
            java.lang.String r0 = "json"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            if (r8 == 0) goto L2c
            java.lang.String r0 = "life_mall_tracker_data"
            java.lang.Object r6 = r8.get(r0)
            java.lang.String r6 = (java.lang.String) r6
        L10:
            if (r7 == 0) goto L14
            java.lang.String r5 = r7.channelTrackParam
        L14:
            if (r9 == 0) goto L23
            int r0 = r9.intValue()
            java.lang.String r1 = "inner_item_order"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r10.put(r1, r0)
        L23:
            java.lang.String r3 = ""
            java.lang.String r2 = "log_id"
            if (r11 != 0) goto L44
            if (r7 == 0) goto L70
            goto L2e
        L2c:
            r6 = r5
            goto L10
        L2e:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.getLogExtra()     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L70
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = r0.optString(r2, r3)     // Catch: java.lang.Exception -> L5c
            goto L69
        L44:
            if (r7 == 0) goto L70
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r7.commonAnchor     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.tracerInfo     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L70
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = r0.optString(r2, r3)     // Catch: java.lang.Exception -> L5c
            goto L69
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.ut.fee23"
            java.lang.String r2 = "aptra14cha2pfoj"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L70
        L69:
            if (r1 == 0) goto L70
            java.lang.String r0 = "req_id"
            r10.put(r0, r1)
        L70:
            LIZ(r5, r10)
            LIZ(r6, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207705169k.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map, java.lang.Integer, org.json.JSONObject, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r7, java.util.Map r8, java.lang.Integer r9, java.util.HashMap r10, int r11) {
        /*
            java.lang.String r0 = "extraSessionMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            if (r8 == 0) goto L2c
            java.lang.String r0 = "life_mall_tracker_data"
            java.lang.Object r6 = r8.get(r0)
            java.lang.String r6 = (java.lang.String) r6
        L10:
            if (r7 == 0) goto L14
            java.lang.String r5 = r7.channelTrackParam
        L14:
            if (r9 == 0) goto L23
            int r0 = r9.intValue()
            java.lang.String r1 = "inner_item_order"
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r10.put(r1, r0)
        L23:
            java.lang.String r3 = ""
            java.lang.String r2 = "log_id"
            if (r11 != 0) goto L44
            if (r7 == 0) goto L70
            goto L2e
        L2c:
            r6 = r5
            goto L10
        L2e:
            com.ss.android.ugc.aweme.feed.model.AnchorInfo r0 = r7.getAnchorInfo()     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.getLogExtra()     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L70
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = r0.optString(r2, r3)     // Catch: java.lang.Exception -> L5c
            goto L69
        L44:
            if (r7 == 0) goto L70
            com.ss.ugc.aweme.CommonAnchorStruct r0 = r7.commonAnchor     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            com.ss.ugc.aweme.CommonAnchorBasicInfoStruct r0 = r0.basicInfo     // Catch: java.lang.Exception -> L5c
            if (r0 == 0) goto L70
            java.lang.String r1 = r0.tracerInfo     // Catch: java.lang.Exception -> L5c
            if (r1 == 0) goto L70
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L5c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L5c
            java.lang.String r1 = r0.optString(r2, r3)     // Catch: java.lang.Exception -> L5c
            goto L69
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.ut.fee23"
            java.lang.String r2 = "aptra14cha2pfoma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L70
        L69:
            if (r1 == 0) goto L70
            java.lang.String r0 = "req_id"
            r10.put(r0, r1)
        L70:
            LIZIZ(r5, r10)
            LIZIZ(r6, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207705169k.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map, java.lang.Integer, java.util.HashMap, int):void");
    }
}
