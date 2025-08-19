package com.bytedance.android.live.soloktv.activity;

import X.AbstractC659900Pnl;
import X.C071K;
import X.C071L;
import X.C0C07;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1606010rmm;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C183P;
import X.C307640Bux;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653490PdQ;
import X.C653560PdX;
import X.C653580PdZ;
import X.C653880Pe3;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C659790Pna;
import X.C659810Pnc;
import X.C659830Pne;
import X.C659870Pni;
import X.C659930Pno;
import X.C659950Pnq;
import X.C660000Pnv;
import X.C660040Pnz;
import X.C660050Po0;
import X.C660160PoB;
import X.C660170PoC;
import X.C660770PpA;
import X.C694720R6t;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC660060Po1;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS52S0100000_15;
import Y.AConsumerS102S0100000_15;
import Y.AOSubscribeS766S0100000_15;
import Y.AObjectS153S0100000_15;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.soloktv.BaseSoloKtvActivity;
import com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.live.soloktv.timeline.resource.midi.v2.MidiViewResourceV2;
import com.bytedance.android.live.soloktv.view.MvControlTabWrapper;
import com.bytedance.android.live.soloktv.view.SoloKtvTemplatePreviewView;
import com.bytedance.android.live.soloktv.view.SoloKtvTopBar;
import com.bytedance.android.live.soloktv.viewmodel.SoloKtvEditViewModel;
import com.bytedance.android.live.soloktv.viewmodel.SoloTemplateViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import com.ss.bytedance.ies.videoclip.api.timeline.ITimeLine;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS11S1210000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SoloKtvTemplateActivity extends BaseSoloKtvActivity implements InterfaceC660060Po1 {
    public static Bitmap q;
    public boolean c;
    public View d;
    public ObjectAnimator e;
    public C659950Pnq f;
    public boolean g;
    public ViewPager2 h;
    public SoloTemplateViewModel i;
    public SoloKtvEditViewModel j;
    public C659870Pni k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public int f6181m;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 204));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 203));
    public int p;

    @Override // X.InterfaceC660060Po1
    public final void LLLLZI() {
        SoloKtvEditViewModel soloKtvEditViewModel = this.j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        soloKtvEditViewModel.Yk1(C659830Pne.LIZ);
    }

    public final int X3() {
        SoloKtvEditViewModel soloKtvEditViewModel = this.j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        C660160PoB value = soloKtvEditViewModel.a.getValue();
        if (value != null) {
            return value.LIZIZ;
        }
        return 50;
    }

    public final int Y3() {
        SoloKtvEditViewModel soloKtvEditViewModel = this.j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        C660160PoB value = soloKtvEditViewModel.a.getValue();
        if (value != null) {
            return value.LIZJ;
        }
        return 0;
    }

    public final int Z3() {
        SoloKtvEditViewModel soloKtvEditViewModel = this.j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        C660160PoB value = soloKtvEditViewModel.a.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return 50;
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        this.l = Long.valueOf(System.currentTimeMillis());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        MusicPanel value;
        super.onBackPressed();
        a4("back");
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        C652710PcA.LJJIL(value, "edit");
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sol.act.SoloKtvTemplateActivity", "com_bytedance_android_live_soloktv_activity_SoloKtvTemplateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.sol.act.SoloKtvTemplateActivity", "com_bytedance_android_live_soloktv_activity_SoloKtvTemplateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        View childAt;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C659930Pno c659930Pno;
        final SoloKtvTemplatePreviewView soloKtvTemplatePreviewView;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        C659870Pni c659870Pni = this.k;
        SoloKtvEditViewModel soloKtvEditViewModel = null;
        if (c659870Pni != null) {
            ViewPager2 viewPager2 = this.h;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                viewPager2 = null;
            }
            if (viewPager2 != null) {
                childAt = viewPager2.getChildAt(0);
            } else {
                childAt = null;
            }
            if (childAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) childAt;
            } else {
                recyclerView = null;
            }
            int i = c659870Pni.d;
            if (i >= 0) {
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C659930Pno) && (c659930Pno = (C659930Pno) viewHolderFindViewHolderForAdapterPosition) != null && (soloKtvTemplatePreviewView = c659930Pno.a) != null) {
                    if (soloKtvTemplatePreviewView.f) {
                        SoloKtvTimelineManager soloKtvTimelineManager = soloKtvTemplatePreviewView.s;
                        if (soloKtvTimelineManager != null) {
                            soloKtvTimelineManager.LJII();
                        }
                        soloKtvTemplatePreviewView.f = false;
                    } else {
                        SoloKtvTimelineManager soloKtvTimelineManager2 = soloKtvTemplatePreviewView.s;
                        if (soloKtvTimelineManager2 != null) {
                            soloKtvTimelineManager2.LJII();
                        }
                        TimonTransmit.android_view_View_postDelayed(soloKtvTemplatePreviewView, new Runnable() { // from class: X.0Pnw
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IPlayer iPlayer;
                                SoloKtvTimelineManager soloKtvTimelineManager3 = soloKtvTemplatePreviewView.s;
                                if (soloKtvTimelineManager3 != null && (iPlayer = soloKtvTimelineManager3.LJIIIZ) != null) {
                                    iPlayer.pause();
                                }
                            }
                        }, 10L);
                    }
                }
            }
        }
        if (this.g) {
            SoloKtvEditViewModel soloKtvEditViewModel2 = this.j;
            if (soloKtvEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            } else {
                soloKtvEditViewModel = soloKtvEditViewModel2;
            }
            soloKtvEditViewModel.Yk1(C660050Po0.LIZ);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        View childAt;
        RecyclerView recyclerView;
        C659930Pno c659930Pno;
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView;
        ObjectAnimator objectAnimator;
        super.onDestroy();
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.e) != null) {
            objectAnimator.cancel();
        }
        if (!this.c) {
            CompositeDisposable compositeDisposable = ((AbstractC659900Pnl) this.n.getValue()).LJ;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            CompositeDisposable compositeDisposable2 = ((AbstractC659900Pnl) this.o.getValue()).LJ;
            if (compositeDisposable2 != null) {
                compositeDisposable2.dispose();
            }
            SoloKtvEditViewModel soloKtvEditViewModel = this.j;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (soloKtvEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                soloKtvEditViewModel = null;
            }
            soloKtvEditViewModel.Yk1(C659810Pnc.LIZ);
            C659870Pni c659870Pni = this.k;
            if (c659870Pni != null) {
                ViewPager2 viewPager2 = this.h;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                    childAt = null;
                } else {
                    childAt = viewPager2.getChildAt(0);
                }
                if (childAt instanceof RecyclerView) {
                    recyclerView = (RecyclerView) childAt;
                } else {
                    recyclerView = null;
                }
                int i = c659870Pni.d;
                if (i >= 0) {
                    if (recyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                    }
                    if ((viewHolderFindViewHolderForAdapterPosition instanceof C659930Pno) && (c659930Pno = (C659930Pno) viewHolderFindViewHolderForAdapterPosition) != null && (soloKtvTemplatePreviewView = c659930Pno.a) != null) {
                        SoloKtvTimelineManager soloKtvTimelineManager = soloKtvTemplatePreviewView.s;
                        if (soloKtvTimelineManager != null) {
                            MidiViewResourceV2 midiViewResourceV2 = soloKtvTimelineManager.LJIIJ;
                            if (midiViewResourceV2 != null) {
                                midiViewResourceV2.LIZJ();
                            }
                            IPlayer iPlayer = soloKtvTimelineManager.LJIIIZ;
                            if (iPlayer != null) {
                                iPlayer.stop();
                            }
                        }
                        SoloKtvTimelineManager soloKtvTimelineManager2 = soloKtvTemplatePreviewView.s;
                        if (soloKtvTimelineManager2 != null) {
                            soloKtvTimelineManager2.LJIL = true;
                            ITimeLine iTimeLine = soloKtvTimelineManager2.LJIIIIZZ;
                            if (iTimeLine != null) {
                                iTimeLine.release();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        IPlayer iPlayer;
        View childAt;
        RecyclerView recyclerView;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        C659930Pno c659930Pno;
        SoloKtvTemplatePreviewView soloKtvTemplatePreviewView;
        SoloKtvTimelineManager soloKtvTimelineManager;
        IPlayer iPlayer2;
        IPlayer iPlayer3;
        super.onPause();
        C659870Pni c659870Pni = this.k;
        boolean z = false;
        SoloKtvEditViewModel soloKtvEditViewModel = null;
        if (c659870Pni != null) {
            ViewPager2 viewPager2 = this.h;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                childAt = null;
            } else {
                childAt = viewPager2.getChildAt(0);
            }
            if (childAt instanceof RecyclerView) {
                recyclerView = (RecyclerView) childAt;
            } else {
                recyclerView = null;
            }
            int i = c659870Pni.d;
            if (i >= 0) {
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C659930Pno) && (c659930Pno = (C659930Pno) viewHolderFindViewHolderForAdapterPosition) != null && (soloKtvTemplatePreviewView = c659930Pno.a) != null && (soloKtvTimelineManager = soloKtvTemplatePreviewView.s) != null && (iPlayer2 = soloKtvTimelineManager.LJIIIZ) != null && iPlayer2.isPlaying()) {
                    SoloKtvTimelineManager soloKtvTimelineManager2 = soloKtvTemplatePreviewView.s;
                    if (soloKtvTimelineManager2 != null && (iPlayer3 = soloKtvTimelineManager2.LJIIIZ) != null) {
                        iPlayer3.pause();
                    }
                    soloKtvTemplatePreviewView.f = true;
                }
            }
        }
        SoloKtvEditViewModel soloKtvEditViewModel2 = this.j;
        if (soloKtvEditViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel2 = null;
        }
        SoloKtvTimelineManager soloKtvTimelineManager3 = soloKtvEditViewModel2.b;
        if (soloKtvTimelineManager3 != null && (iPlayer = soloKtvTimelineManager3.LJIIIZ) != null && iPlayer.isPlaying()) {
            z = true;
        }
        this.g = z;
        if (z) {
            this.g = true;
            SoloKtvEditViewModel soloKtvEditViewModel3 = this.j;
            if (soloKtvEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            } else {
                soloKtvEditViewModel = soloKtvEditViewModel3;
            }
            soloKtvEditViewModel.Yk1(C660040Pnz.LIZ);
        }
    }

    @Override // X.InterfaceC660060Po1
    public final void V(float f) {
        SoloKtvEditViewModel soloKtvEditViewModel = this.j;
        if (soloKtvEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
            soloKtvEditViewModel = null;
        }
        soloKtvEditViewModel.Yk1(new C659790Pna(f));
    }

    public final void backArrowClick(View view) {
        MusicPanel value;
        finish();
        C653580PdZ.G.getClass();
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        C652710PcA.LJJIL(value, "edit");
    }

    public final void a4(String str) {
        MusicPanel value;
        String fromRequestType;
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ();
        Long l = this.l;
        if (l != null) {
            HashMap extraParam = MapsKt__MapsKt.hashMapOf(TuplesKt.to("mv_type", C652710PcA.LJJIII()), TuplesKt.to("mv_id", C652710PcA.LJJIIZ()), TuplesKt.to("template_type", C652710PcA.LJJIIJZLJL()), TuplesKt.to("leave_type", str), TuplesKt.to("duration", String.valueOf((System.currentTimeMillis() - l.longValue()) / 1000)));
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null) {
                value = interfaceC1162704ZyAl1.getValue();
            } else {
                value = null;
            }
            Intrinsics.checkNotNullParameter(extraParam, "extraParam");
            HashMap map = new HashMap();
            if (value != null) {
                C652710PcA.LJJIFFI(value, map);
            }
            String str2 = "";
            if (value == null || (fromRequestType = value.getFromRequestType()) == null) {
                fromRequestType = "";
            }
            map.put("from_request_type", fromRequestType);
            String str3 = C652510Pbq.LIZ().l;
            if (str3 != null) {
                str2 = str3;
            }
            map.put("enter_from", str2);
            C652710PcA.LJJII(map);
            map.putAll(extraParam);
            C652710PcA.LJJI(false, map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_enter_video_edit_page_duration", map, IRoom.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f A[PHI: r7
      0x005f: PHI (r7v4 long) = (r7v0 long), (r7v0 long), (r7v0 long), (r7v6 long) binds: [B:11:0x0045, B:13:0x004d, B:15:0x0053, B:17:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de A[PHI: r7
      0x00de: PHI (r7v1 long) = (r7v0 long), (r7v0 long), (r7v0 long), (r7v3 long) binds: [B:29:0x00c4, B:31:0x00cc, B:33:0x00d2, B:35:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(int r18) {
        /*
            r17 = this;
            r0 = r17
            int r4 = r0.p
            r1 = r18
            if (r4 == r1) goto L81
            r6 = 5
            r5 = 0
            r2 = 1
            r7 = 0
            java.lang.String r10 = ""
            if (r1 != r2) goto L84
            kotlin.Lazy r2 = r0.o
            java.lang.Object r2 = r2.getValue()
            X.0Pnl r2 = (X.AbstractC659900Pnl) r2
            android.view.ViewGroup r3 = r2.LIZIZ
            android.view.ViewGroup r2 = r2.LIZ()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r2)
            kotlin.Lazy r2 = r0.n
            java.lang.Object r2 = r2.getValue()
            com.bytedance.android.live.soloktv.view.MvControlTabWrapper r2 = (com.bytedance.android.live.soloktv.view.MvControlTabWrapper) r2
            r2.LJ()
            int r2 = r0.p
            if (r2 <= 0) goto L36
            java.lang.String r2 = "background"
            X.C652710PcA.LJJJJJ(r2, r5, r6)
        L36:
            if (r4 <= 0) goto L81
            X.0Pbq r2 = X.C653580PdZ.G
            r2.getClass()
            X.0PdZ r2 = X.C652510Pbq.LIZ()
            X.04Zy r2 = r2.al1()
            if (r2 == 0) goto L5f
            java.lang.Object r2 = r2.getValue()
            com.bytedance.android.livesdk.message.model.MusicPanel r2 = (com.bytedance.android.livesdk.message.model.MusicPanel) r2
            if (r2 == 0) goto L5f
            com.bytedance.android.livesdk.message.model.KtvMusic r2 = r2.getMusic()
            if (r2 == 0) goto L5f
            long r7 = r2.LJIILIIL()
            java.lang.String r9 = r2.LJIJJ()
            if (r9 != 0) goto L60
        L5f:
            r9 = r10
        L60:
            X.0PdZ r2 = X.C652510Pbq.LIZ()
            java.lang.String r2 = r2.l
            if (r2 == 0) goto L69
            r10 = r2
        L69:
            java.lang.String r11 = "video_edit_page"
            int r12 = r0.Z3()
            int r13 = r0.X3()
            r14 = 0
            int r2 = r0.Y3()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r2)
            r16 = 64
            X.C652710PcA.LJJJJJL(r7, r9, r10, r11, r12, r13, r14, r15, r16)
        L81:
            r0.p = r1
            return
        L84:
            kotlin.Lazy r2 = r0.n
            java.lang.Object r2 = r2.getValue()
            X.0Pnl r2 = (X.AbstractC659900Pnl) r2
            android.view.ViewGroup r3 = r2.LIZIZ
            android.view.ViewGroup r2 = r2.LIZ()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r3, r2)
            kotlin.Lazy r2 = r0.o
            java.lang.Object r4 = r2.getValue()
            X.0Pnl r4 = (X.AbstractC659900Pnl) r4
            android.view.ViewGroup r3 = r4.LIZIZ
            android.view.ViewGroup r2 = r4.LIZ()
            int r2 = r3.indexOfChild(r2)
            if (r2 >= 0) goto Lb2
            android.view.ViewGroup r3 = r4.LIZIZ
            android.view.ViewGroup r2 = r4.LIZ()
            r3.addView(r2)
        Lb2:
            java.lang.String r2 = "tuning"
            X.C652710PcA.LJJJJJ(r2, r5, r6)
            X.0Pbq r2 = X.C653580PdZ.G
            r2.getClass()
            X.0PdZ r2 = X.C652510Pbq.LIZ()
            X.04Zy r2 = r2.al1()
            if (r2 == 0) goto Lde
            java.lang.Object r2 = r2.getValue()
            com.bytedance.android.livesdk.message.model.MusicPanel r2 = (com.bytedance.android.livesdk.message.model.MusicPanel) r2
            if (r2 == 0) goto Lde
            com.bytedance.android.livesdk.message.model.KtvMusic r2 = r2.getMusic()
            if (r2 == 0) goto Lde
            long r7 = r2.LJIILIIL()
            java.lang.String r9 = r2.LJIJJ()
            if (r9 != 0) goto Ldf
        Lde:
            r9 = r10
        Ldf:
            X.0PdZ r2 = X.C652510Pbq.LIZ()
            java.lang.String r2 = r2.l
            if (r2 == 0) goto Le8
            r10 = r2
        Le8:
            java.lang.String r11 = "video_edit_page"
            int r12 = r0.Z3()
            int r13 = r0.X3()
            r14 = 0
            int r2 = r0.Y3()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r2)
            r16 = 64
            X.C652710PcA.LJJJJL(r7, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity.d4(int):void");
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C653900Pe5 c653900Pe5LIZ;
        long jLJIILIIL;
        String strLJIJJ;
        MusicPanel value;
        MusicPanel value2;
        ObjectAnimator objectAnimator;
        C653900Pe5 c653900Pe5;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        C653900Pe5 c653900Pe52;
        String name = SoloKtvTemplateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (TTLiveServiceMiddleware.getLiveService() == null && bundle != null) {
            C694720R6t.LIZ(bundle);
        }
        super.onCreate(bundle);
        if (C1606010rmm.LIZIZ != null && bundle == null) {
            Pair pairLIZ = C183P.LIZ(SoloKtvTemplateActivity$onCreate$pair$1.INSTANCE);
            this.f = (C659950Pnq) pairLIZ.getFirst();
            this.a.add((Disposable) pairLIZ.getSecond());
            this.i = (SoloTemplateViewModel) ViewModelProviders.of(this).get(SoloTemplateViewModel.class);
            SoloKtvEditViewModel soloKtvEditViewModel = (SoloKtvEditViewModel) ViewModelProviders.of(this).get(SoloKtvEditViewModel.class);
            this.j = soloKtvEditViewModel;
            KtvMusic music = null;
            if (soloKtvEditViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                soloKtvEditViewModel = null;
            }
            soloKtvEditViewModel.o = new ALambdaS846S0100000_15(this, 205);
            SoloKtvEditViewModel soloKtvEditViewModel2 = this.j;
            if (soloKtvEditViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                soloKtvEditViewModel2 = null;
            }
            C307640Bux.LIZ(soloKtvEditViewModel2.a, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity.onCreate.2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Long.valueOf(((C660160PoB) obj).LJ);
                }
            }, new AObjectS153S0100000_15(this, 56));
            SoloKtvEditViewModel soloKtvEditViewModel3 = this.j;
            if (soloKtvEditViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                soloKtvEditViewModel3 = null;
            }
            C307640Bux.LIZ(soloKtvEditViewModel3.a, this, new PropertyReference1Impl() { // from class: com.bytedance.android.live.soloktv.activity.SoloKtvTemplateActivity.onCreate.4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C660160PoB) obj).LJFF;
                }
            }, new AObjectS153S0100000_15(this, 57));
            C653580PdZ.G.getClass();
            C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
            if (c653490PdQ != null && (c653900Pe52 = c653490PdQ.LIZ) != null) {
                c653900Pe5LIZ = C653880Pe3.LIZ(c653900Pe52);
            } else {
                c653900Pe5LIZ = null;
            }
            SoloKtvEditViewModel soloKtvEditViewModel4 = this.j;
            if (soloKtvEditViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                soloKtvEditViewModel4 = null;
            }
            soloKtvEditViewModel4.Yk1(new C660170PoC(this, c653900Pe5LIZ, null, SoloKtvTimelineManager.LJJIJLIJ, null, 20));
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
            }
            Window window3 = getWindow();
            if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
                C071L c071l = C071K.LIZJ;
                c071l.LIZ();
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                C071K.LIZJ.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setStatusBarColor(0);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3794);
            final List<C660770PpA> list = C652510Pbq.LIZ().C;
            if (list != null) {
                Iterator<C660770PpA> it = list.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().LIZIZ(), C0C07.LJJIJIL.LIZ())) {
                        if (i > 0) {
                            list.add(0, list.remove(i));
                        }
                    } else {
                        i++;
                    }
                }
                C653580PdZ.G.getClass();
                C653490PdQ c653490PdQ2 = C652510Pbq.LIZ().j;
                if (c653490PdQ2 != null && (c653900Pe5 = c653490PdQ2.LIZ) != null) {
                    View viewFindViewById = findViewById(R.id.jp3);
                    ViewPager2 viewPager2 = (ViewPager2) viewFindViewById;
                    viewPager2.setClipChildren(false);
                    View childAt = viewPager2.getChildAt(0);
                    if ((childAt instanceof RecyclerView) && (recyclerView = (RecyclerView) childAt) != null) {
                        recyclerView.setPadding(150, 0, 150, 0);
                        recyclerView.setClipToPadding(false);
                    }
                    C659870Pni c659870Pni = new C659870Pni(list, c653900Pe5, this);
                    c659870Pni.e = q;
                    this.k = c659870Pni;
                    viewPager2.setAdapter(c659870Pni);
                    final int size = 1073741823 - (1073741823 % list.size());
                    C659870Pni c659870Pni2 = this.k;
                    if (c659870Pni2 != null) {
                        c659870Pni2.d = size;
                    }
                    viewPager2.setCurrentItem(size, false);
                    viewPager2.setOffscreenPageLimit(3);
                    viewPager2.setOverScrollMode(2);
                    C659870Pni c659870Pni3 = this.k;
                    if (c659870Pni3 != null) {
                        c659870Pni3.LLLLIL(viewPager2, size);
                    }
                    viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(size, this, list) { // from class: X.0Pnh
                        public int a;
                        public final /* synthetic */ int b;
                        public final /* synthetic */ SoloKtvTemplateActivity c;
                        public final /* synthetic */ List<C660770PpA> d;

                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                        public final void onPageSelected(int i2) {
                            SoloKtvTemplateActivity soloKtvTemplateActivity;
                            C659870Pni c659870Pni4;
                            super.onPageSelected(i2);
                            if (this.a == this.b && (c659870Pni4 = (soloKtvTemplateActivity = this.c).k) != null) {
                                ViewPager2 viewPager22 = soloKtvTemplateActivity.h;
                                if (viewPager22 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                                    viewPager22 = null;
                                }
                                c659870Pni4.LLLLIL(viewPager22, i2);
                            }
                            this.a = i2;
                        }

                        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                        public final void onPageScrollStateChanged(int i2) {
                            String strLIZIZ;
                            super.onPageScrollStateChanged(i2);
                            if (i2 == 0) {
                                SoloKtvTemplateActivity soloKtvTemplateActivity = this.c;
                                C659870Pni c659870Pni4 = soloKtvTemplateActivity.k;
                                if (c659870Pni4 != null) {
                                    ViewPager2 viewPager22 = soloKtvTemplateActivity.h;
                                    if (viewPager22 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("galaryView");
                                        viewPager22 = null;
                                    }
                                    c659870Pni4.LLLLIL(viewPager22, this.a);
                                }
                                C660770PpA c660770PpA = (C660770PpA) CollectionsKt___CollectionsKt.getOrNull(this.d, this.a % this.d.size());
                                if (c660770PpA != null && (strLIZIZ = c660770PpA.LIZIZ()) != null) {
                                    PluginProperty<String> pluginProperty = C0C07.LJJIJIL;
                                    pluginProperty.getClass();
                                    C289910BHu.LJ(pluginProperty, strLIZIZ);
                                }
                                if (this.a != this.c.f6181m) {
                                    C652710PcA.LJJJJJ("template", null, 5);
                                }
                                this.c.f6181m = this.a;
                            }
                        }

                        {
                            this.b = size;
                            this.c = this;
                            this.d = list;
                            this.a = size;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "apply(...)");
                    this.h = viewPager2;
                }
            }
            if (!C0C07.LJJJJ.LIZ().booleanValue()) {
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.z_b_res_0x7f0aab20);
                FrameLayout frameLayout = new FrameLayout(this);
                this.d = frameLayout;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS16S0200000_2(viewGroup, this, 95));
                frameLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#21000000"));
                int iLIZJ = C1621630sBy.LIZJ(160.0f);
                int iLIZJ2 = C1621630sBy.LIZJ(60.0f);
                View view = new View(this);
                view.setBackgroundResource(R.drawable.__res_0x7f085c6a);
                float f = -C1621630sBy.LIZJ(100.0f);
                ObjectAnimator objectAnimator2 = this.e;
                if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.e) != null) {
                    objectAnimator.cancel();
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, f);
                objectAnimatorOfFloat.setDuration(1000L);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setRepeatMode(1);
                objectAnimatorOfFloat.start();
                this.e = objectAnimatorOfFloat;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZJ, iLIZJ);
                layoutParams.bottomMargin = C1621630sBy.LIZJ(20.0f);
                layoutParams.topMargin = iLIZJ2;
                layoutParams.rightMargin = C1621630sBy.LIZJ(30.0f);
                layoutParams.gravity = 8388613;
                frameLayout.addView(view, layoutParams);
                TextView textView = new TextView(this);
                textView.setTextSize(2, 18.0f);
                textView.setText(R.string.__res_0x7f11afba);
                textView.setTextColor(-1);
                textView.setGravity(1);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams2.topMargin = iLIZJ2 + iLIZJ;
                frameLayout.addView(textView, layoutParams2);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams3.gravity = 17;
                viewGroup.addView(frameLayout, layoutParams3);
            }
            ((TextureView) findViewById(R.id.a98)).setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0PnX
                @Override // android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i2, int i3) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    SoloKtvEditViewModel soloKtvEditViewModel5 = this.a.j;
                    SoloKtvEditViewModel soloKtvEditViewModel6 = null;
                    if (soloKtvEditViewModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                        soloKtvEditViewModel5 = null;
                    }
                    soloKtvEditViewModel5.Yk1(new C659800Pnb(new Surface(surface), 1, 1));
                    SoloKtvEditViewModel soloKtvEditViewModel7 = this.a.j;
                    if (soloKtvEditViewModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("soloKtvEditViewModel");
                    } else {
                        soloKtvEditViewModel6 = soloKtvEditViewModel7;
                    }
                    soloKtvEditViewModel6.Yk1(C659830Pne.LIZ);
                }
            });
            TextView textView2 = (TextView) findViewById(R.id._2qq_res_0x7f0abaae);
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(this, textView2, 93));
                textView2.performClick();
            }
            TextView textView3 = (TextView) findViewById(R.id._1mm_res_0x7f0ab3bd);
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(this, textView3, 94));
            }
            SoloKtvTopBar soloKtvTopBar = (SoloKtvTopBar) findViewById(R.id.ywy);
            if (soloKtvTopBar != null) {
                View backArrow = soloKtvTopBar.getBackArrow();
                if (backArrow != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(backArrow, new ACListenerS40S0100000_2(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
                }
                TextView jumpTips = soloKtvTopBar.getJumpTips();
                if (jumpTips != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(jumpTips, new ACListenerS52S0100000_15(this, 7));
                }
            }
            C653580PdZ.G.getClass();
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl1 != null && (value2 = interfaceC1162704ZyAl1.getValue()) != null && (music = value2.getMusic()) != null) {
                jLJIILIIL = music.LJIILIIL();
            } else {
                jLJIILIIL = 0;
            }
            String str = "";
            if (music == null || (strLJIJJ = music.LJIJJ()) == null) {
                strLJIJJ = "";
            }
            String str2 = C652510Pbq.LIZ().l;
            if (str2 != null) {
                str = str2;
            }
            HashMap map = new HashMap();
            map.put("song_id", String.valueOf(jLJIILIIL));
            map.put("song_name", strLJIJJ);
            map.put("enter_from", str);
            C652710PcA.LJJI(false, map);
            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl12 = C652510Pbq.LIZ().al1();
            if (interfaceC1162704ZyAl12 != null && (value = interfaceC1162704ZyAl12.getValue()) != null) {
                map.put("from_request_type", value.getFromRequestType());
            }
            C652710PcA.LJJII(map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_solo_enter_video_edit_page", map, new Object[0]);
            return;
        }
        this.c = true;
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SoloKtvTemplateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String uri;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("SoloKtvTemplateActivity");
        }
        super.onActivityResult(i, i2, intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCode:");
        sb.append(i);
        sb.append("--resultCode:");
        sb.append(i2);
        sb.append("--data:");
        sb.append(intent);
        ALogger.i("soloKtv_album_tag", StringBuilderCache.release(sb));
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                extras.keySet();
            }
            intent.getExtras();
        }
        ArrayList<JSONObject> intent2 = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).parseIntent(intent);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<String> arrayList3 = ((MvControlTabWrapper) this.n.getValue()).LJII;
        arrayList3.clear();
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ();
        if (intent2 != null) {
            Iterator<JSONObject> it = intent2.iterator();
            while (it.hasNext()) {
                JSONObject next = it.next();
                ALogger.i("soloKtv_album_tag", String.valueOf(next));
                String strOptString = next.optString("uri", "");
                if (strOptString == null || !(!TextUtils.isEmpty(strOptString))) {
                    uri = "";
                } else {
                    Uri uri2 = Uri.parse(strOptString);
                    arrayList3.add(strOptString);
                    if (uri2.getScheme() == null) {
                        uri = uri2.getPath();
                    } else {
                        uri = UriUtils.formatUri(this, uri2);
                    }
                }
                next.optString("type", "");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("localPath");
                sb2.append(uri);
                ALogger.i("soloKtv_album_tag", StringBuilderCache.release(sb2));
                if (uri != null) {
                    arrayList.add(uri);
                }
                C660000Pnv c660000Pnv = new C660000Pnv();
                c660000Pnv.LIZJ(uri);
                c660000Pnv.LIZLLL(1);
                arrayList2.add(c660000Pnv);
            }
        }
        if (!arrayList.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                C653560PdX.LIZ.getClass();
                boolean zLJIIJ = C653560PdX.LJIIJ(str);
                boolean zLJI = C653560PdX.LJI(str);
                if (zLJIIJ || zLJI) {
                    C660000Pnv c660000Pnv2 = new C660000Pnv();
                    c660000Pnv2.LIZJ(str);
                    c660000Pnv2.LIZLLL(zLJIIJ ? 1 : 0);
                    arrayList4.add(c660000Pnv2);
                }
            }
            c4("upload", "", arrayList4, this.g);
        }
        SceneContextTracker.pop(zPush);
    }

    public final void c4(String str, String str2, List list, boolean z) {
        C653900Pe5 c653900Pe5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMvInfoPrepare:");
        sb.append(list);
        ALogger.i("SoloKtvTemplateActivity", StringBuilderCache.release(sb));
        C653580PdZ.G.getClass();
        C653490PdQ c653490PdQ = C652510Pbq.LIZ().j;
        if (c653490PdQ != null) {
            c653900Pe5 = c653490PdQ.LIZ;
            if (c653900Pe5 != null) {
                C653890Pe4 c653890Pe4LIZIZ = c653900Pe5.LIZIZ();
                if (c653890Pe4LIZIZ != null) {
                    c653890Pe4LIZIZ.LJIILL(list);
                }
                C653890Pe4 c653890Pe4LIZIZ2 = c653900Pe5.LIZIZ();
                if (c653890Pe4LIZIZ2 != null) {
                    c653890Pe4LIZIZ2.LJIILIIL(str);
                }
                C653890Pe4 c653890Pe4LIZIZ3 = c653900Pe5.LIZIZ();
                if (c653890Pe4LIZIZ3 != null) {
                    c653890Pe4LIZIZ3.LJIILJJIL(str2);
                }
            }
        } else {
            c653900Pe5 = null;
        }
        Observable observableCreate = Observable.create(new AOSubscribeS766S0100000_15(c653900Pe5, 0));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableCreate.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS11S1210000_15(this, (SoloKtvTemplateActivity) list, (List<C660000Pnv>) z, (boolean) str, (String) 0), 142), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(98), 142)), this.a);
    }
}
