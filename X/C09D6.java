package X;

import Y.ACListenerS42S0100000_4;
import Y.AContinuationS659S0100000_4;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09D6, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09D6 {
    public final Context LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final C2266508nc LIZLLL;
    public final Integer LJ;
    public final C09D5 LJFF;
    public final C09D7 LJI;
    public final String LJII;
    public Aweme LJIIIIZZ;
    public LandscapeFeedItem LJIIIZ;
    public boolean LJIIJ;
    public Function0<Unit> LJIIJJI;
    public final ACListenerS42S0100000_4 LJIIL;

    public final void LIZ(String enterMethod) {
        int iIntValue;
        String str;
        String strLIZIZ;
        int followStatus;
        MixStatisStruct mixStatisStruct;
        String string;
        String aid;
        String aid2;
        VideoControl videoControl;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null) {
            Boolean boolValueOf = Boolean.valueOf(aweme.isPaidLiveVideo());
            Intrinsics.checkNotNull(boolValueOf);
            if (boolValueOf.booleanValue()) {
                DuxToast.showText(this.LIZ, "暂不支持点赞操作");
                return;
            }
        }
        Aweme aweme2 = this.LJIIIIZZ;
        if (aweme2 != null && (videoControl = aweme2.getVideoControl()) != null && videoControl.timerStatus == 0) {
            DuxToast.showText(this.LIZ, R.string.__res_0x7f11b734);
            return;
        }
        if (!C1695730u7U.LIZLLL(this.LJIIIIZZ)) {
            DuxToast.showText(this.LIZ, "本视频暂不支持点赞");
            return;
        }
        if (DiggNotCheckLoginExperiment.LJFF()) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            String str2 = this.LIZJ;
            C0VSS c0vss = new C0VSS();
            Aweme aweme3 = this.LJIIIIZZ;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            c0vss.LIZ.putString("group_id", aid);
            Aweme aweme4 = this.LJIIIIZZ;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid2));
            Bundle bundle = c0vss.LIZ;
            final Function0<Unit> function0 = this.LJIIJJI;
            AccountProxyService.showLogin(context, str2, "click_like", bundle, new AccountProxyService.OnLoginCallback(function0) { // from class: X.07mg
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultOK() {
                    this.a.invoke();
                }
            });
            return;
        }
        Aweme aweme5 = this.LJIIIIZZ;
        if (aweme5 == null) {
            return;
        }
        boolean z = !aweme5.isLike();
        String str3 = this.LIZJ;
        String str4 = this.LJII;
        Integer num = this.LJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        if (C09C0.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_fitscreen", str);
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(this.LIZ);
        if (fragmentActivityTryAsFragmentActivity != null) {
            HashMap<String, String> map2 = ((LandscapeActivityVM) ViewModelProviders.of(fragmentActivityTryAsFragmentActivity).get(LandscapeActivityVM.class)).G2;
            if (map2 != null) {
                map.putAll(map2);
            }
            LandscapeFeedItem landscapeFeedItem = ((LandscapeActivityVM) ViewModelProviders.of(fragmentActivityTryAsFragmentActivity).get(LandscapeActivityVM.class)).A;
            if (landscapeFeedItem != null && landscapeFeedItem.isFromMediumChannelPage()) {
                map.putAll(MLVideoCommonMobExtentionsKt.LJFF(this.LJIIIIZZ, "homepage_mediumvideo_detail"));
            }
        }
        LandscapeFeedItem landscapeFeedItem2 = this.LJIIIZ;
        if (z) {
            strLIZIZ = DiggNotCheckLoginExperiment.LIZJ();
        } else {
            strLIZIZ = DiggNotCheckLoginExperiment.LIZIZ();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("aweme_type", Integer.valueOf(aweme5.getAwemeType()));
        eventMapBuilderNewBuilder.appendParam("group_id", aweme5.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", aweme5.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("search_id", str4);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        User author = aweme5.getAuthor();
        if (author != null) {
            followStatus = author.getFollowStatus();
        } else {
            followStatus = -2;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", followStatus);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme5)));
        eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
        String mixId = aweme5.getMixId();
        String str5 = "";
        if (mixId == null) {
            mixId = "";
        }
        eventMapBuilderNewBuilder.appendParam("compilation_id", mixId);
        eventMapBuilderNewBuilder.appendParam("g_duration", C16EO.LJ(aweme5));
        eventMapBuilderNewBuilder.appendParam("is_landscape_first", iIntValue);
        MixStruct mixInfo = aweme5.getMixInfo();
        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null && (string = Long.valueOf(mixStatisStruct.currentEpisode).toString()) != null) {
            str5 = string;
        }
        eventMapBuilderNewBuilder.appendParam("compilation_order", str5);
        eventMapBuilderNewBuilder.appendParam(C1694610u5g.LIZIZ.LJIILL(aweme5));
        C09CE.LIZ(eventMapBuilderNewBuilder, aweme5);
        if (C1693080u3D.LJIIJJI(aweme5)) {
            eventMapBuilderNewBuilder.appendParam("group_id", C1695730u7U.LJJI(aweme5));
            eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme5));
            eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme5));
            eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme5));
            eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme5));
            eventMapBuilderNewBuilder.appendParam("highlight_id", C1695730u7U.LJIIIIZZ(aweme5));
            eventMapBuilderNewBuilder.appendParam("highlight_item_id", C1695730u7U.LJIIIZ(aweme5));
        }
        if (landscapeFeedItem2 != null && landscapeFeedItem2.isFromMediumChannelPage()) {
            MLVideoCommonMobExtentionsKt.LIZ(aweme5, "homepage_mediumvideo_detail", eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("is_first_video", Boolean.valueOf(landscapeFeedItem2.isFirst()));
        }
        if (C1693080u3D.LJIIJJI(aweme5)) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme5, str3));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logLikeEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/HashMap;Lcom/ss/android/ugc/aweme/longervideo/landscape/model/LandscapeFeedItem;)V", "0");
        C09D7 c09d7 = this.LJI;
        if (c09d7 == null) {
            return;
        }
        String eventFrom = this.LIZJ;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        c09d7.LIZIZ(1000L, eventFrom, "click_like");
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.09D9] */
    public C09D6(Context mContext, int i, String mEventType, String mPreviousPage, C2266508nc diggView, Integer num, C2295008sD c2295008sD) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        this.LIZ = mContext;
        this.LIZIZ = i;
        this.LIZJ = mEventType;
        this.LIZLLL = diggView;
        this.LJ = num;
        this.LJFF = c2295008sD;
        this.LJII = "";
        this.LJIIJJI = AFLambdaS300S0000000_4.get$arr$(659);
        this.LJI = new C09D7(mContext, diggView, new InterfaceC872790Y5q() { // from class: X.09D9
            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ void LJJJZ(long j, Aweme aweme) {
            }

            @Override // X.InterfaceC872790Y5q
            public final /* synthetic */ String LLILLL() {
                return null;
            }

            @Override // X.InterfaceC872790Y5q
            public final void LLLLIL(String str, final int i2, long j, final Aweme aweme) {
                if (aweme != null) {
                    final C09D6 c09d6 = this.a;
                    DiggNotCheckLoginExperiment.LIZLLL(DiggNotCheckLoginExperiment.DiggNotCheckLoginScene.DiggInFeed);
                    final int i3 = c09d6.LIZIZ;
                    final boolean z = c09d6.LJIIJ;
                    final String str2 = c09d6.LIZJ;
                    Task.callInBackground(new Callable() { // from class: X.0do9
                        public final /* synthetic */ String e = null;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            String strLJIIJJI;
                            int iIntValue;
                            if (TextUtils.isEmpty(C1006140cBF.LJIIJJI())) {
                                strLJIIJJI = C1006140cBF.LIZJ();
                            } else {
                                strLJIIJJI = C1006140cBF.LJIIJJI();
                            }
                            boolean z2 = z;
                            Pair pairLJJJJ = C2253641D2p.LIZIZ.LJJJJ(i2, aweme);
                            String aid = aweme.getAid();
                            int i4 = i2;
                            int i5 = i3;
                            Integer num2 = (Integer) pairLJJJJ.first;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            return FeedActionApi.LJFF(aid, i4, i5, strLJIIJJI, z2 ? 1 : 0, iIntValue, (String) pairLJJJJ.second, this.e, VideoHighLightIdsKt.LIZ(aweme), str2);
                        }
                    }).continueWith(new AContinuationS659S0100000_4(new C09DE() { // from class: X.09D8
                        @Override // X.C09DE
                        public final void onFail() {
                            C09D7 c09d7 = c09d6.LJI;
                            if (c09d7 != null && aweme != null) {
                                if (!c09d7.LJI) {
                                    c09d7.LIZJ(true, true);
                                } else {
                                    c09d7.LIZJ(false, true);
                                }
                            }
                            Context context = c09d6.LIZ;
                            DuxToast.showText(context, context.getResources().getString(R.string.__res_0x7f115529));
                        }
                    }, 1), Task.UI_THREAD_EXECUTOR);
                }
            }

            @Override // X.InterfaceC872790Y5q
            public final void P(Aweme aweme, int i2, String str, long j, Map map) {
                LLLLIL(str, i2, j, aweme);
            }
        });
        this.LJIIL = new ACListenerS42S0100000_4(this, 396);
        diggView.setOnClick(new ALambdaS835S0100000_4(this, 359));
    }
}
