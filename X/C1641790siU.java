package X;

import android.os.Bundle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.UserType;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.monitor.EventType;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0siU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641790siU {
    public static boolean LIZ;
    public static final boolean LIZIZ = ((Boolean) C1646440spz.LIZIZ.getValue(null, C1646440spz.LIZ[0])).booleanValue();

    public static InterfaceC1642330sjM LIZIZ() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJI() throws Throwable {
        InterfaceC21216617th interfaceC21216617thLIZIZ;
        final String strLIZ;
        if (LIZ || !((Boolean) C1646440spz.LJII.getValue(null, C1646440spz.LIZ[6])).booleanValue()) {
            return;
        }
        Preference preference = C1649330sue.LJJL;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        if (System.currentTimeMillis() - ((Number) preference.getValue(null, kPropertyArr[56])).longValue() < 86400000) {
            LIZ = true;
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final HashMap map = new HashMap();
        long jLongValue = ((Number) C1649330sue.LJJJLZIJ.getValue(null, kPropertyArr[54])).longValue();
        if (jLongValue == 0) {
            linkedHashMap.put("first_time", -1);
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLongValue);
            linkedHashMap.put("first_time", Integer.valueOf(calendar.get(11)));
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ != null && (interfaceC21216617thLIZIZ = interfaceC1645930spALIZ.LIZIZ()) != null && (strLIZ = interfaceC21216617thLIZIZ.LIZ()) != null && strLIZ.length() != 0) {
            preference.setValue(null, kPropertyArr[56], Long.valueOf(System.currentTimeMillis()));
            LIZ = true;
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("consume_level", Integer.valueOf(C1649330sue.LJIL()));
            linkedHashMap2.put("is_anchor", Boolean.valueOf(C1641370sho.LJ()));
            map.put("consume_level", String.valueOf(C1649330sue.LJIL()));
            if (C1641370sho.LJ()) {
                map.put("is_anchor", ProfileManager.VERSION);
            } else {
                map.put("is_anchor", "0");
            }
            Single.create(new SingleOnSubscribe() { // from class: X.0siV
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<C8177031g> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.onSuccess(new C8177031g(C1651820syf.LIZ(strLIZ)));
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver<C8177031g>() { // from class: X.0siW
                @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.SingleObserver
                public final void onSuccess(Object obj) throws JSONException {
                    boolean zIsDeepCleanDowngrade;
                    C8177031g t2 = (C8177031g) obj;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    linkedHashMap.put("size", Float.valueOf(t2.LIZ));
                    linkedHashMap.put("collect_time", Long.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).h));
                    linkedHashMap.put("collect_size", Integer.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).i));
                    linkedHashMap.put("cache_prepare", Long.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).l));
                    InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
                    if (interfaceC20992016yZ != null) {
                        zIsDeepCleanDowngrade = interfaceC20992016yZ.isDeepCleanDowngrade();
                    } else {
                        zIsDeepCleanDowngrade = false;
                    }
                    linkedHashMap.put("deep_clean", Boolean.valueOf(zIsDeepCleanDowngrade));
                    boolean z = C1641790siU.LIZ;
                    String strLIZ2 = C1640780sgr.LIZ("ttlive_report_appasset_size_status");
                    Map<String, ? extends Object> map2 = linkedHashMap2;
                    Map<String, ? extends Object> map3 = linkedHashMap;
                    C1640980shB c1640980shB = new C1640980shB();
                    c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                    new C406200FpX(c1640980shB.LIZ).LIZIZ(map2);
                    new C406200FpX(c1640980shB.LIZIZ).LIZIZ(map3);
                    InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                    C1641780siT c1641780siT = c1640980shB.LIZLLL;
                    interfaceC1639920sfT.vi(strLIZ2, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
                    map.put("appasset_size", String.valueOf(t2.LIZ));
                    map.put("collect_alltime", String.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).h));
                    map.put("collect_size", String.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).i));
                    map.put("cache_prepare", String.valueOf(((C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class)).l));
                    if (zIsDeepCleanDowngrade) {
                        map.put("deep_clean", ProfileManager.VERSION);
                    } else {
                        map.put("deep_clean", "0");
                    }
                    Map<String, String> map4 = map;
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map4);
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                    if (objLJFF != null) {
                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_report_appasset_size_status", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            });
        }
    }

    public static int LIZ(List list) {
        Boolean boolValueOf;
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = LIZIZ();
        if (interfaceC1642330sjMLIZIZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC1642330sjMLIZIZ.isAnchor());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return UserType.Anchor.getValue();
        }
        if (((ArrayList) list).contains(idString)) {
            return UserType.Guest.getValue();
        }
        return UserType.Audience.getValue();
    }

    public static void LIZJ(int i) {
        String strLIZ = C1640780sgr.LIZ("ttlive_toolbar_gift_show_status");
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        c406200FpX.LIZ("status_code", Integer.valueOf(i));
        c406200FpX.LIZ("status", Integer.valueOf(i));
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    @JvmStatic
    public static final void LJ(JSONObject extras) throws JSONException {
        Intrinsics.checkNotNullParameter(extras, "extras");
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZJ(0);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = extras.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = extras.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_video_gift_show_link_all", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LJFF(Map stampMap) throws JSONException {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        long jLongValue9;
        long jLongValue10;
        long jLongValue11;
        long jLongValue12;
        Intrinsics.checkNotNullParameter(stampMap, "stampMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (stampMap.keySet().containsAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 4, 9, 10}))) {
            Long l = (Long) stampMap.get(1);
            long jLongValue13 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            Long l2 = (Long) stampMap.get(0);
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            linkedHashMap.put("intercept_to_receive_duration", Long.valueOf(jLongValue - jLongValue2));
            Long l3 = (Long) stampMap.get(2);
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            } else {
                jLongValue3 = 0;
            }
            Long l4 = (Long) stampMap.get(1);
            if (l4 != null) {
                jLongValue4 = l4.longValue();
            } else {
                jLongValue4 = 0;
            }
            linkedHashMap.put("receive_to_msg_queue_duration", Long.valueOf(jLongValue3 - jLongValue4));
            Long l5 = (Long) stampMap.get(4);
            if (l5 != null) {
                jLongValue5 = l5.longValue();
            } else {
                jLongValue5 = 0;
            }
            Long l6 = (Long) stampMap.get(2);
            if (l6 != null) {
                jLongValue6 = l6.longValue();
            } else {
                jLongValue6 = 0;
            }
            linkedHashMap.put("msg_queue_to_effect_queue_duration", Long.valueOf(jLongValue5 - jLongValue6));
            Long l7 = (Long) stampMap.get(9);
            if (l7 != null) {
                jLongValue7 = l7.longValue();
            } else {
                jLongValue7 = 0;
            }
            Long l8 = (Long) stampMap.get(4);
            if (l8 != null) {
                jLongValue8 = l8.longValue();
            } else {
                jLongValue8 = 0;
            }
            linkedHashMap.put("effect_queue_to_consume_duration", Long.valueOf(jLongValue7 - jLongValue8));
            Long l9 = (Long) stampMap.get(10);
            if (l9 != null) {
                jLongValue9 = l9.longValue();
            } else {
                jLongValue9 = 0;
            }
            Long l10 = (Long) stampMap.get(9);
            if (l10 != null) {
                jLongValue10 = l10.longValue();
            } else {
                jLongValue10 = 0;
            }
            linkedHashMap.put("consume_to_display_duration", Long.valueOf(jLongValue9 - jLongValue10));
            Long l11 = (Long) stampMap.get(10);
            if (l11 != null) {
                jLongValue11 = l11.longValue();
            } else {
                jLongValue11 = 0;
            }
            Long l12 = (Long) stampMap.get(0);
            if (l12 != null) {
                jLongValue12 = l12.longValue();
            } else {
                jLongValue12 = 0;
            }
            linkedHashMap.put("durations", Long.valueOf(jLongValue11 - jLongValue12));
            long jLIZIZ = C946800adX.LIZIZ();
            Long l13 = (Long) stampMap.get(10);
            if (l13 != null) {
                jLongValue13 = l13.longValue();
            }
            linkedHashMap.put("log_to_display_duration", Long.valueOf(jLIZIZ - jLongValue13));
        }
        if (C1641370sho.LJ()) {
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap);
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi("ttlive_gift_message_anchor_receive_to_show_time", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
        }
    }

    public static void LJIIL(NormalGiftMessage msg) {
        List<SeriesPlayGiftData> seriesGiftData;
        Long lValueOf;
        IGift gift;
        IImageModel image;
        List<String> urls;
        Object orNull;
        GiftTrayInfo trayInfo;
        IImageModel trayRightImgV2;
        String uri;
        IBaseUser fromUser;
        IImageModel avatarThumb;
        List<String> urls2;
        Object orNull2;
        IBaseUser fromUser2;
        String nickName;
        GiftTrayInfo trayInfo2;
        TrayPostEffect trayPostEffect;
        IImageModel postEffectImg;
        String uri2;
        GiftTrayInfo trayInfo3;
        TrayPreEffect trayPreEffect;
        IImageModel preEffectImg;
        String uri3;
        Intrinsics.checkNotNullParameter(msg, "msg");
        IGiftMessage iGiftMessageLJIILLIIL = msg.LJIILLIIL();
        if (iGiftMessageLJIILLIIL != null && iGiftMessageLJIILLIIL.getGift() != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IGiftMessage iGiftMessageLJIILLIIL2 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL2 != null && (trayInfo3 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect = trayInfo3.getTrayPreEffect()) != null && (preEffectImg = trayPreEffect.getPreEffectImg()) != null && (uri3 = preEffectImg.getUri()) != null) {
                linkedHashMap.put("pre_effect_uri", uri3);
            }
            IGiftMessage iGiftMessageLJIILLIIL3 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL3 != null && (trayInfo2 = iGiftMessageLJIILLIIL3.getTrayInfo()) != null && (trayPostEffect = trayInfo2.getTrayPostEffect()) != null && (postEffectImg = trayPostEffect.getPostEffectImg()) != null && (uri2 = postEffectImg.getUri()) != null) {
                linkedHashMap.put("post_effect_uri", uri2);
            }
            IGiftMessage iGiftMessageLJIILLIIL4 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL4 != null && (fromUser2 = iGiftMessageLJIILLIIL4.getFromUser()) != null && (nickName = fromUser2.getNickName()) != null) {
                linkedHashMap.put("user_name", nickName);
            }
            IGiftMessage iGiftMessageLJIILLIIL5 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL5 != null && (fromUser = iGiftMessageLJIILLIIL5.getFromUser()) != null && (avatarThumb = fromUser.getAvatarThumb()) != null && (urls2 = avatarThumb.getUrls()) != null && (orNull2 = CollectionsKt___CollectionsKt.getOrNull(urls2, 0)) != null) {
                linkedHashMap.put("user_avatar_url", orNull2);
            }
            IGiftMessage iGiftMessageLJIILLIIL6 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL6 != null && (trayInfo = iGiftMessageLJIILLIIL6.getTrayInfo()) != null && (trayRightImgV2 = trayInfo.getTrayRightImgV2()) != null && (uri = trayRightImgV2.getUri()) != null) {
                linkedHashMap.put("tray_right_img_v2_uri", uri);
            }
            IGiftMessage iGiftMessageLJIILLIIL7 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL7 != null) {
                linkedHashMap.put("gift_id", Long.valueOf(iGiftMessageLJIILLIIL7.getGiftId()));
            }
            InterfaceC1639050se4 interfaceC1639050se4 = (InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class);
            IText trayDisplayText = msg.getTrayDisplayText();
            String str = msg.c;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("gift_script", interfaceC1639050se4.JW(trayDisplayText, str).toString());
            IGiftMessage iGiftMessageLJIILLIIL8 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL8 != null && (gift = iGiftMessageLJIILLIIL8.getGift()) != null && (image = gift.getImage()) != null && (urls = image.getUrls()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
                linkedHashMap.put("gift_icon_url", orNull);
            }
            IGiftMessage iGiftMessageLJIILLIIL9 = msg.LJIILLIIL();
            String traceId = null;
            if (iGiftMessageLJIILLIIL9 != null && (seriesGiftData = iGiftMessageLJIILLIIL9.getSeriesGiftData()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = seriesGiftData.iterator();
                while (it.hasNext()) {
                    IGift gift2 = ((SeriesPlayGiftData) it.next()).getGift();
                    if (gift2 != null && (lValueOf = Long.valueOf(gift2.getId())) != null) {
                        arrayList.add(lValueOf);
                    }
                }
                linkedHashMap.put("series_gift_ids", arrayList);
            }
            linkedHashMap.put("group_count", Long.valueOf(msg.f6519m));
            linkedHashMap.put("group_size", Long.valueOf(msg.k));
            InterfaceC1413680mmZ interfaceC1413680mmZ = (InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class);
            ProfitCheckType profitCheckType = ProfitCheckType.GIFT_TRAY;
            IGiftMessage iGiftMessageLJIILLIIL10 = msg.LJIILLIIL();
            if (iGiftMessageLJIILLIIL10 != null) {
                traceId = iGiftMessageLJIILLIIL10.getTraceId();
            }
            interfaceC1413680mmZ.z(profitCheckType, linkedHashMap, traceId);
        }
    }

    public static void LJII(int i, int i2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("delete_source", Integer.valueOf(i2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("delete_count", Integer.valueOf(i));
        String strLIZ = C1640780sgr.LIZ("ttlive_report_asset_delete_status");
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        new C406200FpX(c1640980shB.LIZ).LIZIZ(linkedHashMap);
        new C406200FpX(c1640980shB.LIZIZ).LIZIZ(linkedHashMap2);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    @JvmStatic
    public static final void LJIILJJIL(JSONObject jSONObject, String key, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.liv270", "safpu", "org/json/JSONException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            C21223317um.LIZJ(4, "LiveGiftMonitor", message, null);
        }
    }

    @JvmStatic
    public static final void LJIIIZ(int i, long j, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZIZ(EventType.BUSSINESS_API_CALL);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        c406200FpX.LIZ("status_code", Integer.valueOf(i));
        c406200FpX.LIZ("source", Long.valueOf(j));
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZJ);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                Object obj = jSONObject.get(next);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                c406200FpX2.LIZ(next, obj);
            }
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_pcdn_download_result", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(long r8, java.util.List r10, java.util.List r11) throws org.json.JSONException {
        /*
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r1 = "gift_id"
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            r4.put(r1, r0)
            java.lang.String r8 = "is_lock"
            java.lang.String r7 = "right_infos"
            java.lang.String r5 = "option_type"
            if (r10 == 0) goto L60
            java.lang.String r0 = "1"
            r4.put(r5, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r10 = r10.iterator()
        L24:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r9 = r10.next()
            com.bytedance.android.livesdk.gift.model.IGiftBuffInfo r9 = (com.bytedance.android.livesdk.gift.model.IGiftBuffInfo) r9
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            int r1 = r9.getBuffLevel()
            java.lang.String r0 = "buff_level"
            r3.put(r0, r1)
            java.lang.String r2 = "buff_gift_id"
            long r0 = r9.getBuffGiftId()
            r3.put(r2, r0)
            com.bytedance.android.livesdk.gift.model.BuffLockInfo r0 = r9.getLockInfo()
            if (r0 == 0) goto L5b
            boolean r1 = r0.getLocked()
            r0 = 1
            if (r1 != r0) goto L5b
        L54:
            r3.put(r8, r0)
            r6.add(r3)
            goto L24
        L5b:
            r0 = 0
            goto L54
        L5d:
            r4.put(r7, r6)
        L60:
            if (r11 == 0) goto Lab
            java.lang.String r0 = "2"
            r4.put(r5, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r11.iterator()
        L70:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r3 = r5.next()
            com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo r3 = (com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) r3
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = r3.getMainText()
            java.lang.String r0 = "main_text"
            r2.put(r0, r1)
            java.lang.String r1 = r3.getCardName()
            if (r1 == 0) goto L95
            java.lang.String r0 = "card_name"
            r2.put(r0, r1)
        L95:
            com.bytedance.android.livesdk.gift.model.CardLockInfo r0 = r3.getLockInfo()
            if (r0 == 0) goto La6
            int r0 = r0.getLockStatus()
        L9f:
            r2.put(r8, r0)
            r6.add(r2)
            goto L70
        La6:
            r0 = 0
            goto L9f
        La8:
            r4.put(r7, r6)
        Lab:
            java.lang.Class<X.0mmZ> r0 = X.InterfaceC1413680mmZ.class
            X.06Cg r2 = X.C1486650ogG.LIZJ(r0)
            X.0mmZ r2 = (X.InterfaceC1413680mmZ) r2
            com.bytedance.android.live.profit.privilege.model.ProfitCheckType r1 = com.bytedance.android.live.profit.privilege.model.ProfitCheckType.GIFT_OPTION_RIGHT
            r0 = 0
            r2.z(r1, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1641790siU.LJIIIIZZ(long, java.util.List, java.util.List):void");
    }

    public static void LJIILIIL(JSONObject category, JSONObject metrics, JSONObject extras) throws JSONException {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        Iterator<String> itKeys = category.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = category.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
        Iterator<String> itKeys2 = metrics.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
        while (itKeys2.hasNext()) {
            String next2 = itKeys2.next();
            Intrinsics.checkNotNull(next2);
            Object obj2 = metrics.get(next2);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            c406200FpX2.LIZ(next2, obj2);
        }
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys3 = extras.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
        while (itKeys3.hasNext()) {
            String next3 = itKeys3.next();
            Intrinsics.checkNotNull(next3);
            Object obj3 = extras.get(next3);
            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
            c406200FpX3.LIZ(next3, obj3);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_video_gift_msg_consume_all", c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }

    @JvmStatic
    public static final void LJIIJJI(Integer num, long j, JSONObject jSONObject, int i) throws JSONException {
        int iIntValue;
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZIZ(EventType.BUSSINESS_API_CALL);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        c406200FpX.LIZ("status_code", Integer.valueOf(iIntValue));
        c406200FpX.LIZ("source", Long.valueOf(j));
        c406200FpX.LIZ("ttnet_from", Integer.valueOf(i));
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                Object obj = jSONObject.get(next);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                c406200FpX2.LIZ(next, obj);
            }
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_tt_download_result", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LIZLLL(boolean z, long j, int i, IBaseUser toUser, int i2) throws JSONException {
        Object obj;
        long roomId;
        long jLJJIJ;
        IRoom room;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        Bundle value;
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("send_scene", i2);
        jSONObject.put("is_send_all_mic", C1648290ssy.LJIJ() ? 1 : 0);
        jSONObject.put("gift_id", j);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) == null || (value = interfaceC1162704ZyNl1.getValue()) == null || (obj = value.get("gift_show_from")) == null) {
            obj = "";
        }
        jSONObject.put("source", obj);
        jSONObject.put("tab_index", i);
        jSONObject.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        List<IBaseUser> listLJ = C1648290ssy.LJ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
        Iterator<T> it = listLJ.iterator();
        while (it.hasNext()) {
            arrayList.add(((IBaseUserBase) it.next()).getIdString());
        }
        jSONObject.put("user_identifier", LIZ(arrayList));
        jSONObject.put("to_user_identifier", C1641980sin.LIZLLL().getValue());
        JSONObject jSONObject2 = new JSONObject();
        Object idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        InterfaceC1642330sjM interfaceC1642330sjMLIZIZ = LIZIZ();
        if (interfaceC1642330sjMLIZIZ != null && (room = interfaceC1642330sjMLIZIZ.getRoom()) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        jSONObject2.put("room_id", roomId);
        if (idString == null) {
            idString = 0L;
        }
        jSONObject2.put("user_id", idString);
        jSONObject2.put("to_user_id", toUser.getIdString());
        InterfaceC1642330sjM interfaceC1642330sjMLIZIZ2 = LIZIZ();
        if (interfaceC1642330sjMLIZIZ2 != null) {
            jLJJIJ = interfaceC1642330sjMLIZIZ2.LJJIJ();
        } else {
            jLJJIJ = 0;
        }
        if (jLJJIJ > 0) {
            jSONObject2.put("stay_room_duration", System.currentTimeMillis() - jLJJIJ);
        } else {
            jSONObject2.put("stay_room_duration", 0);
        }
        JSONObject jSONObject3 = new JSONObject();
        if (z) {
            jSONObject.put("status_code", 1);
            LiveTracingMonitor.LJ(C1640780sgr.LIZ("ttlive_gift_locate_status"), LiveTracingMonitor.EventModule.LIVE_GIFT, jSONObject, jSONObject2, jSONObject3);
            return;
        }
        jSONObject.put("status_code", 0);
        String strLIZ = C1640780sgr.LIZ("ttlive_gift_locate_status");
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.LIVE_GIFT;
        LiveTracingMonitor.LJ(strLIZ, eventModule, jSONObject, jSONObject2, jSONObject3);
        LiveTracingMonitor.LJ(C1640780sgr.LIZIZ("ttlive_gift_locate_status"), eventModule, jSONObject, jSONObject2, jSONObject3);
    }

    @JvmStatic
    public static final void LJIIJ(Integer num, String str, Integer num2, long j, int i, long j2) {
        int iIntValue;
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        c1641780siT.LIZ(EventModule.LIVE_GIFT);
        c1641780siT.LIZIZ(EventType.BUSSINESS_API_CALL);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
        int iIntValue2 = 0;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = 0;
        }
        c406200FpX.LIZ("status_code", Integer.valueOf(iIntValue));
        c406200FpX.LIZ("source", Long.valueOf(j));
        c406200FpX.LIZ("ttnet_from", Integer.valueOf(i));
        c406200FpX.LIZ("asset_id", Long.valueOf(j2));
        C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZJ);
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        c406200FpX2.LIZ("errorCode", Integer.valueOf(iIntValue2));
        if (str == null) {
            str = "";
        }
        c406200FpX2.LIZ("errorMsg", str);
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi("ttlive_gift_tt_download_result", c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LJIILL(long j, long j2, String errorMessage, int i, int i2, long j3, boolean z, String userId, long j4, String anchorId, String toUserId) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (z) {
            String strLIZIZ = C1640780sgr.LIZIZ("ttlive_prop_transaction_finish_status");
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
            c406200FpX.LIZ("prop_id", Long.valueOf(j2));
            c406200FpX.LIZ("error_code", Integer.valueOf(i));
            C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
            c406200FpX2.LIZ("room_id", Long.valueOf(j3));
            c406200FpX2.LIZ("user_id", userId);
            c406200FpX2.LIZ("anchor_id", anchorId);
            c406200FpX2.LIZ("to_user_id", toUserId);
            c406200FpX2.LIZ("to_room_id", Long.valueOf(j4));
            c406200FpX2.LIZ("send_scene", Integer.valueOf(i2));
            new C406200FpX(c1640980shB.LIZJ).LIZ(PushMessageHelper.ERROR_MESSAGE, errorMessage);
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi(strLIZIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            return;
        }
        String strLIZIZ2 = C1640780sgr.LIZIZ("ttlive_gift_transaction_finish_status");
        C1640980shB c1640980shB2 = new C1640980shB();
        c1640980shB2.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB2.LIZ);
        c406200FpX3.LIZ("gift_id", Long.valueOf(j));
        c406200FpX3.LIZ("error_code", Integer.valueOf(i));
        C406200FpX c406200FpX4 = new C406200FpX(c1640980shB2.LIZIZ);
        c406200FpX4.LIZ("room_id", Long.valueOf(j3));
        c406200FpX4.LIZ("user_id", userId);
        c406200FpX4.LIZ("anchor_id", anchorId);
        c406200FpX4.LIZ("to_user_id", toUserId);
        c406200FpX4.LIZ("to_room_id", Long.valueOf(j4));
        c406200FpX4.LIZ("send_scene", Integer.valueOf(i2));
        new C406200FpX(c1640980shB2.LIZJ).LIZ(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB2.LIZLLL;
        interfaceC1639920sfT2.vi(strLIZIZ2, c1641780siT2.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LJIILLIIL(long j, long j2, String errorMessage, int i, int i2, long j3, boolean z, String userId, long j4, String anchorId, String toUserId) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        if (z) {
            String strLIZ = C1640780sgr.LIZ("ttlive_prop_transaction_finish_status");
            C1640980shB c1640980shB = new C1640980shB();
            c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
            C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZ);
            c406200FpX.LIZ("prop_id", Long.valueOf(j2));
            c406200FpX.LIZ("error_code", Integer.valueOf(i));
            C406200FpX c406200FpX2 = new C406200FpX(c1640980shB.LIZIZ);
            c406200FpX2.LIZ("room_id", Long.valueOf(j3));
            c406200FpX2.LIZ("user_id", userId);
            c406200FpX2.LIZ("anchor_id", anchorId);
            c406200FpX2.LIZ("to_user_id", toUserId);
            c406200FpX2.LIZ("to_room_id", Long.valueOf(j4));
            c406200FpX2.LIZ("send_scene", Integer.valueOf(i2));
            new C406200FpX(c1640980shB.LIZJ).LIZ(PushMessageHelper.ERROR_MESSAGE, errorMessage);
            InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
            C1641780siT c1641780siT = c1640980shB.LIZLLL;
            interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            return;
        }
        String strLIZ2 = C1640780sgr.LIZ("ttlive_gift_transaction_finish_status");
        C1640980shB c1640980shB2 = new C1640980shB();
        c1640980shB2.LIZLLL.LIZ(EventModule.LIVE_GIFT);
        C406200FpX c406200FpX3 = new C406200FpX(c1640980shB2.LIZ);
        c406200FpX3.LIZ("gift_id", Long.valueOf(j));
        c406200FpX3.LIZ("error_code", Integer.valueOf(i));
        C406200FpX c406200FpX4 = new C406200FpX(c1640980shB2.LIZIZ);
        c406200FpX4.LIZ("room_id", Long.valueOf(j3));
        c406200FpX4.LIZ("user_id", userId);
        c406200FpX4.LIZ("anchor_id", anchorId);
        c406200FpX4.LIZ("to_user_id", toUserId);
        c406200FpX4.LIZ("to_room_id", Long.valueOf(j4));
        c406200FpX4.LIZ("send_scene", Integer.valueOf(i2));
        new C406200FpX(c1640980shB2.LIZJ).LIZ(PushMessageHelper.ERROR_MESSAGE, errorMessage);
        InterfaceC1639920sfT interfaceC1639920sfT2 = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB2.LIZLLL;
        interfaceC1639920sfT2.vi(strLIZ2, c1641780siT2.LIZLLL, c1640980shB2.LIZ, c1640980shB2.LIZIZ, c1640980shB2.LIZJ, c1641780siT2.LIZJ);
    }
}
