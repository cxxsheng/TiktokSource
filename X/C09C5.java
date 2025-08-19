package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapePTFixExperiment;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeSupportPiPExp;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.o.pip.OPiPService;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09C5, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09C5 implements InterfaceC1685070tqI {
    public final LandscapeFeedItem LIZ;
    public final LandscapeActivityVM LIZIZ;
    public final HashMap<String, String> LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1685070tqI
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZJ() {
        Lazy lazy = LandscapePTFixExperiment.LIZ;
        return ((Boolean) LandscapePTFixExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZ() {
        if (ICastService.LIZ.getInstance().LJIIIZ(this.LIZ.getAweme(), this.LIZIZ.g1, true)) {
            return false;
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1685070tqI
    public final boolean LIZIZ() {
        if (C1695730u7U.LJJIIZ(this.LIZ.getAweme())) {
            ILongVideoPlusService.LIZ.getClass();
            if (ILongVideoPlusService.Companion.LIZ().LJIJJLI(this.LIZ.getAweme())) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final String LJFF() {
        Aweme aweme = this.LIZ.getAweme();
        if (aweme != null && aweme.isCopyRightLongVideo() && this.LIZIZ.u1.length() > 0) {
            return this.LIZIZ.u1;
        }
        return this.LIZIZ.p1;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayFinishEvent() {
        Aweme aweme = this.LIZ.getAweme();
        if (aweme == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("ancestor_enter_from", LJFF());
        eventMapBuilder.appendParam("is_fake_landscape", LongerVideoSizeUtils.LIZ(aweme) ? 1 : 0);
        if (KeepBgPlayServiceImpl.LJFF().LIZIZ()) {
            Intrinsics.checkNotNull(eventMapBuilder);
            Boolean value = this.LIZIZ.t4.getValue();
            Fragment fragment = this.LIZIZ.z;
            HashMap<? extends String, ? extends String> map = new HashMap<>();
            C09CE.LJ(value, null, fragment, map);
            eventMapBuilder.appendParam(map);
        }
        if (LandscapeSupportPiPExp.LIZ() && OPiPService.LJFF().LJJIFFI()) {
            eventMapBuilder.appendParam("small_window_type", "landscape");
        }
        return eventMapBuilder.builder();
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayTimeEvent() {
        String str;
        long j;
        PlayProgressStruct playProgressStruct;
        Pair[] pairArr = new Pair[1];
        StringBuilder sb = StringBuilderCache.get();
        try {
            str = this.LIZIZ.g1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.mob.lan32", "genf", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            str = "landscape_default";
        }
        sb.append(str);
        sb.append("_v2");
        pairArr[0] = TuplesKt.to("enter_from", StringBuilderCache.release(sb));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (ContinuePlayTimeMobExp.LIZ()) {
            Aweme aweme = this.LIZ.getAweme();
            if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            mapMutableMapOf.put("end_moment", String.valueOf(j));
        }
        return mapMutableMapOf;
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> onReportVideoPlayEvent() {
        String string;
        PlayProgressStruct playProgressStruct;
        if (C1695730u7U.LJJIII(this.LIZ.getAweme())) {
            ILongVideoPlusService.LIZ.getClass();
            ILongVideoPlusService.Companion.LIZ().onReportHighlightPlayEvent(LJFF(), this.LIZ.getAweme());
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Boolean value = this.LIZIZ.t4.getValue();
        LandscapeActivityVM landscapeActivityVM = this.LIZIZ;
        Boolean bool = landscapeActivityVM.u4;
        Fragment fragment = landscapeActivityVM.z;
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        C09CE.LJ(value, bool, fragment, map);
        eventMapBuilder.appendParam(map);
        if (ContinuePlayTimeMobExp.LIZ()) {
            eventMapBuilder.appendParam("start_moment", String.valueOf(this.LIZIZ.LLIIJLIL().getVideoInfoProvider().getCurrentPosition()));
            Aweme aweme = this.LIZ.getAweme();
            if (aweme == null || (playProgressStruct = aweme.playProgress) == null || (string = Long.valueOf(playProgressStruct.playProgress).toString()) == null) {
                string = "";
            }
            eventMapBuilder.appendParam("server_progress_moment", string);
            if (ContinuePlayConditionOpt.LIZ()) {
                OptAllSceneStrategy optAllSceneStrategy = OptAllSceneStrategy.LIZ;
                Aweme aweme2 = this.LIZ.getAweme();
                optAllSceneStrategy.getClass();
                if (OptAllSceneStrategy.LIZ(aweme2)) {
                    eventMapBuilder.appendParam("relay_strategy", ContinuePlayConditionOptConfigExp.LIZ().LIZJ);
                    eventMapBuilder.appendParam("relay_local_record", ContinuePlayDiskCacheExp.LIZIZ().LIZ());
                }
            }
        }
        return eventMapBuilder.builder();
    }

    @Override // X.InterfaceC1685070tqI
    public final Map<String, Object> commonParams() {
        int iIntValue;
        int i;
        String string;
        String string2;
        String string3;
        String str;
        int i2;
        MixStatisStruct mixStatisStruct;
        Integer value;
        Aweme aweme = this.LIZ.getAweme();
        if (aweme == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (this.LIZIZ.Bl1() && (value = this.LIZIZ.V0.getValue()) != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.LIZIZ.g1);
        eventMapBuilder.appendParam("enter_method", C09CE.LJII(this.LIZIZ.E4));
        eventMapBuilder.appendParam("play_method", C09CE.LJII(this.LIZIZ.E4));
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        if (iIntValue > 0) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilder.appendParam("is_split_status", i);
        String str2 = this.LIZIZ.C1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("enter_landscape_method", str2);
        Integer num = C23668099b.LIZIZ;
        String str4 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_xy", string);
        Integer num2 = C23668099b.LIZLLL;
        if (num2 != null) {
            string2 = num2.toString();
        } else {
            string2 = null;
        }
        eventMapBuilder.appendParamIfNotNull("rotate_angle_z", string2);
        eventMapBuilder.appendParamIfNotNull("split_type", C09CE.LJIIIIZZ(Integer.valueOf(iIntValue)));
        eventMapBuilder.appendParam("previous_page", LJFF());
        eventMapBuilder.appendParamIfNotNull("feed_author_id", this.LIZ.getFeedGroupId());
        eventMapBuilder.appendParamIfNotNull("feed_group_id", this.LIZ.getFeedAuthorId());
        eventMapBuilder.appendParamIfNotNull("compilation_play_scene", this.LIZ.getCompilationPlayScene());
        eventMapBuilder.appendParamIfNotNull("compilation_play_method", this.LIZ.getCompilationPlayMethod());
        String mixId = aweme.getMixId();
        if (mixId == null) {
            mixId = "";
        }
        eventMapBuilder.appendParam("compilation_id", mixId);
        MixStruct mixInfo = aweme.getMixInfo();
        if (mixInfo == null || (mixStatisStruct = mixInfo.statis) == null || (string3 = Long.valueOf(mixStatisStruct.currentEpisode).toString()) == null) {
            string3 = "";
        }
        eventMapBuilder.appendParam("compilation_order", string3);
        if (this.LIZ.isAutoPlay()) {
            str = "auto";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        eventMapBuilder.appendParam("play_mode", str);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
        eventMapBuilder.appendParam("g_duration", C16EO.LJ(aweme));
        eventMapBuilder.appendParam("is_landscape_status", 1);
        eventMapBuilder.appendParam("is_landscape_first", this.LIZ.isFirst() ? 1 : 0);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) C2379609Dz.LJFF(aweme));
        C09CE.LIZ(eventMapBuilder, aweme);
        C09CE.LIZIZ(aweme, this.LIZIZ.g1, eventMapBuilder);
        C09CE.LIZJ(aweme, this.LIZIZ.g1, eventMapBuilder);
        String str5 = this.LIZIZ.b;
        if (C1693080u3D.LJIIJJI(aweme)) {
            if (str5 != null) {
                str3 = str5;
            }
            eventMapBuilder.appendParam("parent_group_id", str3);
        }
        if (Intrinsics.areEqual(this.LIZIZ.c, "2")) {
            eventMapBuilder.appendParam("is_xigua_source", ProfileManager.VERSION);
        }
        C09CE.LIZLLL(eventMapBuilder, aweme);
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) this.LIZJ);
        if (aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, this.LIZIZ.g1));
            eventMapBuilder.appendParam(C500540JdJ.LIZIZ.LIZIZ(aweme, null));
        }
        eventMapBuilder.appendParam(C1694610u5g.LIZIZ.LJIILL(aweme));
        if (!TextUtils.isEmpty(String.valueOf(eventMapBuilder.builder().get("card_type"))) && (i2 = this.LIZIZ.g) >= 0) {
            eventMapBuilder.appendParam("show_order", i2);
        }
        HashMap<String, String> map = this.LIZJ;
        if (map != null) {
            str4 = map.get("previous_page");
        }
        if (Intrinsics.areEqual(str4, "homepage_mediumvideo")) {
            eventMapBuilder.appendParam("is_first_video", Boolean.valueOf(this.LIZ.isFirst()));
        }
        eventMapBuilder.appendParam("is_model_from_local_cache", this.LIZ.getFromCache() ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public C09C5(LandscapeFeedItem item, LandscapeActivityVM activityViewModel, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(activityViewModel, "activityViewModel");
        this.LIZ = item;
        this.LIZIZ = activityViewModel;
        this.LIZJ = map;
        this.LIZLLL = true;
    }
}
