package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CF, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(C10CJ c10cj, C10CJ c10cj2, String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        if (C10CH.LIZIZ(c10cj, c10cj2)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            C0XJG.LIZ(c10cj, c10cj2, eventKey, eventMapBuilderNewBuilder, null, 48);
        } else {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", C10CL.LIZ(c10cj, c10cj2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventKey, eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobMixButtonICClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJI(C10CJ c10cj, C10CJ c10cj2, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", C10CL.LIZ(c10cj, c10cj2));
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_view_all_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "mobShowAllClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(C10CJ c10cj, C10CJ c10cj2, String sectionName, C19244810Ap c19244810Ap) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        LIZJ("pad_episode_cover_click", c10cj, c10cj2, sectionName, c19244810Ap, null);
    }

    public static void LIZLLL(C10CJ c10cj, C10CJ c10cj2, String sectionName, C19244810Ap c19244810Ap) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        LIZJ("pad_episode_cover_show", c10cj, c10cj2, sectionName, c19244810Ap, null);
    }

    public static void LJ(C10CJ c10cj, C10CJ c10cj2, String enterMethodValue, String eventName) {
        Intrinsics.checkNotNullParameter(enterMethodValue, "enterMethodValue");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String strLIZ = C10CL.LIZ(c10cj, c10cj2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", enterMethodValue);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "mobHeaderFunctionAreaClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJII(C10CJ c10cj, C10CJ c10cj2, String str, String str2) {
        String strLIZ = C10CL.LIZ(c10cj, c10cj2);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
        eventMapBuilderNewBuilder.appendParam("sub_tab_type", str);
        eventMapBuilderNewBuilder.appendParam("filter_name", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_sub_filter_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.PadCardChannelMobHelper", "mobSubFilterClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIIIZZ(C10CJ c10cj, C10CJ c10cj2, String moduleName, long j) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        if (C10CH.LIZIZ(c10cj, c10cj2)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", j);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C0XJG.LIZ(c10cj, c10cj2, "pad_sub_tab_module_stay_time", eventMapBuilderNewBuilder, moduleName, 16);
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_pad_cinema_tab");
        eventMapBuilderNewBuilder2.appendParam("sub_tab_type", moduleName);
        eventMapBuilderNewBuilder2.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_sub_tab_module_stay_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.cinema.mob.PadCinemaV2MobHelper", "mobSubTabStayTime", "(Ljava/lang/String;J)V", "0");
    }

    public static void LIZIZ(boolean z, C10CJ c10cj, C10CJ c10cj2, String sectionName, C19244810Ap c19244810Ap) {
        String str;
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        if (z) {
            str = "pad_episode_cover_favourite";
        } else {
            str = "pad_episode_cover_favourite_cancel";
        }
        LIZJ(str, c10cj, c10cj2, sectionName, c19244810Ap, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024f A[PHI: r1 r2
      0x024f: PHI (r1v34 java.lang.String) = (r1v31 java.lang.String), (r1v35 java.lang.String) binds: [B:136:0x024d, B:134:0x024a] A[DONT_GENERATE, DONT_INLINE]
      0x024f: PHI (r2v21 com.ss.ugc.aweme.SeriesStructV2) = (r2v20 com.ss.ugc.aweme.SeriesStructV2), (r2v22 com.ss.ugc.aweme.SeriesStructV2) binds: [B:136:0x024d, B:134:0x024a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r20, X.C10CJ r21, X.C10CJ r22, java.lang.String r23, X.C19244810Ap r24, java.util.Map r25) {
        /*
            Method dump skipped, instructions count: 1414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10CF.LIZJ(java.lang.String, X.10CJ, X.10CJ, java.lang.String, X.10Ap, java.util.Map):void");
    }
}
