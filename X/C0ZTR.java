package X;

import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import Y.AObjectS67S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.platformplayer.effect.VrEffectDownloader;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfigBuilder;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS104S1200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0ZTR, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZTR extends FrameLayout {
    public static final C0ZP5 q;
    public final FrameLayout a;
    public final Lazy b;
    public long c;
    public int d;
    public int e;
    public boolean f;
    public Pair<Integer, Integer> g;
    public Room h;
    public LivePlayerView i;
    public ILivePlayerClient j;
    public InterfaceC916180Zq9 k;
    public C0ZPO l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2667m;
    public boolean n;
    public String o;
    public C0ZTS p;

    static {
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        q = C0ZP6.LIZ("avatar_view");
    }

    private final InterfaceC787010UnI getLiveStateManager() {
        return (InterfaceC787010UnI) this.b.getValue();
    }

    public final void LIZLLL() {
        User owner;
        String idStr;
        LiveStatusInfo liveStatusInfo;
        User liveUser;
        if (System.currentTimeMillis() - this.c < 5000) {
            return;
        }
        this.c = System.currentTimeMillis();
        C1EWD.LIZJ(4, "AvatarPreviewView", "checkLiveAlive");
        Room room = this.h;
        if (room != null) {
            LiveStatusInfo liveStatusInfo2 = room.liveStatusInfo;
            if (liveStatusInfo2 == null || liveStatusInfo2.getLiveStatus() != 2 ? (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null : (liveStatusInfo = room.liveStatusInfo) == null || (liveUser = liveStatusInfo.getLiveUser()) == null || (idStr = liveUser.getIdStr()) == null) {
                idStr = "0";
            }
            LiveStateApi liveStateApiLJI = getLiveStateManager().LJI();
            String requestId = room.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            liveStateApiLJI.checkUserLiveStatus(idStr, "209", "0", "0", requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.avatarpreview.AvatarPreviewView$checkLiveAlive$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS104S1200000_22(room, this, idStr, 4), 130), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(179), 130));
        }
    }

    public final void LJFF() {
        C0ZTS c0zts;
        Integer first;
        Integer second;
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> videoSize;
        C1EWD.LIZJ(4, "AvatarPreviewView", "unbind");
        if (C904430ZTi.LIZIZ() && (c0zts = this.p) != null && c0zts.LIZLLL) {
            if (!this.f) {
                this.f = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("resetVideoCrop: originSize: ");
                Pair<Integer, Integer> pair = this.g;
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                sb.append(first);
                sb.append(" to ");
                Pair<Integer, Integer> pair2 = this.g;
                if (pair2 != null) {
                    second = pair2.getSecond();
                } else {
                    second = null;
                }
                sb.append(second);
                C1EWD.LIZJ(3, "AvatarPreviewView", StringBuilderCache.release(sb));
                ILivePlayerClient iLivePlayerClient = this.j;
                if (iLivePlayerClient != null) {
                    iLivePlayerClient.cropSurfaceOrSurfaceHolder(0.0f, 0.0f, 1.0f, 1.0f, 0);
                }
                Pair<Integer, Integer> pair3 = this.g;
                if (pair3 != null) {
                    if (pair3.getFirst().intValue() > 0 && pair3.getSecond().intValue() > 0) {
                        ILivePlayerClient iLivePlayerClient2 = this.j;
                        if (iLivePlayerClient2 != null) {
                            iLivePlayerClient2.setVideoSize(TuplesKt.to(pair3.getFirst(), pair3.getSecond()));
                        }
                        ILivePlayerClient iLivePlayerClient3 = this.j;
                        if (iLivePlayerClient3 != null && (eventHub = iLivePlayerClient3.getEventHub()) != null && (videoSizeChanged = eventHub.getVideoSizeChanged()) != null) {
                            ILivePlayerClient iLivePlayerClient4 = this.j;
                            if (iLivePlayerClient4 != null) {
                                videoSize = iLivePlayerClient4.getVideoSize();
                            } else {
                                videoSize = null;
                            }
                            videoSizeChanged.setValue(videoSize);
                        }
                    } else {
                        C1EWD.LIZJ(4, "AvatarPreviewView", "resetVideoCrop_error: width or height <=0");
                    }
                }
            }
        } else {
            C1EWD.LIZJ(4, "AvatarPreviewView", "resetVideoCrop skip");
        }
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
        LivePlayerView livePlayerView2 = this.i;
        if (livePlayerView2 != null) {
            livePlayerView2.release();
        }
        C1EWD.LIZJ(4, "AvatarPreviewView", "stopPlay, send PAUSE");
        InterfaceC916180Zq9 interfaceC916180Zq9 = this.k;
        if (interfaceC916180Zq9 != null) {
            interfaceC916180Zq9.LJIL(AvatarPreviewState.PAUSE);
        }
        this.j = null;
        this.i = null;
        this.h = null;
        this.k = null;
        this.l = null;
        this.c = 0L;
        this.n = true;
        this.p = null;
        this.g = null;
        EventBusWrapper.unregister(this);
    }

    public final void LJ() {
        Long lValueOf;
        LifecycleOwner lifecycleOwner;
        String string;
        IRoomEventHub eventHub;
        C0ZTS c0zts;
        Integer first;
        Integer second;
        Pair<Integer, Integer> videoSize;
        Integer numValueOf;
        IRenderView renderView;
        IRenderView renderView2;
        IRoomEventHub eventHub2;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        Pair<Integer, Integer> videoSize2;
        Pair<Integer, Integer> videoSize3;
        VideoEffectInitConfigBuilder videoEffectInitConfigBuilderLIZ;
        VrEffectDownloader vrEffectDownloaderQ;
        Boolean boolValueOf;
        List<LiveCoreSDKData.Quality> qualityList;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlay, room: ");
        Room room = this.h;
        Integer numValueOf2 = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", hashCode= ");
        sb.append(hashCode());
        C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb));
        if (!this.n) {
            C1EWD.LIZJ(4, "AvatarPreviewView", "startPlay Fail: invalid room");
            return;
        }
        this.d = 0;
        this.e = 0;
        Room room2 = this.h;
        if (room2 != null) {
            String str = this.o;
            LiveRequest.Builder builder = new LiveRequest.Builder();
            String multiStreamData = room2.getMultiStreamData();
            if (multiStreamData == null) {
                multiStreamData = "";
            }
            builder.streamData(multiStreamData);
            LiveMode streamType = room2.getStreamType();
            Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
            builder.LIZJ(C0ZTC.LIZ(streamType));
            builder.LJIIIIZZ = true;
            builder.LJI = true;
            builder.LJIILJJIL = 1;
            builder.mute(true);
            if (str != null && str.length() != 0) {
                room2.init();
                StreamUrl streamUrl = room2.getStreamUrl();
                if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
                    if ((qualityList instanceof Collection) && qualityList.isEmpty()) {
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        Iterator<T> it = qualityList.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(str, ((LiveCoreSDKData.Quality) it.next()).sdkKey)) {
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        boolValueOf = Boolean.valueOf(z);
                    }
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    builder.LIZIZ(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("match resolution success : ");
                    sb2.append(str);
                    sb2.append(' ');
                    C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb2));
                } else {
                    builder.getClass();
                    builder.LIZIZ = "";
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("match resolution failed : ");
                    sb3.append(str);
                    sb3.append(' ');
                    C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb3));
                }
            }
            LiveRequest liveRequestBuild = builder.build();
            ILivePlayerClient iLivePlayerClient = this.j;
            if (iLivePlayerClient != null && !C0ZLU.LIZ.getValue().booleanValue()) {
                ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
                if (iLivePlatformPlayerService != null && (vrEffectDownloaderQ = iLivePlatformPlayerService.q()) != null) {
                    videoEffectInitConfigBuilderLIZ = vrEffectDownloaderQ.LJ(iLivePlayerClient);
                } else {
                    videoEffectInitConfigBuilderLIZ = C905460ZXh.LIZ(iLivePlayerClient);
                }
                liveRequestBuild.LJJIII = videoEffectInitConfigBuilderLIZ;
            } else if (liveRequestBuild != null) {
            }
            LivePlayerView livePlayerView = this.i;
            if (livePlayerView != null) {
                livePlayerView.start(liveRequestBuild);
            }
        }
        ILivePlayerClient iLivePlayerClient2 = this.j;
        if (iLivePlayerClient2 != null && (lifecycleOwner = iLivePlayerClient2.getLifecycleOwner()) != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("registerPlayerEvent: ");
            sb4.append(hashCode());
            sb4.append(", mLivePlayerClient=");
            ILivePlayerClient iLivePlayerClient3 = this.j;
            if (iLivePlayerClient3 != null && (videoSize3 = iLivePlayerClient3.getVideoSize()) != null) {
                string = videoSize3.toString();
            } else {
                string = null;
            }
            sb4.append(string);
            C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb4));
            ILivePlayerClient iLivePlayerClient4 = this.j;
            if (iLivePlayerClient4 != null && (eventHub = iLivePlayerClient4.getEventHub()) != null) {
                if (C904430ZTi.LIZ() && (c0zts = this.p) != null && c0zts.LJ) {
                    LIZIZ("initCrop");
                    Pair<Integer, Integer> pair = this.g;
                    if (pair != null) {
                        if (pair.getFirst().intValue() > 0 && pair.getSecond().intValue() > 0) {
                            if (this.f2667m) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("initCrop");
                                sb5.append(" send Success: enableNoCutPlay");
                                C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb5));
                                InterfaceC916180Zq9 interfaceC916180Zq9 = this.k;
                                if (interfaceC916180Zq9 != null) {
                                    interfaceC916180Zq9.LJIL(AvatarPreviewState.SUCCESS);
                                }
                            } else {
                                C0ZPO c0zpo = this.l;
                                if (c0zpo != null) {
                                    ILivePlayerClient iLivePlayerClient5 = this.j;
                                    if (iLivePlayerClient5 != null) {
                                        iLivePlayerClient5.cropSurfaceOrSurfaceHolder(c0zpo.LIZ, c0zpo.LIZIZ, c0zpo.LIZJ, c0zpo.LIZLLL, 0);
                                    }
                                    int iFloatValue = (int) (c0zpo.LIZJ * pair.getFirst().floatValue());
                                    int iFloatValue2 = (int) (c0zpo.LIZLLL * pair.getSecond().floatValue());
                                    ILivePlayerClient iLivePlayerClient6 = this.j;
                                    if (iLivePlayerClient6 != null) {
                                        iLivePlayerClient6.setVideoSize(TuplesKt.to(Integer.valueOf(iFloatValue), Integer.valueOf(iFloatValue2)));
                                    }
                                    ILivePlayerClient iLivePlayerClient7 = this.j;
                                    if (iLivePlayerClient7 != null && (eventHub2 = iLivePlayerClient7.getEventHub()) != null && (videoSizeChanged = eventHub2.getVideoSizeChanged()) != null) {
                                        ILivePlayerClient iLivePlayerClient8 = this.j;
                                        if (iLivePlayerClient8 != null) {
                                            videoSize2 = iLivePlayerClient8.getVideoSize();
                                        } else {
                                            videoSize2 = null;
                                        }
                                        videoSizeChanged.setValue(videoSize2);
                                    }
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("initCropVideoSize_done_");
                                    sb6.append("initCrop");
                                    sb6.append(", newWidth: ");
                                    sb6.append(iFloatValue);
                                    sb6.append(" , newHeight : ");
                                    sb6.append(iFloatValue2);
                                    sb6.append(" origin size: ");
                                    Pair<Integer, Integer> pair2 = this.g;
                                    if (pair2 != null) {
                                        first = pair2.getFirst();
                                    } else {
                                        first = null;
                                    }
                                    sb6.append(first);
                                    sb6.append(" to ");
                                    Pair<Integer, Integer> pair3 = this.g;
                                    if (pair3 != null) {
                                        second = pair3.getSecond();
                                    } else {
                                        second = null;
                                    }
                                    sb6.append(second);
                                    sb6.append(" video size: ");
                                    ILivePlayerClient iLivePlayerClient9 = this.j;
                                    if (iLivePlayerClient9 != null) {
                                        videoSize = iLivePlayerClient9.getVideoSize();
                                    } else {
                                        videoSize = null;
                                    }
                                    sb6.append(videoSize);
                                    sb6.append(" renderView size: ");
                                    ILivePlayerClient iLivePlayerClient10 = this.j;
                                    if (iLivePlayerClient10 != null && (renderView2 = iLivePlayerClient10.getRenderView()) != null) {
                                        numValueOf = Integer.valueOf(renderView2.getWidth());
                                    } else {
                                        numValueOf = null;
                                    }
                                    sb6.append(numValueOf);
                                    sb6.append(", ");
                                    ILivePlayerClient iLivePlayerClient11 = this.j;
                                    if (iLivePlayerClient11 != null && (renderView = iLivePlayerClient11.getRenderView()) != null) {
                                        numValueOf2 = Integer.valueOf(renderView.getHeight());
                                    }
                                    sb6.append(numValueOf2);
                                    C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb6));
                                    InterfaceC916180Zq9 interfaceC916180Zq92 = this.k;
                                    if (interfaceC916180Zq92 != null) {
                                        interfaceC916180Zq92.LJIL(AvatarPreviewState.SUCCESS);
                                    }
                                }
                            }
                        } else {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("initCrop");
                            sb7.append(" size invalid: width or height <=0");
                            C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb7));
                        }
                    }
                } else {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("initCrop");
                    sb8.append(" skip initCropVideoSize");
                    C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb8));
                }
                eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS67S0200000_6(eventHub, this, 10));
                eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 209));
                eventHub.getPlayComplete().observe(lifecycleOwner, new C284660Ayz(new ALambdaS906S0100000_22(this, 338)));
                eventHub.getPlayerMediaError().observe(lifecycleOwner, new C284660Ayz(new ALambdaS906S0100000_22(this, 339)));
                eventHub.getLiveEnd().observe(lifecycleOwner, new C284660Ayz(new ALambdaS906S0100000_22(this, 340)));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0ZTR(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(373));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2232, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o_a_res_0x7f0a65f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.avatarpreview.AvatarPreviewView", "com_ss_android_ugc_aweme_avatarpreview_AvatarPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onWatcherKickOutEvent(C0ZTU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.h;
        if (room != null && event.LIZ == room.getRoomId()) {
            LivePlayerView livePlayerView = this.i;
            if (livePlayerView != null) {
                livePlayerView.stop();
            }
            InterfaceC916180Zq9 interfaceC916180Zq9 = this.k;
            if (interfaceC916180Zq9 != null) {
                interfaceC916180Zq9.LJIL(AvatarPreviewState.BLOCKED);
            }
            C1EWD.LIZJ(4, "AvatarPreviewView", "send BLOCKED");
        }
    }

    public final void LIZIZ(String str) {
        Pair<Integer, Integer> pair;
        Integer first;
        IRoomEventHub eventHub;
        MutableLiveData<Pair<Integer, Integer>> videoSizeChanged;
        ILivePlayerClient iLivePlayerClient = this.j;
        Integer second = null;
        if (iLivePlayerClient == null || (eventHub = iLivePlayerClient.getEventHub()) == null || (videoSizeChanged = eventHub.getVideoSizeChanged()) == null || (pair = videoSizeChanged.getValue()) == null) {
            pair = new Pair<>(0, 0);
        }
        if (pair.getFirst().intValue() > 0 && pair.getSecond().intValue() > 0) {
            if (this.g == null) {
                this.g = pair;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initOriginSize_");
                sb.append(str);
                sb.append(": ");
                Pair<Integer, Integer> pair2 = this.g;
                if (pair2 != null) {
                    first = pair2.getFirst();
                } else {
                    first = null;
                }
                sb.append(first);
                sb.append(" to ");
                Pair<Integer, Integer> pair3 = this.g;
                if (pair3 != null) {
                    second = pair3.getSecond();
                }
                sb.append(second);
                sb.append(' ');
                C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("initOriginSize_");
        sb2.append(str);
        sb2.append(": size invalid: width or height <=0");
        C1EWD.LIZJ(5, "AvatarPreviewView", StringBuilderCache.release(sb2));
    }

    public final void LIZJ(String str, Pair<Integer, Integer> pair) {
        Integer first;
        Integer second;
        Integer first2;
        Integer second2;
        Integer numValueOf;
        Integer numValueOf2;
        Pair<Integer, Integer> videoSize;
        Integer numValueOf3;
        IRenderView renderView;
        IRenderView renderView2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", origin size: ");
        Pair<Integer, Integer> pair2 = this.g;
        Integer numValueOf4 = null;
        if (pair2 != null) {
            first = pair2.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(" to ");
        Pair<Integer, Integer> pair3 = this.g;
        if (pair3 != null) {
            second = pair3.getSecond();
        } else {
            second = null;
        }
        sb.append(second);
        sb.append(" callback size: ");
        if (pair != null) {
            first2 = pair.getFirst();
        } else {
            first2 = null;
        }
        sb.append(first2);
        sb.append(" to ");
        if (pair != null) {
            second2 = pair.getSecond();
        } else {
            second2 = null;
        }
        sb.append(second2);
        sb.append(" container size: ");
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null) {
            numValueOf = Integer.valueOf(livePlayerView.getWidth());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" to ");
        LivePlayerView livePlayerView2 = this.i;
        if (livePlayerView2 != null) {
            numValueOf2 = Integer.valueOf(livePlayerView2.getHeight());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(" video size: ");
        ILivePlayerClient iLivePlayerClient = this.j;
        if (iLivePlayerClient != null) {
            videoSize = iLivePlayerClient.getVideoSize();
        } else {
            videoSize = null;
        }
        sb.append(videoSize);
        sb.append(" renderView size: ");
        ILivePlayerClient iLivePlayerClient2 = this.j;
        if (iLivePlayerClient2 != null && (renderView2 = iLivePlayerClient2.getRenderView()) != null) {
            numValueOf3 = Integer.valueOf(renderView2.getWidth());
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append(" to ");
        ILivePlayerClient iLivePlayerClient3 = this.j;
        if (iLivePlayerClient3 != null && (renderView = iLivePlayerClient3.getRenderView()) != null) {
            numValueOf4 = Integer.valueOf(renderView.getHeight());
        }
        sb.append(numValueOf4);
        sb.append("hashCode= ");
        sb.append(hashCode());
        sb.append('}');
        C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb));
    }

    public final void LIZ(Room room, C0ZTS avatarConfig, InterfaceC916180Zq9 interfaceC916180Zq9) {
        Long lValueOf;
        boolean z;
        String string;
        boolean z2;
        boolean z3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(avatarConfig, "avatarConfig");
        LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind, roomId: ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", avatarConfig: ");
        sb.append(avatarConfig.LIZIZ);
        C1EWD.LIZJ(4, "AvatarPreviewView", StringBuilderCache.release(sb));
        if (room == null) {
            return;
        }
        this.o = avatarConfig.LIZIZ;
        this.h = room;
        if (room.getStreamUrl() != null && room.getId() > 0) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.l = avatarConfig.LIZ;
        this.k = interfaceC916180Zq9;
        this.f2667m = avatarConfig.LIZJ;
        this.p = avatarConfig;
        this.f = false;
        LivePlayerView livePlayerView = this.i;
        if (livePlayerView != null) {
            livePlayerView.setVisibility(8);
            ViewParent parent = livePlayerView.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, livePlayerView);
            }
        }
        C0ZP5 c0zp5 = q;
        Room room2 = this.h;
        if (room2 == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "";
        }
        C0ZTS c0zts = this.p;
        if (c0zts != null) {
            z2 = c0zts.LIZLLL;
            z3 = c0zts.LJ;
        } else {
            z2 = false;
            z3 = false;
        }
        C903750ZQs c903750ZQs = new C903750ZQs(c0zp5, string, null, z2, z3, false, null, false, 2004);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LivePlayerView livePlayerView2 = new LivePlayerView(context, c903750ZQs);
        this.i = livePlayerView2;
        this.j = livePlayerView2.getClient();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        LivePlayerView livePlayerView3 = this.i;
        if (livePlayerView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView3, layoutParams);
        }
        LivePlayerView livePlayerView4 = this.i;
        if (livePlayerView4 != null) {
            livePlayerView4.setVisibility(0);
        }
        LivePlayerView livePlayerView5 = this.i;
        if (livePlayerView5 != null) {
            livePlayerView5.setScaleType(2);
        }
        FrameLayout frameLayout = this.a;
        if (frameLayout.indexOfChild(this.i) < 0) {
            LivePlayerView livePlayerView6 = this.i;
            if (livePlayerView6 != null) {
                livePlayerView6.setVisibility(8);
                ViewParent parent2 = livePlayerView6.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, livePlayerView6);
                }
            }
            LivePlayerView livePlayerView7 = this.i;
            if (livePlayerView7 != null) {
                livePlayerView7.setVisibility(0);
            }
            frameLayout.addView(this.i);
        }
        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.width = -1;
            marginLayoutParams.height = -1;
            marginLayoutParams.topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
        }
        EventBusWrapper.register(this);
    }
}
