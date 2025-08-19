package X;

import Y.AObjectS0S0400001_42;
import Y.AObjectS166S0100000_29;
import Y.AObjectS179S0100000_42;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorAnimationType;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.VideoScaleServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.v2.category.CategoryEventHelperV2;
import com.ss.android.ugc.aweme.poi.anchor.v2.category.CategoryFeedAnchorV2$mobGeneralClick$1;
import com.ss.android.ugc.aweme.poi.anchor.v2.category.CategoryFeedAnchorV2$mobGeneralShow$1;
import com.ss.android.ugc.aweme.poi.anchor.v2.poi.PoiViewModelV2;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtilsV2;
import com.ss.android.ugc.aweme.poi.model.AnchorIntentionAction;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.AnchorAnimation;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.ss.ugc.aweme.DcmInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.169B, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C169B extends AnonymousClass1698 {
    public final C169E C;
    public C1025120cfr D;
    public final List<Observer<C09BC>> E;
    public boolean F;
    public boolean G;

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final AnonymousClass1689<C16A6> LJJIJLIJ() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJIJ() {
        LJJIZ(0L);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJIIJI() throws JSONException {
        LJJJ("leave");
    }

    @Override // X.AnonymousClass1698, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void onDestroyView() {
        super.onDestroyView();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                C169B c169b = this.a;
                VideoItemParams videoItemParams = c169b.c;
                if (videoItemParams != null) {
                    c1318760kJT = videoItemParams.mDataCenter;
                } else {
                    c1318760kJT = null;
                }
                Iterator it = ((ArrayList) c169b.E).iterator();
                while (it.hasNext()) {
                    androidx.lifecycle.Observer observer = (androidx.lifecycle.Observer) it.next();
                    if (c1318760kJT != null) {
                        c1318760kJT.dl1(observer);
                    }
                }
            }
        });
        this.G = false;
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIJL() {
        ALog.d("Category-AnchorV2", "shrinkPoiAnchor");
        C169R c169r = this.C.c;
        c169r.d = false;
        c169r.c.cancel();
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LIZLLL() {
        String aid;
        super.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Category-AnchorV2", StringBuilderCache.release(sb));
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.169j
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r2v36 */
            /* JADX WARN: Type inference failed for: r2v37 */
            @Override // java.lang.Runnable
            public final void run() {
                C1318760kJT c1318760kJT;
                androidx.lifecycle.Observer aObjectS166S0100000_29;
                String str;
                C1318760kJT c1318760kJT2;
                Aweme aweme2;
                ?? ValueOf;
                Number numberValueOf;
                int duration;
                C169B c169b = this.a;
                VideoItemParams videoItemParams = c169b.c;
                if (videoItemParams != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                    Iterator it = ((ArrayList) c169b.E).iterator();
                    while (it.hasNext()) {
                        c1318760kJT.dl1((androidx.lifecycle.Observer) it.next());
                    }
                    long jLJII = C207705169k.LJII(c169b.k);
                    VideoItemParams videoItemParams2 = c169b.c;
                    if (videoItemParams2 != null && (c1318760kJT2 = videoItemParams2.mDataCenter) != null && (aweme2 = c169b.LJJI().d) != null && jLJII != -1) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        if (C21629519e6.LJJJIL(aweme2)) {
                            if (aweme2.getMusic() == null) {
                                duration = 0;
                            } else {
                                Music music = aweme2.getMusic();
                                Intrinsics.checkNotNull(music);
                                duration = music.getDuration() * 1000;
                            }
                            ValueOf = Integer.valueOf(duration);
                        } else {
                            ValueOf = aweme2.duration;
                        }
                        objectRef.element = ValueOf;
                        if (ValueOf != 0) {
                            ValueOf.intValue();
                            if (jLJII >= 0) {
                                if (jLJII > ((Number) objectRef.element).intValue()) {
                                    numberValueOf = Integer.valueOf(((Number) objectRef.element).intValue() - 1);
                                } else if (((Number) objectRef.element).intValue() > 0) {
                                    numberValueOf = Long.valueOf(jLJII);
                                }
                                float fFloatValue = numberValueOf.floatValue();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("video duration:");
                                sb2.append(objectRef.element);
                                sb2.append(", extend time ");
                                sb2.append(jLJII);
                                sb2.append(" and target progress :");
                                sb2.append(fFloatValue);
                                ALog.d("Category-ExpandViewV2", StringBuilderCache.release(sb2));
                                AObjectS0S0400001_42 aObjectS0S0400001_42 = new AObjectS0S0400001_42(objectRef, c169b, aweme2, fFloatValue, c1318760kJT2, 0);
                                ((ArrayList) c169b.E).add(aObjectS0S0400001_42);
                                c1318760kJT2.al1("video_progress", aObjectS0S0400001_42, false);
                            }
                        }
                    }
                    for (AnchorIntentionAction anchorIntentionAction : C207705169k.LJI(c169b.k)) {
                        int[] iArr = C16A9.LIZ;
                        int i = iArr[anchorIntentionAction.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                aObjectS166S0100000_29 = new Observer() { // from class: X.03By
                                    @Override // androidx.lifecycle.Observer
                                    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                                    }
                                };
                            } else {
                                aObjectS166S0100000_29 = new AObjectS179S0100000_42(c169b, NitaOptAB.OPEN_ALL);
                            }
                        } else {
                            aObjectS166S0100000_29 = new AObjectS166S0100000_29(c169b, 192);
                        }
                        int i2 = iArr[anchorIntentionAction.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                str = "feed_focus_from_avatar";
                            }
                        } else {
                            str = "video_digg";
                        }
                        ((ArrayList) c169b.E).add(aObjectS166S0100000_29);
                        c1318760kJT.al1(str, aObjectS166S0100000_29, false);
                    }
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJ() throws JSONException {
        String aid;
        super.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unselect : Aweme: ");
        Aweme aweme = this.k;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Category-AnchorV2", StringBuilderCache.release(sb));
        LJJJ("slide");
    }

    @Override // X.InterfaceC21564619Kv
    public final void LJI() {
        C169R c169r = this.C.c;
        c169r.d = true;
        CategoryEventHelperV2 categoryEventHelperV2 = c169r.g.b;
        JSONObject jSONObjectLIZJ = categoryEventHelperV2.LIZJ();
        C207709169o c207709169o = categoryEventHelperV2.LJI;
        categoryEventHelperV2.LIZIZ(c207709169o.d, c207709169o.e, new C168Y("", jSONObjectLIZJ));
        C1002310c54.LIZLLL("show_poi_tag", jSONObjectLIZJ);
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIZI() {
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        CategoryEventHelperV2 categoryEventHelperV2LJIJI = LJIJI();
        JSONObject jSONObjectLIZJ = categoryEventHelperV2LJIJI.LIZJ();
        C207709169o c207709169o = categoryEventHelperV2LJIJI.LJI;
        categoryEventHelperV2LJIJI.LIZIZ(c207709169o.d, c207709169o.e, new C168Y("", jSONObjectLIZJ));
        categoryEventHelperV2LJIJI.LIZLLL(jSONObjectLIZJ, categoryEventHelperV2LJIJI.LJI.d);
        PoiMobUtilsV2.LJIIIZ(new C168Y("", jSONObjectLIZJ), categoryEventHelperV2LJIJI.LJI.d);
        C1002310c54.LIZLLL("life_anchor_entrance_show", jSONObjectLIZJ);
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJI().e)) {
            C207688168t c207688168t = new C207688168t("general_show");
            c207688168t.LJI(LJJI(), "poi_view_model");
            c207688168t.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
            c207688168t.LJI(this.A, "activity");
            c207688168t.LJI(LJIJI(), "poi_event_helper");
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d62355", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            C16B1 c16b1LJJI = LJJI();
            if ((c16b1LJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) c16b1LJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t.LJ(1, "if_new_type");
            }
            if (this.d == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new CategoryFeedAnchorV2$mobGeneralShow$1(c207688168t));
            c207688168t.LJI(LJJI().d, "aweme");
            c207688168t.LJI(LJJI().e, "event_type");
            c207688168t.LJI(LJJI().b, "request_id");
            c207688168t.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJII(C16AX event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AnchorIntentionAction anchorIntentionActionZk1 = LJJI().Zk1(event);
        this.C.c.LIZJ(anchorIntentionActionZk1);
        if (C207705169k.LJI(this.k).contains(anchorIntentionActionZk1)) {
            LJJIZ(300L);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new anchor event:");
        sb.append(event);
        ALog.d("Category-AnchorV2", StringBuilderCache.release(sb));
    }

    public final void LJJIZ(long j) {
        if (LJJI().a == QUIModuleBusinessScene.FEED_PLAYER_CTRL || this.G) {
            return;
        }
        if (j == 0) {
            this.G = true;
            ThreadUtils.runOnUiThread(new C169C(this));
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CategoryFeedAnchorV2_expendPoiAnchor_handler");
            transmitHandler.postDelayed(new Runnable() { // from class: X.169U
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C169B c169b = this.a;
                    c169b.getClass();
                    ThreadUtils.runOnUiThread(new C169C(c169b));
                }
            }, j);
        }
    }

    public final void LJJJ(String reason) throws JSONException {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!LJJIIJ()) {
            C16A4 c16a4 = this.C.c.e;
            Long lValueOf = null;
            if (c16a4 != null) {
                boolValueOf = Boolean.valueOf(c16a4.LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && !this.j) {
                this.j = true;
                JSONObject jSONObject = new JSONObject();
                if (this.C.c.d) {
                    jSONObject.put("status", "success");
                    C16A4 c16a42 = this.C.c.e;
                    if (c16a42 != null) {
                        lValueOf = Long.valueOf(c16a42.LIZJ);
                    }
                    jSONObject.put("show_time", lValueOf);
                } else {
                    jSONObject.put("status", "fail");
                    jSONObject.put("fail_reason", reason);
                }
                CategoryEventHelperV2 categoryEventHelperV2LJIJI = LJIJI();
                categoryEventHelperV2LJIJI.getClass();
                JSONObject jSONObjectLIZJ = categoryEventHelperV2LJIJI.LIZJ();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectLIZJ.put(next, jSONObject.get(next));
                }
                C207709169o c207709169o = categoryEventHelperV2LJIJI.LJI;
                categoryEventHelperV2LJIJI.LIZIZ(c207709169o.d, c207709169o.e, new C168Y("", jSONObjectLIZJ));
                C1002310c54.LIZLLL("life_anchor_text_type_show_status", jSONObjectLIZJ);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2
    public final void LJJIIJZLJL(Integer num) {
        String dcm;
        PoiViewModelV2 poiViewModelV2;
        MutableLiveData<C207715169u> mutableLiveData;
        C207715169u value;
        DcmInfo dcmInfo;
        CategoryEventHelperV2 categoryEventHelperV2LJIJI = LJIJI();
        JSONObject jSONObjectLIZJ = categoryEventHelperV2LJIJI.LIZJ();
        C207709169o c207709169o = categoryEventHelperV2LJIJI.LJI;
        categoryEventHelperV2LJIJI.LIZIZ(c207709169o.d, c207709169o.e, new C168Y("", jSONObjectLIZJ));
        categoryEventHelperV2LJIJI.LIZLLL(jSONObjectLIZJ, categoryEventHelperV2LJIJI.LJI.d);
        C1002310c54.LIZLLL("life_anchor_entrance_click", jSONObjectLIZJ);
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLZILL().isSearchAddGeneralMobForVideo() && Intrinsics.areEqual("search_result", LJJI().e)) {
            C207688168t c207688168t = new C207688168t("general_click");
            c207688168t.LJI(LJJI().e, "event_type");
            c207688168t.LJI(LJJI().b, "request_id");
            c207688168t.LJFF(new C1354850lFg(this.A, LJJI().d, LJJI().e));
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d62355", null);
            btmItemBuilder.withPageFinder(PageFinder.via((View) this.a));
            c207688168t.LJI(btmItemBuilder.obtainEventBtmParams(), "btm_id");
            Aweme aweme = LJJI().d;
            if (aweme != null && (dcmInfo = aweme.getDcmInfo()) != null) {
                dcm = dcmInfo.getDcm();
            } else {
                dcm = null;
            }
            c207688168t.LJI(dcm, "dcm");
            C16B1 c16b1LJJI = LJJI();
            if ((c16b1LJJI instanceof PoiViewModelV2) && (poiViewModelV2 = (PoiViewModelV2) c16b1LJJI) != null && (mutableLiveData = poiViewModelV2.j) != null && (value = mutableLiveData.getValue()) != null && value.LJIIJJI != null) {
                c207688168t.LJ(1, "if_new_type");
            }
            if (this.d == QUIModuleBusinessScene.FEED_LAYER_MASK) {
                c207688168t.LJI("title_toast", "show_from");
            }
            PhotosService.LIZIZ.LJJLIIIJJIZ(null, new CategoryFeedAnchorV2$mobGeneralClick$1(c207688168t));
            c207688168t.LJI(LJJI().d, "aweme");
            c207688168t.LJI(LJJI(), "poi_view_model");
            c207688168t.LJI(this.A, "activity");
            c207688168t.LJI(LJIJI(), "poi_event_helper");
            c207688168t.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void onClick(View view) throws JSONException {
        IPoiOpenPageService iPoiOpenPageServiceLJIIJJI;
        String str;
        JSONObject jSONObject;
        String str2;
        String enterMethodValue;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        HashMap<String, String> map;
        String enterMethodValue2;
        FeedParam feedParamLJJ3;
        super.onClick(view);
        Activity activity = this.A;
        if (activity == null || this.k == null || (iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (Intrinsics.areEqual(this.b, "scan")) {
            linkedHashMap.put("enter_from", this.b);
            VideoItemParams videoItemParams = this.c;
            if (videoItemParams == null || (feedParamLJJ3 = videoItemParams.LJJ()) == null || (enterMethodValue2 = feedParamLJJ3.getEnterMethodValue()) == null) {
                enterMethodValue2 = "";
            }
            linkedHashMap.put("enter_method", enterMethodValue2);
        }
        String strLJI = C163C.LJI(activity, this.c);
        if (strLJI != null) {
            linkedHashMap.put("enter_method", strLJI);
            String str3 = this.b;
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("enter_from", str3);
        }
        VideoItemParams videoItemParams2 = this.c;
        Fragment fragment = null;
        if (videoItemParams2 != null && (feedParamLJJ2 = videoItemParams2.LJJ()) != null && (map = feedParamLJJ2.logExtra) != null) {
            str = map.get("life_extra_info");
        } else {
            str = null;
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
            if (Intrinsics.areEqual(this.b, "scan")) {
                VideoItemParams videoItemParams3 = this.c;
                if (videoItemParams3 != null && (feedParamLJJ = videoItemParams3.LJJ()) != null) {
                    enterMethodValue = feedParamLJJ.getEnterMethodValue();
                } else {
                    enterMethodValue = null;
                }
                jSONObject.put("ppre_method", enterMethodValue);
            }
            Aweme aweme = this.k;
            if (aweme != null && (str2 = aweme.respFrom) != null) {
                jSONObject.put("resp_from", str2);
            }
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.v2.cat.cat10", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
        }
        linkedHashMap.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strLJII = C163C.LJII(activity, this.k, this.b);
        if (strLJII != null) {
            JSONObject jSONObject2 = new JSONObject();
            C163C.LJIIJJI(strLJII, jSONObject2);
            String str4 = (String) linkedHashMap.get("life_extra_info");
            if (str4 != null) {
                C163C.LJIIJJI(str4, jSONObject2);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
            linkedHashMap.put("life_extra_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        }
        String strLJIIIIZZ = C163C.LJIIIIZZ(activity, this.k, this.b);
        if (strLJIIIIZZ != null) {
            C163C.LJIIL(strLJIIIIZZ, linkedHashMap);
        }
        String str5 = this.b;
        LJJI().getClass();
        Aweme aweme2 = this.k;
        final FeedItemFragmentVM feedItemFragmentVMLJIJJ = LJIJJ();
        final VideoItemParams videoItemParams4 = this.c;
        OnShowHeightChangeListener onShowHeightChangeListener = new OnShowHeightChangeListener(videoItemParams4, feedItemFragmentVMLJIJJ) { // from class: X.19Xb
            public final FeedItemFragmentVM a;
            public final VideoItemParams b;
            public final VideoScalingParams c = new VideoScalingParams(0.0f, 0.0f, 0, null, 96);
            public final C21588719Uc d = new C21588719Uc(0.0f, 0.0f, PanelType.POI);

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void ps(float f, float f2, float f3) {
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void XH(boolean z) {
                OnShowHeightChangeListener.DefaultImpls.onFullScreenChange(this, z);
            }

            {
                this.a = feedItemFragmentVMLJIJJ;
                this.b = videoItemParams4;
            }

            @Override // com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener
            public final void onShowHeightChange(float f, float f2) {
                MutableLiveData<VideoScalingParams> mutableLiveData;
                if (GeneralVideoScalingSettings.LIZ()) {
                    C21588719Uc c21588719Uc = this.d;
                    c21588719Uc.LIZ = f;
                    c21588719Uc.LIZIZ = f2;
                    c21588719Uc.LIZLLL = C14HE.LJIJ;
                    VideoItemParams videoItemParams5 = this.b;
                    if (videoItemParams5 != null) {
                        VideoScaleServiceImpl.LIZ().startScaleVideo(videoItemParams5, this.d);
                        return;
                    }
                    return;
                }
                VideoScalingParams videoScalingParams = this.c;
                videoScalingParams.LIZ = f;
                videoScalingParams.LIZIZ = f2;
                videoScalingParams.LIZJ = C14HE.LJIJ;
                videoScalingParams.LJFF = false;
                videoScalingParams.LJI = true;
                videoScalingParams.LIZ(PhotoScaleScene.POI);
                FeedItemFragmentVM feedItemFragmentVM = this.a;
                if (feedItemFragmentVM == null || (mutableLiveData = feedItemFragmentVM.d5) == null) {
                    return;
                }
                mutableLiveData.setValue(this.c);
            }
        };
        C16BC c16bc = new C16BC(this.c);
        Long lValueOf = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        Long lValueOf2 = Long.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration());
        VideoItemParams videoItemParams5 = this.c;
        if (videoItemParams5 != null) {
            fragment = videoItemParams5.fragment;
        }
        iPoiOpenPageServiceLJIIJJI.LIZLLL(activity, null, aweme2, onShowHeightChangeListener, c16bc, Boolean.FALSE, linkedHashMap, str5, "feed_anchor", lValueOf, lValueOf2, true, fragment);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C169B(ViewGroup parent, Activity activity, String str) {
        super(parent, activity, str);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.C = new C169E(parent, this, LJJI(), LJIJI());
        this.E = new ArrayList();
    }

    @Override // X.AnonymousClass1698, com.ss.android.ugc.aweme.poi.anchor.v2.BaseAnchorV2, X.InterfaceC21564619Kv
    public final void LJIIJ(Aweme aweme, JSONObject jSONObject, C1025120cfr c1025120cfr) {
        String aid;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        super.LJIIJ(aweme, jSONObject, c1025120cfr);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind : Aweme: ");
        String str = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        ALog.d("Category-AnchorV2", StringBuilderCache.release(sb));
        this.D = c1025120cfr;
        if (c1025120cfr != null) {
            String strLJ = C207705169k.LJ(aweme);
            if (!TextUtils.isEmpty(C207705169k.LJ(aweme))) {
                AnchorTextInfo anchorTextInfo2 = new AnchorTextInfo(strLJ, null, null, null, Boolean.FALSE);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ != null) {
                    interfaceC21562519KaLJIIIIZZ.LJLIIL(anchorTextInfo2, true);
                }
            }
            if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) != null && (anchorTextInfo = commonAnchorBasicInfoStruct.funcDesc) != null) {
                str = anchorTextInfo.content;
            }
            if (!TextUtils.isEmpty(str)) {
                AnchorAnimation anchorAnimation = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.Default.getValue()), 0L, 0L);
                InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ2 = C207705169k.LJIIIIZZ(c1025120cfr);
                if (interfaceC21562519KaLJIIIIZZ2 != null) {
                    interfaceC21562519KaLJIIIIZZ2.k(anchorAnimation);
                    return;
                }
                return;
            }
            AnchorAnimation anchorAnimation2 = new AnchorAnimation(Integer.valueOf(AnchorAnimationType.ManualControl.getValue()), 0L, 0L);
            InterfaceC21562519Ka interfaceC21562519KaLJIIIIZZ3 = C207705169k.LJIIIIZZ(c1025120cfr);
            if (interfaceC21562519KaLJIIIIZZ3 == null) {
                return;
            }
            interfaceC21562519KaLJIIIIZZ3.k(anchorAnimation2);
        }
    }
}
