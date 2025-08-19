package Y;

import X.AnonymousClass0920;
import X.AnonymousClass0944;
import X.C08F8;
import X.C092D;
import X.C092U;
import X.C094F;
import X.C10W6;
import X.C1319720kL1;
import X.C1686330tsK;
import X.C1695730u7U;
import X.C16EO;
import X.C1910320zhb;
import X.C1972707hK;
import X.C202543146w;
import X.C2038007rr;
import X.C2264901De9;
import X.C2264931DeC;
import X.C2297908sg;
import X.C2326808xL;
import X.C23486092b;
import X.InterfaceC1659530tB6;
import X.InterfaceC2230608hp;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.view.DitoLoadMoreModel;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutComponentExtension;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longvideo.modules.LongVideoFeedRootModule;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.ml.video.utils.LongVideoEpisodePreloadUtil;
import com.ss.android.ugc.aweme.mob.ChangeEpisodeEvent;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoEpisodeAdapter;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.XiguaGuide;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS151S0101000_4;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public class AObjectS118S0300000_4 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS118S0300000_4 aObjectS118S0300000_4, Object obj) {
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (Intrinsics.areEqual(first, ((C1910320zhb) aObjectS118S0300000_4.l0).LIZIZ)) {
            DitoExtUtilsKt.LJIILJJIL((DitoViewModel) aObjectS118S0300000_4.l1, 0L, new ALambdaS151S0101000_4((DitoLoadMoreModel) aObjectS118S0300000_4.l2, iIntValue, 0));
        }
    }

    public static final void onChanged$2(AObjectS118S0300000_4 aObjectS118S0300000_4, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((C1319720kL1) aObjectS118S0300000_4.l0).d.setValue(8);
                ViewUtils.LJIILIIL((View) aObjectS118S0300000_4.l1, 8);
                ViewUtils.LJIILIIL((View) aObjectS118S0300000_4.l2, 0);
                ((View) aObjectS118S0300000_4.l2).setClickable(true);
                return;
            }
            if (num.intValue() != 0) {
                return;
            }
            ((C1319720kL1) aObjectS118S0300000_4.l0).d.setValue(0);
            ViewUtils.LJIILIIL((View) aObjectS118S0300000_4.l1, 0);
            ViewUtils.LJIILIIL((View) aObjectS118S0300000_4.l2, 8);
            ((View) aObjectS118S0300000_4.l2).setClickable(false);
        }
    }

    public static final void onChanged$3(AObjectS118S0300000_4 aObjectS118S0300000_4, Object obj) {
        InterfaceC2230608hp interfaceC2230608hpLIZ;
        ScreenChangedEvent screenChangedEvent = (ScreenChangedEvent) obj;
        C2326808xL c2326808xL = (C2326808xL) aObjectS118S0300000_4.l0;
        InterfaceC1659530tB6 interfaceC1659530tB6 = (InterfaceC1659530tB6) aObjectS118S0300000_4.l1;
        VideoItemParams videoItemParams = (VideoItemParams) aObjectS118S0300000_4.l2;
        c2326808xL.getClass();
        if (screenChangedEvent != null && screenChangedEvent.getDismissRightWhenLandScape()) {
            boolean zLIZJ = C2297908sg.LIZJ(interfaceC1659530tB6);
            if (!zLIZJ && Intrinsics.areEqual(screenChangedEvent.getAwemeId(), videoItemParams.getAweme().getAid()) && (interfaceC2230608hpLIZ = C2297908sg.LIZ(videoItemParams)) != null) {
                ((C202543146w) interfaceC2230608hpLIZ).updateTextureViewVisible(true);
            }
            ALog.i("lv_feed_share_tag", "LongVideoFeedView: rebind when orientation changed.");
            QUIManager qUIManager = c2326808xL.c;
            videoItemParams.isFeedLongVideoCardInLandscape = zLIZJ;
            C2326808xL.LJFF(videoItemParams);
            qUIManager.bind(LongVideoFeedRootModule.class, videoItemParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$1(Y.AObjectS118S0300000_4 r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS118S0300000_4.onChanged$1(Y.AObjectS118S0300000_4, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$4(AObjectS118S0300000_4 aObjectS118S0300000_4, Object obj) throws JSONException {
        String str;
        String str2;
        String str3;
        String strLJJI;
        Integer numValueOf;
        Long lValueOf;
        String strLJIIZILJ;
        String strLJIJJLI;
        String str4;
        String str5;
        String aid;
        List<EpisodeInfoStructNew> list;
        ICastService companion;
        C094F viewModel;
        C2264931DeC c2264931DeCLJIJJ;
        C2264931DeC c2264931DeCLJI;
        C2264901De9 c2264901De9;
        Aweme aweme;
        XiguaGuide xiguaGuide;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        Aweme aweme6;
        EpisodeInfoStructNew episodeInfoStructNew;
        C1686330tsK c1686330tsK = (C1686330tsK) obj;
        Aweme aweme7 = c1686330tsK.a;
        if (aweme7 != null) {
            C092U c092u = (C092U) aObjectS118S0300000_4.l1;
            LongVideoEpisodeAdapter longVideoEpisodeAdapter = (LongVideoEpisodeAdapter) aObjectS118S0300000_4.l0;
            C092U c092u2 = (C092U) aObjectS118S0300000_4.l2;
            LVideoBriefStruct lVideoBriefStruct = aweme7.lvideoBrief;
            LVideoBriefStruct lVideoBriefStruct2 = null;
            if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            } else {
                str = null;
            }
            EpisodeInfoStructNew episodeInfoStructNew2 = c092u.a;
            if (episodeInfoStructNew2 != null) {
                str2 = episodeInfoStructNew2.episodeId;
            } else {
                str2 = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(str, str2);
            if (c092u.b != zAreEqual) {
                c092u.i2(zAreEqual);
                c092u.b = zAreEqual;
            }
            if (c092u.b) {
                EpisodeInfoStructNew episodeInfoStructNew3 = longVideoEpisodeAdapter.c.get(AnonymousClass0920.LIZ(c092u2)).LIZIZ;
                C1686330tsK c1686330tsK2 = longVideoEpisodeAdapter.f;
                View itemView = c092u.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                ChangeEpisodeEvent changeEpisodeEvent = new ChangeEpisodeEvent();
                if (c1686330tsK2 == null || (str3 = c1686330tsK2.d) == null) {
                    str3 = "";
                }
                changeEpisodeEvent.LJJIFFI(str3);
                if (c1686330tsK2 == null || (aweme6 = c1686330tsK2.b) == null) {
                    strLJJI = "";
                } else {
                    strLJJI = C1695730u7U.LJJI(aweme6);
                }
                changeEpisodeEvent.LJJIIJ(strLJJI);
                if (c1686330tsK2 != null && (aweme5 = c1686330tsK2.b) != null) {
                    numValueOf = Integer.valueOf(C1695730u7U.LJJIFFI(aweme5));
                } else {
                    numValueOf = null;
                }
                changeEpisodeEvent.LJJIIJZLJL(numValueOf);
                if (c1686330tsK2 != null && (aweme4 = c1686330tsK2.b) != null) {
                    lValueOf = Long.valueOf(C1695730u7U.LJJ(aweme4));
                } else {
                    lValueOf = null;
                }
                changeEpisodeEvent.LJJIII(lValueOf);
                if (c1686330tsK2 != null && (aweme3 = c1686330tsK2.b) != null) {
                    strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme3);
                } else {
                    strLJIIZILJ = null;
                }
                changeEpisodeEvent.LJIJJLI(strLJIIZILJ);
                if (c1686330tsK2 != null && (aweme2 = c1686330tsK2.b) != null) {
                    strLJIJJLI = C1695730u7U.LJIJJLI(aweme2);
                } else {
                    strLJIJJLI = null;
                }
                changeEpisodeEvent.LJJII(strLJIJJLI);
                C08F8.LIZ(changeEpisodeEvent, itemView);
                if (c1686330tsK2 != null) {
                    str4 = c1686330tsK2.f;
                } else {
                    str4 = null;
                }
                if (Intrinsics.areEqual(str4, "change_episode_auto")) {
                    str5 = "auto";
                } else if (!Intrinsics.areEqual(str4, "change_episode")) {
                    str5 = "";
                } else {
                    str5 = "click";
                }
                changeEpisodeEvent.LJIL("enter_method", str5);
                Intrinsics.checkNotNull(changeEpisodeEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
                C092D.LIZIZ(longVideoEpisodeAdapter.a).getClass();
                changeEpisodeEvent.LJIL("search_params", null);
                Intrinsics.checkNotNull(changeEpisodeEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
                String aid2 = aweme7.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                changeEpisodeEvent.LJIL("to_group_id", aid2);
                String str6 = "0";
                changeEpisodeEvent.LJIL("is_landscape_status", "0");
                if (episodeInfoStructNew3 != null && (xiguaGuide = episodeInfoStructNew3.xiguaGuide) != null && xiguaGuide.guide && xiguaGuide.guidePopup != null) {
                    str6 = ProfileManager.VERSION;
                }
                changeEpisodeEvent.LJIL("if_go_xigua", str6);
                changeEpisodeEvent.post();
                Boolean value = C23486092b.LIZ(longVideoEpisodeAdapter.a).a.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    JSONObject jSONObject = new JSONObject();
                    String aid3 = aweme7.getAid();
                    if (aid3 == null) {
                        aid3 = "";
                    }
                    jSONObject.put("to_video_id", aid3);
                    jSONObject.put("position", "screencast");
                    jSONObject.put("impr_id", (Object) null);
                    jSONObject.put("impr_type", C16EO.LJIIJ(AwemeService.LJIJI().getAwemeById(null)));
                    jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(null));
                    jSONObject.put("aweme_enter_from", (Object) null);
                    jSONObject.put("group_id", "");
                    jSONObject.put("item_id", "");
                    jSONObject.put("author_id", (Object) null);
                    jSONObject.put("enter_from", "");
                    jSONObject.put("content_duration", (Object) null);
                    CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
                    jSONObject.put("is_screen_cast", castSourceUIManager.isCasting() ? 1 : 0);
                    jSONObject.put("is_following", C10W6.LJIILJJIL(0));
                    jSONObject.put("scene_id", 108);
                    jSONObject.put("album_id", C1695730u7U.LJIIZILJ(null));
                    jSONObject.put("episode_id", C1695730u7U.LJIJJLI(null));
                    jSONObject.put("skip_status", AlbumExtDao.LIZLLL(null));
                    jSONObject.put("episode_type", (Object) null);
                    jSONObject.put("previous_page", (Object) null);
                    jSONObject.put("cast_user_id", "");
                    castSourceUIManager.sendCastSDKLog("castsdk_mobile_control_page_episode_choose", jSONObject);
                }
                ICastService.Companion companion2 = ICastService.LIZ;
                ICastService companion3 = companion2.getInstance();
                C094F viewModel2 = companion2.getInstance().getViewModel();
                if (viewModel2 != null && (c2264931DeCLJI = viewModel2.LJI()) != null && (c2264901De9 = (C2264901De9) c2264931DeCLJI.getValue()) != null && (aweme = c2264901De9.LIZ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (companion3.LJIIL(aid) && (companion = companion2.getInstance()) != null && (viewModel = companion.getViewModel()) != null && (c2264931DeCLJIJJ = viewModel.LJIJJ()) != null) {
                    c2264931DeCLJIJJ.setValue(bool);
                }
                if (Intrinsics.areEqual(C23486092b.LIZ(longVideoEpisodeAdapter.a).a.getValue(), bool)) {
                    C23486092b.LIZ(longVideoEpisodeAdapter.a).b.setValue(bool);
                }
                AnonymousClass0944 value2 = ((LongVideoViewModel) longVideoEpisodeAdapter.e.getValue()).b.getValue();
                if (value2 != null) {
                    list = value2.b;
                } else {
                    list = null;
                }
                AnonymousClass0944 value3 = ((LongVideoViewModel) longVideoEpisodeAdapter.e.getValue()).b.getValue();
                if (value3 != null) {
                    lVideoBriefStruct2 = value3.a;
                }
                LongVideoEpisodePreloadUtil.LIZ(aweme7, list, lVideoBriefStruct2);
            }
            longVideoEpisodeAdapter.notifyDataSetChanged();
        }
        ((LongVideoEpisodeAdapter) aObjectS118S0300000_4.l0).f = c1686330tsK;
    }

    public AObjectS118S0300000_4(HangoutComponentExtension hangoutComponentExtension, C2038007rr c2038007rr, int i) {
        this.$t = i;
        this.l1 = hangoutComponentExtension;
        this.l2 = c2038007rr;
        this.l0 = new ArrayList();
    }

    public AObjectS118S0300000_4(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
