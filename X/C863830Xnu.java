package X;

import Y.AConsumerS142S0300000_19;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Strings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.vs.RoomData;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchLifeStruct;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerify;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.common.SearchBtmProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863830Xnu extends SearchBasePresenter {
    public C0UGO i;
    public FrameLayout j;
    public AvatarImageView k;
    public CircleImageView l;

    /* renamed from: m, reason: collision with root package name */
    public LiveCircleView f2456m;
    public ImageView n;
    public MixVideoAvatarImageWithVerify o;
    public C0YU2 p;
    public AConsumerS142S0300000_19 q;
    public int r;

    public final String e0() {
        Aweme aweme;
        User author;
        String str;
        Aweme aweme2;
        User author2;
        Aweme aweme3;
        User author3;
        SearchCardParams searchCardParams = this.h;
        String str2 = null;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null && author.roomData != null) {
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null && (aweme3 = searchCardParams2.f8617m) != null && (author3 = aweme3.getAuthor()) != null) {
                str = author3.roomData;
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, "")) {
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 != null && (aweme2 = searchCardParams3.f8617m) != null && (author2 = aweme2.getAuthor()) != null) {
                    str2 = author2.roomData;
                }
                try {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(str2).optJSONObject("paid_live_data"), "view_right");
                    if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                        if (Intrinsics.areEqual(string, "2")) {
                            return "regular";
                        }
                        return "try";
                    }
                    return "regular";
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.mod.he.hea10", "gvrim", "java/lang/Throwable", ProfileManager.VERSION);
                    return "try";
                }
            }
            return "try";
        }
        return "try";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() throws JSONException {
        Aweme aweme;
        User author;
        String eventType;
        String uid;
        String uid2;
        String str;
        String str2;
        String str3;
        Room room;
        String str4;
        String str5;
        String str6;
        ItemMobParam itemMobParamLIZJ;
        ItemMobParam itemMobParamLIZJ2;
        ItemMobParam itemMobParamLIZJ3;
        Object[] objArr;
        AwemeRawAd awemeRawAdLIZIZ;
        SearchLifeStruct lifeStruct;
        String logExtra;
        ItemMobParam itemMobParamLIZJ4;
        ItemMobParam itemMobParamLIZJ5;
        ItemMobParam itemMobParamLIZJ6;
        ItemMobParam itemMobParamLIZJ7;
        ItemMobParam itemMobParamLIZJ8;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null && author.isLive()) {
            ItemMobParam itemMobParamLIZ = C1184410gom.LIZ(getQContext().getUiManager().rootView());
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 == null || (eventType = searchCardParams2.getEventType()) == null) {
                eventType = "";
            }
            String searchLiveEnterFromMerge = SearchAdDataUtils.getSearchLiveEnterFromMerge(aweme, eventType);
            String uid3 = author.getUid();
            long j = author.liveStatus;
            String str7 = ProfileManager.VERSION;
            if (j != 2) {
                uid = "";
            } else {
                uid = author.getUid();
                if (uid == null) {
                    uid = "";
                }
                if (!author.getRoomDataResolved()) {
                    try {
                        author.setRoomDataStruct((RoomData) GsonUtil.fromJson(author.roomData, RoomData.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.he.hea10", "llivsds", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                RoomData roomDataStruct = author.getRoomDataStruct();
                if (roomDataStruct != null) {
                    long ownerUserId = roomDataStruct.getOwnerUserId();
                    if (ownerUserId > 0) {
                        uid3 = String.valueOf(ownerUserId);
                    }
                }
            }
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ == null || (roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo) == null || !roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                uid2 = "";
            } else {
                uid2 = author.getUid();
                if (uid2 == null) {
                    uid2 = "";
                }
                if (!author.getRoomDataResolved()) {
                    try {
                        author.setRoomDataStruct((RoomData) GsonUtil.fromJson(author.roomData, RoomData.class));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.mod.he.hea10", "llivsds", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                RoomData roomDataStruct2 = author.getRoomDataStruct();
                if (roomDataStruct2 != null) {
                    long ownerUserId2 = roomDataStruct2.getOwnerUserId();
                    if (ownerUserId2 > 0) {
                        uid3 = String.valueOf(ownerUserId2);
                    }
                }
            }
            String str8 = "0";
            if (C860360XiJ.LIZ) {
                LiveLogParam liveLogParamLJFF = LiveLogParamUtilKt.LJFF(aweme);
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 != null && (itemMobParamLIZJ8 = searchCardParams3.LIZJ()) != null) {
                    liveLogParamLJFF.LIZJ("enter_from", itemMobParamLIZJ8.LJII);
                    liveLogParamLJFF.LIZ = searchLiveEnterFromMerge;
                    liveLogParamLJFF.LIZJ("search_keyword", itemMobParamLIZJ8.LJFF);
                    liveLogParamLJFF.LIZJ("link_user_id", uid);
                    if (!Strings.isNullOrEmpty(uid2)) {
                        liveLogParamLJFF.LIZJ("joint_anchor_id", uid2);
                        liveLogParamLJFF.LIZJ("is_joint_room", ProfileManager.VERSION);
                    }
                    liveLogParamLJFF.LIZIZ = "video_head";
                    liveLogParamLJFF.LIZJ("anchor_id", uid3);
                    liveLogParamLJFF.LIZJ("room_id", String.valueOf(author.roomId));
                    liveLogParamLJFF.LJ = "click";
                    liveLogParamLJFF.LIZJ("account_type", "click");
                    liveLogParamLJFF.LIZJ("search_id", itemMobParamLIZJ8.LJIIL);
                    liveLogParamLJFF.LIZJ("search_type", itemMobParamLIZJ8.LIZLLL);
                    liveLogParamLJFF.LIZJ("request_id", itemMobParamLIZ.LJIILJJIL);
                    liveLogParamLJFF.LIZJ("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
                    liveLogParamLJFF.LIZJ("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
                    if (!aweme.isAd()) {
                        str7 = "0";
                    }
                    liveLogParamLJFF.LIZJ("is_ad", str7);
                    JSONObject jSONObject = new JSONObject();
                    String str9 = itemMobParamLIZJ8.LJIIL;
                    if (str9 == null) {
                        str9 = "";
                    }
                    jSONObject.put("search_id", str9);
                    jSONObject.put("search_result_id", C870700Xyz.LJIIIZ(aweme));
                    jSONObject.put("search_keyword", itemMobParamLIZJ8.LJFF);
                    jSONObject.put("enter_from", itemMobParamLIZJ8.LJII);
                    jSONObject.put("token_type", "aweme_video");
                    liveLogParamLJFF.LIZJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    liveLogParamLJFF.LIZJ("is_paidlive", C874000YAh.LIZIZ(aweme));
                    liveLogParamLJFF.LIZJ("watch_paidlive_status", e0());
                    HashMap map = new HashMap();
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    map.put("video_id", aid);
                    map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                    map.put("previous_page", "");
                    map.put("_param_live_platform", "live");
                    map.put("sdk_version", String.valueOf(C468020IGv.LIZ));
                    liveLogParamLJFF.LIZLLL(map);
                    EventTrackingUtils.mergeBtmReportParams(liveLogParamLJFF.getExtra(), SearchBtmProvider.INSTANCE.getCardAvatarLiveCircleBtm(aweme), getView());
                    EventTrackingUtils.mergeSearchParamsFromDcm(liveLogParamLJFF.getExtra(), aweme.getDcmInfo(), Boolean.TRUE);
                }
                LiveOuterService.LLLLLLIL().LLIIIJ();
                C921650Zyy.LIZ.LIZJ(liveLogParamLJFF);
                return;
            }
            LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = new LivesdkLiveShowMobEvent();
            SearchCardParams searchCardParams4 = this.h;
            String str10 = null;
            ItemMobParam itemMobParamLIZJ9 = null;
            str10 = null;
            if (searchCardParams4 != null && (itemMobParamLIZJ7 = searchCardParams4.LIZJ()) != null) {
                str = itemMobParamLIZJ7.LJII;
            } else {
                str = null;
            }
            livesdkLiveShowMobEvent.LJJIJIIJI(str);
            livesdkLiveShowMobEvent.LJLJLJ(searchLiveEnterFromMerge);
            SearchCardParams searchCardParams5 = this.h;
            if (searchCardParams5 != null && (itemMobParamLIZJ6 = searchCardParams5.LIZJ()) != null) {
                str2 = itemMobParamLIZJ6.LJFF;
            } else {
                str2 = null;
            }
            livesdkLiveShowMobEvent.LJJZ(str2);
            livesdkLiveShowMobEvent.LJJIJLIJ(uid);
            livesdkLiveShowMobEvent.LJJIJL(uid2);
            livesdkLiveShowMobEvent.LJJJLZIJ("video_head");
            livesdkLiveShowMobEvent.LJJJJIZL(uid3);
            livesdkLiveShowMobEvent.LJLJLLL(String.valueOf(author.roomId));
            livesdkLiveShowMobEvent.LJLJL();
            livesdkLiveShowMobEvent.LJJJJI("click");
            SearchCardParams searchCardParams6 = this.h;
            if (searchCardParams6 != null && (itemMobParamLIZJ5 = searchCardParams6.LIZJ()) != null) {
                str3 = itemMobParamLIZJ5.LJIIL;
            } else {
                str3 = null;
            }
            livesdkLiveShowMobEvent.LJJLL(str3);
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null) {
                room = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(liveRoom);
            } else {
                room = null;
            }
            livesdkLiveShowMobEvent.LJLL(room);
            SearchCardParams searchCardParams7 = this.h;
            if (searchCardParams7 != null && (itemMobParamLIZJ4 = searchCardParams7.LIZJ()) != null) {
                str4 = itemMobParamLIZJ4.LIZLLL;
            } else {
                str4 = null;
            }
            livesdkLiveShowMobEvent.LJLIIIL(str4);
            livesdkLiveShowMobEvent.LJJJI(itemMobParamLIZ.LJIILJJIL);
            livesdkLiveShowMobEvent.LJJI("IESLiveEffectAdTrackExtraServiceKey", CommonAdDataBaseUtils.LJIL(aweme));
            Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
            livesdkLiveShowMobEvent.LJJI("is_other_channel", CommonAdDataBaseUtils.LJJIIZ(aweme));
            Intrinsics.checkNotNull(livesdkLiveShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.SearchLiveMobEvent");
            if (aweme.isAd() && C877410YNk.LJIILJJIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                } else {
                    logExtra = null;
                }
                livesdkLiveShowMobEvent.LJLILLLLZI(logExtra);
                SearchCardParams searchCardParams8 = this.h;
                if (searchCardParams8 != null) {
                    itemMobParamLIZJ9 = searchCardParams8.LIZJ();
                }
                livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C876050YIe.LJ(itemMobParamLIZJ9, AwemeRawAdExtensions.LIZIZ(aweme))));
            } else {
                JSONObject jSONObject2 = new JSONObject();
                SearchCardParams searchCardParams9 = this.h;
                if (searchCardParams9 == null || (itemMobParamLIZJ3 = searchCardParams9.LIZJ()) == null || (str5 = itemMobParamLIZJ3.LJIIL) == null) {
                    str5 = "";
                }
                jSONObject2.put("search_id", str5);
                jSONObject2.put("search_result_id", C870700Xyz.LJIIIZ(aweme));
                SearchCardParams searchCardParams10 = this.h;
                if (searchCardParams10 != null && (itemMobParamLIZJ2 = searchCardParams10.LIZJ()) != null) {
                    str6 = itemMobParamLIZJ2.LJFF;
                } else {
                    str6 = null;
                }
                jSONObject2.put("search_keyword", str6);
                SearchCardParams searchCardParams11 = this.h;
                if (searchCardParams11 != null && (itemMobParamLIZJ = searchCardParams11.LIZJ()) != null) {
                    str10 = itemMobParamLIZJ.LJII;
                }
                jSONObject2.put("enter_from", str10);
                jSONObject2.put("token_type", "aweme_video");
                livesdkLiveShowMobEvent.LJJZZIII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            EventTrackingUtils.mergeSearchParamsFromDcm(livesdkLiveShowMobEvent, aweme.getDcmInfo(), Boolean.TRUE);
            livesdkLiveShowMobEvent.LJJLIIIJILLIZJL(C874000YAh.LIZIZ(aweme));
            livesdkLiveShowMobEvent.LJLJJLL(e0());
            livesdkLiveShowMobEvent.LJJII(getView(), SearchBtmProvider.INSTANCE.getCardAvatarLiveCircleBtm(aweme));
            HashMap map2 = new HashMap();
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            map2.put("video_id", aid2);
            map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
            map2.put("previous_page", "");
            map2.put("_param_live_platform", "live");
            if (!aweme.isAd()) {
                objArr = "0";
            } else {
                objArr = ProfileManager.VERSION;
            }
            map2.put("is_ad", objArr);
            map2.put("sdk_version", String.valueOf(C468020IGv.LIZ));
            SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
            if (searchExtraStruct != null && (lifeStruct = searchExtraStruct.getLifeStruct()) != null && lifeStruct.getIfLifeLive()) {
                str8 = ProfileManager.VERSION;
            }
            map2.put("is_life", str8);
            if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSystemOrigin() == 72) {
                map2.put("is_life", ProfileManager.VERSION);
            }
            livesdkLiveShowMobEvent.appendExtraParams(map2);
            livesdkLiveShowMobEvent.post();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            f0(getView());
        }
        d0(model);
    }

    public final void f0(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.j = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_t_res_0x7f0a5f91);
        this.k = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3z6_res_0x7f0ac27b);
        this.l = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bfe);
        this.f2456m = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._31x_res_0x7f0ac2c2);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33g_res_0x7f0ac301);
        this.r = view.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705dc);
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x032d, code lost:
    
        r10.setVisibility(8);
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(com.ss.android.ugc.aweme.base.SearchCardParams r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C863830Xnu.d0(com.ss.android.ugc.aweme.base.SearchCardParams):void");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            this.i = (C0UGO) ViewModelProviders.of(fragmentActivity).get(C0UGO.class);
        }
        f0(view);
    }

    public final void c0(View view, View view2, View view3, float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        if (view != null) {
            C1044620dBJ.LJJJLL(view, i);
            C1044620dBJ.LJJJZ(view, i);
        }
        if (view2 != null) {
            C1044620dBJ.LJJJLL(view2, i);
            C1044620dBJ.LJJJZ(view2, i);
        }
        if (view3 != null) {
            C1044620dBJ.LJJJLL(view3, i2);
            C1044620dBJ.LJJJZ(view3, i2);
        }
    }
}
