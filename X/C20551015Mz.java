package X;

import Y.AConsumerS124S0100000_37;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImContinuesChatReportSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakDataSource;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15Mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20551015Mz {
    public static final Map<String, Map<String, Long>> LIZ;
    public static final Map<String, Map<String, Long>> LIZIZ;

    static {
        Pair[] pairArr = new Pair[2];
        StreakDataSource streakDataSource = StreakDataSource.SERVER_EXT_SOURCE;
        String source = streakDataSource.getSource();
        Map<String, Long> mapLJJJJL = C1754050vdY.LJ().LJJJJL(streakDataSource.getSource());
        if (mapLJJJJL == null) {
            mapLJJJJL = new LinkedHashMap<>();
        }
        pairArr[0] = TuplesKt.to(source, mapLJJJJL);
        StreakDataSource streakDataSource2 = StreakDataSource.FAKE_EXT_SOURCE;
        String source2 = streakDataSource2.getSource();
        Map<String, Long> mapLJJJJL2 = C1754050vdY.LJ().LJJJJL(streakDataSource2.getSource());
        if (mapLJJJJL2 == null) {
            mapLJJJJL2 = new LinkedHashMap<>();
        }
        pairArr[1] = TuplesKt.to(source2, mapLJJJJL2);
        LIZ = MapsKt__MapsKt.mutableMapOf(pairArr);
        Pair[] pairArr2 = new Pair[2];
        String source3 = streakDataSource.getSource();
        Map<String, Long> mapLJJLIIIIJ = C1754050vdY.LJ().LJJLIIIIJ(streakDataSource.getSource());
        if (mapLJJLIIIIJ == null) {
            mapLJJLIIIIJ = new LinkedHashMap<>();
        }
        pairArr2[0] = TuplesKt.to(source3, mapLJJLIIIIJ);
        String source4 = streakDataSource2.getSource();
        Map<String, Long> mapLJJLIIIIJ2 = C1754050vdY.LJ().LJJLIIIIJ(streakDataSource2.getSource());
        if (mapLJJLIIIIJ2 == null) {
            mapLJJLIIIIJ2 = new LinkedHashMap<>();
        }
        pairArr2[1] = TuplesKt.to(source4, mapLJJLIIIIJ2);
        LIZIZ = MapsKt__MapsKt.mutableMapOf(pairArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.15N0] */
    public static void LIZJ(C15N6 streakBizData) {
        long jLongValue;
        boolean z;
        boolean z2;
        String str;
        String str2;
        Map<String, String> ext;
        String str3;
        Map<String, String> ext2;
        Map<String, String> ext3;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(streakBizData, "streakBizData");
        if (!((Boolean) ImContinuesChatReportSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        String str4 = streakBizData.LIZ.h;
        int i = 0;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            String source = streakBizData.LIZLLL.getSource();
            Map<String, Map<String, Long>> map = LIZIZ;
            Map<String, Long> map2 = map.get(source);
            long jLongValue2 = 0;
            if (map2 != null && (l2 = map2.get(str4)) != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
            if (jLongValue == streakBizData.LIZIZ) {
                z = true;
            } else {
                z = false;
                Map<String, Long> map3 = map.get(source);
                if (map3 != null) {
                    map3.put(str4, Long.valueOf(streakBizData.LIZIZ));
                }
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                Map<String, Long> map4 = map.get(source);
                c1754050vdYLJ.getClass();
                try {
                    String strLJIIJJI = GsonUtil.LJIIJJI(map4);
                    Keva keva = c1754050vdYLJ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("key_streak_light_report");
                    sb.append(source);
                    keva.storeString(StringBuilderCache.release(sb), strLJIIJJI);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "seste2ligrma", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e("setContinuesChatOtherReportMap error:", e);
                }
            }
            Map<String, Long> map5 = LIZ.get(source);
            if (map5 != null && (l = map5.get(str4)) != null) {
                jLongValue2 = l.longValue();
            }
            if (C1737530vCu.LIZJ() <= jLongValue2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (streakBizData.LIZ.a == StreakState.LIGHT && !z && !z2) {
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(str4);
                StreakDataSource streakDataSource = streakBizData.LIZLLL;
                if (conversationLJII != null) {
                    ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                    String str5 = "";
                    if (coreInfo == null || (ext3 = coreInfo.getExt()) == null || (str = ext3.get("a:consecutive_chat")) == null) {
                        str = "";
                    }
                    ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
                    if (coreInfo2 == null || (ext2 = coreInfo2.getExt()) == null || (str2 = ext2.get("a:consecutive_level")) == null) {
                        str2 = "";
                    }
                    ConversationCoreInfo coreInfo3 = conversationLJII.getCoreInfo();
                    if (coreInfo3 != null && (ext = coreInfo3.getExt()) != null && (str3 = ext.get("a:consecutive_chat_data")) != null) {
                        str5 = str3;
                    }
                    C15N1 c15n1 = new C15N1();
                    c15n1.LIZJ(str);
                    c15n1.LIZIZ(str2);
                    c15n1.LIZ(str5);
                    ?? r4 = new Object() { // from class: X.15N0

                        @SerializedName(Scene.SCENE_SERVICE)
                        public String LIZ;

                        @SerializedName("conversation_type")
                        public Integer LIZIZ;

                        @SerializedName("conversation_short_id")
                        public Long LIZJ;

                        @SerializedName("conversation_id")
                        public String LIZLLL;

                        @SerializedName("light_timestamp_ms")
                        public Long LJ;

                        @SerializedName("consecutive_chat_ext_info")
                        public C15N1 LJFF;

                        @SerializedName("source")
                        public Integer LJI;

                        @SerializedName("user_new_flame_protocol")
                        public boolean LJII;

                        public final void LJII() {
                            this.LJII = true;
                        }

                        public final void LIZ(Integer num) {
                            this.LIZIZ = num;
                        }

                        public final void LIZIZ(String str6) {
                            this.LIZLLL = str6;
                        }

                        public final void LIZJ(Integer num) {
                            this.LJI = num;
                        }

                        public final void LIZLLL(Long l3) {
                            this.LIZJ = l3;
                        }

                        public final void LJ(C15N1 c15n12) {
                            this.LJFF = c15n12;
                        }

                        public final void LJFF(Long l3) {
                            this.LJ = l3;
                        }

                        public final void LJI(String str6) {
                            this.LIZ = str6;
                        }
                    };
                    r4.LJI("new_protocol");
                    r4.LIZ(Integer.valueOf(conversationLJII.getConversationType()));
                    r4.LIZLLL(Long.valueOf(conversationLJII.getConversationShortId()));
                    r4.LIZIZ(conversationLJII.getConversationId());
                    r4.LJFF(Long.valueOf(C1737530vCu.LIZIZ()));
                    r4.LJ(c15n1);
                    if (streakDataSource != StreakDataSource.SERVER_EXT_SOURCE) {
                        i = 1;
                    }
                    r4.LIZJ(Integer.valueOf(i));
                    r4.LJII();
                    CommonNetApiUtil.LIZ.reportContinuesChat(r4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS515S0200000_42(streakDataSource, conversationLJII, 61), 34), new AConsumerS124S0100000_37((Function1) AFLambdaS365S0000000_12.get$arr$(449), 34));
                }
            }
        }
    }

    public static void LIZ(int i, String str) {
        C1866710yZG.LJFF("streak_pet_webp_load_status", MapsKt__MapsKt.mapOf(TuplesKt.to("status", String.valueOf(i)), TuplesKt.to("error_msg", str)));
    }

    public static void LIZIZ(String str, String str2, boolean z, boolean z2, String str3, String str4, int i, Map extraParams) {
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z2) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("if_not_streak", str5);
        c1849320y7D.LJJIFFI("enter_from", str);
        if (z) {
            str6 = "group";
        } else {
            str6 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str6);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        if (str4 != null && str4.length() != 0) {
            str7 = "text";
        } else {
            str7 = "icon";
        }
        c1849320y7D.LJJIFFI("show_type", str7);
        c1849320y7D.LJJIFFI("color", str2);
        c1849320y7D.LJJIFFI("notice_type", str2);
        c1849320y7D.LJJIFFI("streak_day_num", String.valueOf(i));
        for (Map.Entry entry : extraParams.entrySet()) {
            c1849320y7D.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
        }
        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "SpringFestival", false, 2, (Object) null)) {
            c1849320y7D.LJJIFFI(PlatformAbility.LIZIZ.getAvTools().LJ(), "ug_activity");
        }
        Map<String, String> mapBuilder = c1849320y7D.builder();
        C1748600vUl c1748600vUl = C1748600vUl.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("chat_streak_show enterFrom=");
        sb.append(str);
        sb.append(": ");
        sb.append(mapBuilder);
        C1748600vUl.LJFF(c1748600vUl, StringBuilderCache.release(sb), str3, 4);
        C1866710yZG.LJFF("chat_streak_show", mapBuilder);
    }
}
