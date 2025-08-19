package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.player.ECVideoPlayState;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateListener;
import com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.floatwidget.replay.AnchorV4PlaybackArea;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.head.AnchorV4HeadVH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VH;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0CpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329670CpO extends RecyclerView.OnScrollListener {
    public static final /* synthetic */ int n = 0;
    public final AnchorV4VM a;
    public RecyclerView b;
    public InterfaceC327380Clh c;
    public InterfaceC325790Cj8 d;
    public InterfaceC329780CpZ e;
    public boolean f;
    public int[] g;
    public InterfaceC329720CpT h;
    public C329680CpP i;
    public boolean j;
    public boolean k;
    public final TransmitHandler l;

    /* renamed from: m, reason: collision with root package name */
    public final C329700CpR f1471m;

    public final boolean LLJJJIL() {
        AbstractC329930Cpo abstractC329930CpoLIZ;
        AbstractC329930Cpo abstractC329930Cpo;
        C329710CpS c329710CpS;
        C329840Cpf c329840Cpf;
        InterfaceC329720CpT interfaceC329720CpT = this.h;
        if (interfaceC329720CpT != null && (abstractC329930CpoLIZ = interfaceC329720CpT.LIZ()) != null) {
            C329680CpP c329680CpP = this.i;
            if (c329680CpP != null && (c329710CpS = c329680CpP.LIZIZ) != null && (c329840Cpf = c329710CpS.LIZLLL) != null) {
                abstractC329930Cpo = c329840Cpf.LJI;
            } else {
                abstractC329930Cpo = null;
            }
            return Intrinsics.areEqual(abstractC329930CpoLIZ, abstractC329930Cpo);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0CpR, com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateListener] */
    public C329670CpO(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.f = true;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HeadScrollStateManager_<init>_handler");
        this.l = transmitHandler;
        ?? r2 = new IVideoPlayStateUpdateListener() { // from class: X.0CpR
            @Override // com.bytedance.android.ec.host.api.player.IVideoPlayStateUpdateListener
            public final void onUpdate(ECVideoPlayState playState) {
                C329630CpK videoModel;
                C329630CpK videoModel2;
                Intrinsics.checkNotNullParameter(playState, "playState");
                InterfaceC329720CpT interfaceC329720CpT = this.LIZ.h;
                if (interfaceC329720CpT != null && interfaceC329720CpT.LIZLLL()) {
                    String videoId = playState.getVideoId();
                    InterfaceC329720CpT interfaceC329720CpT2 = this.LIZ.h;
                    String strLIZLLL = null;
                    if (interfaceC329720CpT2 != null && (videoModel2 = interfaceC329720CpT2.getVideoModel()) != null) {
                        strLIZLLL = videoModel2.LIZLLL(true);
                    }
                    boolean zAreEqual = Intrinsics.areEqual(videoId, strLIZLLL);
                    InterfaceC329720CpT interfaceC329720CpT3 = this.LIZ.h;
                    if (interfaceC329720CpT3 != null && (videoModel = interfaceC329720CpT3.getVideoModel()) != null) {
                        if (Long.valueOf(videoModel.LIZ()).longValue() > 0) {
                            float progressMs = playState.getProgressMs() / r7.longValue();
                            C329670CpO c329670CpO = this.LIZ;
                            if (c329670CpO.f) {
                                if (zAreEqual) {
                                    InterfaceC329720CpT interfaceC329720CpT4 = c329670CpO.h;
                                    if (interfaceC329720CpT4 != null) {
                                        interfaceC329720CpT4.seek(progressMs, playState.isPlaying());
                                    }
                                } else {
                                    InterfaceC329720CpT interfaceC329720CpT5 = c329670CpO.h;
                                    if (interfaceC329720CpT5 != null) {
                                        interfaceC329720CpT5.seek(0.0f, false);
                                    }
                                }
                            } else if (playState.isPlaying() && zAreEqual) {
                                if (this.LIZ.LLJJJIL()) {
                                    C329680CpP c329680CpP = this.LIZ.i;
                                    if (c329680CpP != null && Intrinsics.areEqual(c329680CpP, c329680CpP.LIZJ.LIZJ)) {
                                        c329680CpP.LIZ.LJI(progressMs);
                                    }
                                } else {
                                    C329680CpP c329680CpP2 = this.LIZ.i;
                                    if (c329680CpP2 != null) {
                                        c329680CpP2.LIZIZ(true);
                                    }
                                    this.LIZ.LLJJIJIL(Float.valueOf(progressMs), true);
                                }
                            } else {
                                C329680CpP c329680CpP3 = this.LIZ.i;
                                if (c329680CpP3 != null) {
                                    c329680CpP3.LIZIZ(true);
                                }
                            }
                            this.LIZ.LLJJL(Boolean.valueOf(playState.isPlaying()));
                        }
                    }
                }
            }
        };
        this.f1471m = r2;
        IVideoPlayStateUpdateService iVideoPlayStateUpdateService = (IVideoPlayStateUpdateService) ECSdk.INSTANCE.getService(IVideoPlayStateUpdateService.class);
        if (iVideoPlayStateUpdateService != 0) {
            iVideoPlayStateUpdateService.addListener(r2);
        }
    }

    public final void LLJJJJ(boolean z) {
        String str;
        Map<String, Object> mapLJ;
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.a;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC329720CpT interfaceC329720CpT = this.h;
            if (interfaceC329720CpT != null && (mapLJ = interfaceC329720CpT.LJ()) != null) {
                linkedHashMap.putAll(mapLJ);
            }
            if (z) {
                str = "close";
            } else {
                str = "blank";
            }
            linkedHashMap.put("click_type", str);
            anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
            anchorV4TrackerImplLIZIZ.LIZ("main_video_window_click", true, "", false, null);
        }
    }

    public final void LLJJL(Boolean bool) {
        AbstractC329930Cpo abstractC329930CpoLIZ;
        IECVideoPlayer iECVideoPlayer;
        if (bool != null) {
            if (bool.booleanValue()) {
                return;
            }
        } else {
            InterfaceC329720CpT interfaceC329720CpT = this.h;
            if (interfaceC329720CpT != null && (abstractC329930CpoLIZ = interfaceC329720CpT.LIZ()) != null && (iECVideoPlayer = abstractC329930CpoLIZ.LIZ) != null && iECVideoPlayer.isPlaying()) {
                return;
            }
        }
        C329680CpP c329680CpP = this.a.x2.LIZJ;
        if (c329680CpP != null) {
            AVScene aVScene = c329680CpP.LIZIZ.LIZLLL.LIZLLL;
            if (aVScene == AVScene.CONTENT_PD_LIVE_REPLAY_WINDOW || aVScene == AVScene.CONTENT_PRODUCT_DETAIL_FLOAT_WINDOW) {
                c329680CpP.LIZ.resume();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJJJIL(java.lang.Boolean r6) {
        /*
            r5 = this;
            X.0CpT r0 = r5.h
            r4 = 1
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.LIZLLL()
            if (r0 != r4) goto Ld
            return
        Ld:
            X.0CpP r0 = r5.i
            r3 = 0
            if (r0 == 0) goto L3d
            X.0CpT r0 = r5.h
            if (r0 == 0) goto L57
            X.0Cpo r2 = r0.LIZ()
            if (r2 == 0) goto L57
            boolean r0 = r5.LLJJJIL()
            if (r0 == 0) goto L4c
            if (r6 == 0) goto L41
            boolean r0 = r6.booleanValue()
            if (r0 == 0) goto L57
        L2a:
            X.0CpP r1 = r5.i
            if (r1 == 0) goto L3d
            X.0CpM r0 = r1.LIZJ
            X.0CpP r0 = r0.LIZJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3d
            X.0CpU r0 = r1.LIZ
            r0.LJIIIIZZ(r2)
        L3d:
            r5.LLJJL(r3)
            return
        L41:
            X.0CpT r0 = r5.h
            if (r0 == 0) goto L57
            boolean r0 = r0.isPlaying()
            if (r0 != r4) goto L57
            goto L2a
        L4c:
            X.0CpP r0 = r5.i
            if (r0 == 0) goto L53
            r0.LIZIZ(r4)
        L53:
            r5.LLJJIJIL(r3, r1)
            goto L3d
        L57:
            X.0CpP r0 = r5.i
            if (r0 == 0) goto L3d
            r0.LIZIZ(r4)
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C329670CpO.LLJJJJJIL(java.lang.Boolean):void");
    }

    public final void LLJJIJIL(Float f, boolean z) {
        InterfaceC329720CpT interfaceC329720CpT;
        C329630CpK videoModel;
        AbstractC329930Cpo abstractC329930CpoLIZ;
        C329790Cpa c329790Cpa;
        boolean zBooleanValue;
        Map<String, Object> mapLJ;
        InterfaceC329720CpT interfaceC329720CpT2 = this.h;
        if (((interfaceC329720CpT2 != null && interfaceC329720CpT2.isPlaying()) || z) && (interfaceC329720CpT = this.h) != null) {
            int i = C322530Cds.LIZ;
            if (((i == 1 || i == 3) && interfaceC329720CpT.LIZLLL()) || ((i == 1 || i == 2) && !interfaceC329720CpT.LIZLLL())) {
                InterfaceC329720CpT interfaceC329720CpT3 = this.h;
                C329710CpS c329710CpS = null;
                Boolean boolValueOf = null;
                if (interfaceC329720CpT3 != null) {
                    videoModel = interfaceC329720CpT3.getVideoModel();
                } else {
                    videoModel = null;
                }
                InterfaceC329720CpT interfaceC329720CpT4 = this.h;
                if (interfaceC329720CpT4 != null) {
                    abstractC329930CpoLIZ = interfaceC329720CpT4.LIZ();
                } else {
                    abstractC329930CpoLIZ = null;
                }
                if (videoModel != null && abstractC329930CpoLIZ != null) {
                    C329650CpM c329650CpM = this.a.x2;
                    InterfaceC329750CpW interfaceC329750CpW = new InterfaceC329750CpW() { // from class: X.0CpQ
                        @Override // X.InterfaceC329750CpW
                        public final void LIZ() {
                            C329680CpP c329680CpP;
                            InterfaceC329720CpT interfaceC329720CpT5 = this.LIZIZ.h;
                            if (interfaceC329720CpT5 != null && interfaceC329720CpT5.LIZLLL()) {
                                C329680CpP c329680CpP2 = this.LIZIZ.i;
                                if (c329680CpP2 != null) {
                                    c329680CpP2.LIZLLL();
                                }
                            } else {
                                InterfaceC329720CpT interfaceC329720CpT6 = this.LIZIZ.h;
                                if (interfaceC329720CpT6 != null && interfaceC329720CpT6.LIZJ() && (c329680CpP = this.LIZIZ.i) != null) {
                                    c329680CpP.LJ();
                                }
                            }
                            InterfaceC329720CpT interfaceC329720CpT7 = this.LIZIZ.h;
                            if (interfaceC329720CpT7 != null) {
                                interfaceC329720CpT7.LIZIZ();
                            }
                            this.LIZIZ.LLJJJJ(false);
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void onShow() {
                            boolean z2;
                            AnchorV4PlaybackArea anchorV4PlaybackAreaLJIIIIZZ;
                            InterfaceC329810Cpc interfaceC329810CpcLJFF;
                            InterfaceC327380Clh interfaceC327380Clh;
                            AnchorV4PlaybackArea anchorV4PlaybackAreaLJIIIIZZ2;
                            C329670CpO c329670CpO = this.LIZIZ;
                            InterfaceC327380Clh interfaceC327380Clh2 = c329670CpO.c;
                            InterfaceC329810Cpc interfaceC329810CpcLJFF2 = null;
                            if (interfaceC327380Clh2 != null) {
                                interfaceC329810CpcLJFF2 = interfaceC327380Clh2.LJFF();
                            }
                            boolean z3 = true;
                            if (interfaceC329810CpcLJFF2 != null || ((interfaceC327380Clh = c329670CpO.c) != null && (anchorV4PlaybackAreaLJIIIIZZ2 = interfaceC327380Clh.LJIIIIZZ()) != null && anchorV4PlaybackAreaLJIIIIZZ2.getVisibility() == 0)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c329670CpO.j = z2;
                            C329670CpO c329670CpO2 = this.LIZIZ;
                            InterfaceC329780CpZ interfaceC329780CpZ = c329670CpO2.e;
                            if (interfaceC329780CpZ == null || !interfaceC329780CpZ.isShow()) {
                                z3 = false;
                            }
                            c329670CpO2.k = z3;
                            C329670CpO c329670CpO3 = this.LIZIZ;
                            InterfaceC327380Clh interfaceC327380Clh3 = c329670CpO3.c;
                            if (interfaceC327380Clh3 != null && interfaceC327380Clh3.LJFF() != null) {
                                InterfaceC327380Clh interfaceC327380Clh4 = c329670CpO3.c;
                                if (interfaceC327380Clh4 != null && (interfaceC329810CpcLJFF = interfaceC327380Clh4.LJFF()) != null) {
                                    interfaceC329810CpcLJFF.detach();
                                }
                            } else {
                                InterfaceC327380Clh interfaceC327380Clh5 = c329670CpO3.c;
                                if (interfaceC327380Clh5 != null && (anchorV4PlaybackAreaLJIIIIZZ = interfaceC327380Clh5.LJIIIIZZ()) != null) {
                                    anchorV4PlaybackAreaLJIIIIZZ.setVisibility(8);
                                }
                            }
                            InterfaceC329780CpZ interfaceC329780CpZ2 = c329670CpO3.e;
                            if (interfaceC329780CpZ2 != null) {
                                interfaceC329780CpZ2.updateVisibility(false);
                            }
                            final C329670CpO c329670CpO4 = this.LIZIZ;
                            c329670CpO4.l.post(new Runnable() { // from class: X.0CfD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Map<String, Object> mapLJ2;
                                    C329670CpO c329670CpO5 = c329670CpO4;
                                    c329670CpO5.getClass();
                                    C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                                    AnchorV4VM anchorV4VM = c329670CpO5.a;
                                    c326810Ckm.getClass();
                                    AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                                    if (anchorV4TrackerImplLIZIZ != null) {
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        InterfaceC329720CpT interfaceC329720CpT5 = c329670CpO5.h;
                                        if (interfaceC329720CpT5 != null && (mapLJ2 = interfaceC329720CpT5.LJ()) != null) {
                                            linkedHashMap.putAll(mapLJ2);
                                        }
                                        anchorV4TrackerImplLIZIZ.LIZLLL = linkedHashMap;
                                        anchorV4TrackerImplLIZIZ.LIZ("main_video_window_show", true, "", false, null);
                                    }
                                }
                            });
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void LIZIZ(C329710CpS other) {
                            Intrinsics.checkNotNullParameter(other, "other");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void LIZJ(C329880Cpj floatVideo) {
                            Intrinsics.checkNotNullParameter(floatVideo, "floatVideo");
                        }

                        @Override // X.InterfaceC329750CpW
                        public final void onClose(boolean z2) {
                            InterfaceC329780CpZ interfaceC329780CpZ;
                            InterfaceC329810Cpc interfaceC329810CpcLJFF;
                            AnchorV4PlaybackArea anchorV4PlaybackAreaLJIIIIZZ;
                            InterfaceC329810Cpc interfaceC329810CpcLJFF2;
                            if (z2) {
                                this.LIZIZ.LLJJJJ(true);
                            }
                            C329670CpO c329670CpO = this.LIZIZ;
                            if (c329670CpO.j) {
                                InterfaceC327380Clh interfaceC327380Clh = c329670CpO.c;
                                if (interfaceC327380Clh != null) {
                                    interfaceC329810CpcLJFF = interfaceC327380Clh.LJFF();
                                } else {
                                    interfaceC329810CpcLJFF = null;
                                }
                                boolean z3 = false;
                                if (interfaceC329810CpcLJFF != null) {
                                    InterfaceC327380Clh interfaceC327380Clh2 = c329670CpO.c;
                                    if (interfaceC327380Clh2 != null && (interfaceC329810CpcLJFF2 = interfaceC327380Clh2.LJFF()) != null) {
                                        InterfaceC329720CpT interfaceC329720CpT5 = c329670CpO.h;
                                        if (interfaceC329720CpT5 != null && interfaceC329720CpT5.isPlaying()) {
                                            z3 = true;
                                        }
                                        interfaceC329810CpcLJFF2.LIZ(!z3);
                                    }
                                } else {
                                    InterfaceC327380Clh interfaceC327380Clh3 = c329670CpO.c;
                                    if (interfaceC327380Clh3 != null && (anchorV4PlaybackAreaLJIIIIZZ = interfaceC327380Clh3.LJIIIIZZ()) != null) {
                                        anchorV4PlaybackAreaLJIIIIZZ.setVisibility(0);
                                    }
                                }
                            }
                            if (c329670CpO.k && (interfaceC329780CpZ = c329670CpO.e) != null) {
                                interfaceC329780CpZ.updateVisibility(true);
                            }
                            this.LIZIZ.i = null;
                        }
                    };
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC329720CpT interfaceC329720CpT5 = this.h;
                    if (interfaceC329720CpT5 != null && (mapLJ = interfaceC329720CpT5.LJ()) != null) {
                        linkedHashMap.putAll(mapLJ);
                    }
                    c329650CpM.getClass();
                    ViewGroup viewGroup = c329650CpM.LIZLLL;
                    if (viewGroup != null) {
                        AnchorV4VM anchorV4VM = c329650CpM.LIZ;
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C329320Cop c329320Cop = c329650CpM.LIZIZ;
                        Boolean bool = Boolean.FALSE;
                        IECVideoPlayer iECVideoPlayer = abstractC329930CpoLIZ.LIZ;
                        if (iECVideoPlayer != null) {
                            boolValueOf = Boolean.valueOf(iECVideoPlayer.isMute());
                        }
                        C329840Cpf c329840Cpf = new C329840Cpf(c329320Cop, bool, boolValueOf, AVScene.CONTENT_PRODUCT_DETAIL_HEADER, videoModel, true, abstractC329930CpoLIZ, f);
                        Pair<Integer, Boolean> pair = c329650CpM.LJ.LIZIZ;
                        if (pair != null) {
                            zBooleanValue = pair.getSecond().booleanValue();
                        } else {
                            zBooleanValue = true;
                        }
                        c329710CpS = new C329710CpS(anchorV4VM, context, viewGroup, c329840Cpf, new C329850Cpg(zBooleanValue, true, null, null, false, null, BuildConfig.VERSION_CODE), interfaceC329750CpW, linkedHashMap, null);
                    }
                    C329680CpP c329680CpPLIZIZ = c329650CpM.LIZIZ(c329710CpS);
                    this.i = c329680CpPLIZIZ;
                    if (c329680CpPLIZIZ == null && (abstractC329930CpoLIZ instanceof C329790Cpa) && (c329790Cpa = (C329790Cpa) abstractC329930CpoLIZ) != null) {
                        c329790Cpa.LJII(true);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        boolean z;
        boolean zLJIILJJIL;
        C329790Cpa c329790Cpa;
        Integer numFirstOrNull;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        AbstractC329930Cpo abstractC329930CpoLIZ = null;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        } else {
            staggeredGridLayoutManager = null;
        }
        if (staggeredGridLayoutManager != null) {
            if (this.g == null) {
                this.g = new int[staggeredGridLayoutManager.getSpanCount()];
            }
            int[] iArr = this.g;
            if (iArr != null) {
                ArraysKt___ArraysJvmKt.fill$default(iArr, -1, 0, 0, 6, (Object) null);
            }
            staggeredGridLayoutManager.findFirstVisibleItemPositions(this.g);
            int[] iArr2 = this.g;
            if (iArr2 != null && (numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(iArr2)) != null) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(numFirstOrNull.intValue());
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    zBooleanValue = Boolean.valueOf((viewHolderFindViewHolderForAdapterPosition instanceof AnchorV4HeadVH) | (viewHolderFindViewHolderForAdapterPosition instanceof AnchorV4HeadV2VH)).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                booleanRef.element = zBooleanValue;
            }
        }
        boolean z2 = booleanRef.element;
        if (this.f != z2) {
            this.f = z2;
            InterfaceC328280Cn9 interfaceC328280Cn9 = this.a.L1;
            if (interfaceC328280Cn9 != null) {
                interfaceC328280Cn9.LIZ(z2);
            }
            if (this.f) {
                C329680CpP c329680CpP = this.i;
                if (c329680CpP != null) {
                    c329680CpP.LIZIZ(false);
                    return;
                }
                return;
            }
            int i3 = C322530Cds.LIZ;
            if (i3 == 1 || i3 == 2 || i3 == 1 || i3 == 3) {
                if (this.a.x2.LIZJ != null) {
                    z = true;
                } else {
                    z = false;
                }
                InterfaceC325790Cj8 interfaceC325790Cj8 = this.d;
                if (interfaceC325790Cj8 != null) {
                    zLJIILJJIL = interfaceC325790Cj8.LJIILJJIL();
                } else {
                    zLJIILJJIL = false;
                }
                Map<String, Boolean> map = C329320Cop.LJIILJJIL;
                if (!C329330Coq.LIZIZ() && !z && !zLJIILJJIL) {
                    LLJJIJIL(null, false);
                }
            }
            if (this.i != null) {
                return;
            }
            InterfaceC329720CpT interfaceC329720CpT = this.h;
            if (interfaceC329720CpT != null) {
                abstractC329930CpoLIZ = interfaceC329720CpT.LIZ();
            }
            if (!(abstractC329930CpoLIZ instanceof C329790Cpa) || (c329790Cpa = (C329790Cpa) abstractC329930CpoLIZ) == null) {
                return;
            }
            c329790Cpa.LJII(false);
        }
    }

    public final void LLJJJJLIIL(RecyclerView recyclerView, InterfaceC327380Clh interfaceC327380Clh, InterfaceC325790Cj8 interfaceC325790Cj8, InterfaceC329780CpZ interfaceC329780CpZ) {
        if (this.b == null && recyclerView != null) {
            this.b = recyclerView;
            this.c = interfaceC327380Clh;
            this.d = interfaceC325790Cj8;
            this.e = interfaceC329780CpZ;
            recyclerView.addOnScrollListener(this);
        }
    }
}
