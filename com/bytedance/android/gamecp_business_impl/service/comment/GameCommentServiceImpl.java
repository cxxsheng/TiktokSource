package com.bytedance.android.gamecp_business_impl.service.comment;

import X.C19773812Ib;
import android.app.Activity;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_api.service.IGameCommentService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class GameCommentServiceImpl implements IGameCommentService {
    public static volatile GameCommentServiceImpl LIZ;

    public static GameCommentServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (GameCommentServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new GameCommentServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0db9, X.12Ib] */
    @Override // com.bytedance.android.gamecp_business_api.service.IGameCommentService
    public final C19773812Ib LIZ(Aweme aweme, Object obj) {
        if (aweme != null && obj != null && (obj instanceof VideoCommentPageParam)) {
            VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) obj;
            Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
            ?? r0 = new AbsCommentHunterPageItemFragment() { // from class: X.12Ib
                public static final /* synthetic */ int z = 0;
                public boolean w;
                public String x;
                public String y;

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneFullName() {
                    return "com/bytedance/android/gamecp_business_impl/service/comment/GameCommentTabFragment";
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                public final String getSceneSimpleName() {
                    return "GameCommentTabFragment";
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final String getTabName() {
                    return "游戏评价";
                }

                @Override // X.AbstractC1060640db9
                public final int uV() {
                    return 14;
                }

                public final String HV() {
                    AnchorInfo anchorInfo;
                    String extra;
                    Aweme aweme2 = this.c;
                    if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                        return extra;
                    }
                    return null;
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final long BV() {
                    long jOptLong = 0;
                    try {
                        String strHV = HV();
                        if (strHV == null) {
                            return 0L;
                        }
                        jOptLong = new JSONObject(strHV).optLong("game_comment_total");
                        return jOptLong;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.com4.GameCommentTabFragment", "getTabCount", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return jOptLong;
                    }
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment
                public final Map<String, String> EV() {
                    OV();
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("game_id", IV().getFirst());
                    String str = this.x;
                    if (str == null) {
                        str = "";
                    }
                    pairArr[1] = TuplesKt.to("custom_track_context", str);
                    return MapsKt__MapsKt.mutableMapOf(pairArr);
                }

                public final Pair<String, String> IV() {
                    JSONArray jSONArray;
                    try {
                        jSONArray = new JSONArray();
                        String strHV = HV();
                        if (strHV != null && strHV.length() > 0) {
                            jSONArray = new JSONArray(new JSONObject(strHV).optString("simple_game_info_msg", ""));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.com4.GameCommentTabFragment", "getGameIdAndName", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    if (jSONArray.length() > 0 && jSONArray.length() > 0) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
                        return new Pair<>(jSONObject.optString("game_id", ""), new JSONObject(jSONObject.optString("game_attr", "")).optString("game_name", ""));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return new Pair<>("", "");
                }

                public final JSONArray JV() {
                    JSONArray jSONArray;
                    boolean z2;
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        String strHV = HV();
                        Unit unit = null;
                        if (strHV != null) {
                            if (strHV.length() > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                strHV = null;
                            }
                            if (strHV != null) {
                                jSONArray = new JSONArray(new JSONObject(strHV).optString("simple_game_info_msg", ""));
                                try {
                                    unit = Unit.INSTANCE;
                                    jSONArray2 = jSONArray;
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.com4.GameCommentTabFragment", "ggaiar", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    return jSONArray;
                                }
                            }
                        }
                        Result.m1866constructorimpl(unit);
                        return jSONArray2;
                    } catch (Throwable th2) {
                        th = th2;
                        jSONArray = jSONArray2;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:129:0x023d  */
                /* JADX WARN: Removed duplicated region for block: B:140:0x0267 A[Catch: all -> 0x027b, TryCatch #4 {all -> 0x027b, blocks: (B:138:0x025b, B:140:0x0267, B:141:0x0271), top: B:163:0x025b, outer: #1 }] */
                /* JADX WARN: Removed duplicated region for block: B:150:0x02a5  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void OV() {
                    /*
                        Method dump skipped, instructions count: 687
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19773812Ib.OV():void");
                }

                @Override // X.AbstractC1060640db9, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
                @Deprecated(message = "Deprecated in Java")
                public final void setUserVisibleHint(boolean z2) {
                    super.setUserVisibleHint(z2);
                    NV(z2);
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onCommentRootChange(CommentRoot<?> commentRoot) {
                    super.onCommentRootChange(commentRoot);
                    ICommentListPageContainer iCommentListPageContainer = this.g;
                    if (iCommentListPageContainer != null) {
                        iCommentListPageContainer.Lo(this);
                    }
                }

                public final void NV(boolean z2) {
                    ITrackService iTrackServiceLLLILZ;
                    ITrackService iTrackServiceLLLILZ2;
                    if (this.w) {
                        if (z2) {
                            IGameCPService gameCPService = GameCPManager.getGameCPService();
                            if (gameCPService != null && (iTrackServiceLLLILZ2 = gameCPService.LLLILZ()) != null) {
                                iTrackServiceLLLILZ2.LJJLIIIJL(this);
                                return;
                            }
                            return;
                        }
                        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                        if (gameCPService2 != null && (iTrackServiceLLLILZ = gameCPService2.LLLILZ()) != null) {
                            iTrackServiceLLLILZ.LLFF(this);
                        }
                        this.w = false;
                    }
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onTabSelected(String str) {
                    ITrackService iTrackServiceLLLILZ;
                    View view;
                    ITrackService iTrackServiceLLLILZ2;
                    String str2;
                    super.onTabSelected(str);
                    if (!this.w && (view = getView()) != null) {
                        OV();
                        IGameCPService gameCPService = GameCPManager.getGameCPService();
                        if (gameCPService != null && (iTrackServiceLLLILZ2 = gameCPService.LLLILZ()) != null) {
                            if (Intrinsics.areEqual(str, "slide")) {
                                str2 = "draw";
                            } else {
                                str2 = "click";
                            }
                            iTrackServiceLLLILZ2.LLIIJI(this, view, "video_comment_tab", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_way", str2)), MapsKt__MapsKt.emptyMap(), true, this.x);
                        }
                        this.w = true;
                    }
                    IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                    if (gameCPService2 != null && (iTrackServiceLLLILZ = gameCPService2.LLLILZ()) != null) {
                        iTrackServiceLLLILZ.sendLog("livesdk_game_promote_user_game_comment_tab_click", KV(str));
                    }
                }

                public final Map<String, String> KV(String str) {
                    String authorUid;
                    String aid;
                    String eventType;
                    String str2;
                    String requestId;
                    Pair<String, String> pairIV = IV();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Aweme aweme2 = this.c;
                    String str3 = "";
                    if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    linkedHashMap.put("author_id", authorUid);
                    Aweme aweme3 = this.c;
                    if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                        aid = "";
                    }
                    linkedHashMap.put("group_id", aid);
                    linkedHashMap.put("anchor_type", "game_promote");
                    VideoCommentPageParam videoCommentPageParam2 = this.d;
                    if (videoCommentPageParam2 == null || (eventType = videoCommentPageParam2.getEventType()) == null) {
                        eventType = "";
                    }
                    linkedHashMap.put("enter_from", eventType);
                    linkedHashMap.put("game_id", pairIV.getFirst());
                    linkedHashMap.put("game_name", pairIV.getSecond());
                    JSONObject jSONObject = new JSONObject();
                    Aweme aweme4 = this.c;
                    if (aweme4 != null && (requestId = aweme4.getRequestId()) != null) {
                        str3 = requestId;
                    }
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("request_id", str3));
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    linkedHashMap.put("log_pb", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    String curUserId = AccountProxyService.get().userService().getCurUserId();
                    Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                    linkedHashMap.put("user_id", curUserId);
                    if (str != null) {
                        if (Intrinsics.areEqual(str, "slide")) {
                            str2 = "draw";
                        } else {
                            str2 = "click";
                        }
                        linkedHashMap.put("action_way", str2);
                    }
                    return linkedHashMap;
                }

                public final String MV(JSONArray jSONArray) {
                    String str;
                    String str2;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (jSONArray.length() == 0) {
                            return "";
                        }
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                            String strOptString = jSONObject2.optString("game_id", "");
                            String strOptString2 = jSONObject2.optString("biz_id", "");
                            String strOptString3 = jSONObject2.optString("biz_mode", "");
                            String strOptString4 = jSONObject2.optString("biz_type", "");
                            if (!Intrinsics.areEqual(strOptString4, "0") && Intrinsics.areEqual(strOptString4, ProfileManager.VERSION)) {
                                str = "star";
                            } else {
                                str = "douyingame";
                            }
                            String strOptString5 = jSONObject2.optString("biz_extra", "");
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("biz_id", strOptString2);
                            jSONObject3.put("biz_type", str);
                            jSONObject3.put("biz_mode", strOptString3);
                            jSONObject3.put("biz_extra", strOptString5);
                            JSONObject jSONObject4 = new JSONObject(jSONObject2.optString("game_attr", ""));
                            Iterator<String> itKeys = jSONObject4.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!Intrinsics.areEqual(next, "game_icon_bundler") && !Intrinsics.areEqual(next, "game_images_bundler")) {
                                    jSONObject3.put(next, jSONObject4.opt(next));
                                }
                            }
                            String strOptString6 = jSONObject3.optString("game_platform", "");
                            if (Intrinsics.areEqual(strOptString6, "2")) {
                                str2 = "mini";
                            } else if (Intrinsics.areEqual(strOptString6, "3")) {
                                str2 = "mini_play";
                            } else {
                                str2 = "app";
                            }
                            jSONObject3.put("game_platform", str2);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append('_');
                            sb.append(strOptString);
                            jSONObject.put(StringBuilderCache.release(sb), jSONObject3);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.com4.GameCommentTabFragment", "gtragai", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                        return "";
                    }
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onCommentPageDismiss(Activity activity, String clickType) {
                    Intrinsics.checkNotNullParameter(clickType, "clickType");
                    super.onCommentPageDismiss(activity, clickType);
                    NV(false);
                }

                @Override // com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment, X.AbstractC1060640db9, X.InterfaceC1057810dWa
                public final void onCommentPageShow(Activity activity, Integer num) {
                    ITrackService iTrackServiceLLLILZ;
                    super.onCommentPageShow(activity, num);
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null && (iTrackServiceLLLILZ = gameCPService.LLLILZ()) != null) {
                        iTrackServiceLLLILZ.sendLog("livesdk_game_promote_user_game_comment_tab_show", KV(null));
                    }
                }
            };
            r0.c = aweme;
            r0.d = videoCommentPageParam;
            return r0;
        }
        return null;
    }
}
