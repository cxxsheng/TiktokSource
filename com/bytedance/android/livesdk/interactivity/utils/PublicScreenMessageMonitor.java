package com.bytedance.android.livesdk.interactivity.utils;

import X.AbstractC1587520rIx;
import X.AbstractC1590530rNo;
import X.C1577600r2x;
import X.C1578230r3y;
import X.C1578290r44;
import X.C1589300rLp;
import X.C1590250rNM;
import X.C1590260rNN;
import X.C1590280rNP;
import X.C1590410rNc;
import X.C274780Aj3;
import X.C630990OiE;
import X.InterfaceC1578220r3x;
import X.InterfaceC1589690rMS;
import X.RunnableC1590290rNQ;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageHeatState;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.SuffixText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes27.dex */
public final class PublicScreenMessageMonitor implements InterfaceC1589690rMS {
    public static long LIZLLL;
    public static long LJ;
    public static boolean LJIJ;
    public static final PublicScreenMessageMonitor LIZ = new PublicScreenMessageMonitor();
    public static final SimpleDateFormat LIZIZ = new SimpleDateFormat("yyyy.MM.dd HH:mm:ss");
    public static String LIZJ = "";
    public static final Map<String, String> LJFF = new LinkedHashMap();
    public static final ArrayList<AbstractC1590530rNo> LJI = new ArrayList<>();
    public static final Map<String, Integer> LJII = new HashMap();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(378));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(379));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(381));
    public static final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(380));
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(383));
    public static final Lazy LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(387));
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(382));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(388));
    public static final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(385));
    public static final Lazy LJIIZILJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(384));
    public static PSMessageHeatState LJIJI = PSMessageHeatState.NORMAL;
    public static final Lazy LJIJJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(376));
    public static final Lazy LJIJJLI = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(377));
    public static final Lazy LJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(386));
    public static final long LJJ = new SettingKey<Integer>() { // from class: X.04VS
    }.getValue().longValue() * 1000;
    public static final RunnableC1590290rNQ LJJI = new Runnable() { // from class: X.0rNQ
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            PublicScreenMessageMonitor publicScreenMessageMonitor = PublicScreenMessageMonitor.LIZ;
            PublicScreenMessageMonitor.LJJ();
            long jCurrentTimeMillis = System.currentTimeMillis() + PublicScreenMessageMonitor.LJ;
            String strLJIJJ = PublicScreenMessageMonitor.LJIJJ(jCurrentTimeMillis);
            Intrinsics.checkNotNullParameter(strLJIJJ, "<set-?>");
            PublicScreenMessageMonitor.LIZJ = strLJIJJ;
            PublicScreenMessageMonitor.LIZLLL = jCurrentTimeMillis;
            MainThreadPostUtils.LIZJ(this, PublicScreenMessageMonitor.LJIL(jCurrentTimeMillis));
        }
    };

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    public static C1590410rNc LJIJJLI() {
        return (C1590410rNc) LJIILLIIL.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJJ() {
        String str;
        Map<String, String> map = LJFF;
        ((LinkedHashMap) map).clear();
        LIZJ = LJIJJ(LIZLLL);
        long jCurrentTimeMillis = System.currentTimeMillis() + LJ;
        map.put("summary_start_time", LIZJ);
        map.put("summary_start_ts", String.valueOf(LIZLLL));
        map.put("summary_end_time", LJIJJ(jCurrentTimeMillis));
        map.put("summary_end_ts", String.valueOf(jCurrentTimeMillis));
        map.put("high_priority_effect_cnt", String.valueOf(LJIJJLI().LIZ));
        map.put("low_priority_effect_cnt", String.valueOf(LJIJJLI().LIZIZ));
        map.put("both_priority_effect_cnt", String.valueOf(LJIJJLI().LIZJ));
        LJIJJLI().getClass();
        map.put("message_hover_cnt", String.valueOf(0));
        if (LJIJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_anchor", str);
        map.put("room_hot_level", String.valueOf(LJIJI.getValue()));
        for (Map.Entry entry : ((HashMap) LJII).entrySet()) {
            LJFF.put(entry.getKey(), String.valueOf(((Number) entry.getValue()).intValue()));
        }
        ((HashMap) LJII).clear();
        Iterator<AbstractC1590530rNo> it = LJI.iterator();
        while (it.hasNext()) {
            AbstractC1590530rNo next = it.next();
            next.LIZIZ(LJFF);
            next.LJ();
        }
        C1590410rNc c1590410rNcLJIJJLI = LJIJJLI();
        c1590410rNcLJIJJLI.LIZ = 0;
        c1590410rNcLJIJJLI.LIZIZ = 0;
        c1590410rNcLJIJJLI.LIZJ = 0;
        MiddlewareLiveLogger.inst().sendLog("livesdk_screen_message_show_summary", LJFF, IRoom.class, C274780Aj3.class);
        C1589300rLp c1589300rLp = (C1589300rLp) LJIL.getValue();
        if (!c1589300rLp.LIZLLL && c1589300rLp.LIZ + c1589300rLp.LIZIZ + c1589300rLp.LIZJ == 0) {
            return;
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_selected_message_show", MapsKt__MapsKt.mapOf(TuplesKt.to("diamond_message_number", String.valueOf(c1589300rLp.LIZ)), TuplesKt.to("comment_number", String.valueOf(c1589300rLp.LIZIZ)), TuplesKt.to("barrage_number", String.valueOf(c1589300rLp.LIZJ))), IRoom.class);
        c1589300rLp.LIZ = 0;
        c1589300rLp.LIZIZ = 0;
        c1589300rLp.LIZJ = 0;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            abstractC1587520rIx.LJIJJLI = true;
        }
    }

    public static String LJIJJ(long j) {
        String str = LIZIZ.format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static long LJIL(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(12);
        long j2 = (((i * 60) + calendar.get(13)) * 1000) + calendar.get(14);
        long j3 = LJJ;
        return j3 - (j2 % j3);
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            if (abstractC1587520rIx.LIZIZ.isInsert()) {
                abstractC1587520rIx.LJIILJJIL = 0L;
                abstractC1587520rIx.LJIILL = Long.valueOf(System.currentTimeMillis() - abstractC1587520rIx.LIZIZ.getReceiveTime());
            } else {
                long receiveTime = abstractC1587520rIx.LIZIZ.getReceiveTime();
                C630990OiE.LIZ.getClass();
                long j = receiveTime + C630990OiE.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() + C630990OiE.LIZIZ;
                abstractC1587520rIx.LJIILJJIL = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(j - abstractC1587520rIx.LIZIZ.getTimestamp(), 0L));
                abstractC1587520rIx.LJIILL = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - j, 0L));
            }
            ((AbstractC1590530rNo) LJIJJ.getValue()).LIZ(abstractC1587520rIx);
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx.LIZIZ.isInsert()) {
            abstractC1587520rIx.LJIILJJIL = 0L;
            abstractC1587520rIx.LJIILL = Long.valueOf(System.currentTimeMillis() - abstractC1587520rIx.LIZIZ.getReceiveTime());
            return;
        }
        long receiveTime = abstractC1587520rIx.LIZIZ.getReceiveTime();
        C630990OiE.LIZ.getClass();
        long j = receiveTime + C630990OiE.LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() + C630990OiE.LIZIZ;
        abstractC1587520rIx.LJIILJJIL = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(j - abstractC1587520rIx.LIZIZ.getTimestamp(), 0L));
        abstractC1587520rIx.LJIILL = Long.valueOf(RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - j, 0L));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        String str;
        IPublicScreenMessage iPublicScreenMessage;
        boolean z;
        IPublicScreenMessage iPublicScreenMessage2;
        IPublicAreaCommon orInitPublicAreaCommon;
        String messageMethod;
        String messageMethod2;
        IPublicScreenMessage iPublicScreenMessage3;
        IPublicAreaCommon orInitPublicAreaCommon2;
        String messageMethod3;
        String str2;
        ISocialMessage iSocialMessage;
        IMemberMessage iMemberMessage;
        Map<String, String> buriedPoint;
        Object obj;
        IPublicAreaCommon orInitPublicAreaCommon3;
        String string;
        Object obj2;
        IPublicScreenMessage iPublicScreenMessage4;
        IPublicAreaCommon orInitPublicAreaCommon4;
        SuffixText suffixText;
        boolean z2;
        Object obj3;
        String messageMethod4;
        int iIntValue;
        Map<String, String> trackingParams;
        if (abstractC1587520rIx == null || ((HashMap) abstractC1587520rIx.LJIILIIL).containsKey("show_tag_for_public_screen_track_stat")) {
            return;
        }
        Map<String, String> map = abstractC1587520rIx.LJIILIIL;
        if (map != null) {
            ((HashMap) map).put("show_tag_for_public_screen_track_stat", "has_show");
        }
        IPublicAreaCommon iPublicAreaCommonLJJ = abstractC1587520rIx.LJJ();
        if (iPublicAreaCommonLJJ != null && (trackingParams = iPublicAreaCommonLJJ.getTrackingParams()) != null) {
            str = trackingParams.get("pv_show_stat_key");
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            String[] strArrSplit = TextUtils.split(str, Constants.ACCEPT_TIME_SEPARATOR_SP);
            Intrinsics.checkNotNull(strArrSplit);
            for (String str3 : strArrSplit) {
                if (str3 != null) {
                    HashMap map2 = (HashMap) LJII;
                    Integer num = (Integer) map2.get(str3);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    map2.put(str3, Integer.valueOf(iIntValue + 1));
                }
            }
        }
        boolean z3 = LJIJ;
        String str4 = "";
        String str5 = ProfileManager.VERSION;
        if (z3) {
            T t2 = abstractC1587520rIx.LIZIZ;
            if ((t2 instanceof IPublicScreenMessage) && (iPublicScreenMessage4 = (IPublicScreenMessage) t2) != null && (orInitPublicAreaCommon4 = iPublicScreenMessage4.getOrInitPublicAreaCommon()) != null && (suffixText = orInitPublicAreaCommon4.getSuffixText()) != null) {
                if (suffixText.getBizType() == 300) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                HashMap map3 = new HashMap();
                if (!z2) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                map3.put("is_mark", obj3);
                T t3 = abstractC1587520rIx.LIZIZ;
                if (t3 == 0 || (messageMethod4 = t3.getMessageMethod()) == null) {
                    messageMethod4 = "";
                }
                map3.put(PushMessageHelper.MESSAGE_TYPE, messageMethod4);
                map3.put("user_id", abstractC1587520rIx.LJJII());
                Map<String, String> trackingParams2 = orInitPublicAreaCommon4.getTrackingParams();
                if (trackingParams2 != null) {
                    map3.putAll(trackingParams2);
                }
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_tag_priority_display_user_message_show", map3, IRoom.class);
            }
        }
        T t4 = abstractC1587520rIx.LIZIZ;
        if (t4 instanceof IPublicScreenMessage) {
            iPublicScreenMessage = (IPublicScreenMessage) t4;
        } else {
            iPublicScreenMessage = null;
        }
        if (iPublicScreenMessage != null && (orInitPublicAreaCommon3 = iPublicScreenMessage.getOrInitPublicAreaCommon()) != null && orInitPublicAreaCommon3.getShouldLogLightInteractMob()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            T t5 = abstractC1587520rIx.LIZIZ;
            if (t5 == 0 || (string = Long.valueOf(t5.getMessageId()).toString()) == null) {
                string = "";
            }
            linkedHashMap.put("msg_id", string);
            if (!LJIJ) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_anchor", obj2);
            Map<String, String> lightInteractMobParams = orInitPublicAreaCommon3.getLightInteractMobParams();
            if (lightInteractMobParams != null) {
                linkedHashMap.putAll(lightInteractMobParams);
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_light_interaction_show", linkedHashMap, IRoom.class, C274780Aj3.class);
        }
        T t6 = abstractC1587520rIx.LIZIZ;
        if (t6 != 0 && (messageMethod2 = t6.getMessageMethod()) != null) {
            switch (messageMethod2.hashCode()) {
                case -1988298150:
                    if (messageMethod2.equals("WebcastMemberMessage")) {
                        T t7 = abstractC1587520rIx.LIZIZ;
                        if ((t7 instanceof IMemberMessage) && (iMemberMessage = (IMemberMessage) t7) != null && (buriedPoint = iMemberMessage.getBuriedPoint()) != null && !buriedPoint.isEmpty()) {
                            HashMap map4 = new HashMap();
                            map4.putAll(buriedPoint);
                            if (!LJIJ) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            map4.put("is_anchor", obj);
                            map4.put("show_time", String.valueOf(TimeUtil.LIZJ()));
                            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_enterroom_show", map4, new C274780Aj3(), IRoom.class);
                        }
                        ((AbstractC1590530rNo) LJIIIZ.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
                case -1975915993:
                    if (messageMethod2.equals("WebcastSocialMessage")) {
                        T t8 = abstractC1587520rIx.LIZIZ;
                        if ((t8 instanceof ISocialMessage) && (iSocialMessage = (ISocialMessage) t8) != null) {
                            if (iSocialMessage.getAction() == 1) {
                                ((AbstractC1590530rNo) LJIIJJI.getValue()).LIZ(abstractC1587520rIx);
                                break;
                            } else if (iSocialMessage.getAction() == 3) {
                                ((AbstractC1590530rNo) LJIILIIL.getValue()).LIZ(abstractC1587520rIx);
                                break;
                            }
                        }
                    }
                    break;
                case -1441604104:
                    if (messageMethod2.equals("GiftGroupMessage")) {
                        ((AbstractC1590530rNo) LJIIJ.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
                case -1367943111:
                    if (messageMethod2.equals("WebcastRoomMessage")) {
                        ((AbstractC1590530rNo) LJIIJ.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
                case -778540718:
                    if (messageMethod2.equals("WebcastTopAggregateChatMessage")) {
                        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_interaction_available", ProfileManager.VERSION));
                        T t9 = abstractC1587520rIx.LIZIZ;
                        if ((t9 instanceof IPublicScreenMessage) && (iPublicScreenMessage3 = (IPublicScreenMessage) t9) != null && (orInitPublicAreaCommon2 = iPublicScreenMessage3.getOrInitPublicAreaCommon()) != null) {
                            SuffixText suffixText2 = orInitPublicAreaCommon2.getSuffixText();
                            if (suffixText2 != null) {
                                if (suffixText2.getBizType() != 300) {
                                    str2 = "0";
                                } else {
                                    str2 = ProfileManager.VERSION;
                                }
                                mapMutableMapOf.put("is_mark", str2);
                            }
                            T t10 = abstractC1587520rIx.LIZIZ;
                            if (t10 == 0 || (messageMethod3 = t10.getMessageMethod()) == null) {
                                messageMethod3 = "";
                            }
                            mapMutableMapOf.put(PushMessageHelper.MESSAGE_TYPE, messageMethod3);
                            mapMutableMapOf.put("user_id", abstractC1587520rIx.LJJII());
                            Map<String, String> trackingParams3 = orInitPublicAreaCommon2.getTrackingParams();
                            if (trackingParams3 != null) {
                                mapMutableMapOf.putAll(trackingParams3);
                            }
                            MiddlewareLiveLogger.inst().sendLog("livesdk_screen_system_msg_show", mapMutableMapOf, C274780Aj3.class, IRoom.class);
                            break;
                        }
                    }
                    break;
                case 41447196:
                    if (messageMethod2.equals("WebcastChatMessage")) {
                        ((AbstractC1590530rNo) LJIIIIZZ.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
                case 324745274:
                    if (messageMethod2.equals("WebcastLinkMessage")) {
                        ((AbstractC1590530rNo) LJIIL.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
                case 799725124:
                    if (messageMethod2.equals("WebcastGiftMessage")) {
                        ((AbstractC1590530rNo) LJIIJ.getValue()).LIZ(abstractC1587520rIx);
                        break;
                    }
                    break;
            }
        }
        T t11 = abstractC1587520rIx.LIZIZ;
        if ((t11 instanceof IPublicScreenMessage) && (iPublicScreenMessage2 = (IPublicScreenMessage) t11) != null && (orInitPublicAreaCommon = iPublicScreenMessage2.getOrInitPublicAreaCommon()) != null && orInitPublicAreaCommon.isLikeComment()) {
            Map<String, String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("msg_show_type", "public_screen_highly_like"));
            SuffixText suffixText3 = orInitPublicAreaCommon.getSuffixText();
            if (suffixText3 != null) {
                if (suffixText3.getBizType() != 300) {
                    str5 = "0";
                }
                mapMutableMapOf2.put("is_mark", str5);
            }
            T t12 = abstractC1587520rIx.LIZIZ;
            if (t12 != 0 && (messageMethod = t12.getMessageMethod()) != null) {
                str4 = messageMethod;
            }
            mapMutableMapOf2.put(PushMessageHelper.MESSAGE_TYPE, str4);
            mapMutableMapOf2.put("user_id", abstractC1587520rIx.LJJII());
            Map<String, String> trackingParams4 = orInitPublicAreaCommon.getTrackingParams();
            if (trackingParams4 != null) {
                mapMutableMapOf2.putAll(trackingParams4);
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_public_screen_high_priority_message_show", mapMutableMapOf2, C274780Aj3.class, IRoom.class);
        }
        C1590280rNP c1590280rNP = (C1590280rNP) LJIIZILJ.getValue();
        c1590280rNP.getClass();
        int i = C1590250rNM.LIZ[abstractC1587520rIx.LJJII.ordinal()];
        if (i == 1) {
            c1590280rNP.LJIJI++;
        } else if (i == 2) {
            c1590280rNP.LJIJJ++;
        } else if (i == 3) {
            T t13 = abstractC1587520rIx.LIZIZ;
            if ((t13 instanceof IGiftMessage) || (t13 instanceof C1577600r2x) || (((z = t13 instanceof IRoomMessage)) && ((IRoomMessage) t13).isGiftTypeMessage())) {
                c1590280rNP.LJIJJLI++;
            } else if (z && Intrinsics.areEqual(((IRoomMessage) t13).getBizScene(), "ecom_order_msg")) {
                c1590280rNP.LJIL++;
            } else {
                c1590280rNP.LJJ++;
            }
        }
        int i2 = C1590250rNM.LIZIZ[abstractC1587520rIx.LJJIFFI.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    c1590280rNP.LJIIZILJ++;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            c1590280rNP.LJIJ++;
            return;
        }
        c1590280rNP.LJIILLIIL++;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget iWidget, String str) {
        C1578290r44.LIZIZ(iWidget, str);
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        MainThreadPostUtils.LIZLLL(LJJI);
        LJJ();
        ((LinkedHashMap) LJFF).clear();
        Iterator<AbstractC1590530rNo> it = LJI.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
        LJI.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        C1578290r44.LIZ(widget, room, publicScreenData);
        LJIJ = z;
        Lazy lazy = LJIJJ;
        ((C1590260rNN) lazy.getValue()).LJIIZILJ = z;
        ((C1590260rNN) lazy.getValue()).LJIJ = room;
        ((C1590260rNN) lazy.getValue()).LJIJI = publicScreenData;
        LJI.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1590530rNo[]{LJIIIIZZ.getValue(), LJIIIZ.getValue(), LJIIJ.getValue(), LJIIJJI.getValue(), LJIIL.getValue(), LJIILIIL.getValue(), LJIILJJIL.getValue(), LJIILL.getValue(), lazy.getValue(), LJIIZILJ.getValue(), LJIJJLI.getValue()}));
        C630990OiE.LIZ.getClass();
        LJ = C630990OiE.LIZIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() + LJ;
        LIZJ = LJIJJ(jCurrentTimeMillis);
        LIZLLL = jCurrentTimeMillis;
        long jLJIL = LJIL(jCurrentTimeMillis);
        RunnableC1590290rNQ runnableC1590290rNQ = LJJI;
        MainThreadPostUtils.LIZLLL(runnableC1590290rNQ);
        MainThreadPostUtils.LIZJ(runnableC1590290rNQ, jLJIL);
    }
}
