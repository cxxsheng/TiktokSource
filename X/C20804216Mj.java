package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS79S0100000_42;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.antiaddiction.view.VideoPinchViewContainer;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.16Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20804216Mj extends C04OW {
    public static final /* synthetic */ int P = 0;
    public final ArgbEvaluator A;
    public final int B;
    public final int C;
    public boolean D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public float f4285J;
    public float K;
    public float L;
    public float M;
    public final float N;

    /* renamed from: O, reason: collision with root package name */
    public final C20804416Ml f4286O;
    public int e;
    public FeedItem f;
    public C20538015Hz g;
    public C15C1 h;
    public SimpleMediaView j;
    public VideoPinchViewContainer k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f4287m;
    public SmartImageView n;
    public SmartImageView o;
    public ViewGroup p;
    public View q;
    public InterfaceC20804816Mp r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4288t;
    public boolean u;
    public long v;
    public long w;
    public final C20804016Mh x = C273960Ahj.LIZ();
    public final HandlerC1219300hj3 y;
    public final GradientDrawable z;

    @Override // X.InterfaceC275220Ajl
    public final void forceSmoothExit() {
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/antiaddiction/LiveAntiAddictionFragment";
    }

    @Override // X.C04OW, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveAntiAddictionFragment";
    }

    @Override // X.InterfaceC275220Ajl
    public final LiveMode getStreamType() {
        return null;
    }

    @Override // X.InterfaceC275220Ajl
    public final void onSlide() {
    }

    @Override // X.InterfaceC1130204Nl
    public final ILivePlatformPlayer roomPlayerContext() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C20804016Mh c20804016Mh = this.x;
        if (c20804016Mh != null && c20804016Mh.i) {
            this.v = System.currentTimeMillis();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.w += System.currentTimeMillis() - this.v;
        this.v = 0L;
    }

    @Override // X.C04OW, X.InterfaceC275220Ajl, X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        if (this.e != 3) {
            return false;
        }
        if (!this.u) {
            ToastUtil.systemToast("再按一次退出", 17);
            this.u = true;
            sendEmptyMessageDelayed(0, 2000L);
        } else {
            ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).finishAllActivities();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.16Ml] */
    public C20804216Mj() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hj3
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    this.r.u = false;
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveAntiAddictionFragment_<init>_handler");
        this.y = (HandlerC1219300hj3) transmitHandler;
        this.z = new GradientDrawable();
        this.A = new ArgbEvaluator();
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff");
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCffffff");
        this.E = true;
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.N = 0.5f;
        this.f4286O = new IVideoPlayListener.Stub() { // from class: X.16Ml
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                C20804516Mm c20804516Mm;
                String str;
                int i;
                VideoContext videoContext;
                TTVideoEngine videoEngine;
                super.onRenderStart(videoStateInquirer, playEntity);
                C20804216Mj c20804216Mj = this.a;
                C15C1 c15c1 = c20804216Mj.h;
                if (c15c1 != null && (c20804516Mm = c15c1.LJ) != null && (str = c20804516Mm.LJII) != null) {
                    int i2 = 0;
                    if (c20804216Mj.e == 2) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(str));
                        lightenImageRequestBuilderLIZJ.callerId("LiveAntiAddictionFragment");
                        lightenImageRequestBuilderLIZJ.into(this.a.o);
                        lightenImageRequestBuilderLIZJ.display();
                        SmartImageView smartImageView = this.a.o;
                        if (smartImageView != null) {
                            smartImageView.setVisibility(0);
                        }
                    }
                    SmartImageView smartImageView2 = this.a.f4287m;
                    if (smartImageView2 != null) {
                        smartImageView2.setVisibility(8);
                    }
                    SmartImageView smartImageView3 = this.a.n;
                    if (smartImageView3 != null) {
                        smartImageView3.setVisibility(8);
                    }
                    C20804216Mj c20804216Mj2 = this.a;
                    C15C1 c15c12 = c20804216Mj2.h;
                    if (c15c12 != null) {
                        C20804516Mm c20804516Mm2 = c15c12.LJ;
                        if (c20804516Mm2 != null) {
                            i = c20804516Mm2.LIZLLL;
                        } else {
                            i = 0;
                            if (c15c12 != null) {
                            }
                            if (i == 0 && i2 != 0 && (videoContext = VideoContext.getVideoContext(c20804216Mj2.getContext())) != null && (videoEngine = videoContext.getVideoEngine()) != null) {
                                videoEngine.setIntOption(24, i);
                                return;
                            }
                            return;
                        }
                        C20804516Mm c20804516Mm3 = c15c12.LJ;
                        if (c20804516Mm3 != null) {
                            i2 = c20804516Mm3.LJIIIIZZ;
                        }
                        if (i == 0) {
                        }
                    }
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
                super.onError(videoStateInquirer, playEntity, error);
                ToastUtil.centerToast("网络不给力");
            }
        };
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        boolean z;
        String str;
        String str2;
        String str3;
        boolean z2;
        C0B36 liveOntologyRecord;
        String enterFromMerge;
        ALogger.d("LiveAntiAddictionFragment", "LiveAntiAddictionFragment onDestroyView");
        super.onDestroyView();
        C20804016Mh c20804016Mh = this.x;
        if (c20804016Mh != null && c20804016Mh.i) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int i = this.e;
            int i2 = 2;
            if (i != 1 && i != 2) {
                i2 = i != 3 ? 0 : 1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20804016Mh c20804016Mh2 = this.x;
            String str4 = "";
            if (c20804016Mh2 == null || (str = c20804016Mh2.b) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C20804016Mh c20804016Mh3 = this.x;
            if (c20804016Mh3 == null || (str2 = c20804016Mh3.c) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            C20804016Mh c20804016Mh4 = this.x;
            if (c20804016Mh4 == null || (str3 = c20804016Mh4.d) == null) {
                str3 = "";
            }
            linkedHashMap.put("action_type", str3);
            linkedHashMap.put("addiction_notice_type", String.valueOf(i2));
            linkedHashMap.put("duration", String.valueOf(this.w));
            C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_stay_time", linkedHashMap, new Object[0]);
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
            Long lValueOf = Long.valueOf(this.w);
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && (enterFromMerge = liveOntologyRecord.getEnterFromMerge()) != null) {
                str4 = enterFromMerge;
            }
            iHostBusiness.reportAntiAddictionStayTime(lValueOf, str4, i2, this.h);
            if (this.x != null) {
                if (this.e == 3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C20804016Mh.Zk1(false, z2);
            }
        }
        SimpleMediaView simpleMediaView = this.j;
        if (simpleMediaView != null) {
            simpleMediaView.release();
        }
        VideoContext videoContext = VideoContext.getVideoContext(getContext());
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(this.f4286O);
        }
        VideoContext videoContext2 = VideoContext.getVideoContext(getContext());
        if (videoContext2 != null) {
            videoContext2.unregisterLifeCycleVideoHandler(getLifecycle());
        }
        VideoContext videoContext3 = VideoContext.getVideoContext(getContext());
        if (videoContext3 != null) {
            videoContext3.release();
        }
        this.F = -1;
        this.G = -1;
        this.H = -1;
        this.I = -1;
        this.E = true;
        C20804016Mh c20804016Mh5 = this.x;
        if (c20804016Mh5 != null) {
            c20804016Mh5.i = false;
            LiveVerticalViewPager liveVerticalViewPager = c20804016Mh5.e;
            if (liveVerticalViewPager != null) {
                liveVerticalViewPager.setCanScroll(true);
            }
        }
        if (this.f4288t) {
            UIUtils.setViewVisibility(this.s, 0);
        }
        this.f4288t = false;
        VideoPinchViewContainer videoPinchViewContainer = this.k;
        if (videoPinchViewContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoPinchViewContainer, null);
        }
        QmiHandler.removeCallbacksAndMessages2(this.y, null);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        VideoContext videoContext = VideoContext.getVideoContext(getContext());
        if (videoContext != null) {
            videoContext.registerLifeCycleVideoHandler(getLifecycle(), new C2353391Gxa());
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        C20804516Mm c20804516Mm;
        String str;
        String str2;
        String str3;
        LiveVerticalViewPager liveVerticalViewPager;
        Integer numValueOf;
        C15C1 c15c1;
        C20804516Mm c20804516Mm2;
        super.setUserVisibleHint(z);
        if (z) {
            this.v = System.currentTimeMillis();
            this.w = 0L;
            View view = this.s;
            boolean z2 = false;
            if (view != null && view.getVisibility() == 0) {
                UIUtils.setViewVisibility(this.s, 8);
                this.f4288t = true;
            }
            C20804016Mh c20804016Mh = this.x;
            if (c20804016Mh != null) {
                c20804016Mh.i = true;
            }
            SimpleMediaView simpleMediaView = this.j;
            if (simpleMediaView != null) {
                simpleMediaView.play();
            }
            long j = 1000;
            if (this.e != 3 && (c15c1 = this.h) != null && (c20804516Mm2 = c15c1.LJ) != null && c20804516Mm2.LIZJ == 2) {
                VideoPinchViewContainer videoPinchViewContainer = this.k;
                if (videoPinchViewContainer != null) {
                    videoPinchViewContainer.setBackground(this.z);
                }
                VideoPinchViewContainer videoPinchViewContainer2 = this.k;
                if (videoPinchViewContainer2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoPinchViewContainer2, new ACListenerS79S0100000_42(this, 83));
                }
                SmartImageView smartImageView = this.f4287m;
                if (smartImageView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS42S0100000_4(this, 599));
                }
                postDelayed(new Runnable() { // from class: X.08Mn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoPinchViewContainer videoPinchViewContainer3 = this.a.k;
                        if (videoPinchViewContainer3 != null) {
                            videoPinchViewContainer3.performClick();
                        }
                    }
                }, 1000L);
            } else {
                VideoPinchViewContainer videoPinchViewContainer3 = this.k;
                if (videoPinchViewContainer3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(videoPinchViewContainer3, null);
                }
                SmartImageView smartImageView2 = this.f4287m;
                if (smartImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView2, null);
                }
                C15C1 c15c12 = this.h;
                if (c15c12 != null && (c20804516Mm = c15c12.LJ) != null) {
                    long j2 = c20804516Mm.LIZLLL;
                    if (j2 >= 0) {
                        j = j2;
                    }
                }
                postDelayed(new Runnable() { // from class: X.16Mo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC20804816Mp interfaceC20804816Mp = this.a.r;
                        if (interfaceC20804816Mp != null) {
                            interfaceC20804816Mp.LIZIZ();
                        }
                    }
                }, j);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C20804016Mh c20804016Mh2 = this.x;
            String str4 = "";
            if (c20804016Mh2 == null || (str = c20804016Mh2.b) == null) {
                str = "";
            }
            linkedHashMap.put("enter_from_merge", str);
            C20804016Mh c20804016Mh3 = this.x;
            if (c20804016Mh3 == null || (str2 = c20804016Mh3.c) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            C20804016Mh c20804016Mh4 = this.x;
            if (c20804016Mh4 == null || (str3 = c20804016Mh4.d) == null) {
                str3 = "";
            }
            linkedHashMap.put("action_type", str3);
            C20538015Hz c20538015Hz = this.g;
            if (c20538015Hz != null && (numValueOf = Integer.valueOf(c20538015Hz.LIZJ)) != null) {
                if (numValueOf.intValue() == 2) {
                    str4 = "auto";
                } else if (numValueOf.intValue() == 3) {
                    str4 = "stop";
                } else if (numValueOf.intValue() == 4) {
                    str4 = "rest";
                } else if (numValueOf.intValue() == 5) {
                    str4 = "sleep";
                }
            }
            linkedHashMap.put("notice_type", str4);
            C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_show", linkedHashMap, new Object[0]);
            C20804016Mh c20804016Mh5 = this.x;
            if (c20804016Mh5 != null && (liveVerticalViewPager = c20804016Mh5.e) != null) {
                liveVerticalViewPager.setCanScroll(false);
            }
            if (this.x != null) {
                ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).markRemindEventShown(this.g, this.h);
            }
            if (this.x != null) {
                if (this.e == 3) {
                    z2 = true;
                }
                C20804016Mh.Zk1(true, z2);
                return;
            }
            return;
        }
        SimpleMediaView simpleMediaView2 = this.j;
        if (simpleMediaView2 == null) {
            return;
        }
        simpleMediaView2.pause();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        VideoPinchViewContainer videoPinchViewContainer;
        SmartImageView smartImageView;
        SmartImageView smartImageView2;
        SmartImageView smartImageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Object parent;
        C20804516Mm c20804516Mm;
        SmartImageView smartImageView4;
        Resources resources;
        Resources resources2;
        C20804516Mm c20804516Mm2;
        String str;
        ViewParent parent2;
        InterfaceC20804816Mp interfaceC20804816Mp;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.l;
        Drawable drawable = null;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.h47);
        } else {
            viewGroup = null;
        }
        this.p = viewGroup;
        if ((viewGroup == null || viewGroup.getChildCount() != 0) && (viewGroup2 = this.p) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(viewGroup2);
        }
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 != null && (interfaceC20804816Mp = this.r) != null) {
            interfaceC20804816Mp.LIZ(viewGroup3);
        }
        View view3 = this.l;
        if (view3 != null) {
            videoPinchViewContainer = (VideoPinchViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.tk6);
        } else {
            videoPinchViewContainer = null;
        }
        this.k = videoPinchViewContainer;
        View view4 = this.l;
        if (view4 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.faj);
        } else {
            smartImageView = null;
        }
        this.f4287m = smartImageView;
        View view5 = this.l;
        if (view5 != null) {
            smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.fak);
        } else {
            smartImageView2 = null;
        }
        this.n = smartImageView2;
        View view6 = this.l;
        if (view6 != null) {
            smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.faq);
        } else {
            smartImageView3 = null;
        }
        this.o = smartImageView3;
        View view7 = this.l;
        if (view7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.a0t);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view8 = this.l;
        if (view8 != null && (parent2 = view8.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) parent, R.id.bky);
        VideoPinchViewContainer videoPinchViewContainer2 = this.k;
        if (videoPinchViewContainer2 != null) {
            videoPinchViewContainer2.addView(this.j);
        }
        VideoPinchViewContainer videoPinchViewContainer3 = this.k;
        if (videoPinchViewContainer3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(videoPinchViewContainer3, this.f4287m);
        }
        VideoPinchViewContainer videoPinchViewContainer4 = this.k;
        if (videoPinchViewContainer4 != null) {
            videoPinchViewContainer4.addView(this.f4287m, new FrameLayout.LayoutParams(-1, -1));
        }
        SmartImageView smartImageView5 = this.f4287m;
        if (smartImageView5 != null) {
            smartImageView5.setVisibility(0);
        }
        C15C1 c15c1 = this.h;
        if (c15c1 != null && (c20804516Mm2 = c15c1.LJ) != null && (str = c20804516Mm2.LJII) != null) {
            if (this.e == 2) {
                LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(str));
                lightenImageRequestBuilderLIZJ.callerId("LiveAntiAddictionFragment");
                lightenImageRequestBuilderLIZJ.into(this.o);
                lightenImageRequestBuilderLIZJ.display();
                SmartImageView smartImageView6 = this.o;
                if (smartImageView6 != null) {
                    smartImageView6.setVisibility(0);
                }
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ2 = Lighten.LIZJ(Uri.parse(str));
            lightenImageRequestBuilderLIZJ2.callerId("LiveAntiAddictionFragment");
            lightenImageRequestBuilderLIZJ2.into(this.f4287m);
            lightenImageRequestBuilderLIZJ2.display(new ImageDisplayListener() { // from class: X.0hj2
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view9) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view9, Throwable th) {
                    SmartImageView smartImageView7 = this.LIZIZ.n;
                    if (smartImageView7 != null) {
                        smartImageView7.setVisibility(0);
                    }
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view9, ImageInfo imageInfo, Animatable animatable) {
                    SmartImageView smartImageView7 = this.LIZIZ.n;
                    if (smartImageView7 != null) {
                        smartImageView7.setVisibility(8);
                    }
                }
            });
        }
        C15C1 c15c12 = this.h;
        if (c15c12 != null) {
            C20804516Mm c20804516Mm3 = c15c12.LJ;
            if ((c20804516Mm3 != null && c20804516Mm3.LIZJ == 1) || ((c20804516Mm = c15c12.LJ) != null && c20804516Mm.LIZJ == 2)) {
                SmartImageView smartImageView7 = this.n;
                if (smartImageView7 != null) {
                    Context context = getContext();
                    if (context != null && (resources2 = context.getResources()) != null) {
                        drawable = resources2.getDrawable(R.drawable.__res_0x7f0868ac);
                    }
                    smartImageView7.setBackground(drawable);
                }
                View view9 = this.q;
                if (view9 != null) {
                    view9.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0hj0
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view10, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                            final int top;
                            Drawable background;
                            final LayerDrawable layerDrawable;
                            Drawable drawable2;
                            int screenWidth = UIUtils.getScreenWidth(this.a.getContext());
                            float fDip2Px = UIUtils.dip2Px(this.a.getContext(), 270.0f);
                            float fDip2Px2 = UIUtils.dip2Px(this.a.getContext(), 266.0f);
                            final float f = (screenWidth - fDip2Px) / 2;
                            View view11 = this.a.q;
                            if (view11 != null) {
                                top = view11.getTop();
                            } else {
                                top = 0;
                            }
                            final float f2 = f + fDip2Px;
                            final float f3 = top + fDip2Px2;
                            SmartImageView smartImageView8 = this.a.n;
                            if (smartImageView8 != null) {
                                background = smartImageView8.getBackground();
                            } else {
                                background = null;
                            }
                            if (background instanceof LayerDrawable) {
                                layerDrawable = (LayerDrawable) background;
                                if (layerDrawable != null && (drawable2 = layerDrawable.getDrawable(1)) != null) {
                                    drawable2.setBounds((int) f, top, (int) f2, (int) f3);
                                }
                            } else {
                                layerDrawable = null;
                            }
                            SmartImageView smartImageView9 = this.a.n;
                            if (smartImageView9 != null) {
                                TimonTransmit.android_view_View_post(smartImageView9, new Runnable() { // from class: X.0hiz
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Drawable drawable3;
                                        LayerDrawable layerDrawable2 = layerDrawable;
                                        if (layerDrawable2 != null && (drawable3 = layerDrawable2.getDrawable(1)) != null) {
                                            drawable3.setBounds((int) f, top, (int) f2, (int) f3);
                                        }
                                    }
                                });
                            }
                        }
                    });
                }
                SmartImageView smartImageView8 = this.n;
                if (smartImageView8 != null) {
                    TimonTransmit.android_view_View_post(smartImageView8, new Runnable() { // from class: X.0hj1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int top;
                            LayerDrawable layerDrawable;
                            Drawable drawable2;
                            int screenWidth = UIUtils.getScreenWidth(this.a.getContext());
                            float fDip2Px = UIUtils.dip2Px(this.a.getContext(), 270.0f);
                            float fDip2Px2 = UIUtils.dip2Px(this.a.getContext(), 266.0f);
                            float f = (screenWidth - fDip2Px) / 2;
                            View view10 = this.a.q;
                            if (view10 != null) {
                                top = view10.getTop();
                            } else {
                                top = 0;
                            }
                            float f2 = fDip2Px + f;
                            float f3 = top + fDip2Px2;
                            SmartImageView smartImageView9 = this.a.n;
                            Drawable background = null;
                            if (smartImageView9 != null) {
                                background = smartImageView9.getBackground();
                            }
                            if ((background instanceof LayerDrawable) && (layerDrawable = (LayerDrawable) background) != null && (drawable2 = layerDrawable.getDrawable(1)) != null) {
                                drawable2.setBounds((int) f, top, (int) f2, (int) f3);
                            }
                        }
                    });
                }
            } else {
                C20804516Mm c20804516Mm4 = c15c12.LJ;
                if (c20804516Mm4 != null && c20804516Mm4.LIZJ == 3 && (smartImageView4 = this.n) != null) {
                    Context context2 = getContext();
                    if (context2 != null && (resources = context2.getResources()) != null) {
                        drawable = resources.getDrawable(R.drawable.__res_0x7f086c08);
                    }
                    smartImageView4.setBackground(drawable);
                }
            }
        }
        InterfaceC20804816Mp interfaceC20804816Mp2 = this.r;
        if (interfaceC20804816Mp2 != null) {
            interfaceC20804816Mp2.onViewCreated();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r9, android.view.ViewGroup r10, android.os.Bundle r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20804216Mj.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
