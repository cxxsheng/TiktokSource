package com.bytedance.android.live.liveinteract.animation.universalwidget;

import X.C0QG0;
import X.C0QG6;
import X.C0QGA;
import X.C0QGB;
import X.C0QGH;
import X.C0QGS;
import X.C0QHI;
import X.C1045703wC;
import X.C1486650ogG;
import X.C183P;
import X.C183Q;
import X.C19F4;
import X.C19F9;
import X.C20993716yq;
import X.C2354571GzU;
import X.C300510BjS;
import X.C306630BtK;
import X.C309300Bxd;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313820CBt;
import X.C313830CBu;
import X.C664430Pv4;
import X.C668340Q3h;
import X.C668970Q5s;
import X.C671580QFt;
import X.C671830QGs;
import X.C671870QGw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1636390sZm;
import X.InterfaceC1702506eq;
import X.InterfaceC1891990zE2;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC309820ByT;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Path;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget;
import com.bytedance.android.live.liveinteract.animation.universalwidget.effect.LynxEffectJsbController;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TaskState;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class MultiLinkUniversalAnimWidget extends MiddlewareRoomWidget implements Observer<KVData>, C0QG0, C0QGB {
    public static final /* synthetic */ int x = 0;
    public final ViewGroup a;
    public final SceneType b;
    public C19F4 c;
    public C19F4 d;
    public FrameLayout e;
    public C1045703wC f;
    public C0QG6 g;
    public boolean h;
    public boolean i;
    public boolean j;
    public List<LinkerHeadRenderInfo> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C671580QFt f5831m;
    public LynxEffectJsbController n;
    public final CompositeDisposable o;
    public String p;
    public C0QHI q;
    public GiftMetaInfo r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5832t;
    public final List<Function0<Unit>> u;
    public boolean v;
    public boolean w;

    @Override // X.C0QGB
    public final void Ne(Path clipPath) {
        Intrinsics.checkNotNullParameter(clipPath, "clipPath");
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean isAnchor() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return false;
        }
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
    }

    public final void uh() {
        this.s.post(new Runnable() { // from class: X.0QG5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                int curUILayout;
                int width;
                Resources resources;
                DisplayMetrics displayMetrics;
                int height;
                Resources resources2;
                DisplayMetrics displayMetrics2;
                String str;
                this.a.Bh();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifySeatChangedToLynx.headRenderList:");
                sb.append(this.a.k);
                ALogger.d("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                MultiLinkUniversalAnimWidget multiLinkUniversalAnimWidget = this.a;
                List<LinkerHeadRenderInfo> list = multiLinkUniversalAnimWidget.k;
                if (list != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventName", "event_flymic_guest_list_change");
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    int i = 0;
                    if (iInteractService != null) {
                        curUILayout = iInteractService.getCurUILayout();
                    } else {
                        curUILayout = 0;
                    }
                    jSONObject.put("layout", curUILayout);
                    if (multiLinkUniversalAnimWidget.a.getWidth() > 0) {
                        width = multiLinkUniversalAnimWidget.a.getWidth();
                    } else {
                        Context context = multiLinkUniversalAnimWidget.context;
                        if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                            width = displayMetrics.widthPixels;
                        } else {
                            width = 0;
                        }
                    }
                    if (multiLinkUniversalAnimWidget.a.getHeight() > 0) {
                        height = multiLinkUniversalAnimWidget.a.getHeight();
                    } else {
                        Context context2 = multiLinkUniversalAnimWidget.context;
                        if (context2 != null && (resources2 = context2.getResources()) != null && (displayMetrics2 = resources2.getDisplayMetrics()) != null) {
                            height = displayMetrics2.heightPixels;
                        } else {
                            height = 0;
                        }
                    }
                    JsonArray jsonArray = new JsonArray();
                    for (LinkerHeadRenderInfo linkerHeadRenderInfo : list) {
                        JsonObject jsonObject = new JsonObject();
                        jsonObject.addProperty("view_width", Integer.valueOf(linkerHeadRenderInfo.LIZJ));
                        jsonObject.addProperty("view_height", Integer.valueOf(linkerHeadRenderInfo.LIZLLL));
                        jsonObject.addProperty("view_x", Float.valueOf(linkerHeadRenderInfo.LIZ));
                        jsonObject.addProperty("view_y", Float.valueOf(linkerHeadRenderInfo.LIZIZ));
                        jsonObject.addProperty("uid", linkerHeadRenderInfo.getUid());
                        if (linkerHeadRenderInfo.LJ == null && !Intrinsics.areEqual(linkerHeadRenderInfo.getNoAvatar(), Boolean.TRUE)) {
                            str = UGCMonitor.TYPE_VIDEO;
                        } else {
                            str = "audio";
                        }
                        jsonObject.addProperty("link_type", str);
                        jsonObject.addProperty("user_position", Integer.valueOf(i));
                        jsonArray.add(jsonObject);
                        i++;
                    }
                    jSONObject.put("micseats", jsonArray.toString());
                    jSONObject.put("screen_width", width);
                    jSONObject.put("screen_height", height);
                    C0QG6 c0qg6 = multiLinkUniversalAnimWidget.g;
                    if (c0qg6 != null) {
                        c0qg6.LJ(jSONObject);
                    }
                }
            }
        });
    }

    public final void Ah() {
        ALogger.d("MultiLinkEffect.Widget", "resetTakeOverAlpha");
        List<LinkerHeadRenderInfo> list = this.k;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                wh((LinkerHeadRenderInfo) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.03wC, android.view.View] */
    public final boolean Jg() {
        if (this.v) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        final Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ?? r2 = new FrameLayout(context) { // from class: X.03wC
            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ani1.uni19.v.LynxContainerView", "com_bytedance_android_live_liveinteract_animation_universalwidget_view_LynxContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.f = r2;
        this.a.addView((View) r2, layoutParams);
        this.v = true;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Kg() {
        /*
            r4 = this;
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            r3 = 0
            if (r0 == 0) goto L32
            int r1 = r0.getCurUILayout()
            r0 = 22
            if (r1 == r0) goto L30
        L13:
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout.isVoiceChat1v8(r1)
            if (r0 != 0) goto L30
            r0 = 26
            if (r1 == r0) goto L30
            r0 = 24
            if (r1 == r0) goto L30
            r0 = 28
            if (r1 == r0) goto L30
            r2 = 0
        L26:
            com.bytedance.android.live.liveinteract.playmode.SceneType r1 = r4.b
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = com.bytedance.android.live.liveinteract.playmode.SceneType.SCENE_AUDIO_TALKROOM
            if (r1 != r0) goto L2f
            if (r2 == 0) goto L2f
            r3 = 1
        L2f:
            return r3
        L30:
            r2 = 1
            goto L26
        L32:
            r1 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.Kg():boolean");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart.instance:");
        sb.append(hashCode());
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        Ig(null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop.instance:");
        sb.append(hashCode());
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        Ig(null);
    }

    public final void Lg() {
        if (!this.u.isEmpty()) {
            ALogger.i("MultiLinkEffect.Widget", "3d兼容-一个3d礼物播放完毕，启动定时器");
            Disposable disposable = this.f5832t;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f5832t = Observable.timer(((Number) C668970Q5s.Q1.getValue(null, C668970Q5s.LIZ[379])).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 106), 64));
        }
    }

    public final void zh() {
        C19F4 c19f4;
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        if (!this.j || (c19f4 = this.d) == null) {
            C19F4 c19f42 = new C19F4(this.context);
            this.d = c19f42;
            Intrinsics.checkNotNull(c19f42);
            c19f42.LIZ(this.context, this, true, new InterfaceC21407118jK() { // from class: X.0QGE
                @Override // X.InterfaceC21407118jK
                public final void LIZ() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("endAction");
                    C19F4 c19f43 = this.LIZ.d;
                    if (c19f43 != null) {
                        numValueOf = Integer.valueOf(c19f43.getDuration());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("");
                    ALogger.d("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZLLL() {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startAction");
                    C19F4 c19f43 = this.LIZ.d;
                    if (c19f43 != null) {
                        numValueOf = Integer.valueOf(c19f43.getDuration());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("");
                    ALogger.d("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                    Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoSizeChange: videoWidth = ");
                    sb.append(i);
                    sb.append(" videoHeight = ");
                    sb.append(i2);
                    sb.append(" scaleType = ");
                    sb.append(scaleType.name());
                    ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                }
            }, new InterfaceC21406918jI() { // from class: X.0QGF
                @Override // X.InterfaceC21406918jI
                public final void LIZIZ(Exception e, String player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC21406918jI
                public final /* synthetic */ void LIZJ(Map map) {
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                    Intrinsics.checkNotNullParameter(playerType, "playerType");
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("monitor:  state = ");
                    sb.append(z);
                    sb.append("  playerType = ");
                    sb.append(playerType);
                    sb.append("  what = ");
                    sb.append(i);
                    sb.append("  extra = ");
                    sb.append(i2);
                    sb.append("  errorInfo = ");
                    sb.append(errorInfo);
                    ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                }
            });
            C19F4 c19f43 = this.d;
            if (c19f43 != null) {
                c19f43.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#01000000"));
            }
            C19F4 c19f44 = this.d;
            if (c19f44 != null) {
                c19f44.setVisibility(8);
            }
            this.j = true;
            c19f4 = this.d;
            if (c19f4 == null) {
                return;
            }
        }
        FrameLayout frameLayout2 = this.e;
        if (frameLayout2 != null) {
            frameLayout2.addView(c19f4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Bh() {
        /*
            r7 = this;
            com.bytedance.android.live.liveinteract.playmode.SceneType r1 = r7.b
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = com.bytedance.android.live.liveinteract.playmode.SceneType.SCENE_AUDIO_TALKROOM
            if (r1 != r0) goto L8e
            boolean r0 = r7.isAnchor()
            if (r0 == 0) goto L78
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto Ld5
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto Ld5
            java.util.List r6 = r0.getHeadPointList()
        L21:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateHeadRenderList.headRenderList:"
            r1.append(r0)
            java.util.List<com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo> r0 = r7.k
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MultiLinkEffect.Widget"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            if (r6 == 0) goto Ld8
            java.util.List<com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo> r0 = r7.k
            if (r0 == 0) goto Ld8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Iterator r5 = r0.iterator()
        L45:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld8
            java.lang.Object r4 = r5.next()
            com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo r4 = (com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo) r4
            java.util.Iterator r3 = r6.iterator()
            r2 = 1
        L56:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r3.next()
            com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo) r0
            java.lang.String r1 = r0.getUid()
            java.lang.String r0 = r4.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L56
            r2 = 0
            goto L56
        L72:
            if (r2 == 0) goto L45
            wh(r4)
            goto L45
        L78:
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto Ld5
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto Ld5
            java.util.List r6 = r0.getHeadPointList()
            goto L21
        L8e:
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = com.bytedance.android.live.liveinteract.playmode.SceneType.SCENE_KTV
            if (r1 != r0) goto La1
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            if (r0 == 0) goto Ld5
            java.util.List r6 = r0.getHeadPointList()
            goto L21
        La1:
            boolean r0 = r7.isAnchor()
            if (r0 == 0) goto Lbe
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            if (r0 == 0) goto Ld5
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto Ld5
            java.util.List r6 = r0.getHeadPointList()
            goto L21
        Lbe:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto Ld5
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto Ld5
            java.util.List r6 = r0.getHeadPointList()
            goto L21
        Ld5:
            r6 = 0
            goto L21
        Ld8:
            r7.k = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.Bh():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy.start.instance:");
        sb.append(hashCode());
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        Ig(null);
        this.o.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver("cmd_multi_enter_room_remove_view_mock", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.removeObserver("data_ktv_micseat_list", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.removeObserver("cmd_gift_effect_is_open", this);
        }
        ((ArrayList) this.u).clear();
        C671580QFt c671580QFt = this.f5831m;
        if (c671580QFt != null) {
            ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", "onDestroy");
            c671580QFt.LIZIZ();
        }
        this.f5831m = null;
        this.n = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this.c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, this.f);
        FrameLayout frameLayout = this.e;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        }
        this.l = false;
        this.k = null;
        ALogger.d("MultiLinkEffect.Widget", "resetCurGiftInfo");
        this.p = null;
        this.q = null;
        this.r = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDestroy.finish.instance:");
        sb2.append(hashCode());
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
    @Override // X.C0QG0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t2() {
        /*
            r4 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "requestUpdateRegion.sceneType:"
            r1.append(r0)
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = r4.b
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "MultiLinkEffect.Widget"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            com.bytedance.android.live.liveinteract.playmode.SceneType r1 = r4.b
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = com.bytedance.android.live.liveinteract.playmode.SceneType.SCENE_VIDEO_TALKROOM
            if (r1 != r0) goto L67
            boolean r0 = r4.isAnchor()
            r2 = 1
            if (r0 == 0) goto L68
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            if (r0 == 0) goto L8a
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto L8a
            java.util.List r3 = r0.N(r2)
        L39:
            X.0QFt r2 = r4.f5831m
            if (r2 == 0) goto L67
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateRegionList regionList:["
            r1.append(r0)
            r1.append(r3)
            r0 = 93
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "[MultiLinkEffect]MultiLinkEffectManager"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            java.util.List<X.0Pys> r0 = r2.LJI
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            if (r3 == 0) goto L67
            java.util.List<X.0Pys> r0 = r2.LJI
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r3)
        L67:
            return
        L68:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto L8a
            X.0CAV r1 = r0.LJJIJIIJI()
            if (r1 == 0) goto L8a
            X.0QFt r0 = r4.f5831m
            if (r0 == 0) goto L88
            boolean r0 = r0.LIZJ()
            if (r0 != r2) goto L88
        L83:
            java.util.List r3 = r1.N(r2)
            goto L39
        L88:
            r2 = 0
            goto L83
        L8a:
            r3 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.t2():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean xh() {
        /*
            r4 = this;
            com.bytedance.android.live.liveinteract.playmode.SceneType r0 = r4.b
            int[] r1 = X.C303870Bos.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r1 = 1
            if (r2 == r1) goto L87
            r0 = 2
            if (r2 == r0) goto L55
            r0 = 3
            if (r2 != r0) goto Lba
            android.view.ViewGroup r2 = r4.a
            r0 = 2131382637(0x7f0a516d, float:1.8385625E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.FrameLayout"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
        L23:
            android.widget.FrameLayout r0 = r4.e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            r1 = r1 ^ r0
            if (r1 == 0) goto L52
            X.19F4 r3 = r4.d
            if (r3 == 0) goto L35
            r0 = 8
            r3.setVisibility(r0)
        L35:
            X.19F4 r3 = r4.d
            if (r3 == 0) goto L40
            X.1GzU r0 = r3.a
            if (r0 == 0) goto L40
            r0.LIZJ(r3)
        L40:
            X.19F4 r0 = r4.d
            if (r0 == 0) goto L4b
            X.1GzU r0 = r0.a
            if (r0 == 0) goto L4b
            r0.cancel()
        L4b:
            android.widget.FrameLayout r0 = r4.e
            if (r0 == 0) goto L52
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
        L52:
            r4.e = r2
            return r1
        L55:
            boolean r0 = r4.isAnchor()
            if (r0 == 0) goto L71
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto Lba
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto Lba
            android.widget.FrameLayout r2 = r0.j()
            goto L23
        L71:
            X.0CBt r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService r0 = X.C313820CBt.LIZ()
            if (r0 == 0) goto Lba
            X.0CAV r0 = r0.commonWindowManager()
            if (r0 == 0) goto Lba
            android.widget.FrameLayout r2 = r0.j()
            goto L23
        L87:
            boolean r0 = r4.isAnchor()
            if (r0 == 0) goto La3
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            if (r0 == 0) goto Lba
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto Lba
            android.widget.FrameLayout r2 = r0.j()
            goto L23
        La3:
            X.0C7v r0 = X.InterfaceC309940Byf.o2
            r0.getClass()
            X.0Byf r0 = X.C312800C7v.LIZ()
            if (r0 == 0) goto Lba
            X.0CAV r0 = r0.LJJIJIIJI()
            if (r0 == 0) goto Lba
            android.widget.FrameLayout r2 = r0.j()
            goto L23
        Lba:
            r2 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.xh():boolean");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        boolean z;
        boolean z2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        Observable<Integer> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> clearScreen;
        Observable<Boolean> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        Observable<Integer> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        super.onCreate();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate.start.instance:");
        sb.append(hashCode());
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        Pair pairLIZ = C183P.LIZ(MultiLinkUniversalAnimWidget$initDataContext$pair$1.INSTANCE);
        C0QGA c0qga = (C0QGA) pairLIZ.getFirst();
        boolean z3 = false;
        ((InterfaceC1702506eq) c0qga.b.LIZ(c0qga, C0QGA.c[0])).LIZLLL(this);
        C183Q.LIZ(C0QGS.class, c0qga);
        this.o.add((Disposable) pairLIZ.getSecond());
        boolean zJg = Jg();
        if (!this.w) {
            if (xh()) {
                zh();
                this.w = true;
                z = true;
            } else {
                this.w = false;
                z = false;
            }
        } else {
            z = false;
        }
        if (this.h && this.c != null) {
            z2 = false;
        } else {
            C19F4 c19f4 = new C19F4(this.context);
            this.c = c19f4;
            c19f4.LIZ(this.context, this, false, new InterfaceC21407118jK() { // from class: X.0QGK
                @Override // X.InterfaceC21407118jK
                public final void LIZ() {
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                    Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                }

                @Override // X.InterfaceC21407118jK
                public final void LIZLLL() {
                }
            }, new InterfaceC21406918jI() { // from class: X.0QGI
                @Override // X.InterfaceC21406918jI
                public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z4) {
                    Intrinsics.checkNotNullParameter(playerType, "playerType");
                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                }

                @Override // X.InterfaceC21406918jI
                public final void LIZIZ(Exception e, String player) {
                    Intrinsics.checkNotNullParameter(player, "player");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC21406918jI
                public final /* synthetic */ void LIZJ(Map map) {
                }
            });
            C19F4 c19f42 = this.c;
            if (c19f42 != null) {
                c19f42.setPlayCallback(new C19F9() { // from class: X.0QGM
                    @Override // X.C19F9
                    public final void onEnd() {
                    }
                });
            }
            this.a.addView(this.c, new ViewGroup.LayoutParams(-1, -1));
            C19F4 c19f43 = this.c;
            if (c19f43 != null) {
                c19f43.setVisibility(8);
            }
            this.h = true;
            z2 = true;
        }
        if (this.b == SceneType.SCENE_VIDEO_TALKROOM) {
            C0QGH giftRenderFilterWrapper = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftRenderFilterWrapper();
            if (giftRenderFilterWrapper != null) {
                this.f5831m = new C671580QFt(isAnchor(), giftRenderFilterWrapper, this, this.dataCenter, this.a);
                ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", "onCreate");
                C671580QFt c671580QFt = this.f5831m;
                if (c671580QFt != null) {
                    ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", "handleLinkMicStatus");
                    boolean zLIZJ = c671580QFt.LIZJ();
                    if (c671580QFt.LJFF != zLIZJ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("updateUseLiveCore. useLiveCore:");
                        sb2.append(zLIZJ);
                        sb2.append(", lastUseLiveCore:");
                        sb2.append(c671580QFt.LJFF);
                        ALogger.i("[MultiLinkEffect]MultiLinkEffectManager", StringBuilderCache.release(sb2));
                        c671580QFt.LIZIZ();
                    }
                    c671580QFt.LJFF = zLIZJ;
                    C20993716yq c20993716yqLIZ = c671580QFt.LIZ();
                    if (c20993716yqLIZ == null) {
                        ALogger.e("[MultiLinkEffect]MultiLinkEffectManager", "handleLinkMicStatus", new Throwable());
                    } else {
                        C0QGH c0qgh = c671580QFt.LIZIZ;
                        if (c0qgh != null) {
                            c0qgh.LJ(c20993716yqLIZ);
                        }
                    }
                }
                C671580QFt c671580QFt2 = this.f5831m;
                Intrinsics.checkNotNull(c671580QFt2);
                this.n = new LynxEffectJsbController(c671580QFt2);
                z3 = true;
            }
        } else {
            z3 = true;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_gift_effect_is_open", this);
        }
        InterfaceC1162204Zt<Integer> cleanMode = C309360Bxj.LJIIJ().getCleanMode();
        if (cleanMode != null && (observableOnValueChanged4 = cleanMode.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 109), 64))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.o);
        }
        IGameDataService iGameDataServiceLIZ = C309360Bxj.LIZ();
        if (iGameDataServiceLIZ != null && (clearScreen = iGameDataServiceLIZ.getClearScreen()) != null && (observableOnValueChanged3 = clearScreen.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 110), 64))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.o);
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl12 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtAl12.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 111), 64))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.o);
        }
        C300510BjS.d.getClass();
        C300510BjS c300510BjSLIZLLL = C309300Bxd.LIZLLL();
        if (c300510BjSLIZLLL != null && (interfaceC1162204ZtAl1 = c300510BjSLIZLLL.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 108), 64))) != null) {
            this.o.add(disposableSubscribe);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_multi_lick_dynamic_event_change", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_ktv_micseat_list", this);
        }
        RxUtilKt.LIZIZ(Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 107), 64)), this.o);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onCreate.finish.instance:");
        sb3.append(hashCode());
        sb3.append(",topContainerInit:");
        sb3.append(zJg);
        sb3.append(",bottomContainerInit:");
        sb3.append(z);
        sb3.append(",topVideoInit:");
        sb3.append(z2);
        sb3.append(",renderFilterInit:");
        sb3.append(z3);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb3));
    }

    @Override // X.C0QGB
    public final void h8(Function0<Unit> function0) {
        if (function0 != null) {
            ((ArrayList) this.u).remove(function0);
        }
    }

    @Override // X.C0QGB
    public final void o6(Function0<Unit> function0) {
        if (function0 != null) {
            ((ArrayList) this.u).add(function0);
        }
    }

    public static void th(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify clean mode:");
        sb.append(z);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("eventName", "event_flymic_clean_mode_change");
        jSONObject.put("clean", z ? 1 : 0);
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
    }

    @Override // X.C0QGB
    public final boolean P3(String id) {
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            return this.l;
        }
        if (this.l) {
            GiftMetaInfo giftMetaInfo = this.r;
            if (giftMetaInfo != null) {
                str = giftMetaInfo.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(id, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void wh(LinkerHeadRenderInfo linkerHeadRenderInfo) {
        float f = linkerHeadRenderInfo.LJI;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        View view = linkerHeadRenderInfo.LJFF;
        if (view != null) {
            view.setAlpha(f);
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 24) {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ == null || !interfaceC309820ByTLIZ.isNewWidget()) {
                    return;
                }
            } else {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ == null || !iVoiceChatGuestServiceLIZ.isNewWidget()) {
                    return;
                }
            }
            View view2 = linkerHeadRenderInfo.LJFF;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
        }
    }

    public final void vh(String str) {
        C0QHI c0qhi;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnimationFinished,reason:");
        sb.append(str);
        sb.append(",isIn3DAnim:");
        sb.append(this.l);
        sb.append(",curGiftInfo:");
        sb.append(this.r);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        this.l = false;
        Lg();
        GiftMetaInfo giftMetaInfo = this.r;
        if (giftMetaInfo != null && (c0qhi = this.q) != null) {
            c0qhi.LIZJ(giftMetaInfo, TaskState.CANCEL);
        }
        ALogger.d("MultiLinkEffect.Widget", "resetCurGiftInfo");
        this.p = null;
        this.q = null;
        this.r = null;
    }

    public final void Ig(String str) {
        boolean z;
        C2354571GzU c2354571GzU;
        C2354571GzU c2354571GzU2;
        C2354571GzU c2354571GzU3;
        C2354571GzU c2354571GzU4;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishLynxAnimation.curGiftInfo:");
        sb.append(this.r);
        sb.append(",animationId:");
        sb.append(str);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            GiftMetaInfo giftMetaInfo = this.r;
            if (giftMetaInfo != null) {
                str2 = giftMetaInfo.LIZ;
            } else {
                str2 = null;
            }
            if (!Intrinsics.areEqual(str, str2)) {
                return;
            }
        }
        C671580QFt c671580QFt = this.f5831m;
        if (c671580QFt != null) {
            c671580QFt.LIZLLL(AFLambdaS369S0000000_15.get$arr$(44), false);
        }
        C0QG6 c0qg6 = this.g;
        if (c0qg6 != null) {
            c0qg6.release();
        }
        this.g = null;
        C1045703wC c1045703wC = this.f;
        if (c1045703wC != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1045703wC);
            c1045703wC.setVisibility(8);
        }
        zh();
        if (this.i) {
            C19F4 c19f4 = this.c;
            if (c19f4 != null) {
                c19f4.setVisibility(8);
            }
            C19F4 c19f42 = this.c;
            if (c19f42 != null && (c2354571GzU4 = c19f42.a) != null) {
                c2354571GzU4.LIZJ(c19f42);
            }
            C19F4 c19f43 = this.c;
            if (c19f43 != null && (c2354571GzU3 = c19f43.a) != null) {
                c2354571GzU3.cancel();
            }
            this.i = false;
        }
        C19F4 c19f44 = this.d;
        if (c19f44 != null) {
            c19f44.setVisibility(8);
        }
        C19F4 c19f45 = this.d;
        if (c19f45 != null && (c2354571GzU2 = c19f45.a) != null) {
            c2354571GzU2.LIZJ(c19f45);
        }
        C19F4 c19f46 = this.d;
        if (c19f46 != null && (c2354571GzU = c19f46.a) != null) {
            c2354571GzU.cancel();
        }
        Ah();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        String key3;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_multi_lick_dynamic_event_change")) {
            C664430Pv4 c664430Pv4 = (C664430Pv4) kVData.getData();
            if (c664430Pv4 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onChanged.eventType:");
                sb.append(c664430Pv4.LIZ);
                ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(c664430Pv4.LIZ, "dynamicIslandLayoutCompleted")) {
                    uh();
                    return;
                }
                if (Intrinsics.areEqual(c664430Pv4.LIZ, "linkmic")) {
                    Ig(null);
                    vh("cut_layout");
                    return;
                }
                if (Intrinsics.areEqual(c664430Pv4.LIZ, "seat") && !C668340Q3h.LIZ(null, 3)) {
                    if (this.b == SceneType.SCENE_VIDEO_TALKROOM) {
                        this.s.postDelayed(new Runnable() { // from class: X.0QGJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.t2();
                            }
                        }, 200L);
                    }
                    uh();
                    return;
                } else {
                    if (!Intrinsics.areEqual(c664430Pv4.LIZ, "guest_list") || !C668340Q3h.LIZ(null, 3)) {
                        return;
                    }
                    if (this.b == SceneType.SCENE_VIDEO_TALKROOM) {
                        this.s.postDelayed(new Runnable() { // from class: X.0QGJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.t2();
                            }
                        }, 200L);
                    }
                    uh();
                    return;
                }
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        } else {
            key2 = null;
        }
        if (Intrinsics.areEqual(key2, "data_ktv_micseat_list")) {
            ALogger.i("MultiLinkEffect.Widget", "onChanged.DATA_KTV_MICSEAT_LIST");
            uh();
            return;
        }
        if (kVData != null) {
            key3 = kVData.getKey();
        } else {
            key3 = null;
        }
        if (!Intrinsics.areEqual(key3, "cmd_gift_effect_is_open")) {
            return;
        }
        ALogger.i("MultiLinkEffect.Widget", "onChanged.CMD_GIFT_EFFECT_IS_OPEN");
        Ig(null);
        vh("CMD_GIFT_EFFECT_IS_OPEN_Lynx");
    }

    public MultiLinkUniversalAnimWidget(ViewGroup mLinkRootView, SceneType sceneType) {
        Intrinsics.checkNotNullParameter(mLinkRootView, "mLinkRootView");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.a = mLinkRootView;
        this.b = sceneType;
        this.o = new CompositeDisposable();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MultiLinkUniversalAnimWidget_<init>_mMainThreadHandler");
        this.s = transmitHandler;
        this.u = new ArrayList();
    }

    @Override // X.C0QGB
    public final void g(int i, int i2) {
        boolean zXh = xh();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshAnimWidgetRender.scene:");
        sb.append(i);
        sb.append(",layout:");
        sb.append(i2);
        sb.append(",changed:");
        sb.append(zXh);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        if (zXh) {
            zh();
            FrameLayout frameLayout = this.e;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02dc  */
    @Override // X.C0QGB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void me(java.lang.String r28, com.google.gson.JsonObject r29, X.C0QGL r30) {
        /*
            Method dump skipped, instructions count: 1010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.me(java.lang.String, com.google.gson.JsonObject, X.0QGL):void");
    }

    @Override // X.C0QGB
    public final void start3DAnim(C0QHI c0qhi, GiftMetaInfo giftInfo, C671870QGw c671870QGw, ITalkRoomInteractEmoji iTalkRoomInteractEmoji, String str, C671830QGs positionInfo, MultiLinkScriptInfo multiLinkScriptInfo, InterfaceC1891990zE2 interfaceC1891990zE2) {
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start3DAnim.invoke from service.giftInfo:");
        sb.append(giftInfo);
        ALogger.i("MultiLinkEffect.Widget", StringBuilderCache.release(sb));
        Ee(c0qhi, giftInfo, c671870QGw, iTalkRoomInteractEmoji, str, positionInfo, multiLinkScriptInfo, interfaceC1891990zE2);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01dc  */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0QG6, com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate, java.lang.Object] */
    @Override // X.C0QGB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ee(final X.C0QHI r38, final com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo r39, final X.C671870QGw r40, final com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji r41, final java.lang.String r42, final X.C671830QGs r43, final com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo r44, final X.InterfaceC1891990zE2 r45) {
        /*
            Method dump skipped, instructions count: 1552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.animation.universalwidget.MultiLinkUniversalAnimWidget.Ee(X.0QHI, com.bytedance.android.live.liveinteract.videotalk.emoji.model.GiftMetaInfo, X.0QGw, com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomInteractEmoji, java.lang.String, X.0QGs, com.bytedance.android.live.liveinteract.videotalk.emoji.model.MultiLinkScriptInfo, X.0zE2):void");
    }
}
