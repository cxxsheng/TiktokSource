package X;

import Y.ACListenerS6S1300000_22;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS313S0100000_22;
import android.graphics.Rect;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0a6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926430a6g extends AbstractC1331620keD {
    public final C926390a6c A;
    public final String h;
    public Room i;
    public boolean j;
    public boolean k;
    public final InterfaceC909240Zex l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f2714m;
    public boolean n;
    public final View o;
    public final View p;
    public Long q;
    public Long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2715t;
    public boolean u;
    public final int[] v;
    public final Rect w;
    public final C883730Yeu x;
    public InterfaceC455300HmX y;
    public final HandlerC455290HmW z;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    @Override // X.AbstractC874340YBp
    public final int[] j2() {
        return C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
    }

    @Override // X.AbstractC1331620keD
    public final void q2() {
        if (this.i == null) {
            return;
        }
        this.f2714m.setVisibility(8);
        this.b.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadius(UnitUtils.dp2px(2.0d)));
        this.b.setOutlineProvider(new C10838045p(UnitUtils.dp2px(2.0d)));
        this.b.setClipToOutline(true);
        if (this.i.getCover() != null && this.i.getCover().getUrls() != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(this.i.getCover().getUrls()));
            int[] iArrJ2 = j2();
            if (iArrJ2 != null) {
                lightenImageRequestBuilderLoad.LIZLLL(iArrJ2);
            }
            lightenImageRequestBuilderLoad.into(this.b);
            lightenImageRequestBuilderLoad.callerId("LiveChallengeDetail");
            lightenImageRequestBuilderLoad.display();
        }
    }

    public final void r2() {
        if (this.j && !this.k) {
            this.k = true;
            Room room = this.i;
            if (room != null && room.getOwner() != null) {
                LiveOuterService.LLLLLLIL().LLIFFJFJJ().LJII.liveStates(this.i.getOwner().getIdString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22(this, 262), new AConsumerS109S0100000_22(this, 263));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1331620keD
    public final void p2(int i, Aweme aweme, boolean z) {
        bind(aweme, i);
        this.a = aweme;
        Room room = (Room) ModelXCastToKt.getFlexOriginInstance(aweme.getLiveRoom());
        this.i = room;
        if (room != null) {
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0a6f
                public CallbackRunnable _d_p;

                /* JADX WARN: Can't wrap try/catch for region: R(16:6|(14:31|(0)|14|(1:22)|23|(3:25|(1:27)(1:29)|28)|48|34|(1:36)|37|(4:40|(1:55)(3:52|43|56)|53|38)|50|46|47)(1:10)|11|(1:13)(1:30)|14|(3:16|18|22)|23|(0)|48|34|(0)|37|(1:38)|50|46|47) */
                /* JADX WARN: Code restructure failed: missing block: B:44:0x015c, code lost:
                
                    r4 = move-exception;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:45:0x015d, code lost:
                
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.cha2.l.LiveChallengeDetailViewHolderV2$4", "ru", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:25:0x00f4  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x0124 A[Catch: Exception -> 0x015c, TryCatch #0 {Exception -> 0x015c, blocks: (B:34:0x010e, B:36:0x0124, B:37:0x0132, B:38:0x013a, B:40:0x0140, B:43:0x0154), top: B:48:0x010e }] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x0140 A[Catch: Exception -> 0x015c, TryCatch #0 {Exception -> 0x015c, blocks: (B:34:0x010e, B:36:0x0124, B:37:0x0132, B:38:0x013a, B:40:0x0140, B:43:0x0154), top: B:48:0x010e }] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 380
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC926420a6f.run():void");
                }
            });
            q2();
        }
        this.s = false;
        this.q = 0L;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0a6c] */
    public C926430a6g(View view, String str, InterfaceC1477705jg interfaceC1477705jg, C883730Yeu c883730Yeu) {
        super(view);
        this.j = true;
        this.q = 0L;
        this.r = -1L;
        this.s = false;
        this.f2715t = false;
        this.u = false;
        this.v = new int[2];
        this.w = new Rect();
        Runnable runnable = new Runnable() { // from class: X.0a6b
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                long jValueOf;
                if (this.a.r.longValue() >= 0) {
                    C926430a6g c926430a6g = this.a;
                    c926430a6g.getClass();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("enter_from_merge", c926430a6g.h);
                        jSONObject.put("enter_method", "live_cover");
                        jSONObject.put("action_type", "click");
                        jSONObject.put("anchor_id", C16EO.LIZJ((Aweme) c926430a6g.a));
                        jSONObject.put("room_id", c926430a6g.i.getId());
                        jSONObject.put("request_id", c926430a6g.i.getRequestId());
                        jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ((Aweme) c926430a6g.a)));
                        jSONObject.put(Scene.SCENE_SERVICE, "preview");
                        if (c926430a6g.r.longValue() >= 0) {
                            jValueOf = Long.valueOf(System.currentTimeMillis() - c926430a6g.r.longValue());
                        } else {
                            jValueOf = 0L;
                        }
                        jSONObject.put("duration", jValueOf);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.l.liv413", "mliv", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    this.a.r = -1L;
                }
                this.a.q = Long.valueOf(System.currentTimeMillis());
            }
        };
        this.y = new InterfaceC455300HmX() { // from class: X.0a6d
            @Override // X.InterfaceC455300HmX
            public final void handleMsg(Message message) {
                Room room;
                C926430a6g c926430a6g = this.a;
                c926430a6g.getClass();
                if (message.what == 1000 && c926430a6g.n && !c926430a6g.u) {
                    InterfaceC926470a6k interfaceC926470a6kLIZ = C0BDB.LIZIZ.LIZ(c926430a6g.itemView);
                    if ((interfaceC926470a6kLIZ != null && interfaceC926470a6kLIZ.Tc() != null && interfaceC926470a6kLIZ.Tc().isInDialog()) || c926430a6g.s || (room = c926430a6g.i) == null || room.liveTypeAudio || !c926430a6g.j) {
                        return;
                    }
                    FrameLayout frameLayout = c926430a6g.f2714m;
                    if (frameLayout != null && frameLayout.getVisibility() == 0) {
                        c926430a6g.f2714m.setVisibility(8);
                    }
                    c926430a6g.r2();
                    System.currentTimeMillis();
                    c926430a6g.u = false;
                    c926430a6g.f2715t = false;
                    LiveNearbyTVInfo liveNearbyTVInfo = c926430a6g.i.tvInfo;
                    if (liveNearbyTVInfo != null && liveNearbyTVInfo.isIdle) {
                        return;
                    }
                    c926430a6g.s = true;
                    c926430a6g.r = Long.valueOf(System.currentTimeMillis());
                    InterfaceC909240Zex interfaceC909240Zex = c926430a6g.l;
                    Room room2 = c926430a6g.i;
                    FrameLayout frameLayout2 = c926430a6g.f2714m;
                    LivePlayerScene.LIZ.getClass();
                    interfaceC909240Zex.LJJIJ(true, room2, frameLayout2, LivePlayerScene.LJIILIIL, new AObjectS313S0100000_22(c926430a6g, 7));
                }
            }
        };
        HandlerC455290HmW handlerC455290HmW = new HandlerC455290HmW(this.y);
        QmiHandler.setName2(handlerC455290HmW, "LiveChallengeDetailViewHolderV2_<init>_mHandler");
        this.z = handlerC455290HmW;
        this.A = new ScrollStateObserver() { // from class: X.0a6c
            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                return String.valueOf(this.j.i.getId());
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final boolean LIZ() {
                C926430a6g c926430a6g = this.j;
                Room room = c926430a6g.i;
                if (room != null && !room.liveTypeAudio && c926430a6g.j) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                C926430a6g c926430a6g = this.j;
                if (c926430a6g.s && c926430a6g.q.longValue() > 0) {
                    System.currentTimeMillis();
                }
                HandlerC455290HmW handlerC455290HmW2 = c926430a6g.z;
                if (handlerC455290HmW2 != null) {
                    QmiHandler.removeMessages2(handlerC455290HmW2, 1000);
                }
                c926430a6g.q = 0L;
                c926430a6g.s = false;
                c926430a6g.f2715t = true;
                c926430a6g.f2714m.setVisibility(8);
                if (!c926430a6g.u) {
                    c926430a6g.l.stop();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                C926430a6g c926430a6g = this.j;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c926430a6g.itemView, c926430a6g.v);
                C926430a6g c926430a6g2 = this.j;
                Rect rect = c926430a6g2.w;
                int[] iArr = c926430a6g2.v;
                int i = iArr[0];
                int i2 = iArr[1];
                int width = c926430a6g2.itemView.getWidth() + i;
                C926430a6g c926430a6g3 = this.j;
                rect.set(i, i2, width, c926430a6g3.v[1] + c926430a6g3.itemView.getHeight());
                return this.j.w;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i) {
                HandlerC455290HmW handlerC455290HmW2;
                C926430a6g c926430a6g = this.j;
                c926430a6g.u = false;
                if (c926430a6g.i != null && (handlerC455290HmW2 = c926430a6g.z) != null) {
                    QmiHandler.removeMessages2(handlerC455290HmW2, 1000);
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1000;
                    c926430a6g.z.sendMessageDelayed(messageObtain, 150L);
                }
            }
        };
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: X.0a6i
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
                C926430a6g c926430a6g = this.a;
                c926430a6g.n = true;
                C883730Yeu c883730Yeu2 = c926430a6g.x;
                if (c883730Yeu2 != null) {
                    C926390a6c c926390a6c = c926430a6g.A;
                    if (c926390a6c != null) {
                        c926390a6c.LJIIIZ();
                    }
                    c883730Yeu2.LIZIZ.add(c926390a6c);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                C926430a6g c926430a6g = this.a;
                c926430a6g.n = false;
                C883730Yeu c883730Yeu2 = c926430a6g.x;
                if (c883730Yeu2 != null) {
                    C926390a6c c926390a6c = c926430a6g.A;
                    if (c926390a6c != null) {
                        if (c926390a6c.a == 16) {
                            c926390a6c.LJIJ();
                        }
                        c926390a6c.LJIIIZ();
                    }
                    c883730Yeu2.LIZIZ.remove(c926390a6c);
                }
            }
        };
        this.h = str;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cover);
        this.x = c883730Yeu;
        this.f2714m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_x_res_0x7f0a6593);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_r_res_0x7f0a6605);
        this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_s_res_0x7f0a6607);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (ABManager.getInstance().getIntValue(true, "live_challenge_cell_detail_optimize", 31744, 2) == 2) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        view.addOnAttachStateChangeListener(onAttachStateChangeListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS6S1300000_22(this, view, interfaceC1477705jg, str, 3));
        this.l = LiveOuterService.LLLLLLIL().LJZI(runnable);
    }
}
