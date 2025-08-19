package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.share.ShareLocalData;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicCardShareInfo;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0eS6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093470eS6 extends OptionAction implements InterfaceC1083380eBp {
    public final ActionsManager h;
    public final boolean i;
    public final AtomicBoolean j;
    public volatile DoubleBallLoadingDialog k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC545660LLl f2933m;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.i) {
            super.LIZIZ(v);
        } else {
            DmtToast.makeNeutralToast(this.h.f, C1093580eSH.LIZIZ.getCommonService().LJII(this.h.b)).show();
        }
    }

    public final void LJ(Dialog dialog) {
        ContextWrapper contextWrapper;
        Context context = dialog.getContext();
        Context baseContext = null;
        if ((context instanceof ContextWrapper) && (contextWrapper = (ContextWrapper) context) != null) {
            baseContext = contextWrapper.getBaseContext();
        }
        if (dialog.isShowing()) {
            if (baseContext instanceof Activity) {
                if (!((Activity) baseContext).isFinishing()) {
                    dialog.dismiss();
                    return;
                }
                return;
            }
            dialog.dismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) throws JSONException {
        String str;
        String aid;
        String aid2;
        String groupIdForMob;
        String authorUid;
        Integer numValueOf;
        String authorUid2;
        String str2;
        final Activity activity;
        ShareLocalData shareLocalData;
        Music music;
        String mid;
        String str3;
        FragmentActivity fragmentActivity;
        IDspHelper iDspHelper;
        Serializable serializable;
        Integer numValueOf2;
        MusicCardInfo musicCardInfo;
        String str4;
        HashMap map;
        MusicCardInfo musicCardInfo2;
        MusicCardShareInfo musicCardShareInfo;
        String requestId;
        Intrinsics.checkNotNullParameter(v, "v");
        int dailyPhotosSharePos = 0;
        if (Intrinsics.areEqual(this.h.e, "more_button")) {
            str = "click_share_button";
        } else if (this.h.e.length() == 0) {
            str = "long_press";
        } else {
            str = this.h.e;
        }
        HashMap<? extends String, ? extends String> map2 = new HashMap<>();
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        ActionsManager actionsManager = this.h;
        String str5 = actionsManager.c;
        Aweme aweme = actionsManager.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(activityLIZIZ, str5, aid);
        c1067490dmC.getClass();
        C1068800doJ.LJIIIIZZ(map2, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.h.c);
        Aweme aweme2 = this.h.b;
        String str6 = "";
        if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
            aid2 = "";
        }
        eventMapBuilder.appendParam("from_group_id", aid2);
        eventMapBuilder.appendParam("enter_method", str);
        Aweme aweme3 = this.h.b;
        if (aweme3 == null || (groupIdForMob = aweme3.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        eventMapBuilder.appendParam("group_id", groupIdForMob);
        Aweme aweme4 = this.h.b;
        if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        eventMapBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
        Aweme aweme5 = this.b;
        if (aweme5 != null) {
            numValueOf = Integer.valueOf(aweme5.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("from_aweme_type", numValueOf);
        eventMapBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(this.a.f, this.c, this.b));
        Aweme aweme6 = this.h.b;
        if (aweme6 != null) {
            authorUid2 = aweme6.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        if (!Intrinsics.areEqual(authorUid2, AccountProxyService.userService().getCurUserId())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_own_video", str2);
        eventMapBuilder.appendParam(map2);
        if (Intrinsics.areEqual(this.h.c, "recommend_page")) {
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme7 = this.h.b;
            if (aweme7 != null) {
                requestId = aweme7.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        }
        MusicCardExtKt.appendMusicCardParams(eventMapBuilder, this.b);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        eventMapBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(this.h.b));
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        c1093580eSH.LJFF().cacheMob(this.h.f, mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.forward.entrance.DairyShareAction", "com.ss.android.ugc.aweme.forward.entrance.DairyShareAction", "doClick", "(Landroid/view/View;)V", "0");
        ActionsManager actionsManager2 = this.h;
        Aweme aweme8 = actionsManager2.b;
        if (aweme8 == null) {
            DmtToast.makeNeutralToast(actionsManager2.f, C817760Vvn.LJFF(R.string.__res_0x7f1181c4)).show();
            return;
        }
        Context context = actionsManager2.f;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (C14BS.LIZIZ.LJII().LLLIILIL(activity)) {
                DmtToast.makeNeutralToast(this.h.f, R.string.__res_0x7f11340a).show();
                return;
            }
            if (MusicCardExtKt.LIZIZ(aweme8)) {
                Aweme aweme9 = this.h.b;
                if (aweme9 != null && (music = aweme9.getMusic()) != null && (mid = music.getMid()) != null && (true ^ Intrinsics.areEqual(mid, "0"))) {
                    Aweme aweme10 = this.h.b;
                    if (aweme10 == null || (musicCardInfo2 = aweme10.musicCardInfo) == null || (musicCardShareInfo = musicCardInfo2.shareInfo) == null || (str3 = musicCardShareInfo.openAnchorShareId) == null) {
                        EnsureManager.ensureNotReachHere("openAnchorShareId is null");
                        str3 = null;
                    }
                    Bundle bundle = new Bundle();
                    C1337900koL c1337900koLLJIIIIZZ = DspMusicSettings.LJIIJ().LJIIIIZZ();
                    if (c1337900koLLJIIIIZZ == null) {
                        c1337900koLLJIIIIZZ = new C1337900koL();
                    }
                    bundle.putString("_aweme_open_sdk_params_client_key", c1337900koLLJIIIIZZ.LIZ());
                    bundle.putString("_aweme_open_sdk_params_state", str3);
                    Bundle bundle2 = new Bundle();
                    ShareContext shareContext = new ShareContext(bundle);
                    shareContext.mNeedShowDialog = false;
                    bundle2.putSerializable("extra_share_context", shareContext);
                    bundle2.putSerializable("shoot_way", "others_share");
                    try {
                        JSONObject jSONObject = new JSONObject();
                        Bundle extras = this.h.n.getExtras();
                        if (extras != null) {
                            serializable = extras.getSerializable("biz_report_params");
                        } else {
                            serializable = null;
                        }
                        if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                            jSONObject.put("aid", map.get("aid"));
                        }
                        bundle2.putString("op_music_share_info_model", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        JSONObject jSONObject2 = new JSONObject();
                        Aweme aweme11 = this.h.b;
                        if (aweme11 != null && (musicCardInfo = aweme11.musicCardInfo) != null && (str4 = musicCardInfo.songId) != null) {
                            str6 = str4;
                        }
                        JSONObject jSONObjectPut = jSONObject2.put("meta_song_id", str6);
                        Aweme aweme12 = this.h.b;
                        if (aweme12 != null) {
                            numValueOf2 = Integer.valueOf(aweme12.getAwemeType());
                        } else {
                            numValueOf2 = null;
                        }
                        bundle2.putString("publish_track_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("from_aweme_type", String.valueOf(numValueOf2))));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.dai1", "shlunmu", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Context context2 = this.h.f;
                    if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (iDspHelper = (IDspHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspHelper.class))) != null) {
                        iDspHelper.LJI(fragmentActivity, mid, bundle2);
                        return;
                    }
                    return;
                }
                EnsureManager.ensureNotReachHere("music id is null can't be shared");
                return;
            }
            C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
            Context context3 = this.h.f;
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
            InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0eS8
                @Override // X.InterfaceC1655406Tl
                public final void LIZ() {
                    this.LIZ.j.set(true);
                }
            };
            c1345490l0a.getClass();
            final DoubleBallLoadingDialog doubleBallLoadingDialogLIZJ = C1345490l0a.LIZJ(context3, cancelType, interfaceC1655406Tl, true);
            this.k = doubleBallLoadingDialogLIZJ;
            doubleBallLoadingDialogLIZJ.setMessage(C817760Vvn.LJFF(R.string.__res_0x7f111aec));
            final Ref.LongRef longRef = new Ref.LongRef();
            final String str7 = str;
            VideoShareToDailyListener videoShareToDailyListener = new VideoShareToDailyListener() { // from class: X.0LLk
                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onStart() {
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final boolean onAllReady() {
                    C1093470eS6 c1093470eS6 = this;
                    QmiHandler.removeCallbacks2(c1093470eS6.l, c1093470eS6.f2933m);
                    DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                    if (doubleBallLoadingDialog != null) {
                        this.LJ(doubleBallLoadingDialog);
                    }
                    this.k = null;
                    return this.j.get();
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onAnyFail() {
                    C1093470eS6 c1093470eS6 = this;
                    QmiHandler.removeCallbacks2(c1093470eS6.l, c1093470eS6.f2933m);
                    DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                    if (doubleBallLoadingDialog != null) {
                        this.LJ(doubleBallLoadingDialog);
                    }
                    this.k = null;
                    DmtToast.makeNeutralToast(this.h.f, "出错了，请稍后再试").show();
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onProgress(final int i) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - longRef.element > 100) {
                        Activity activity2 = activity;
                        final DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                        TimonTransmit.android_app_Activity_runOnUiThread(activity2, new Runnable() { // from class: X.0LLm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                DoubleBallLoadingDialog doubleBallLoadingDialog2 = doubleBallLoadingDialog;
                                if (doubleBallLoadingDialog2 != null) {
                                    doubleBallLoadingDialog2.setProgress(i);
                                }
                            }
                        });
                        longRef.element = jCurrentTimeMillis;
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
                public final void onBeforeCompose(Object obj) {
                    String aid3;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("share_to_story_enter_method", str7);
                    Aweme aweme13 = this.h.b;
                    if (aweme13 == null || (aid3 = aweme13.getAid()) == null) {
                        aid3 = "";
                    }
                    pairArr[1] = TuplesKt.to("share_group_id", aid3);
                    pairArr[2] = TuplesKt.to("share_to_story_enter_from", this.h.c);
                    pairArr[3] = TuplesKt.to("test", "DairyShareAction");
                    Map<? extends String, ? extends String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                    if (obj instanceof ShareVideoToStoryModel) {
                        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) obj;
                        BizData bizdata = shareVideoToStoryModel.getBizdata();
                        if (bizdata == null) {
                            bizdata = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                        }
                        bizdata.getCoreTrackParams().putAll(mapMapOf);
                        shareVideoToStoryModel.setBizdata(bizdata);
                        return;
                    }
                    if (!(obj instanceof ShareImageToStoryModel)) {
                        return;
                    }
                    ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) obj;
                    BizData bizdata2 = shareImageToStoryModel.getBizdata();
                    if (bizdata2 == null) {
                        bizdata2 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    bizdata2.getCoreTrackParams().putAll(mapMapOf);
                    shareImageToStoryModel.setBizdata(bizdata2);
                }
            };
            IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
            Aweme aweme13 = this.h.b;
            if (aweme13 != null && (shareLocalData = aweme13.getShareLocalData()) != null) {
                dailyPhotosSharePos = shareLocalData.getDailyPhotosSharePos();
            }
            AtomicBoolean atomicBoolean = this.j;
            ActionsManager actionsManager3 = this.h;
            if (!iToolsExternalBusinessServiceLJJJJZI.LJJJIL(activity, aweme8, dailyPhotosSharePos, atomicBoolean, videoShareToDailyListener, actionsManager3.c, "press", actionsManager3.n.getExtras().getBoolean("share_button_long_press"), null)) {
                IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI2 = ToolsExternalBusinessServiceImpl.LJJJJZI();
                AtomicBoolean atomicBoolean2 = this.j;
                ActionsManager actionsManager4 = this.h;
                iToolsExternalBusinessServiceLJJJJZI2.LJIIJJI(activity, aweme8, atomicBoolean2, videoShareToDailyListener, actionsManager4.c, "press", actionsManager4.n.getExtras().getBoolean("share_button_long_press"), null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0LLl] */
    public C1093470eS6(ActionsManager actionsManager, boolean z) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
        this.i = z;
        this.j = new AtomicBoolean(false);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DairyShareAction_<init>_mainHandler");
        this.l = transmitHandler;
        this.f2933m = new Runnable() { // from class: X.0LLl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DoubleBallLoadingDialog doubleBallLoadingDialog = this.a.k;
                if (doubleBallLoadingDialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
                }
            }
        };
    }
}
