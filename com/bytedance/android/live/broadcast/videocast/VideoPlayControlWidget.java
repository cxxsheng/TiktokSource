package com.bytedance.android.live.broadcast.videocast;

import X.AbstractC1419370mvk;
import X.C04YG;
import X.C07EX;
import X.C0XNL;
import X.C1587250rIW;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1673506aA;
import X.C183P;
import X.C1878407Hf;
import X.C626110OaM;
import X.C627550Ocg;
import X.C636800Orb;
import X.C656980Pj3;
import X.C656990Pj4;
import X.C657010Pj6;
import X.C657060PjB;
import X.C658050Pkm;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.videocast.VideoPlayControlWidget;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VideoPlayDataContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.ShortVideoAudioPushManager;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.player.AVPlayerBase;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.TEBundle;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class VideoPlayControlWidget extends LiveRecyclableWidget implements View.OnClickListener {
    public static final /* synthetic */ int n = 0;
    public C627550Ocg g;
    public boolean h;
    public CompositeDisposable k;
    public final Lazy a = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 43));
    public final Lazy b = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 40));
    public final Lazy c = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 38));
    public final Lazy d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 39));
    public final Lazy e = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 41));
    public final Lazy f = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 42));
    public final C1878407Hf i = new C1878407Hf();
    public final C1878407Hf j = new C1878407Hf();
    public ViewState l = ViewState.GONE;

    /* renamed from: m, reason: collision with root package name */
    public final C656980Pj3 f5651m = new C656980Pj3();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43b0;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewState[] $VALUES;
        public static final ViewState GONE;
        public static final ViewState PLAYING;
        public static final ViewState PLAY_FINISHED;

        public static EnumEntries<ViewState> getEntries() {
            return $ENTRIES;
        }

        public static ViewState[] values() {
            return (ViewState[]) $VALUES.clone();
        }

        static {
            ViewState viewState = new ViewState("PLAYING", 0);
            PLAYING = viewState;
            ViewState viewState2 = new ViewState("GONE", 1);
            GONE = viewState2;
            ViewState viewState3 = new ViewState("PLAY_FINISHED", 2);
            PLAY_FINISHED = viewState3;
            ViewState[] viewStateArr = {viewState, viewState2, viewState3};
            $VALUES = viewStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewStateArr);
        }

        public static ViewState valueOf(String str) {
            return (ViewState) Enum.valueOf(ViewState.class, str);
        }

        public ViewState(String str, int i) {
        }
    }

    public static VideoPlayDataContext Lg() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("VideoPlay");
        if (c1627510sLSLJFF instanceof VideoPlayDataContext) {
            return (VideoPlayDataContext) c1627510sLSLJFF;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Jg(ViewState.GONE);
        this.i.dispose();
        this.j.dispose();
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cd");
            compositeDisposable = null;
        }
        compositeDisposable.dispose();
    }

    public final void th() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        C627550Ocg c627550Ocg = this.g;
        if (c627550Ocg == null) {
            return;
        }
        InterfaceC639450Ovs value = null;
        c627550Ocg.LIZJ(null);
        C627550Ocg c627550Ocg2 = this.g;
        if (c627550Ocg2 != null) {
            synchronized (c627550Ocg2) {
                c627550Ocg2.LIZIZ();
                IAVPlayer iAVPlayer = c627550Ocg2.b;
                c627550Ocg2.u = null;
                c627550Ocg2.b = null;
                VideoTrack videoTrack = c627550Ocg2.k;
                if (videoTrack != null) {
                    videoTrack.setEnable(false);
                    c627550Ocg2.k.release();
                    c627550Ocg2.k = null;
                }
                VideoMixer videoMixer = c627550Ocg2.n;
                if (videoMixer != null) {
                    videoMixer.removeTrack(c627550Ocg2.l);
                    c627550Ocg2.n.removeTrack(c627550Ocg2.f1926m);
                    c627550Ocg2.n = null;
                }
                C626110OaM c626110OaM = c627550Ocg2.o;
                if (c626110OaM != null) {
                    c626110OaM.stop();
                    c627550Ocg2.o.release();
                    c627550Ocg2.o = null;
                }
                AudioDeviceModule.AudioRenderSink audioRenderSink = c627550Ocg2.c;
                if (audioRenderSink != null) {
                    audioRenderSink.release();
                    c627550Ocg2.c = null;
                }
                if (iAVPlayer != null) {
                    iAVPlayer.stop();
                    iAVPlayer.release();
                }
                c627550Ocg2.a = null;
            }
        }
        this.g = null;
        C656980Pj3 c656980Pj3 = this.f5651m;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
            value = liveStream.getValue();
        }
        c656980Pj3.LIZ.dispose();
        if (value != null) {
            C656980Pj3.LIZ(value);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) this.f.getValue());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Kg(this, view);
        } else {
            OperateMonitor.onClick(view, VideoPlayControlWidget.class.getName());
            Kg(this, view);
        }
    }

    public final void uh(boolean z) {
        String str;
        int i;
        InterfaceC1162304Zu interfaceC1162304Zu;
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        TextView textView = (TextView) this.e.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("声音");
        if (z) {
            str = "关";
        } else {
            str = "开";
        }
        sb.append(str);
        textView.setText(StringBuilderCache.release(sb));
        TextView textView2 = (TextView) this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(textView2, "<get-actionSound>(...)");
        if (z) {
            i = R.drawable.__res_0x7f086a95;
        } else {
            i = R.drawable.__res_0x7f086baa;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, C1621630sBy.LJIIJJI(i), (Drawable) null, (Drawable) null);
        C627550Ocg c627550Ocg = this.g;
        if (c627550Ocg != null && (audioRenderSink = c627550Ocg.c) != null) {
            audioRenderSink.setMute(z);
        }
        VideoPlayDataContext videoPlayDataContextLg = Lg();
        if (videoPlayDataContextLg != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) videoPlayDataContextLg.e.LIZ(videoPlayDataContextLg, VideoPlayDataContext.g[3])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    public final void Jg(ViewState viewState) {
        InterfaceC1162204Zt<List<C636800Orb>> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162704Zy<C636800Orb> interfaceC1162704ZyBl1;
        InterfaceC1162204Zt<List<C636800Orb>> interfaceC1162204ZtZk12;
        boolean z;
        if (viewState == this.l) {
            return;
        }
        if (viewState != ViewState.GONE) {
            if (viewState == ViewState.PLAY_FINISHED) {
                z = true;
            } else {
                z = false;
            }
            View view = (View) this.d.getValue();
            Intrinsics.checkNotNullExpressionValue(view, "<get-actionMoreVideos>(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(view, z);
            View view2 = (View) this.b.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-actionNextVideoCast>(...)");
            UtilityKotlinExtentionsKt.LJJIFFI(view2, !z);
        }
        int i = C657010Pj6.LIZ[viewState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    VideoPlayDataContext videoPlayDataContextLg = Lg();
                    if (videoPlayDataContextLg != null && (interfaceC1162204ZtZk12 = videoPlayDataContextLg.Zk1()) != null) {
                        interfaceC1162204ZtZk12.setValue(CollectionsKt__CollectionsKt.emptyList());
                    }
                    VideoPlayDataContext videoPlayDataContextLg2 = Lg();
                    if (videoPlayDataContextLg2 != null && (interfaceC1162704ZyBl1 = videoPlayDataContextLg2.bl1()) != null) {
                        interfaceC1162704ZyBl1.setValue(null);
                    }
                    VideoPlayDataContext videoPlayDataContextLg3 = Lg();
                    if (videoPlayDataContextLg3 != null && (interfaceC1162204ZtAl1 = videoPlayDataContextLg3.al1()) != null) {
                        interfaceC1162204ZtAl1.setValue(2);
                    }
                    wh(false);
                    Ig(false, this.l);
                    uh(false);
                    th();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                VideoPlayDataContext videoPlayDataContextLg4 = Lg();
                if (videoPlayDataContextLg4 != null && (interfaceC1162204ZtZk1 = videoPlayDataContextLg4.Zk1()) != null) {
                    interfaceC1162204ZtZk1.setValue(CollectionsKt__CollectionsKt.emptyList());
                }
            }
        } else {
            wh(true);
            Ig(true, this.l);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("view state ");
        sb.append(this.l);
        sb.append(" -> ");
        sb.append(viewState);
        ALogger.d("VideoPlay", StringBuilderCache.release(sb));
        this.l = viewState;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableSubscribe;
        Pair pairLIZ = C183P.LIZ(AFLambdaS312S0000000_15.get$arr$(32));
        C1627510sLS c1627510sLS = (C1627510sLS) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        C183P.LIZLLL("VideoPlay", c1627510sLS);
        this.k = new CompositeDisposable();
        this.i.LIZ(disposable);
        VideoPlayDataContext videoPlayDataContextLg = Lg();
        CompositeDisposable compositeDisposable = null;
        if (videoPlayDataContextLg != null) {
            Disposable disposableLIZ = DataContextExtensionKt.LIZ(videoPlayDataContextLg.Zk1(), new ALambdaS899S0100000_15(this, 52));
            CompositeDisposable compositeDisposable2 = this.k;
            if (compositeDisposable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cd");
                compositeDisposable2 = null;
            }
            compositeDisposable2.add(disposableLIZ);
            Disposable disposableSubscribe2 = videoPlayDataContextLg.al1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 53), 27));
            CompositeDisposable compositeDisposable3 = this.k;
            if (compositeDisposable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cd");
                compositeDisposable3 = null;
            }
            compositeDisposable3.add(disposableSubscribe2);
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (disposableSubscribe = roomContextLIZLLL.wn1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 54), 27))) != null) {
                CompositeDisposable compositeDisposable4 = this.k;
                if (compositeDisposable4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("cd");
                    compositeDisposable4 = null;
                }
                compositeDisposable4.add(disposableSubscribe);
            }
        }
        Disposable disposableSubscribe3 = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.07EZ
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("startLivePersonalVideo", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.0PjC
                    public final List<Object> LJIIIIZZ(JSONArray jSONArray) throws JSONException {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            Object objLJIIIZ = jSONArray.get(i);
                            if (objLJIIIZ instanceof JSONArray) {
                                objLJIIIZ = LJIIIIZZ((JSONArray) objLJIIIZ);
                            } else if (objLJIIIZ instanceof JSONObject) {
                                objLJIIIZ = LJIIIZ((JSONObject) objLJIIIZ);
                            }
                            Intrinsics.checkNotNull(objLJIIIZ);
                            arrayList.add(objLJIIIZ);
                        }
                        return arrayList;
                    }

                    public final Map<String, Object> LJIIIZ(JSONObject jSONObject) throws JSONException {
                        HashMap map = new HashMap();
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            Object objLJIIIZ = jSONObject.get(next);
                            if (objLJIIIZ instanceof JSONArray) {
                                objLJIIIZ = LJIIIIZZ((JSONArray) objLJIIIZ);
                            } else if (objLJIIIZ instanceof JSONObject) {
                                objLJIIIZ = LJIIIZ((JSONObject) objLJIIIZ);
                            }
                            map.put(next, objLJIIIZ);
                        }
                        return map;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject jSONObject, CallContext context) {
                        InterfaceC1162204Zt<List<C636800Orb>> interfaceC1162204ZtZk1;
                        JSONObject jSONObject2;
                        boolean z;
                        JSONObject json = jSONObject;
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(context, "context");
                        ArrayList arrayList = new ArrayList();
                        try {
                            JSONArray jSONArrayOptJSONArray = json.optJSONArray("videos");
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                Object obj = jSONArrayOptJSONArray.get(i);
                                if (obj instanceof JSONObject) {
                                    jSONObject2 = (JSONObject) obj;
                                } else {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 != null) {
                                    String strOptString = jSONObject2.optString("id");
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("url");
                                    Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray2, "optJSONArray(...)");
                                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) LJIIIIZZ(jSONArrayOptJSONArray2));
                                    if (objFirstOrNull instanceof String) {
                                        if (((CharSequence) objFirstOrNull).length() == 0) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z) {
                                            Intrinsics.checkNotNull(strOptString);
                                            arrayList.add(new C636800Orb(strOptString, (String) objFirstOrNull));
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vid188.sta80", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        VideoPlayDataContext.f.getClass();
                        VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
                        if (videoPlayDataContextLIZJ != null && (interfaceC1162204ZtZk1 = videoPlayDataContextLIZJ.Zk1()) != null) {
                            interfaceC1162204ZtZk1.setValue(arrayList);
                        }
                        return new Object();
                    }
                }), TuplesKt.to("stopLivePersonalVideo", new BaseStatelessMethod<JSONObject, Object>() { // from class: X.07EY
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final Object invoke(JSONObject json, CallContext context) {
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Context context2 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C07EX.LIZ(context2));
                        return new Object();
                    }
                }));
            }
        }).subscribe();
        CompositeDisposable compositeDisposable5 = this.k;
        if (compositeDisposable5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cd");
        } else {
            compositeDisposable = compositeDisposable5;
        }
        RxUtilKt.LIZIZ(disposableSubscribe3, compositeDisposable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.e.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.b.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.d.getValue(), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.c.getValue(), this);
    }

    /* JADX WARN: Type inference failed for: r3v11, types: [X.0Pj2] */
    public final void vh(C636800Orb c636800Orb) {
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        if (this.g == null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
            final Context context = this.context;
            C627550Ocg c627550Ocg = new C627550Ocg(value.getLiveCore(), new C658050Pkm(context) { // from class: X.0Pj2
                @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer.EventListener
                public final void onCompletion(IAVPlayer iAVPlayer) {
                    super.onCompletion(iAVPlayer);
                    ALogger.d("VideoPlay", "onComplete");
                    VideoPlayDataContext.f.getClass();
                    C636800Orb c636800OrbLIZIZ = C657060PjB.LIZIZ();
                    if (c636800OrbLIZIZ == null) {
                        this.LIZIZ.Jg(VideoPlayControlWidget.ViewState.PLAY_FINISHED);
                    } else {
                        this.LIZIZ.vh(c636800OrbLIZIZ);
                    }
                }

                @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer.EventListener
                public final void onPrepared(IAVPlayer iAVPlayer, int i) {
                    InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
                    super.onPrepared(iAVPlayer, i);
                    C656990Pj4 c656990Pj4 = (C656990Pj4) this.LIZIZ.a.getValue();
                    LiveLoadingDialog liveLoadingDialog = c656990Pj4.LIZIZ;
                    if (liveLoadingDialog != null) {
                        liveLoadingDialog.dismiss();
                    }
                    c656990Pj4.LIZIZ = null;
                    ALogger.d("VideoPlay", "onPrepared");
                    this.LIZIZ.Jg(VideoPlayControlWidget.ViewState.PLAYING);
                    ((View) this.LIZIZ.f.getValue()).setVisibility(0);
                    this.LIZIZ.getClass();
                    VideoPlayDataContext videoPlayDataContextLg = VideoPlayControlWidget.Lg();
                    if (videoPlayDataContextLg != null && (interfaceC1162204ZtAl1 = videoPlayDataContextLg.al1()) != null) {
                        interfaceC1162204ZtAl1.setValue(1);
                    }
                }

                @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer.ErrorListener
                public final void onError(IAVPlayer iAVPlayer, int i, Exception exc) {
                    String str;
                    InterfaceC1162204Zt<List<C636800Orb>> interfaceC1162204ZtZk1;
                    List<C636800Orb> value2;
                    super.onError(iAVPlayer, i, exc);
                    C656990Pj4 c656990Pj4 = (C656990Pj4) this.LIZIZ.a.getValue();
                    LiveLoadingDialog liveLoadingDialog = c656990Pj4.LIZIZ;
                    if (liveLoadingDialog != null) {
                        liveLoadingDialog.dismiss();
                    }
                    c656990Pj4.LIZIZ = null;
                    ALogger.d("VideoPlay", "onError");
                    VideoPlayDataContext.f.getClass();
                    C636800Orb c636800OrbLIZIZ = C657060PjB.LIZIZ();
                    if (c636800OrbLIZIZ == null) {
                        this.LIZIZ.getClass();
                        VideoPlayDataContext videoPlayDataContextLg = VideoPlayControlWidget.Lg();
                        if (videoPlayDataContextLg != null && (interfaceC1162204ZtZk1 = videoPlayDataContextLg.Zk1()) != null && (value2 = interfaceC1162204ZtZk1.getValue()) != null && value2.size() == 1) {
                            this.LIZIZ.Jg(VideoPlayControlWidget.ViewState.GONE);
                        }
                        ToastUtil.centerToast("该视频加载失败，请重新选择");
                        str = "retry";
                    } else {
                        this.LIZIZ.vh(c636800OrbLIZIZ);
                        ToastUtil.centerToast("该视频加载失败，已为你切换至下一个");
                        str = "next";
                    }
                    C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_personalvideoloadfail_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("toast_type", str)), new Object[0]);
                }
            });
            RenderView renderView = c627550Ocg.e;
            if (renderView != null) {
                renderView.setFitMode(false);
            }
            c627550Ocg.s = false;
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.copy(c627550Ocg.r);
            videoMixerDescription.setMode(2);
            c627550Ocg.LIZLLL(1, videoMixerDescription);
            this.g = c627550Ocg;
            C656980Pj3 c656980Pj3 = this.f5651m;
            c656980Pj3.getClass();
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            observableCompat.getClass();
            c656980Pj3.LIZ.LIZ(ObservableCompat.LIZ(1L, 1L, timeUnit).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(c656980Pj3, value, 14), 28)));
        }
        if (((ViewGroup) this.f.getValue()).getChildCount() <= 0 && this.context != null) {
            SurfaceView surfaceView = new SurfaceView(this.context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(surfaceView, new ViewGroup.LayoutParams(-1, -1));
            surfaceView.setTag(this);
            C627550Ocg c627550Ocg2 = this.g;
            if (c627550Ocg2 != null) {
                c627550Ocg2.LIZLLL(1, VideoMixer.VideoMixerDescription.FILL());
                c627550Ocg2.LIZJ(surfaceView);
                ((ViewGroup) this.f.getValue()).addView(surfaceView);
                ((View) this.f.getValue()).setVisibility(8);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("starting ");
        sb.append(c636800Orb);
        sb.append(" with ");
        sb.append(this.g);
        ALogger.d("VideoPlay", StringBuilderCache.release(sb));
        C627550Ocg c627550Ocg3 = this.g;
        if (c627550Ocg3 == null) {
            return;
        }
        String str = c636800Orb.LIZIZ;
        IAVPlayer iAVPlayer = c627550Ocg3.b;
        if (iAVPlayer != null) {
            iAVPlayer.setDataSource(c627550Ocg3.d.getContext(), str);
            if (iAVPlayer instanceof AVPlayerBase) {
                if (c627550Ocg3.c == null) {
                    c627550Ocg3.c = c627550Ocg3.a.getADM().createRenderSink();
                }
                TEBundle parameter = c627550Ocg3.a.getADM().getParameter();
                if (!((AVPlayerBase) iAVPlayer).setExternalNativeAudioRender(ShortVideoAudioPushManager.getAudioLongAddress(c627550Ocg3.c, parameter.getInt("adm_audio_player_sample"), parameter.getInt("adm_audio_player_channel")))) {
                    c627550Ocg3.c.release();
                    c627550Ocg3.c = null;
                }
            }
        }
        AudioDeviceModule.AudioRenderSink audioRenderSink = c627550Ocg3.c;
        if (audioRenderSink != null) {
            audioRenderSink.setQuirks(1L);
        }
        VideoPlayDataContext videoPlayDataContextLg = Lg();
        if (videoPlayDataContextLg != null) {
            videoPlayDataContextLg.bl1().setValue(c636800Orb);
        }
    }

    public final void wh(boolean z) {
        SurfaceView surfaceView;
        if (this.h == z) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.ulu);
        if (frameLayout != null && (surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.ult)) != null) {
            surfaceView.setZOrderMediaOverlay(z);
            if (z) {
                C656990Pj4 c656990Pj4 = (C656990Pj4) this.a.getValue();
                c656990Pj4.getClass();
                c656990Pj4.LIZ(frameLayout, true);
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                c656990Pj4.LJ = marginLayoutParams.rightMargin;
                c656990Pj4.LJFF = marginLayoutParams.bottomMargin;
                c656990Pj4.LIZJ = frameLayout.getWidth();
                c656990Pj4.LIZLLL = frameLayout.getHeight();
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(13);
                int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(29);
                int iLJIIJ3 = UtilityKotlinExtentionsKt.LJIIJ(108);
                int iLJIIJ4 = UtilityKotlinExtentionsKt.LJIIJ(201);
                marginLayoutParams.rightMargin = iLJIIJ;
                marginLayoutParams.bottomMargin = iLJIIJ2;
                marginLayoutParams.width = iLJIIJ3;
                marginLayoutParams.height = iLJIIJ4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
                c656990Pj4.LIZ(frameLayout, true);
                View view = c656990Pj4.LIZ.contentView;
                view.setTranslationX(130.0f);
                view.setVisibility(0);
                view.setAlpha(1.0f);
                view.animate().translationX(0.0f).setDuration(660L).setStartDelay(400L).start();
                int width = frameLayout.getWidth();
                int height = frameLayout.getHeight();
                float f = width;
                float f2 = 13;
                float fLJIIIZ = ((f - UtilityKotlinExtentionsKt.LJIIIZ(108)) - UtilityKotlinExtentionsKt.LJIIIZ(f2)) / f;
                float fLJIIIZ2 = (f - UtilityKotlinExtentionsKt.LJIIIZ(f2)) / f;
                float f3 = height;
                float f4 = 85;
                float fLJIIIZ3 = ((f3 - UtilityKotlinExtentionsKt.LJIIIZ(201)) - UtilityKotlinExtentionsKt.LJIIIZ(f4)) / f3;
                float fLJIIIZ4 = (f3 - UtilityKotlinExtentionsKt.LJIIIZ(f4)) / f3;
                C627550Ocg c627550Ocg = this.g;
                Intrinsics.checkNotNull(c627550Ocg);
                VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
                videoMixerDescriptionFILL.setLeft(fLJIIIZ);
                videoMixerDescriptionFILL.setRight(fLJIIIZ2);
                videoMixerDescriptionFILL.setTop(fLJIIIZ3);
                videoMixerDescriptionFILL.setBottom(fLJIIIZ4);
                videoMixerDescriptionFILL.setzOrder(100);
                videoMixerDescriptionFILL.setMode(2);
                c627550Ocg.LIZLLL(0, videoMixerDescriptionFILL);
            } else {
                C627550Ocg c627550Ocg2 = this.g;
                if (c627550Ocg2 != null) {
                    c627550Ocg2.LIZLLL(0, VideoMixer.VideoMixerDescription.FILL());
                }
                final C656990Pj4 c656990Pj42 = (C656990Pj4) this.a.getValue();
                c656990Pj42.getClass();
                c656990Pj42.LIZ(frameLayout, false);
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.rightMargin = c656990Pj42.LJ;
                marginLayoutParams2.bottomMargin = c656990Pj42.LJFF;
                marginLayoutParams2.width = c656990Pj42.LIZJ;
                marginLayoutParams2.height = c656990Pj42.LIZLLL;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams2);
                final View view2 = c656990Pj42.LIZ.contentView;
                view2.animate().alpha(0.0f).setDuration(100L).setListener(new AnimatorListenerAdapter() { // from class: X.0Pj5
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        view2.animate().setListener(null);
                        if (!c656990Pj42.LIZ.isViewValid) {
                            return;
                        }
                        view2.setVisibility(8);
                    }
                }).start();
            }
            this.h = z;
            return;
        }
        ALogger.e("VideoPlay", "camera surface is null");
        th();
    }

    public final void Ig(boolean z, ViewState viewState) {
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Integer numValueOf = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162204ZtBl1 = roomContextLIZLLL.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.valueOf(z));
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            numValueOf = Integer.valueOf(dataCenter.hashCode());
        }
        C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(numValueOf);
        C1587250rIW c1587250rIW = new C1587250rIW(true, false, "VideoPlay");
        if (c1631206KdLIZ != null) {
            c1631206KdLIZ.LIZIZ(c1587250rIW);
        }
        if (z) {
            C1673506aA.LJFF().LJIIIZ(ToolbarButton.PK.extended(), "放映时不可使用");
            C1673506aA.LJFF().LJIIIZ(ToolbarButton.INTERACTION.extended(), "放映时不可使用");
            C1673506aA.LJFF().LJIIIZ(ToolbarButton.INTERACT_GAME.extended(), "放映时不可使用");
            C1673506aA.LIZJ().LJIIIZ(ToolbarButton.KTV.extended(), "放映时不可使用");
            i = 7;
        } else {
            C1673506aA.LJFF().LJI(ToolbarButton.PK.extended());
            C1673506aA.LJFF().LJI(ToolbarButton.INTERACTION.extended());
            C1673506aA.LJFF().LJI(ToolbarButton.INTERACT_GAME.extended());
            C1673506aA.LIZJ().LJI(ToolbarButton.KTV.extended());
            i = 8;
        }
        long jNextLong = Random.Default.nextLong();
        if (z && viewState == ViewState.GONE) {
            ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).justReportRoomEvent(7, jNextLong, i, "");
        }
    }

    public static void Kg(VideoPlayControlWidget videoPlayControlWidget, View v) {
        AudioDeviceModule.AudioRenderSink audioRenderSink;
        videoPlayControlWidget.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        int id = v.getId();
        boolean z = false;
        if (id == ((View) videoPlayControlWidget.e.getValue()).getId()) {
            C627550Ocg c627550Ocg = videoPlayControlWidget.g;
            if (c627550Ocg != null && ((audioRenderSink = c627550Ocg.c) == null || audioRenderSink.isMute())) {
                z = true;
            }
            videoPlayControlWidget.uh(!z);
        } else if (id == ((View) videoPlayControlWidget.b.getValue()).getId()) {
            VideoPlayDataContext.f.getClass();
            C636800Orb c636800OrbLIZIZ = C657060PjB.LIZIZ();
            if (c636800OrbLIZIZ != null) {
                videoPlayControlWidget.vh(c636800OrbLIZIZ);
            } else {
                VideoPlayDataContext videoPlayDataContextLIZJ = C657060PjB.LIZJ();
                if (videoPlayDataContextLIZJ != null && videoPlayDataContextLIZJ.Zk1().getValue().size() < VideoPlayDataContext.h.intValue()) {
                    VideoPlayDataContext videoPlayDataContextLg = Lg();
                    if (videoPlayDataContextLg != null) {
                        videoPlayDataContextLg.cl1(videoPlayControlWidget.context);
                    }
                } else {
                    ToastUtil.centerToast("当前已经是最后一个视频");
                }
            }
        } else if (id == ((View) videoPlayControlWidget.d.getValue()).getId()) {
            VideoPlayDataContext videoPlayDataContextLg2 = Lg();
            if (videoPlayDataContextLg2 != null) {
                videoPlayDataContextLg2.cl1(videoPlayControlWidget.context);
            }
        } else if (id == ((View) videoPlayControlWidget.c.getValue()).getId()) {
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C07EX.LIZ(context));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + videoPlayControlWidget.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.vid188.VideoPlayControlWidget", "com_bytedance_android_live_broadcast_videocast_VideoPlayControlWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
