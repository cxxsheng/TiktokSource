package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend;
import com.bytedance.ott.sourceui.api.bean.HostThemeMode;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIResolutionCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.bytedance.ott.sourceui.api.live.option.OptionResolutionStrategyInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.video.PlayTokenAuth;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0941, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0941 extends CastSourceUIDepend {
    public final LandscapeFeedItem a;
    public final Activity b;
    public final C2312108uy c;
    public final LandscapeActivityVM d;
    public final C2330508xw e;
    public final boolean f;
    public final Function0<Long> g;
    public int h;
    public String i;

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getAlbumId() {
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getSceneId() {
        return 108;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isInAutoPlay() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean searchNeedStartControl() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportChangeResolution() {
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean supportReconnect() {
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Activity getActivityContext() {
        return this.b;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final HostThemeMode getThemeMode() {
        return HostThemeMode.DARK_MODE;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Boolean isLandscape() {
        return Boolean.TRUE;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getMaxRoomResolution() {
        int i = this.h;
        if (i == 0) {
            LruCache<String, String> lruCache = CastUtils.LIZ;
            return CastUtils.LJII;
        }
        return i;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final int getOnlySupportXsgConfig() {
        LruCache<String, String> lruCache = CastUtils.LIZ;
        LandscapeFeedItem model = this.a;
        Intrinsics.checkNotNullParameter(model, "model");
        return 2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean isFeed() {
        String str;
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null) {
            str = landscapeActivityVM.g1;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, "landscape_mode");
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getVideoId() {
        String groupId;
        Aweme aweme = this.a.getAweme();
        if (aweme == null || (groupId = aweme.getGroupId()) == null) {
            return "";
        }
        return groupId;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onExitCasting() {
        QArchLiveData<String> qArchLiveData;
        super.onExitCasting();
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null && (qArchLiveData = landscapeActivityVM.m4) != null) {
            qArchLiveData.setValue("");
        }
        AnonymousClass0930.LIZIZ();
        AnonymousClass0930.LIZ();
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final Map<Integer, Object> getOptions() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(100000, Boolean.TRUE), TuplesKt.to(100003, Boolean.FALSE));
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final String getUISettings() {
        String str;
        LVideoBriefStruct lVideoBriefStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        LruCache<String, String> lruCache = CastUtils.LIZ;
        LandscapeFeedItem model = this.a;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.getAweme();
        if (aweme != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            str = episodeInfoStructNew.episodeId;
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        LruCache<String, String> lruCache2 = CastUtils.LIZ;
        if (lruCache2.get(str) == null) {
            return "";
        }
        String str2 = lruCache2.get(str);
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        return str2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final OptionResolutionStrategyInfo getResolutionStrategyInfo() {
        StringBuilder sb = StringBuilderCache.get();
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        boolean z = false;
        if (castSourceUIManager.getCastUISettings().optInt("should_weaken", 0) != 0) {
            z = true;
        }
        String strOptString = "鲜时光";
        if (z) {
            strOptString = castSourceUIManager.getCastUISettings().optString("offical_device_name", "鲜时光");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        }
        sb.append(strOptString);
        sb.append("专享");
        OptionResolutionStrategyInfo optionResolutionStrategyInfo = new OptionResolutionStrategyInfo(true, 8294400, StringBuilderCache.release(sb), "享4K", "", "");
        OptionResolutionStrategyInfo optionResolutionStrategyInfo2 = CastUtils.LIZIZ;
        if (optionResolutionStrategyInfo2 == null) {
            if (!TextUtils.isEmpty("{\"enable\":false,\"recommend_solution_title\":\"\",\"other_solution_title\":\"\",\"recommend_tag_text\":\"享4K\",\"resolution_limit\":8294400,\"clarity_tag_text\":\"鲜时光专享\"}")) {
                try {
                    JSONObject jSONObject = new JSONObject("{\"enable\":false,\"recommend_solution_title\":\"\",\"other_solution_title\":\"\",\"recommend_tag_text\":\"享4K\",\"resolution_limit\":8294400,\"clarity_tag_text\":\"鲜时光专享\"}");
                    boolean z2 = JSONObjectProtectorUtils.getBoolean(jSONObject, "enable");
                    String string = JSONObjectProtectorUtils.getString(jSONObject, "recommend_solution_title");
                    String string2 = JSONObjectProtectorUtils.getString(jSONObject, "other_solution_title");
                    String string3 = JSONObjectProtectorUtils.getString(jSONObject, "recommend_tag_text");
                    String string4 = JSONObjectProtectorUtils.getString(jSONObject, "clarity_tag_text");
                    int i = JSONObjectProtectorUtils.getInt(jSONObject, "resolution_limit");
                    String str = "";
                    if (string4 == null) {
                        string4 = "";
                    }
                    if (string3 == null) {
                        string3 = "";
                    }
                    if (string == null) {
                        string = "";
                    }
                    if (string2 != null) {
                        str = string2;
                    }
                    OptionResolutionStrategyInfo optionResolutionStrategyInfo3 = new OptionResolutionStrategyInfo(z2, i, string4, string3, string, str);
                    CastUtils.LIZIZ = optionResolutionStrategyInfo3;
                    return optionResolutionStrategyInfo3;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lon.lan.cas.ut.cas5", "gres10str3i", "java/lang/Throwable", ProfileManager.VERSION);
                    return optionResolutionStrategyInfo;
                }
            }
            return optionResolutionStrategyInfo;
        }
        return optionResolutionStrategyInfo2;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onChangeResolution(ResolutionInfo resolutionInfo) {
        String resolution;
        if (resolutionInfo != null) {
            resolution = resolutionInfo.getResolution();
        } else {
            resolution = null;
        }
        this.i = resolution;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onSwitchDeviceClick(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        C2312108uy c2312108uy = this.c;
        if (c2312108uy != null && (mutableLiveData = c2312108uy.p) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void getPlayInfo(final IGetPlayInfoCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LruCache<String, String> lruCache = CastUtils.LIZ;
        CastUtils.LIZLLL(this.a.getAweme(), new InterfaceC2265091DeS() { // from class: X.1DeZ
            @Override // X.InterfaceC2265091DeS
            public final void onError(String errorMsg) {
                final Video video;
                String requestId;
                PlayTokenAuth drmTokenAuth;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                final AnonymousClass0941 anonymousClass0941 = this.LIZ;
                final IGetPlayInfoCallback iGetPlayInfoCallback = callback;
                Aweme aweme = anonymousClass0941.a.getAweme();
                String playAuthToken = null;
                if (aweme != null) {
                    video = aweme.getVideo();
                } else {
                    video = null;
                }
                LruCache<String, String> lruCache2 = CastUtils.LIZ;
                Aweme aweme2 = anonymousClass0941.a.getAweme();
                if (aweme2 != null) {
                    requestId = aweme2.getRequestId();
                } else {
                    requestId = null;
                }
                if (video != null && (drmTokenAuth = video.getDrmTokenAuth()) != null) {
                    playAuthToken = drmTokenAuth.getPlayAuthToken();
                }
                CastUtils.LIZJ(video, requestId, playAuthToken, 108, new InterfaceC20264314As() { // from class: X.1DeX
                    /* JADX WARN: Removed duplicated region for block: B:121:0x0272  */
                    /* JADX WARN: Removed duplicated region for block: B:148:0x02dd A[PHI: r0
                      0x02dd: PHI (r0v68 java.lang.String) = (r0v52 java.lang.String), (r0v58 java.lang.String), (r0v70 java.lang.String) binds: [B:138:0x02ac, B:130:0x0294, B:120:0x0270] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC20264314As
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZ(com.ss.ttvideoengine.model.VideoModel r19) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 738
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2265141DeX.LIZ(com.ss.ttvideoengine.model.VideoModel):void");
                    }

                    @Override // X.InterfaceC20264314As
                    public final void onFailed(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        iGetPlayInfoCallback.error(i, msg);
                    }
                });
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            @Override // X.InterfaceC2265091DeS
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.bytedance.ott.cast.entity.play.PlayInfo r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "playInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.util.List r0 = r7.getResolutionInfoList()
                    r5 = 0
                    if (r0 == 0) goto L35
                    X.0941 r4 = r6.LIZ
                    java.util.Iterator r3 = r0.iterator()
                L12:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L93
                    java.lang.Object r2 = r3.next()
                    r0 = r2
                    com.bytedance.ott.cast.entity.play.ResolutionInfo r0 = (com.bytedance.ott.cast.entity.play.ResolutionInfo) r0
                    java.lang.String r1 = r0.getResolution()
                    java.lang.String r0 = r4.i
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L12
                L2b:
                    com.bytedance.ott.cast.entity.play.ResolutionInfo r2 = (com.bytedance.ott.cast.entity.play.ResolutionInfo) r2
                    if (r2 == 0) goto L35
                    java.lang.String r1 = r2.getResolution()
                    if (r1 != 0) goto L73
                L35:
                    android.util.LruCache<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils.LIZ
                    X.0941 r0 = r6.LIZ
                    X.08xw r0 = r0.e
                    if (r0 == 0) goto L59
                    com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<kotlin.Pair<java.lang.String, java.lang.Boolean>> r0 = r0.b
                    if (r0 == 0) goto L59
                    java.lang.Object r0 = r0.getValue()
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    if (r0 == 0) goto L59
                    java.lang.Object r1 = r0.getFirst()
                    if (r1 == 0) goto L59
                    java.util.HashMap<java.lang.String, java.lang.String> r0 = com.ss.android.ugc.aweme.longervideo.landscape.cast.utils.CastUtils.LJFF
                    java.lang.Object r1 = r0.get(r1)
                    java.lang.String r1 = (java.lang.String) r1
                    if (r1 != 0) goto L73
                L59:
                    X.0941 r0 = r6.LIZ
                    com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r0.a
                    if (r0 == 0) goto L71
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                    if (r0 == 0) goto L71
                    com.ss.android.ugc.aweme.feed.model.Video r0 = r0.getVideo()
                    if (r0 == 0) goto L71
                    java.lang.String r1 = r0.getRatio()
                    if (r1 != 0) goto L73
                L71:
                    java.lang.String r1 = "默认"
                L73:
                    X.0941 r0 = r6.LIZ
                    r0.i = r1
                    r7.setTargetResolution(r1)
                    r7.setTargetResolutionText(r1)
                    com.bytedance.ott.sourceui.api.CastSourceUIManager r0 = com.bytedance.ott.sourceui.api.CastSourceUIManager.INSTANCE
                    com.bytedance.ott.cast.entity.play.PlayState r1 = r0.getPlayState()
                    com.bytedance.ott.cast.entity.play.PlayState r0 = com.bytedance.ott.cast.entity.play.PlayState.COMPLETE
                    if (r1 != r0) goto L91
                    r0 = 1
                L88:
                    r7.setAutoPlay(r0)
                    com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback r0 = r2
                    r0.setPlayInfo(r7)
                    return
                L91:
                    r0 = 0
                    goto L88
                L93:
                    r2 = r5
                    goto L2b
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2265161DeZ.LIZ(com.bytedance.ott.cast.entity.play.PlayInfo):void");
            }
        });
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void appendLogExtra(JSONObject params) throws JSONException {
        String requestId;
        String aid;
        Object obj;
        Object groupIdForMob;
        Object groupIdForMob2;
        Object uid;
        Object obj2;
        int followStatus;
        Object objValueOf;
        Integer numValueOf;
        Integer numValueOf2;
        Object fromUserId;
        Aweme aweme;
        Aweme aweme2;
        String strLJIIZILJ;
        Object obj3;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct;
        Object obj4;
        Object obj5;
        Object objValueOf2;
        Object obj6;
        ContentChargeStruct contentChargeStruct;
        List<Integer> list;
        Video video;
        Video video2;
        Video video3;
        User author;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme4 = this.a.getAweme();
        Object objValueOf3 = null;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        params.put("position", "screencast");
        params.put("impr_id", requestId);
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        Aweme aweme5 = this.a.getAweme();
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        params.put("impr_type", C16EO.LJIIJ(iAwemeServiceLJIJI.getAwemeById(aid)));
        params.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null) {
            obj = landscapeActivityVM.g1;
        } else {
            obj = null;
        }
        params.put("aweme_enter_from", obj);
        Aweme aweme6 = this.a.getAweme();
        Object obj7 = "";
        if (aweme6 == null || (groupIdForMob = aweme6.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        params.put("group_id", groupIdForMob);
        Aweme aweme7 = this.a.getAweme();
        if (aweme7 == null || (groupIdForMob2 = aweme7.getGroupIdForMob()) == null) {
            groupIdForMob2 = "";
        }
        params.put("item_id", groupIdForMob2);
        Aweme aweme8 = this.a.getAweme();
        if (aweme8 == null || (author = aweme8.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        params.put("author_id", uid);
        LandscapeActivityVM landscapeActivityVM2 = this.d;
        if (landscapeActivityVM2 == null || (obj2 = landscapeActivityVM2.g1) == null) {
            obj2 = "";
        }
        params.put("enter_from", obj2);
        params.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        Aweme aweme9 = this.a.getAweme();
        if (aweme9 != null) {
            followStatus = aweme9.getFollowStatus();
        } else {
            followStatus = 0;
        }
        params.put("is_following", C10W6.LJIILJJIL(followStatus));
        params.put("scene_id", 108);
        Aweme aweme10 = this.a.getAweme();
        if (aweme10 != null && (video3 = aweme10.getVideo()) != null) {
            objValueOf = Integer.valueOf(video3.getDuration());
        } else {
            objValueOf = null;
        }
        params.put("content_duration", objValueOf);
        Aweme aweme11 = this.a.getAweme();
        if (aweme11 != null && (video2 = aweme11.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        Aweme aweme12 = this.a.getAweme();
        if (aweme12 != null && (video = aweme12.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        } else {
            numValueOf2 = null;
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() > 0) {
            if (numValueOf.intValue() / numValueOf2.intValue() >= 1) {
                params.put("group_type", "no_landspace");
            } else {
                params.put("group_type", "landspace");
            }
        }
        params.put("item_height", numValueOf);
        params.put("item_width", numValueOf2);
        Aweme aweme13 = this.a.getAweme();
        if (aweme13 == null || (fromUserId = aweme13.getFromUserId()) == null) {
            fromUserId = "";
        }
        params.put("cast_user_id", fromUserId);
        LandscapeFeedItem landscapeFeedItem = this.a;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        params.put("album_id", C1695730u7U.LJIIZILJ(aweme));
        LandscapeFeedItem landscapeFeedItem2 = this.a;
        if (landscapeFeedItem2 != null) {
            aweme2 = landscapeFeedItem2.getAweme();
        } else {
            aweme2 = null;
        }
        params.put("episode_id", C1695730u7U.LJIJJLI(aweme2));
        LandscapeFeedItem landscapeFeedItem3 = this.a;
        if (landscapeFeedItem3 != null && (aweme3 = landscapeFeedItem3.getAweme()) != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null) {
            AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct == null || (obj4 = albumInfoStruct.title) == null) {
                obj4 = "";
            }
            params.put("album_name", obj4);
            AlbumInfoStruct albumInfoStruct2 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct2 != null && (list = albumInfoStruct2.typeList) != null) {
                obj5 = list.get(0);
            } else {
                obj5 = null;
            }
            params.put("content_type", obj5);
            AlbumInfoStruct albumInfoStruct3 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct3 == null) {
                objValueOf2 = "";
            } else {
                objValueOf2 = Integer.valueOf(albumInfoStruct3.groupSource);
            }
            params.put("group_source", objValueOf2);
            AlbumInfoStruct albumInfoStruct4 = lVideoBriefStruct.albumInfo;
            if (albumInfoStruct4 != null && (contentChargeStruct = albumInfoStruct4.chargeInfo) != null && contentChargeStruct.isChargeContent) {
                obj6 = "pay";
            } else {
                obj6 = FreeBox.TYPE;
            }
            params.put("payment_type", obj6);
        }
        Aweme aweme14 = this.a.getAweme();
        if (aweme14 != null) {
            strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme14);
        } else {
            strLJIIZILJ = null;
        }
        params.put("skip_status", AlbumExtDao.LIZLLL(strLJIIZILJ));
        Aweme aweme15 = this.a.getAweme();
        if (aweme15 != null) {
            objValueOf3 = Long.valueOf(C1695730u7U.LJJ(aweme15));
        }
        params.put("episode_type", objValueOf3);
        LandscapeActivityVM landscapeActivityVM3 = this.d;
        if (landscapeActivityVM3 != null && (obj3 = landscapeActivityVM3.k4) != null) {
            obj7 = obj3;
        }
        params.put("previous_page", obj7);
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean hostShowToast(String toast, int i) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        Activity activity = this.b;
        if (activity != null) {
            DuxToast.showText(activity.getBaseContext(), toast);
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final boolean useRouteOutCertIdToIntent(Context context, Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        RouteOutCertDataHelper routeOutCertDataHelper = RouteOutCertDataHelper.INSTANCE;
        routeOutCertDataHelper.injectRouteOutCertIdToIntent("16451842", intent);
        HashMap map = new HashMap();
        map.put("scene_id", "108");
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM == null || (str = landscapeActivityVM.g1) == null) {
            str = "LVLandscapeCastSourceUIDepend";
        }
        map.put("enter_from", str);
        routeOutCertDataHelper.injectBizReportParamsToIntent(intent, map);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onSearchPageClose(Context context, boolean z, int i) {
        C2312108uy c2312108uy;
        MutableLiveData<Boolean> mutableLiveData;
        if (z && (c2312108uy = this.c) != null && (mutableLiveData = c2312108uy.o) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onControlPageClose(Context context, boolean z, int i) {
        LandscapeActivityVM landscapeActivityVM;
        QArchLiveData<String> qArchLiveData;
        if (z && i == 2 && (landscapeActivityVM = this.d) != null && (qArchLiveData = landscapeActivityVM.m4) != null) {
            qArchLiveData.setValue("");
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onResolutionClick(boolean z, Activity activity, ICastSourceUIResolutionCallback callback) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(callback, "callback");
        C2312108uy c2312108uy = this.c;
        if (c2312108uy != null && (mutableLiveData = c2312108uy.p) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.bean.CastSourceUIDepend, com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend
    public final void onDeviceSelected(boolean z, ICastSourceUIDevice iCastSourceUIDevice, ICastSourceUIDevice newDevice) {
        QArchLiveData<String> qArchLiveData;
        String groupId;
        Intrinsics.checkNotNullParameter(newDevice, "newDevice");
        super.onDeviceSelected(z, iCastSourceUIDevice, newDevice);
        LandscapeActivityVM landscapeActivityVM = this.d;
        if (landscapeActivityVM != null && (qArchLiveData = landscapeActivityVM.m4) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme == null || (groupId = aweme.getGroupId()) == null) {
                groupId = "";
            }
            qArchLiveData.setValue(groupId);
        }
    }

    public /* synthetic */ AnonymousClass0941(LandscapeFeedItem landscapeFeedItem, FragmentActivity fragmentActivity, C2312108uy c2312108uy, LandscapeActivityVM landscapeActivityVM, C2330508xw c2330508xw, Function0 function0) {
        this(landscapeFeedItem, fragmentActivity, c2312108uy, landscapeActivityVM, c2330508xw, false, function0);
    }

    public AnonymousClass0941(LandscapeFeedItem feedModel, FragmentActivity fragmentActivity, C2312108uy c2312108uy, LandscapeActivityVM landscapeActivityVM, C2330508xw activityStatusViewModel, boolean z, Function0 progressCallBack) {
        Intrinsics.checkNotNullParameter(feedModel, "feedModel");
        Intrinsics.checkNotNullParameter(activityStatusViewModel, "activityStatusViewModel");
        Intrinsics.checkNotNullParameter(progressCallBack, "progressCallBack");
        this.a = feedModel;
        this.b = fragmentActivity;
        this.c = c2312108uy;
        this.d = landscapeActivityVM;
        this.e = activityStatusViewModel;
        this.f = z;
        this.g = progressCallBack;
    }
}
