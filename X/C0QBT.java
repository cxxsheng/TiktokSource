package X;

import Y.AConsumerS102S0100000_15;
import Y.AObserverS245S0100000_15;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LIVE_PLAYER_VIEW_LAYOUT_CONFIG;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.config.InteractPlayViewConfig;
import com.bytedance.android.livesdk.config.LIVE_MULTI_LINK_COMSUME_SELF_ROOM_SEI_ONLY_NEW;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBasisData;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0QBT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QBT implements IInteractPlayView {
    public static final /* synthetic */ int LJJI = 0;
    public final DataCenter LIZ;
    public final Context LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public final CompositeDisposable LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public LivePlayerView LJIIJ;
    public IRoom LJIIJJI;
    public final Lazy LJIIL;
    public long LJIILIIL;
    public LivePlayScope LJIILJJIL;
    public final int LJIILL;
    public JSONObject LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public ClientUIInfo LJIJJLI;
    public boolean LJIL;
    public ParseSeiData LJJ;

    public static boolean LJIIIZ(int i, int i2) {
        return i == 3 && i2 == 25;
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void LIZJ() {
        this.LJI = 0;
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void resizePlayView(int i, int i2, JSONObject canvas, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i3) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJIJ() {
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService != null && liveService.shouldUseNewLivePlayerLayout()) {
            int i = this.LIZLLL;
            if (i == 2 || i == 3 || i == 4 || i == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        if (C1503405np.LIZIZ) {
            if (C1503405np.LIZJ && C1503405np.LIZJ() && this.LIZLLL == 0) {
                return true;
            }
            int i = this.LIZLLL;
            if ((i == 3 || i == 4 || i == 0 || i == 2) && this.LIZJ == 0) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIJJI() {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        if (!LJIJ() && this.LJI != 0) {
            ViewGroup.LayoutParams layoutParams = null;
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(this.LJI, 0)) {
                LivePlayerView livePlayerView = this.LJIIJ;
                if (livePlayerView != null) {
                    Object renderView = livePlayerView.getRenderView();
                    if ((renderView instanceof View) && (view5 = (View) renderView) != null) {
                        layoutParams = view5.getLayoutParams();
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        Object renderView2 = livePlayerView.getRenderView();
                        if ((renderView2 instanceof View) && (view4 = (View) renderView2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new FrameLayout.LayoutParams(-1, -1));
                        }
                    }
                }
                DataCenter dataCenter = this.LIZ;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_pc_landscape_close_dynamic_1v6", Boolean.TRUE);
                }
            } else {
                LivePlayerView livePlayerView2 = this.LJIIJ;
                if (livePlayerView2 != null) {
                    Object renderView3 = livePlayerView2.getRenderView();
                    if ((renderView3 instanceof View) && (view3 = (View) renderView3) != null) {
                        layoutParams = view3.getLayoutParams();
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams2.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView2, layoutParams2);
                        livePlayerView2.getRenderView().setScaleType(2);
                        Object renderView4 = livePlayerView2.getRenderView();
                        if ((renderView4 instanceof View) && (view2 = (View) renderView4) != null) {
                            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                            layoutParams3.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                        }
                        Object renderView5 = livePlayerView2.getRenderView();
                        if ((renderView5 instanceof View) && (view = (View) renderView5) != null) {
                            view.requestLayout();
                        }
                    }
                }
            }
            this.LJI = 0;
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void LIZIZ(int i) {
        this.LIZJ = i;
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void updateRoom(IRoom iRoom) {
        this.LJIIJJI = iRoom;
    }

    public final void LJIJI(ClientUIInfo clientUIInfo) {
        if (!C0C5I.LIZ.getValue().booleanValue()) {
            return;
        }
        this.LJIJJLI = clientUIInfo;
        this.LJIL = false;
        LivePlayerView livePlayerView = this.LJIIJ;
        if (livePlayerView != null) {
            LJIILIIL(this.LJIJJ, livePlayerView, this.LJIIJJI, true);
        }
    }

    public static JSONObject LJFF(String str) {
        LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
        if (liveSeiUtil.checkSeiValid(str)) {
            try {
                JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    Object obj = rawSeiJsonObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    return (JSONObject) obj;
                }
                return rawSeiJsonObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.int29", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("InteractPlayViewManager", "error message: " + e);
                return null;
            }
        }
        return null;
    }

    public final void LJIIJ(LivePlayerView livePlayerView) {
        View view;
        View view2;
        View view3;
        View view4;
        View view5;
        Intrinsics.checkNotNullParameter(livePlayerView, "livePlayerView");
        if (!LJIJ() && this.LJI != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reSetPlayView ;; lastVersion == ");
            sb.append(this.LJI);
            ALogger.w("InteractPlayViewManager", StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams = null;
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(this.LJI, 0)) {
                Object renderView = livePlayerView.getRenderView();
                if ((renderView instanceof View) && (view5 = (View) renderView) != null) {
                    layoutParams = view5.getLayoutParams();
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    Object renderView2 = livePlayerView.getRenderView();
                    if ((renderView2 instanceof View) && (view4 = (View) renderView2) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new FrameLayout.LayoutParams(-1, -1));
                    }
                }
                DataCenter dataCenter = this.LIZ;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("cmd_pc_landscape_close_dynamic_1v6", Boolean.TRUE);
                }
            } else {
                Object renderView3 = livePlayerView.getRenderView();
                if ((renderView3 instanceof View) && (view3 = (View) renderView3) != null) {
                    layoutParams = view3.getLayoutParams();
                }
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, layoutParams2);
                    livePlayerView.getRenderView().setScaleType(2);
                    Object renderView4 = livePlayerView.getRenderView();
                    if ((renderView4 instanceof View) && (view2 = (View) renderView4) != null) {
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams3.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
                    }
                    Object renderView5 = livePlayerView.getRenderView();
                    if ((renderView5 instanceof View) && (view = (View) renderView5) != null) {
                        view.requestLayout();
                    }
                }
            }
            ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).markAddPkBackground(this.LJIILJJIL, false);
            this.LJI = 0;
        }
    }

    public static ILivePlayerClient LJI(IRenderView iRenderView, long j) {
        ViewParent parent;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        AbsLivePlayerView absLivePlayerView;
        ILivePlayerClient client;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof LivePlayerView) && (absLivePlayerView = (AbsLivePlayerView) parent) != null && (client = absLivePlayerView.getClient()) != null) {
            return client;
        }
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        if (liveService == null || (iLivePlayerServiceLivePlayerService = liveService.livePlayerService()) == null) {
            return null;
        }
        C0ZP5 _scene = C0ZP4.LIZ;
        Intrinsics.checkNotNullParameter(_scene, "_scene");
        return iLivePlayerServiceLivePlayerService.createClient(C284040Axz.LIZ(_scene, String.valueOf(j)));
    }

    public C0QBT(Context mContext, DataCenter dataCenter) throws JSONException {
        int iLJJ;
        DataCenter dataCenter2;
        Activity activity;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = dataCenter;
        this.LIZIZ = mContext;
        this.LIZJ = C1621630sBy.LJJII();
        this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(130));
        this.LJIILL = 15000;
        if (C670270QAs.LIZ()) {
            if (mContext instanceof Activity) {
                activity = (Activity) mContext;
            } else {
                activity = null;
            }
            iLJJ = C0QBS.LJ(activity);
        } else {
            iLJJ = C1621630sBy.LJJ();
        }
        this.LJIIZILJ = iLJJ;
        this.LJIJ = -1;
        this.LJIJJ = "";
        this.LJIL = true;
        if (!LJIJ()) {
            if (C0QBX.LIZ.getValue().booleanValue() && dataCenter != null) {
                dataCenter.observe("cmd_interact_player_view_height_change", new AObserverS245S0100000_15(this, 2));
                dataCenter.observe("cmd_interact_player_view_diff_height", new AObserverS245S0100000_15(this, 3));
            }
            CompositeDisposable compositeDisposable = new CompositeDisposable();
            this.LJFF = compositeDisposable;
            if (dataCenter != null) {
                RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1134904Pg.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 385), 167), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(120), 167)), compositeDisposable);
                RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(InteractPlayViewRefreshEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 386), 167), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(BuildConfig.VERSION_CODE), 167)), compositeDisposable);
            }
            RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C670070Q9y.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 387), 167), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(122), 167)), compositeDisposable);
            Map<Integer, ? extends InteractPlayViewConfig> value = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue();
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<Integer, ? extends InteractPlayViewConfig> entry : value.entrySet()) {
                try {
                    String strValueOf = String.valueOf(entry.getKey().intValue());
                    String json = GsonHelper.get().toJson(entry.getValue());
                    json.toString();
                    jSONObject.put(strValueOf, json);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.int29", "lfoplvcon", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIIJ("ttlive_link", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (C0Q4F.LIZJ() && C668970Q5s.LJJJJL().enablePreAdjustRenderView() && (dataCenter2 = this.LIZ) != null) {
                dataCenter2.observe("data_room_preload", new AObserverS245S0100000_15(this, 4));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void updateRenderViewLPGravityIfNeed(IRenderView iRenderView, int i, String source) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(source, "source");
        ViewGroup.LayoutParams layoutParams2 = null;
        if (iRenderView != null) {
            layoutParams2 = iRenderView.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null && i != layoutParams.gravity) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRenderViewLPGravityIfNeed ;; gravity == ");
            sb.append(i);
            sb.append(" ;; layoutParams.gravity == ");
            sb.append(layoutParams.gravity);
            sb.append(" ;; source == ");
            sb.append(source);
            ALogger.i("pc_audio_casting_tag", StringBuilderCache.release(sb));
            layoutParams.gravity = i;
            iRenderView.setLayoutParams(layoutParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIIZILJ(IRenderView iRenderView, ILivePlayerClient iLivePlayerClient, int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        View view;
        View view2;
        ViewGroup.LayoutParams layoutParams4;
        View view3;
        View view4;
        if (LiveFlavorUtils.isDouyin) {
            if (i == 3 || i == 4 || i == 0 || i == 2) {
                boolean z = iRenderView instanceof View;
                ViewGroup.LayoutParams layoutParams5 = null;
                if (z && (view4 = (View) iRenderView) != null) {
                    layoutParams = view4.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    if (iLivePlayerClient != null) {
                        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager = iLivePlayerClient.sharedDataManager();
                        if (interfaceC902130ZKmSharedDataManager != null) {
                            if (z && (view3 = (View) iRenderView) != null) {
                                layoutParams4 = view3.getLayoutParams();
                            } else {
                                layoutParams4 = null;
                            }
                            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                                layoutParams5 = layoutParams4;
                            }
                            Intrinsics.checkNotNull(layoutParams5);
                            interfaceC902130ZKmSharedDataManager.LIZ("live_multi_video_scene_render_view_params", layoutParams5);
                        }
                        InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager2 = iLivePlayerClient.sharedDataManager();
                        if (interfaceC902130ZKmSharedDataManager2 != null) {
                            interfaceC902130ZKmSharedDataManager2.LIZ("is_hot_soon", Boolean.FALSE);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (z && (view2 = (View) iRenderView) != null) {
                    layoutParams2 = view2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (!(layoutParams2 instanceof RelativeLayout.LayoutParams) || layoutParams2 == null || iLivePlayerClient == null) {
                    return;
                }
                InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager3 = iLivePlayerClient.sharedDataManager();
                if (interfaceC902130ZKmSharedDataManager3 != null) {
                    if (z && (view = (View) iRenderView) != null) {
                        layoutParams3 = view.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                        layoutParams5 = layoutParams3;
                    }
                    Intrinsics.checkNotNull(layoutParams5);
                    interfaceC902130ZKmSharedDataManager3.LIZ("live_multi_video_scene_render_view_params", layoutParams5);
                }
                InterfaceC902130ZKm interfaceC902130ZKmSharedDataManager4 = iLivePlayerClient.sharedDataManager();
                if (interfaceC902130ZKmSharedDataManager4 == null) {
                    return;
                }
                interfaceC902130ZKmSharedDataManager4.LIZ("is_hot_soon", Boolean.TRUE);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final ParseSeiData LIZ(String sei, JSONObject jSONObject, JSONObject jSONObject2) {
        LivePlayerView livePlayerView;
        long jLongValue;
        Long lValueOf;
        ParseSeiData parseSeiData;
        Long longOrNull;
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObjectLJFF = jSONObject;
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (!((Boolean) this.LJIIL.getValue()).booleanValue() || jSONObjectLJFF == null) {
            jSONObjectLJFF = LJFF(sei);
        }
        ParseSeiData parseSeiData2 = null;
        if (jSONObjectLJFF != null) {
            try {
                if (jSONObjectLJFF.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObjectLJFF, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String strReplace = new Regex("\\\\").replace(string, "");
                    if (!Intrinsics.areEqual(strReplace, "") && !Intrinsics.areEqual(strReplace, " ")) {
                        if (!((Boolean) this.LJIIL.getValue()).booleanValue() || jSONObject3 == null) {
                            jSONObject3 = new JSONObject(strReplace);
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("canvas");
                        int iOptInt = jSONObject3.optInt(MicroConstants.Key.VERSION);
                        int iOptInt2 = jSONObject3.optInt("ui_layout");
                        int iOptInt3 = jSONObject3.optInt("sub_scene");
                        String strOptString = jSONObject3.optString("channel_id");
                        if (strOptString != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        IRoom iRoom = this.LJIIJJI;
                        if (iRoom != null) {
                            lValueOf = Long.valueOf(iRoom.getRoomId());
                        } else {
                            lValueOf = null;
                        }
                        boolean zIsRoomFightUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isRoomFightUILayout(iOptInt2);
                        if (LIVE_MULTI_LINK_COMSUME_SELF_ROOM_SEI_ONLY_NEW.INSTANCE.getValue().booleanValue() && zIsRoomFightUILayout && (lValueOf == null || jLongValue != lValueOf.longValue())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sei channel id wrong ");
                            sb.append(jLongValue);
                            sb.append(" room ");
                            sb.append(lValueOf);
                            ALogger.d("InteractPlayViewManager", StringBuilderCache.release(sb));
                            return this.LJJ;
                        }
                        long j = this.LJ;
                        if (j != 0 && j != jLongValue && iOptInt != 0) {
                            iOptInt = 0;
                        }
                        this.LJ = jLongValue;
                        if (jSONObjectOptJSONObject == null) {
                            parseSeiData = new ParseSeiData(iOptInt, iOptInt3, iOptInt2, null, 0, false, null, 0, 248);
                        } else {
                            parseSeiData = new ParseSeiData(iOptInt, iOptInt3, iOptInt2, jSONObjectOptJSONObject, 0, false, null, 0, ReportExperiment.MASK_REPORT);
                        }
                        parseSeiData2 = parseSeiData;
                        if ((!TextUtils.equals(jSONObjectLJFF.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(jSONObjectLJFF.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(jSONObjectLJFF.optString("source"), "TTLiveSDK_Windows")) && (livePlayerView = this.LJIIJ) != null) {
                            LJIIJ(livePlayerView);
                        }
                    }
                } else if (!TextUtils.equals(jSONObjectLJFF.optString("source"), "TTLiveSDK_Android")) {
                    LJIIJ(livePlayerView);
                } else {
                    LJIIJ(livePlayerView);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.int29", "gpaseidbsei", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error message: ");
                sb2.append(e);
                ALogger.e("InteractPlayViewManager", StringBuilderCache.release(sb2));
            }
        }
        this.LJJ = parseSeiData2;
        return parseSeiData2;
    }

    public static Pair LJII(int i, int i2, int i3, int i4) {
        Pair<Integer, Integer> sizeForXScreenAdjust = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getSizeForXScreenAdjust(i, i2, i3, i4);
        Intrinsics.checkNotNullExpressionValue(sizeForXScreenAdjust, "getSizeForXScreenAdjust(...)");
        return sizeForXScreenAdjust;
    }

    public final void LJIILIIL(String sei, LivePlayerView livePlayerView, IRoom iRoom, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        IRoom iRoom2;
        IRoomBasisData basisRoomData;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(livePlayerView, "livePlayerView");
        if (LJIJ()) {
            return;
        }
        if ((StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ui_layout\\\":27", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "\\\"ui_layout\\\":28", false, 2, (Object) null)) && StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "show_player", false, 2, (Object) null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        IRoom iRoom3 = this.LJIIJJI;
        if (iRoom3 != null && iRoom3.isLiveTypeAudio()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && (((iRoom2 = this.LJIIJJI) == null || (basisRoomData = iRoom2.getBasisRoomData()) == null || !Intrinsics.areEqual(basisRoomData.isCustomizeAudioRoom(), Boolean.TRUE)) && !z2)) {
            return;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) sei, (CharSequence) "app_data", false, 2, (Object) null)) {
            return;
        }
        this.LJIJJ = sei;
        this.LJIIJ = livePlayerView;
        JSONObject jSONObjectLJFF = LJFF(sei);
        if (jSONObjectLJFF != null) {
            try {
                if (jSONObjectLJFF.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(jSONObjectLJFF, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("canvas");
                    int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
                    int iOptInt2 = jSONObject.optInt("ui_layout");
                    if (this.LJIJJLI == null && jSONObject.has("ui_feature_list") && this.LJIL && C0C5I.LIZ.getValue().booleanValue()) {
                        this.LJIL = false;
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "ui_feature_list");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("ui_feature_list", jSONArray);
                        this.LJIJJLI = (ClientUIInfo) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), new TypeToken<ClientUIInfo>() { // from class: X.0QBZ
                        }.getType());
                    }
                    Map<Integer, ? extends InteractPlayViewConfig> value = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue();
                    if (jSONObjectOptJSONObject == null) {
                        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("sei", sei);
                        C0CKT.LJIJJ(LinkMonitorData.SeiCanvasIsNullMonitorData, jSONObject3, 0, null, false, 28);
                    }
                    if ((iOptInt >= 8 || LJIIIZ(iOptInt, iOptInt2) || (iOptInt == 3 && iOptInt2 == 27)) && (value.containsKey(Integer.valueOf(iOptInt)) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(iOptInt, iOptInt2))) {
                        if (new SSettingKey<Boolean>() { // from class: X.0QBY
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue() && System.currentTimeMillis() - this.LJIILIIL > this.LJIILL) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (this.LJI == iOptInt && !z4 && !z) {
                            if (FoldScreenUtils.LJFF() && FoldScreenUtils.LIZ() != this.LJIJ) {
                                this.LJIJ = FoldScreenUtils.LIZ();
                                LJIILL(iOptInt, iOptInt2, jSONObjectOptJSONObject, livePlayerView, iRoom);
                                ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).markAddPkBackground(this.LJIILJJIL, true);
                            }
                            if (this.LJIJI) {
                                this.LJIJI = false;
                                ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).markAddPkBackground(this.LJIILJJIL, true);
                                return;
                            }
                            return;
                        }
                        this.LJI = iOptInt;
                        this.LJIJ = FoldScreenUtils.LIZ();
                        LJIILL(iOptInt, iOptInt2, jSONObjectOptJSONObject, livePlayerView, iRoom);
                        this.LJIILIIL = System.currentTimeMillis();
                        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(iOptInt, 0)) {
                            ((InterfaceC21047317Hw) C1486650ogG.LIZJ(InterfaceC20897416jJ.class)).markAddPkBackground(this.LJIILJJIL, true);
                            return;
                        }
                        return;
                    }
                    LJIIJ(livePlayerView);
                    return;
                }
                LJIIJ(livePlayerView);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.int29", "res9int4plvbsei", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error message: ");
                sb.append(e);
                ALogger.e("InteractPlayViewManager", StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void resizeRenderViewBeforeFirstFrame(String sei, LivePlayerView livePlayerView, IRoom iRoom, int i, ParseSeiData parseSeiData) {
        long roomId;
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(livePlayerView, "livePlayerView");
        Intrinsics.checkNotNullParameter(parseSeiData, "parseSeiData");
        this.LIZLLL = i;
        if (LJIJ()) {
            return;
        }
        int i2 = parseSeiData.LIZ;
        if (i2 < 8 && !LJIIIZ(i2, parseSeiData.getSeiUiLayout())) {
            int i3 = parseSeiData.LIZ;
            int seiUiLayout = parseSeiData.getSeiUiLayout();
            if (i3 != 3 || seiUiLayout != 27) {
                int i4 = parseSeiData.LIZ;
                int seiUiLayout2 = parseSeiData.getSeiUiLayout();
                if (i4 != 3 || seiUiLayout2 != 28) {
                    return;
                }
            }
        }
        if (this.LJI != parseSeiData.LIZ) {
            LJIILIIL(sei, livePlayerView, iRoom, false);
            IRenderView renderView = livePlayerView.getRenderView();
            IRenderView renderView2 = livePlayerView.getRenderView();
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            } else {
                roomId = 0;
            }
            LJIIZILJ(renderView, LJI(renderView2, roomId), i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(final int r26, final int r27, final org.json.JSONObject r28, final com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r29, final com.bytedance.android.livesdkapi.depend.model.live.IRoom r30) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QBT.LJIILL(int, int, org.json.JSONObject, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView, com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:387:0x0700  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.bytedance.android.livesdk.config.InteractPlayViewConfig r19, int r20, org.json.JSONObject r21, final com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r22, com.bytedance.android.livesdkapi.depend.model.live.IRoom r23) {
        /*
            Method dump skipped, instructions count: 1820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QBT.LJIILJJIL(com.bytedance.android.livesdk.config.InteractPlayViewConfig, int, org.json.JSONObject, com.bytedance.android.livesdkapi.roomplayer.LivePlayerView, com.bytedance.android.livesdkapi.depend.model.live.IRoom):void");
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void resizeLinkPlayView(int i, JSONObject canvas, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i2) {
        IRenderView renderView;
        long roomId;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = i2;
        if (LJIJ()) {
            return;
        }
        InteractPlayViewConfig interactPlayViewConfig = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue().get(Integer.valueOf(i));
        if (i >= 8 && interactPlayViewConfig != null) {
            if (livePlayerView != null) {
                LJIILJJIL(interactPlayViewConfig, i, canvas, livePlayerView, iRoom);
            }
            IRenderView renderView2 = null;
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
                renderView2 = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            } else {
                roomId = 0;
            }
            LJIIZILJ(renderView, LJI(renderView2, roomId), i2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void resizeRenderViewByLastSei(JSONObject canvas, IRenderView iRenderView, IRoom iRoom, int i, int i2, int i3) {
        long roomId;
        LivePlayerView livePlayerView;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZLLL = i;
        if (LJIJ()) {
            return;
        }
        Map<Integer, ? extends InteractPlayViewConfig> value = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue();
        if (i2 >= 8 || LJIIIZ(i2, i3)) {
            if (value.containsKey(Integer.valueOf(i2)) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(i2, i3)) {
                ViewParent parent = null;
                if (iRenderView != null) {
                    parent = iRenderView.getParent();
                }
                if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
                    LJIILL(i2, i3, canvas, livePlayerView, iRoom);
                }
                if (iRoom != null) {
                    roomId = iRoom.getRoomId();
                } else {
                    roomId = 0;
                }
                LJIIZILJ(iRenderView, LJI(iRenderView, roomId), i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x043a  */
    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void resizePlayView(int r19, org.json.JSONObject r20, com.bytedance.android.livesdkapi.view.IRenderView r21, android.content.Context r22, com.bytedance.android.livesdkapi.depend.model.live.IRoom r23, int r24) {
        /*
            Method dump skipped, instructions count: 1105
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QBT.resizePlayView(int, org.json.JSONObject, com.bytedance.android.livesdkapi.view.IRenderView, android.content.Context, com.bytedance.android.livesdkapi.depend.model.live.IRoom, int):void");
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void resizePlayView(int i, int i2, JSONObject canvas, LivePlayerView livePlayerView, Context context, IRoom iRoom, int i3, Map<String, ? extends Object> map) {
        IRenderView renderView;
        long roomId;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = i3;
        if (LJIJ()) {
            return;
        }
        Map<Integer, ? extends InteractPlayViewConfig> value = LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue();
        if (i < 8 && !LJIIIZ(i, i2)) {
            if (i == 3) {
                if (i2 != 27) {
                }
            } else if (i != 3) {
                return;
            }
            if (i2 != 28) {
                return;
            }
        }
        if (value.containsKey(Integer.valueOf(i)) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(i, i2)) {
            if (livePlayerView != null) {
                LJIILL(i, i2, canvas, livePlayerView, null);
            }
            IRenderView renderView2 = null;
            if (livePlayerView != null) {
                renderView = livePlayerView.getRenderView();
                renderView2 = livePlayerView.getRenderView();
            } else {
                renderView = null;
            }
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            } else {
                roomId = 0;
            }
            LJIIZILJ(renderView, LJI(renderView2, roomId), i3);
        }
    }

    public final void LJIIL(LinkWindowLayoutConfig linkWindowLayoutConfig, int i, int i2, JSONObject jSONObject, LivePlayerView livePlayerView, int i3, int i4, int i5) {
        LivePlayerView livePlayerView2;
        int iIntValue;
        int iIntValue2;
        C667060PzJ layoutConfigResult;
        View view;
        FrameLayout.LayoutParams layoutParams;
        View view2;
        Pair<Integer, Integer> pair;
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> value;
        C668670Q4o c668670Q4oLIZLLL;
        View view3;
        View view4;
        this.LIZLLL = i5;
        if (LJIJ()) {
            return;
        }
        this.LJI = i;
        this.LJIILLIIL = jSONObject;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (livePlayerView instanceof View) {
            livePlayerView2 = livePlayerView;
        } else {
            livePlayerView2 = null;
        }
        if (livePlayerView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView2, new FrameLayout.LayoutParams(-1, -1));
        }
        Object renderView = livePlayerView.getRenderView();
        if ((renderView instanceof View) && (view4 = (View) renderView) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, new FrameLayout.LayoutParams(-1, -1));
        }
        Object renderView2 = livePlayerView.getRenderView();
        if ((renderView2 instanceof View) && (view3 = (View) renderView2) != null) {
            view3.setTranslationY(0.0f);
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(i, i2) && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).needAdjustScreen(i5, i3, i4)) {
            Pair pairLJII = LJII(i, i2, i3, i4);
            iIntValue = ((Number) pairLJII.getFirst()).intValue();
            iIntValue2 = ((Number) pairLJII.getSecond()).intValue();
        } else {
            iIntValue = i3;
            iIntValue2 = i4;
        }
        Integer numAdapterPlayerAlignModeIfNeed = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).adapterPlayerAlignModeIfNeed(i, i2);
        LinkWindowLayoutConfig linkWindowLayoutConfigLIZJ = linkWindowLayoutConfig.LIZJ();
        if (numAdapterPlayerAlignModeIfNeed != null && (c668670Q4oLIZLLL = linkWindowLayoutConfigLIZJ.LIZLLL()) != null) {
            c668670Q4oLIZLLL.LJI(numAdapterPlayerAlignModeIfNeed.intValue());
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            ILivePlayerClient client = livePlayerView.getClient();
            if (client != null && (eventHub = client.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null && (value = videoSizeChanged.getValue()) != null) {
                pair = new Pair<>(value.getFirst(), value.getSecond());
            } else {
                pair = new Pair<>(0, 0);
            }
            layoutConfigResult = iInteractService.getLayoutConfigResult(linkWindowLayoutConfigLIZJ, iIntValue, iIntValue2, "InteractPlayViewManager#resizeCommonLinkPlayViewV2 with adjustScreen", pair);
        } else {
            layoutConfigResult = null;
        }
        linkWindowLayoutConfigLIZJ.LJIILL = layoutConfigResult;
        Intrinsics.checkNotNull(layoutConfigResult);
        float f = (i3 - iIntValue) / 2.0f;
        float f2 = (i4 - iIntValue2) / 2.0f;
        Object renderView3 = livePlayerView.getRenderView();
        if ((renderView3 instanceof View) && (view2 = (View) renderView3) != null) {
            layoutParams2 = view2.getLayoutParams();
        }
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 8388659;
            C0Q59 c0q59 = layoutConfigResult.LIZIZ;
            layoutParams.width = c0q59.LIZJ;
            layoutParams.height = c0q59.LIZLLL;
            layoutParams.leftMargin = c0q59.LIZ + ((int) f);
            layoutParams.topMargin = c0q59.LIZIZ + ((int) f2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[resizeCommonLinkPlayView] call resizeCommonLinkPlayViewV2, containerSize[");
            sb.append(i3);
            sb.append(", ");
            sb.append(i4);
            sb.append("], adjustSize[");
            sb.append(iIntValue);
            sb.append(", ");
            sb.append(iIntValue2);
            sb.append("], adjustOffset[");
            sb.append(f);
            sb.append(", ");
            sb.append(f2);
            sb.append("], layoutParams[");
            sb.append(layoutParams.leftMargin);
            sb.append(", ");
            sb.append(layoutParams.topMargin);
            sb.append(", ");
            sb.append(layoutParams.width);
            sb.append(", ");
            sb.append(layoutParams.height);
            sb.append(']');
            ALogger.e("InteractPlayViewManager", StringBuilderCache.release(sb));
        }
        Object renderView4 = livePlayerView.getRenderView();
        if ((renderView4 instanceof View) && (view = (View) renderView4) != null) {
            view.requestLayout();
        }
    }

    @Override // com.bytedance.android.livesdkapi.util.IInteractPlayView
    public final void LJ(final int i, final int i2, final JSONObject canvas, final LivePlayerView livePlayerView, Context context, final IRoom iRoom, final int i3, final int i4, final int i5, ClientUIInfo clientUIInfo) {
        boolean zBooleanValue;
        boolean z;
        long id;
        Boolean bool;
        ClientUIInfo clientUIInfo2 = clientUIInfo;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = i3;
        if (!LJIJ() && livePlayerView != null && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isSupportedCommonUILayoutBySei(i, i2)) {
            DataCenter dataCenter = this.LIZ;
            if (dataCenter != null && (bool = (Boolean) dataCenter.get("status_bar_is_visible", (String) Boolean.TRUE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            Pair pairLJII = LJII(i, i2, i4, i5);
            Triple<Integer, Integer, String> triple = new Triple<>(pairLJII.getFirst(), pairLJII.getSecond(), "InteractPlayViewManager#resizePlayViewForCommonFeedView");
            ClientUIInfo clientUIInfo3 = this.LJIJJLI;
            if (clientUIInfo3 != null) {
                clientUIInfo2 = clientUIInfo3;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.LJIIJ(IInteractService.class);
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC668580Q4f interfaceC668580Q4f = new InterfaceC668580Q4f() { // from class: X.0QBP
                @Override // X.InterfaceC668580Q4f
                public final void LIZ(C668770Q4y request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    ToastUtil.showDebugToast("debug: 该版本暂不支持该布局，请升级到最新版本");
                }

                @Override // X.InterfaceC668580Q4f
                public final void LIZIZ(C668770Q4y request, C304500Bpt response) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.LIZ.LJIIL(response.LIZ, i, i2, canvas, livePlayerView, i4, i5, i3);
                }
            };
            if (iRoom != null) {
                id = iRoom.getId();
            } else {
                id = 0;
            }
            iInteractService.getLayoutConfigFromGecko(i, i2, z, zBooleanValue, 0, null, false, triple, clientUIInfo2, interfaceC668580Q4f, id);
        }
    }
}
