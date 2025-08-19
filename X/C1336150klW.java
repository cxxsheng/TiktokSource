package X;

import Y.AConsumerS115S0100000_28;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import com.ss.android.ugc.aweme.panel.creative.CollectApi;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.service.ISocialCameraFollowShootService;
import com.ss.android.ugc.aweme.tools.cutsamemv.event.TemplateCollectEvent;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0klW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336150klW extends BaseCollectAndRecordFeedPanel {
    public long A4;
    public int r4;
    public final boolean s4;
    public final int t4;
    public final int u4;
    public final String v4;
    public final int w4;
    public final String x4;
    public final int y4;
    public Boolean z4;

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
        C1024360ced.LIZ(this, j, j2, str);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int B() {
        return this.r4;
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int D() {
        return this.t4;
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final int E() {
        return this.u4;
    }

    public final boolean O() {
        Boolean boolValueOf;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            boolValueOf = Boolean.valueOf(currentAweme.isMusicBackup);
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public final void T() {
        C2252381Cz3 c2252381Cz3 = C2252381Cz3.LIZIZ;
        ISocialCameraFollowShootService iSocialCameraFollowShootServiceLJ = c2252381Cz3.LJ();
        Aweme currentAweme = getCurrentAweme();
        ISocialCameraFollowShootService.Page page = ISocialCameraFollowShootService.Page.TEMPLATE_DETAIL_FEED;
        boolean zLIZLLL = iSocialCameraFollowShootServiceLJ.LIZLLL(currentAweme, null, null, null, page);
        J(zLIZLLL);
        if (zLIZLLL) {
            c2252381Cz3.LJ().LJFF(this.P3, page);
        }
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void A() {
        Music music;
        super.A();
        if (O()) {
            this.A4 = System.currentTimeMillis();
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && (music = currentAweme.getMusic()) != null) {
                music.setCollectStatus(1);
                CollectApi.LIZ.getClass();
                CommonUtilsKt.LJIJ(CommonUtilsKt.LJJIFFI(C0G2W.LIZIZ.musicCollectV1(music.getMid(), 1, getCurrentAwemeId(), 26))).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(music, this, 62), 77), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 303), 77));
            }
            Q(true);
            return;
        }
        N(true);
        P(true);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void G() {
        Music music;
        boolean zBooleanValue = false;
        if (O()) {
            this.r4 = R.string.__res_0x7f1123cf;
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && (music = currentAweme.getMusic()) != null && music.isCollected()) {
                L();
            } else {
                M();
            }
        } else {
            Boolean bool = this.z4;
            if (bool == null) {
                Bundle bundle = this.T2;
                if (bundle != null) {
                    zBooleanValue = bundle.getBoolean("mv_collect", false);
                }
            } else {
                Intrinsics.checkNotNull(bool);
                zBooleanValue = bool.booleanValue();
            }
            this.r4 = R.string.__res_0x7f1123d5;
            if (zBooleanValue) {
                L();
            } else {
                M();
            }
        }
        T();
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void I() {
        Boolean boolValueOf;
        Aweme currentAweme = getCurrentAweme();
        Music music = null;
        if (currentAweme != null) {
            boolValueOf = Boolean.valueOf(currentAweme.isMusicBackup);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            C1337670kny c1337670kny = C1337670kny.LIZIZ;
            Activity activity = getActivity();
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            Fragment fragment = getFragment();
            Intrinsics.checkNotNullExpressionValue(fragment, "getFragment(...)");
            Aweme currentAweme2 = getCurrentAweme();
            if (currentAweme2 != null) {
                music = currentAweme2.getMusic();
            }
            c1337670kny.LJIIIZ(activity, fragment, music, getCurrentAweme(), this.P2, this.T2, this.mCurrentPosition, getCurrentAwemeId());
            return;
        }
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        Activity activity2 = getActivity();
        Intrinsics.checkNotNullExpressionValue(activity2, "getActivity(...)");
        iToolsExternalBusinessServiceLJJJJZI.LJJJI(activity2, getCurrentAweme(), this.P2, this.T2).LIZ(new C1332050keu("ai_anchor", "mv_anchor_page_feed", "mv_anchor_page_feed"));
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel
    public final void K() {
        Music music;
        super.K();
        if (O()) {
            Aweme currentAweme = getCurrentAweme();
            if (currentAweme != null && (music = currentAweme.getMusic()) != null) {
                music.setCollectStatus(0);
                CollectApi.LIZ.getClass();
                CommonUtilsKt.LJIJ(CommonUtilsKt.LJJIFFI(C0G2W.LIZIZ.musicCollectV1(music.getMid(), 0, getCurrentAwemeId(), 26))).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(music, this, 63), 77), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 304), 77));
            }
            Q(false);
            return;
        }
        N(false);
        P(false);
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV
    public final void x(View view) {
        G();
        T();
    }

    @Override // com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel, X.AbstractC1338620kpV
    public final View z(RelativeLayout relativeLayout) {
        LinearLayout linearLayout;
        View viewZ = super.z(relativeLayout);
        if (this.w4 == 1 && !O() && (linearLayout = this.o3) != null) {
            linearLayout.setVisibility(8);
        }
        return viewZ;
    }

    public final void N(boolean z) {
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCollectEvent doCollectRequest collect: ");
        sb.append(z);
        ToolsLogUtil.d(c0rk7, StringBuilderCache.release(sb));
        String str = this.v4;
        if (str != null && str.length() > 0) {
            EventBusWrapper.post(new C1336160klX(this.v4, z));
        }
    }

    public final void P(boolean z) {
        String str;
        String string;
        int i;
        if (z) {
            str = "favourite_mv";
        } else {
            str = "cancel_favourite_mv";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Bundle bundle = this.T2;
        if (bundle == null || (string = bundle.getString("enter_from")) == null) {
            string = "mv_anchor_page_feed";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam("mv_id", this.x4);
        C1339690krE c1339690krE = C1339690krE.LIZ;
        Integer numValueOf = Integer.valueOf(this.y4);
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null) {
            i = currentAweme.isDynamicTemplate;
        } else {
            i = 0;
        }
        c1339690krE.getClass();
        eventMapBuilderNewBuilder.appendParam("mv_type", C1339690krE.LIZIZ(i, numValueOf));
        eventMapBuilderNewBuilder.appendParam("is_pic_template", ObjectExtKt.toInt(this.s4));
        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), F(getCurrentAweme()), "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "mobCollect", "(Z)V");
    }

    @Subscribe
    public final void onEvent(TemplateCollectEvent event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            this.z4 = Boolean.valueOf(event.isCollect());
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("type", "template");
            if (event.isCollect()) {
                str = "collect";
            } else {
                str = "uncollect";
            }
            pairArr[1] = TuplesKt.to("action", str);
            pairArr[2] = TuplesKt.to("id", this.v4);
            CommonUtilsKt.LJI("trends_info_action_event", CommonUtilsKt.LJIIZILJ(pairArr));
            if (event.isCollect()) {
                M();
            } else {
                L();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.tem.tem23", "oe", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C1DWT.LIZIZ, String.valueOf(e.getMessage()));
        }
    }

    public final void Q(boolean z) {
        Music music;
        String mid;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Long lValueOf;
        Long lValueOf2;
        String str;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct2;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct3;
        Aweme currentAweme = getCurrentAweme();
        Long lValueOf3 = null;
        if (currentAweme != null) {
            music = currentAweme.getMusic();
        } else {
            music = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "music_feed");
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "music_detail");
        if (currentAweme != null) {
            try {
                JSONObject videoTagsV2Json = currentAweme.getVideoTagsV2Json();
                if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level3")) != null && (strOptString = jSONObjectOptJSONObject.optString("tag_id")) != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    eventMapBuilderNewBuilder.appendParam("music_tag_id", strOptString);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.tem.tem23", "mobCollectMusic", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (currentAweme != null && (unifiedMusicGroupStruct3 = currentAweme.unifiedMusicGroup) != null) {
            lValueOf = Long.valueOf(unifiedMusicGroupStruct3.ugId);
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("ugid", lValueOf);
        if (currentAweme != null && (unifiedMusicGroupStruct2 = currentAweme.unifiedMusicGroup) != null) {
            lValueOf2 = Long.valueOf(unifiedMusicGroupStruct2.majorUgId);
        } else {
            lValueOf2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("major_ug_id", lValueOf2);
        if (currentAweme != null && (unifiedMusicGroupStruct = currentAweme.unifiedMusicGroup) != null) {
            lValueOf3 = Long.valueOf(unifiedMusicGroupStruct.minorUgId);
        }
        eventMapBuilderNewBuilder.appendParam("minor_ug_id", lValueOf3);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.P2.logExtra);
        if (z) {
            str = "favourite_song";
        } else {
            str = "cancel_favourite_song";
        }
        TrackerAttributionWrapper.LJFF(str, eventMapBuilderNewBuilder.builder(), F(currentAweme), "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "mobCollectMusic", "(Z)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1336150klW(FeedParam feedParam, Bundle bundle) {
        boolean z;
        boolean z2;
        String string;
        String string2;
        super(feedParam, bundle);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.r4 = R.string.__res_0x7f1123d5;
        if (bundle.getBoolean("extra_is_note", false)) {
            z = true;
        } else {
            z = false;
        }
        this.s4 = z;
        this.t4 = R.drawable.__res_0x7f081775;
        this.u4 = R.string.__res_0x7f11820f;
        this.v4 = bundle.getString("mv_id");
        int iIntValue = -1;
        Integer numValueOf = Integer.valueOf(bundle.getInt("mv_type", -1));
        if (numValueOf.intValue() >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || ((string2 = bundle.getString("mv_type")) != null && (numValueOf = StringsKt__StringNumberConversionsKt.toIntOrNull(string2)) != null)) {
            numValueOf.intValue();
        }
        Integer numValueOf2 = Integer.valueOf(bundle.getInt("hide_collect_btn", -1));
        if (numValueOf2.intValue() >= 0 || ((string = bundle.getString("hide_collect_btn")) != null && (numValueOf2 = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null)) {
            iIntValue = numValueOf2.intValue();
        }
        this.w4 = iIntValue;
        String string3 = bundle.getString("mv_id");
        this.x4 = string3 == null ? "" : string3;
        this.y4 = bundle.getInt("mv_type");
    }

    public final void S(int i, int i2, long j) {
        Music music;
        Aweme currentAweme = getCurrentAweme();
        String mid = null;
        if (currentAweme != null) {
            music = currentAweme.getMusic();
        } else {
            music = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (music != null) {
            mid = music.getMid();
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("to_collect", i);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("material_type", "music");
        eventMapBuilderNewBuilder.appendParam("from_detail_page", "music_feed_page");
        eventMapBuilderNewBuilder.appendParam("status", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_detail_page_collect", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "com.ss.android.ugc.aweme.panel.template.TemplateDetailFeedPanel", "mobCollectPerformance", "(IJI)V", "0");
    }
}
