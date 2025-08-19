package X;

import android.animation.Animator;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.longvideoplus.ad.ability.data.MLVideoMidAdDataAbility;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdHintType;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.ReleaseAdPlayerReason;
import com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep;
import com.ss.android.ugc.aweme.longvideoplus.settings.MLVideoMidAdsSetting;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.utils.ScreenUtils;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.VideoInsertionAdConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.144w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C202491144w implements InterfaceC1684460tpJ {
    public final AnonymousClass1450 LIZ;
    public final String LIZIZ;
    public AnonymousClass1457 LIZJ;
    public AdPlayState LIZLLL;
    public AnonymousClass1456 LJ;
    public boolean LJFF;
    public long LJI;
    public boolean LJII;
    public C202489144u LJIIIIZZ;
    public final MLVideoMidAdDataAbility LJIIIZ;
    public final C202494144z LJIIJ;
    public final C202475144g LJIIJJI;
    public final C202487144s LJIIL;
    public final C20111113fm LJIILIIL;

    public boolean LJIJJ() {
        return false;
    }

    @Override // X.AnonymousClass1459
    public final long LJIIL() {
        return this.LJI;
    }

    @Override // X.AnonymousClass1459
    public final Aweme LJIIIIZZ() {
        return this.LIZ.LIZ;
    }

    public String LJIJ() {
        return this.LIZ.LJ;
    }

    @Override // X.InterfaceC1682110tlW
    public final void LIZIZ() {
        ALog.i(this.LIZIZ, "onPreparePlay");
        LJIJJLI("onPreparePlay");
    }

    @Override // X.InterfaceC1684460tpJ
    public final void LJ() {
        ALog.i(this.LIZIZ, "prepareMidAd");
        LJIJJLI("prepareMidAd");
    }

    @Override // X.AnonymousClass1459
    public final Aweme LJI() {
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null) {
            return anonymousClass1456.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1684460tpJ
    public final void LJII() {
        if (LJIIIZ()) {
            this.LJII = true;
        }
    }

    @Override // X.InterfaceC1684150too
    public final void LIZ() {
        ALog.i(this.LIZIZ, "onPageUnSelected");
        this.LJFF = false;
        AnonymousClass1454.LIZIZ.LJIIL(this.LIZ.LIZJ, this);
    }

    @Override // X.InterfaceC1684150too
    public final void LIZLLL() {
        if (this.LJFF) {
            ALog.i(this.LIZIZ, "onHandleResumeP");
            LJIJJLI("onHandleResumeP");
            AnonymousClass1454.LIZIZ.LJIIIIZZ(this.LIZ.LIZJ, this);
        }
    }

    @Override // X.InterfaceC1684460tpJ
    public final boolean LJIIIZ() {
        VideoSurfaceHolder videoSurfaceHolder = this.LJIIJ.LIZ.LJIIIIZZ;
        if (videoSurfaceHolder != null && videoSurfaceHolder.LJIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.AnonymousClass1459
    public final Long LJIIJJI() {
        Aweme aweme;
        Video video;
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null && (aweme = anonymousClass1456.LIZ) != null && (video = aweme.getVideo()) != null) {
            return Long.valueOf(video.getDuration());
        }
        return null;
    }

    @Override // X.InterfaceC1684150too
    public final void onPageSelected() {
        ALog.i(this.LIZIZ, "onPageSelected");
        this.LJFF = true;
        LJIJJLI("onPageSelected");
        AnonymousClass1454.LIZIZ.LJIIIIZZ(this.LIZ.LIZJ, this);
    }

    public final void LJJ() {
        String aid;
        String aid2;
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        String str = "";
        if (anonymousClass1456 != null) {
            Set<String> set = AnonymousClass1451.LIZ;
            String strLJIJ = LJIJ();
            Aweme aweme = this.LIZ.LIZ;
            if (aweme != null && (aid2 = aweme.getAid()) != null) {
                str = aid2;
            }
            AnonymousClass1451.LIZ(strLJIJ, str, anonymousClass1456);
            return;
        }
        if (LJIJJ()) {
            return;
        }
        Set<String> set2 = AnonymousClass1451.LIZ;
        String eventType = LJIJ();
        Aweme aweme2 = this.LIZ.LIZ;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str = aid;
        }
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        LRUCache<String, AnonymousClass1456> lRUCacheLIZIZ = AnonymousClass1451.LIZIZ.LIZIZ(eventType);
        if (lRUCacheLIZIZ == null) {
            return;
        }
        lRUCacheLIZIZ.LIZLLL(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.1455] */
    public final void LJIJI() {
        ViewParent parent;
        View view;
        Context context;
        View viewLJIILLIIL;
        this.LJIIIZ.LIZIZ();
        final C202494144z c202494144z = this.LJIIJ;
        Aweme aweme = null;
        if (!c202494144z.LIZJ.LIZ()) {
            VideoSurfaceHolder videoSurfaceHolder = c202494144z.LIZ.LJIIIIZZ;
            if (videoSurfaceHolder == null) {
                ALog.i(c202494144z.LIZLLL, "createAdSurfaceView failed, surfaceHolder is null");
                c202494144z.LIZIZ.LIZJ("createAdSurfaceView failed, surfaceHolder is null");
            } else {
                View view2 = videoSurfaceHolder.getView();
                if (view2 != null) {
                    parent = view2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && parent != null) {
                    VideoSurfaceHolder videoSurfaceHolder2 = c202494144z.LIZ.LJIIIIZZ;
                    if (videoSurfaceHolder2 != null && (view = videoSurfaceHolder2.getView()) != null && (context = view.getContext()) != null) {
                        if (!c202494144z.LJ) {
                            ALog.i(c202494144z.LIZLLL, "createAdSurfaceView start");
                            c202494144z.LJ = true;
                            c202494144z.LIZIZ("createAdSurfaceView");
                            FrameLayout frameLayout = new FrameLayout(context);
                            frameLayout.setId(R.id.p5a);
                            SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.longvideoplus.ad.ability.render.MLVideoMidAdRenderAbility.createAdSurfaceView()");
                            HSImageView hSImageView = new HSImageView(context);
                            hSImageView.setId(c202494144z.LIZ.LJI);
                            SceneContextHookUtil.setViewInvokePoint(hSImageView, "com.ss.android.ugc.aweme.longvideoplus.ad.ability.render.MLVideoMidAdRenderAbility.createAdSurfaceView()");
                            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                            layoutParams.gravity = 17;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                            hSImageView.setVisibility(8);
                            frameLayout.addView(hSImageView);
                            VideoSurfaceHolder videoSurfaceHolder3 = c202494144z.LIZ.LJIIIIZZ;
                            if (videoSurfaceHolder3 != 0 && (viewLJIILLIIL = videoSurfaceHolder3.LJIILLIIL(frameLayout, new InterfaceC20176913qO() { // from class: X.1455
                                @Override // X.InterfaceC20176913qO
                                public final /* synthetic */ void onSurfaceAvailable(int i, int i2) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final /* synthetic */ void onSurfaceDestroyed() {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                                }

                                @Override // X.InterfaceC20176913qO
                                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                                    ALog.i(c202494144z.LIZLLL, "onSurfaceAvailable");
                                    if (surface == null) {
                                        ALog.e(c202494144z.LIZLLL, "onSurfaceAvailable, surface is null");
                                        c202494144z.LJ = false;
                                        return;
                                    }
                                    ALog.i(c202494144z.LIZLLL, "onSurfaceAvailable, setMidRollSurface");
                                    C202494144z c202494144z2 = c202494144z;
                                    c202494144z2.LJI = surface;
                                    c202494144z2.LIZIZ.LIZ(c202494144z2.LJFF, surface);
                                    ISimPlayer iSimPlayer = c202494144z.LIZ.LJII;
                                    if (iSimPlayer == null) {
                                        return;
                                    }
                                    iSimPlayer.setMidRollSurface(surface, true);
                                }
                            })) != null) {
                                c202494144z.LJFF = viewLJIILLIIL;
                                c202494144z.LIZIZ.LIZIZ(viewLJIILLIIL);
                            } else {
                                ALog.i(c202494144z.LIZLLL, "createAdSurfaceView failed, adSurfaceView is null");
                                c202494144z.LIZIZ.LIZJ("createAdSurfaceView failed, adSurfaceView is null");
                                c202494144z.LJ = false;
                            }
                        }
                    } else {
                        ALog.i(c202494144z.LIZLLL, "createAdSurfaceView failed, context is null");
                        c202494144z.LIZIZ.LIZJ("createAdSurfaceView failed, context is null");
                    }
                } else {
                    ALog.i(c202494144z.LIZLLL, "createAdSurfaceView failed, parent is null");
                    c202494144z.LIZIZ.LIZJ("createAdSurfaceView failed, parent is null");
                }
            }
        }
        C20111113fm c20111113fm = this.LJIILIIL;
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null) {
            aweme = anonymousClass1456.LIZ;
        }
        c20111113fm.LIZ(aweme, this.LJIIJ.LJI);
    }

    @Override // X.InterfaceC1684150too
    public void onUnbind() {
        Pair<String, Aweme> value;
        Aweme aweme;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData;
        String aid;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        ALog.i(this.LIZIZ, "onUnbind");
        C202494144z c202494144z = this.LJIIJ;
        ALog.i(c202494144z.LIZLLL, "clear");
        Animator animator = c202494144z.LJII;
        if (animator != null) {
            animator.cancel();
        }
        c202494144z.LJII = null;
        View view = c202494144z.LJIIIIZZ;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        c202494144z.LJIIIIZZ = null;
        c202494144z.LIZIZ("clear");
        c202494144z.LJ = false;
        MLVideoMidAdDataAbility mLVideoMidAdDataAbility = this.LJIIIZ;
        mLVideoMidAdDataAbility.LJFF = false;
        mLVideoMidAdDataAbility.LJI = false;
        Disposable disposable = mLVideoMidAdDataAbility.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
        mLVideoMidAdDataAbility.LJII = null;
        C20111113fm c20111113fm = this.LJIILIIL;
        c20111113fm.LJI = false;
        c20111113fm.LJII = false;
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null && anonymousClass1456.LIZ != null) {
            AnonymousClass1457 anonymousClass14572 = this.LIZJ;
            if (anonymousClass14572 != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                value = mutableLiveData2.getValue();
            } else {
                value = null;
            }
            AnonymousClass1456 anonymousClass14562 = this.LJ;
            if (anonymousClass14562 != null) {
                aweme = anonymousClass14562.LIZ;
            } else {
                aweme = null;
            }
            if (Intrinsics.areEqual(value, aweme) && (anonymousClass1457 = this.LIZJ) != null && (mutableLiveData = anonymousClass1457.c) != null) {
                Aweme aweme2 = this.LIZ.LIZ;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                mutableLiveData.setValue(new Pair<>(aid, null));
            }
        }
        this.LIZJ = null;
        this.LIZLLL = AdPlayState.NOT_INIT;
        this.LJ = null;
        LJJ();
        this.LJFF = false;
        this.LJI = 0L;
        this.LJII = false;
    }

    public final void LJIILIIL(Aweme aweme) {
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null) {
            anonymousClass1456.LIZ = aweme;
            anonymousClass1456.LIZIZ = null;
            anonymousClass1456.LIZJ = null;
            anonymousClass1456.LIZLLL = anonymousClass1456.LIZLLL;
        } else {
            anonymousClass1456 = new AnonymousClass1456(aweme, this.LJIIIIZZ);
        }
        this.LJ = anonymousClass1456;
        LJJ();
    }

    public final void LJIJJLI(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryPlay, source: ");
        sb.append(source);
        ALog.i(str, StringBuilderCache.release(sb));
        LJIILJJIL(source);
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        PlayerIntegratedState playerIntegratedState = null;
        if (anonymousClass1456 != null && anonymousClass1456.LIZIZ != null) {
            if (anonymousClass1456 != null) {
                playerIntegratedState = anonymousClass1456.LIZIZ;
            }
            if (playerIntegratedState != PlayerIntegratedState.NOT_INTEGRATED) {
                LJIJI();
            }
        }
    }

    public final void LJIL(AdPlayState adPlayState) {
        MutableLiveData<AdPlayState> mutableLiveData;
        Intrinsics.checkNotNullParameter(adPlayState, "adPlayState");
        AdPlayState adPlayState2 = this.LIZLLL;
        if (adPlayState2 == adPlayState) {
            return;
        }
        if (adPlayState2 == AdPlayState.PLAY_OVER && adPlayState == AdPlayState.PLAY_BREAK) {
            return;
        }
        this.LIZLLL = adPlayState;
        AnonymousClass1457 anonymousClass1457 = this.LIZJ;
        if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.d) != null) {
            mutableLiveData.setValue(adPlayState);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.145A] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.145B] */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.144g] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.144s] */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.144t] */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.13ui] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.144x] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.1452] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.144y] */
    public C202491144w(AnonymousClass1450 midAdParam) {
        Intrinsics.checkNotNullParameter(midAdParam, "midAdParam");
        this.LIZ = midAdParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLVideoMidAdController_");
        sb.append(midAdParam.LJ);
        this.LIZIZ = StringBuilderCache.release(sb);
        this.LIZLLL = AdPlayState.NOT_INIT;
        String enterFrom = midAdParam.LJ;
        String previousPage = midAdParam.LIZLLL;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C202489144u c202489144u = new C202489144u(MidAdLoadStep.AD_DATA_NOT_INIT, false, false, false, "");
        c202489144u.LJFF = enterFrom;
        this.LJIIIIZZ = c202489144u;
        this.LJIIIZ = new MLVideoMidAdDataAbility(midAdParam, new C145D() { // from class: X.144y
            @Override // X.C145D
            public final void LIZ(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.getClass();
                Map<MidAdLoadStep, String> map = c202489144u2.LJI;
                MidAdLoadStep midAdLoadStep = MidAdLoadStep.AD_DATA_INIT_FAILED;
                map.put(midAdLoadStep, errorMsg);
                if (c202489144u2.LIZ == MidAdLoadStep.AD_DATA_INIT_COMPLETED) {
                    c202489144u2.LIZ = midAdLoadStep;
                }
                c202489144u2.LIZIZ = false;
            }

            @Override // X.C145D
            public final void LIZIZ(Aweme adAweme) {
                View view;
                MutableLiveData<Pair<String, Aweme>> mutableLiveData;
                String aid;
                Intrinsics.checkNotNullParameter(adAweme, "adAweme");
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.LJI.remove(MidAdLoadStep.AD_DATA_INIT_FAILED);
                c202489144u2.LIZ = MidAdLoadStep.AD_DATA_INIT_COMPLETED;
                c202489144u2.LIZIZ = true;
                C202491144w c202491144w = this.LIZ;
                AnonymousClass1457 anonymousClass1457 = c202491144w.LIZJ;
                if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.c) != null) {
                    Aweme aweme = c202491144w.LIZ.LIZ;
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    mutableLiveData.setValue(new Pair<>(aid, adAweme));
                }
                C202491144w c202491144w2 = this.LIZ;
                AnonymousClass1450 anonymousClass1450 = c202491144w2.LIZ;
                Function3<Aweme, View, View, Unit> function3 = anonymousClass1450.LJIIIZ;
                View view2 = c202491144w2.LJIIJ.LJFF;
                VideoSurfaceHolder videoSurfaceHolder = anonymousClass1450.LJIIIIZZ;
                if (videoSurfaceHolder != null) {
                    view = videoSurfaceHolder.getView();
                } else {
                    view = null;
                }
                function3.invoke(adAweme, view2, view);
                this.LIZ.LJIILIIL(adAweme);
                C202491144w c202491144w3 = this.LIZ;
                c202491144w3.LJIILIIL.LIZ(adAweme, c202491144w3.LJIIJ.LJI);
            }
        }, new C145E() { // from class: X.144x
            @Override // X.C145E
            public final Aweme LIZ() {
                Aweme aweme;
                String aid;
                Aweme aweme2;
                String aid2;
                C19899512mk c19899512mkLIZLLL;
                MutableLiveData<Pair<String, Aweme>> mutableLiveData;
                String aid3;
                MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
                String aid4;
                MutableLiveData<Pair<String, Aweme>> mutableLiveData3;
                Aweme aweme3;
                String aid5;
                C202491144w c202491144w = this.LIZ;
                AnonymousClass1456 anonymousClass1456 = c202491144w.LJ;
                Aweme aweme4 = null;
                if (anonymousClass1456 != null) {
                    aweme = anonymousClass1456.LIZ;
                } else {
                    aweme = null;
                }
                String str = "";
                if (aweme != null) {
                    AnonymousClass1457 anonymousClass1457 = c202491144w.LIZJ;
                    if (anonymousClass1457 != null && (mutableLiveData3 = anonymousClass1457.c) != null) {
                        Aweme aweme5 = c202491144w.LIZ.LIZ;
                        if (aweme5 != null && (aid5 = aweme5.getAid()) != null) {
                            str = aid5;
                        }
                        AnonymousClass1456 anonymousClass14562 = this.LIZ.LJ;
                        if (anonymousClass14562 != null) {
                            aweme3 = anonymousClass14562.LIZ;
                        } else {
                            aweme3 = null;
                        }
                        mutableLiveData3.setValue(new Pair<>(str, aweme3));
                    }
                    AnonymousClass1456 anonymousClass14563 = this.LIZ.LJ;
                    if (anonymousClass14563 == null) {
                        return null;
                    }
                    return anonymousClass14563.LIZ;
                }
                String eventType = c202491144w.LJIJ();
                Set<String> set = AnonymousClass1451.LIZ;
                Aweme aweme6 = c202491144w.LIZ.LIZ;
                if (aweme6 == null || (aid = aweme6.getAid()) == null) {
                    aid = "";
                }
                AnonymousClass1456 anonymousClass1456LIZJ = AnonymousClass1451.LIZJ(eventType, aid);
                c202491144w.LJ = anonymousClass1456LIZJ;
                if (anonymousClass1456LIZJ != null) {
                    aweme2 = anonymousClass1456LIZJ.LIZ;
                } else {
                    aweme2 = null;
                }
                if (aweme2 != null) {
                    AnonymousClass1457 anonymousClass14572 = c202491144w.LIZJ;
                    if (anonymousClass14572 != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                        Aweme aweme7 = c202491144w.LIZ.LIZ;
                        if (aweme7 != null && (aid4 = aweme7.getAid()) != null) {
                            str = aid4;
                        }
                        mutableLiveData2.setValue(new Pair<>(str, aweme2));
                    }
                    aweme4 = aweme2;
                } else {
                    if (MLVideoMidAdsSetting.LIZ().LJII()) {
                        Aweme aweme8 = c202491144w.LIZ.LIZ;
                        if (aweme8 == null || (aid2 = aweme8.getAid()) == null) {
                            aid2 = "";
                        }
                        Intrinsics.checkNotNullParameter(eventType, "eventType");
                        LRUCache<String, C19899512mk> lRUCacheLIZIZ = AnonymousClass1451.LIZJ.LIZIZ(eventType);
                        if (lRUCacheLIZIZ != null && (c19899512mkLIZLLL = lRUCacheLIZIZ.LIZLLL(aid2)) != null) {
                            long j = c19899512mkLIZLLL.LIZIZ;
                            long jLIZ = C1114080ezL.LIZ();
                            if (jLIZ <= 0) {
                                jLIZ = System.currentTimeMillis();
                            }
                            if (j >= jLIZ) {
                                QExecutor.INSTANCE.LIZIZ().post(new RunnableC606902Ie(true, false));
                                Aweme aweme9 = c19899512mkLIZLLL.LIZ;
                                if (aweme9 != null) {
                                    AnonymousClass1457 anonymousClass14573 = c202491144w.LIZJ;
                                    if (anonymousClass14573 != null && (mutableLiveData = anonymousClass14573.c) != null) {
                                        Aweme aweme10 = c202491144w.LIZ.LIZ;
                                        if (aweme10 != null && (aid3 = aweme10.getAid()) != null) {
                                            str = aid3;
                                        }
                                        mutableLiveData.setValue(new Pair<>(str, aweme9));
                                    }
                                    c202491144w.LJIILIIL(aweme9);
                                    aweme4 = aweme9;
                                }
                            } else {
                                QExecutor.INSTANCE.LIZIZ().post(new RunnableC606902Ie(true, true));
                                return null;
                            }
                        }
                    }
                    return aweme4;
                }
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.LJI.remove(MidAdLoadStep.AD_DATA_INIT_FAILED);
                c202489144u2.LIZ = MidAdLoadStep.AD_DATA_INIT_COMPLETED;
                c202489144u2.LIZIZ = true;
                return aweme4;
            }
        }, new C145J() { // from class: X.145A
            @Override // X.C145J
            public final boolean LIZ() {
                return AnonymousClass1454.LIZIZ.LJFF();
            }
        });
        this.LJIIJ = new C202494144z(midAdParam, new C145C() { // from class: X.1452
            @Override // X.C145C
            public final void LIZJ(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.getClass();
                Map<MidAdLoadStep, String> map = c202489144u2.LJI;
                MidAdLoadStep midAdLoadStep = MidAdLoadStep.SURFACE_INIT_FAILED;
                map.put(midAdLoadStep, errorMsg);
                if (c202489144u2.LIZ == MidAdLoadStep.SURFACE_INIT_COMPLETED) {
                    c202489144u2.LIZ = midAdLoadStep;
                }
                c202489144u2.LIZJ = false;
            }

            @Override // X.C145C
            public final void LIZIZ(View view) {
                Aweme aweme;
                MutableLiveData<View> mutableLiveData;
                C202491144w c202491144w = this.LIZ;
                AnonymousClass1450 anonymousClass1450 = c202491144w.LIZ;
                Function3<Aweme, View, View, Unit> function3 = anonymousClass1450.LJIIIZ;
                AnonymousClass1456 anonymousClass1456 = c202491144w.LJ;
                View view2 = null;
                if (anonymousClass1456 != null) {
                    aweme = anonymousClass1456.LIZ;
                } else {
                    aweme = null;
                }
                VideoSurfaceHolder videoSurfaceHolder = anonymousClass1450.LJIIIIZZ;
                if (videoSurfaceHolder != null) {
                    view2 = videoSurfaceHolder.getView();
                }
                function3.invoke(aweme, view, view2);
                AnonymousClass1457 anonymousClass1457 = this.LIZ.LIZJ;
                if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.f) != null) {
                    mutableLiveData.setValue(view);
                }
            }

            @Override // X.C145C
            public final void LIZ(View view, Surface surface) {
                Aweme aweme;
                if (view != null && surface != null) {
                    C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                    c202489144u2.LJI.remove(MidAdLoadStep.SURFACE_INIT_FAILED);
                    c202489144u2.LIZ = MidAdLoadStep.SURFACE_INIT_COMPLETED;
                    c202489144u2.LIZJ = true;
                }
                C202491144w c202491144w = this.LIZ;
                C20111113fm c20111113fm = c202491144w.LJIILIIL;
                AnonymousClass1456 anonymousClass1456 = c202491144w.LJ;
                if (anonymousClass1456 != null) {
                    aweme = anonymousClass1456.LIZ;
                } else {
                    aweme = null;
                }
                c20111113fm.LIZ(aweme, surface);
            }
        }, new C145K() { // from class: X.145B
            @Override // X.C145K
            public final boolean LIZ() {
                return AnonymousClass1454.LIZIZ.LJFF();
            }
        });
        ?? r10 = new OnUIPlayListener() { // from class: X.144g
            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                return OnUIPlayListener.CC.$default$getWrapperedListener(this);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(boolean z) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepare(String str) {
                OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(float f) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayRelease(String str) {
                OnUIPlayListener.CC.$default$onPlayRelease(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str, boolean z) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str) {
                String str2;
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                ALog.i(this.a.LIZIZ, "onPlayCompleted");
                AnonymousClass1457 anonymousClass1457 = this.a.LIZJ;
                if (anonymousClass1457 != null) {
                    str2 = anonymousClass1457.g;
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(str2, FreeSpaceBox.TYPE)) {
                    AnonymousClass1457 anonymousClass14572 = this.a.LIZJ;
                    if (anonymousClass14572 != null) {
                        anonymousClass14572.g = "finish";
                    }
                    this.a.LJIL(AdPlayState.PLAY_OVER);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                ALog.i(this.a.LIZIZ, "onPlayPause");
                C202491144w c202491144w = this.a;
                if (c202491144w.LJII) {
                    c202491144w.LJII = false;
                    c202491144w.LJIL(AdPlayState.PLAY_PAUSE);
                } else {
                    c202491144w.LJIL(AdPlayState.PLAY_BREAK);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepared(String str) {
                PlayerIntegratedState playerIntegratedState;
                PlayProgressStruct playProgressStruct;
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                ALog.i(this.a.LIZIZ, "onPlayPrepared");
                QExecutor.INSTANCE.LIZIZ().post(new RunnableC402401ad(true, 0));
                this.a.LJIILJJIL("onPlayPrepared");
                AnonymousClass1456 anonymousClass1456 = this.a.LJ;
                Aweme aweme = null;
                if (anonymousClass1456 != null) {
                    playerIntegratedState = anonymousClass1456.LIZIZ;
                } else {
                    playerIntegratedState = null;
                }
                if (playerIntegratedState == PlayerIntegratedState.HAS_INTEGRATED_AD_PLAYING) {
                    Set<String> set = AnonymousClass1451.LIZ;
                    if (anonymousClass1456 != null) {
                        aweme = anonymousClass1456.LIZ;
                    }
                    long jCoerceAtLeast = 0;
                    if (aweme != null && (playProgressStruct = aweme.playProgress) != null) {
                        jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(playProgressStruct.playProgress, 0L);
                    }
                    int i = (int) jCoerceAtLeast;
                    ISimPlayer iSimPlayer = this.a.LIZ.LJII;
                    if (iSimPlayer != null) {
                        iSimPlayer.playAdWithInitialStart(i);
                    }
                    String str2 = this.a.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("playAdWithInitialStart, initialStartTimeMs: ");
                    sb2.append(i);
                    ALog.i(str2, StringBuilderCache.release(sb2));
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                VideoInsertionAdConfig videoInsertionAdConfig;
                List<Long> list;
                Long l;
                Video video;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                OnUIPlayListener.CC.$default$onPlaying(this, str);
                ALog.i(this.a.LIZIZ, "onPlaying");
                ISimPlayer iSimPlayer = this.a.LIZ.LJII;
                if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                    videoInfoProvider.LIZIZ(100);
                }
                C202491144w c202491144w = this.a;
                if (c202491144w.LJII) {
                    c202491144w.LJII = false;
                    c202491144w.LJIL(AdPlayState.PLAY_CONTINUE);
                } else {
                    c202491144w.LJIL(AdPlayState.PLAY);
                }
                this.a.LJIIIIZZ.LIZ();
                Aweme aweme = this.a.LIZ.LIZ;
                if (aweme != null && (videoInsertionAdConfig = aweme.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    long jLongValue = l.longValue();
                    Aweme aweme2 = this.a.LIZ.LIZ;
                    if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                        Long lValueOf = Long.valueOf(video.getDuration());
                        if (lValueOf.longValue() > 0) {
                            this.a.LIZ.LJIIJ.invoke(Long.valueOf(jLongValue + 1000), Long.valueOf(lValueOf.longValue()));
                        }
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                MutableLiveData<Boolean> mutableLiveData;
                ISimPlayer.IVideoInfoProvider videoInfoProvider;
                OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
                ALog.i(this.a.LIZIZ, "onRenderFirstFrame");
                ISimPlayer iSimPlayer = this.a.LIZ.LJII;
                if (iSimPlayer != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null) {
                    videoInfoProvider.LIZIZ(100);
                }
                AnonymousClass1457 anonymousClass1457 = this.a.LIZJ;
                if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.e) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                int i;
                OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                ALog.i(this.a.LIZIZ, "onPlayFailed");
                int i2 = -1;
                if (mediaError != null) {
                    i = mediaError.errorCode;
                } else {
                    i = -1;
                }
                QExecutor.INSTANCE.LIZIZ().post(new RunnableC402401ad(false, i));
                this.a.LJIL(AdPlayState.PLAY_FAILED);
                this.a.LIZJ(ReleaseAdPlayerReason.ON_PLAY_FAILED);
                C202489144u c202489144u2 = this.a.LJIIIIZZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("errorCode: ");
                if (mediaError != null) {
                    i2 = mediaError.errorCode;
                }
                sb2.append(i2);
                String errorMsg = StringBuilderCache.release(sb2);
                c202489144u2.getClass();
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                Map<MidAdLoadStep, String> map = c202489144u2.LJI;
                MidAdLoadStep midAdLoadStep = MidAdLoadStep.AD_PLAY_FAILED;
                map.put(midAdLoadStep, errorMsg);
                if (c202489144u2.LIZ == MidAdLoadStep.AD_PLAY_SUCCESS) {
                    c202489144u2.LIZ = midAdLoadStep;
                }
                c202489144u2.LIZIZ = true;
                c202489144u2.LIZLLL = true;
            }
        };
        this.LJIIJJI = r10;
        ?? r11 = new InterfaceC20097713dc() { // from class: X.144s
            @Override // X.InterfaceC20097713dc
            public final void LIZ(int i, String str) {
                String aid;
                Aweme aweme;
                String aid2;
                AnonymousClass1456 anonymousClass1456;
                String str2 = this.LIZ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSwitchSurfaceForAdPlayerChange, sourceId: ");
                sb2.append(str);
                sb2.append(", triggerSource: ");
                sb2.append(i);
                ALog.i(str2, StringBuilderCache.release(sb2));
                if (str != null) {
                    Aweme aweme2 = this.LIZ.LIZ.LIZ;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(str, aid2)) {
                        this.LIZ.LJIIZILJ(null, "onSwitchSurfaceForAdPlayerChange");
                        if (i != 4 && i != 3 && (anonymousClass1456 = this.LIZ.LJ) != null) {
                            anonymousClass1456.LIZIZ = PlayerIntegratedState.INTEGRATED;
                            return;
                        }
                        return;
                    }
                }
                if (!AwemeRawAdExtensions.LJIIZILJ(str)) {
                    return;
                }
                AnonymousClass1456 anonymousClass14562 = this.LIZ.LJ;
                if (anonymousClass14562 != null && (aweme = anonymousClass14562.LIZ) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid)) {
                    return;
                }
                this.LIZ.LJIILLIIL(null, "onSwitchSurfaceForAdPlayerChange");
                AnonymousClass1456 anonymousClass14563 = this.LIZ.LJ;
                if (anonymousClass14563 == null) {
                    return;
                }
                anonymousClass14563.LIZIZ = PlayerIntegratedState.HAS_INTEGRATED_AD_PLAYING;
            }
        };
        this.LJIIL = r11;
        this.LJIILIIL = new C20111113fm(midAdParam, r10, r11, new InterfaceC20111213fn() { // from class: X.144t
            @Override // X.InterfaceC20111213fn
            public final void LIZ() {
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.LJI.remove(MidAdLoadStep.AD_PLAYER_INIT_FAILED);
                if (c202489144u2.LIZ != MidAdLoadStep.AD_PLAY_SUCCESS) {
                    c202489144u2.LIZ = MidAdLoadStep.AD_PLAYER_INIT_COMPLETED;
                }
                c202489144u2.LIZLLL = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
            @Override // X.InterfaceC20111213fn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() {
                /*
                    r4 = this;
                    X.144w r3 = r4.LIZ
                    X.1456 r2 = r3.LJ
                    r1 = 0
                    if (r2 == 0) goto L19
                    com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState r0 = r2.LIZIZ
                    if (r0 == 0) goto L13
                    if (r2 == 0) goto Lf
                    com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState r1 = r2.LIZIZ
                Lf:
                    com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState r0 = com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState.NOT_INTEGRATED
                    if (r1 != r0) goto L19
                L13:
                    if (r2 == 0) goto L19
                    com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState r0 = com.ss.android.ugc.aweme.longvideoplus.ad.common.PlayerIntegratedState.INTEGRATED
                    r2.LIZIZ = r0
                L19:
                    X.144u r2 = r3.LJIIIIZZ
                    java.util.Map<com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep, java.lang.String> r1 = r2.LJI
                    com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep r0 = com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep.AD_PLAYER_INIT_FAILED
                    r1.remove(r0)
                    com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep r1 = r2.LIZ
                    com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep r0 = com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep.AD_PLAY_SUCCESS
                    if (r1 == r0) goto L2c
                    com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep r0 = com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MidAdLoadStep.AD_PLAYER_INIT_COMPLETED
                    r2.LIZ = r0
                L2c:
                    r0 = 1
                    r2.LIZLLL = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C202488144t.LIZLLL():void");
            }

            @Override // X.InterfaceC20111213fn
            public final void LIZJ(String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                c202489144u2.getClass();
                Map<MidAdLoadStep, String> map = c202489144u2.LJI;
                MidAdLoadStep midAdLoadStep = MidAdLoadStep.AD_PLAYER_INIT_FAILED;
                map.put(midAdLoadStep, errorMsg);
                if (c202489144u2.LIZ == MidAdLoadStep.AD_PLAYER_INIT_COMPLETED) {
                    c202489144u2.LIZ = midAdLoadStep;
                }
                c202489144u2.LIZLLL = false;
            }

            @Override // X.InterfaceC20111213fn
            public final void LIZIZ(boolean z) {
                ISimPlayer iSimPlayer;
                ISimPlayer.IPlayState playState;
                if (this.LIZ.LJIIIZ() && z && (iSimPlayer = this.LIZ.LIZ.LJII) != null && (playState = iSimPlayer.getPlayState()) != null && playState.isPlaying()) {
                    this.LIZ.LJIL(AdPlayState.PLAY);
                    this.LIZ.LJIIIIZZ.LIZ();
                }
            }

            @Override // X.InterfaceC20111213fn
            public final void LJ(ReleaseAdPlayerReason reason) {
                String aid;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(reason, "reason");
                if (reason == ReleaseAdPlayerReason.DISLIKE_AD) {
                    C202489144u c202489144u2 = this.LIZ.LJIIIIZZ;
                    Map<MidAdLoadStep, String> map = c202489144u2.LJI;
                    MidAdLoadStep midAdLoadStep = MidAdLoadStep.DISLIKE_AD;
                    String lowerCase = "DISLIKE_AD".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    map.put(midAdLoadStep, StringsKt__StringsJVMKt.replace$default(lowerCase, "_", " ", false, 4, (Object) null));
                    c202489144u2.LIZ = midAdLoadStep;
                    c202489144u2.LIZJ("dislikeAd");
                    Set<String> set = AnonymousClass1451.LIZ;
                    AnonymousClass1456 anonymousClass1456 = this.LIZ.LJ;
                    if (anonymousClass1456 == null || (aweme = anonymousClass1456.LIZ) == null || (aid = aweme.getAid()) == null) {
                        aid = "";
                    }
                    AnonymousClass1451.LIZ.add(aid);
                    C202491144w c202491144w = this.LIZ;
                    c202491144w.LJ = null;
                    c202491144w.LJJ();
                } else if (reason == ReleaseAdPlayerReason.ENTER_INTERSTITIAL_AD_FREE_SCENE) {
                    C202489144u c202489144u3 = this.LIZ.LJIIIIZZ;
                    Map<MidAdLoadStep, String> map2 = c202489144u3.LJI;
                    MidAdLoadStep midAdLoadStep2 = MidAdLoadStep.ENTER_INTERSTITIAL_AD_FREE_SCENE;
                    String lowerCase2 = "ENTER_INTERSTITIAL_AD_FREE_SCENE".toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    map2.put(midAdLoadStep2, StringsKt__StringsJVMKt.replace$default(lowerCase2, "_", " ", false, 4, (Object) null));
                    c202489144u3.LIZ = midAdLoadStep2;
                    c202489144u3.LIZJ("enterInterstitialAdFreeScene");
                }
                this.LIZ.LJIIZILJ(new C817310Vv4(AdHintType.MAIN_CONTENT_PLAYING), "releaseAdPlayer");
            }
        }, new InterfaceC20111413fp() { // from class: X.13ui
            @Override // X.InterfaceC20111413fp
            public final boolean LIZ() {
                return AnonymousClass1454.LIZIZ.LJFF();
            }
        });
        Fragment fragment = midAdParam.LIZIZ;
        if (fragment != null) {
            this.LIZJ = (AnonymousClass1457) ViewModelProviders.of(fragment).get(AnonymousClass1457.class);
        }
    }

    public final void LJIILJJIL(String str) {
        String aid;
        PlayerIntegratedState playerIntegratedState;
        AdHintType adHintType;
        Aweme aweme;
        String aid2;
        ISimPlayer iSimPlayer;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        C202489144u c202489144u;
        Set<String> set = AnonymousClass1451.LIZ;
        String strLJIJ = LJIJ();
        Aweme aweme2 = this.LIZ.LIZ;
        String str2 = "";
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        AnonymousClass1456 anonymousClass1456LIZJ = AnonymousClass1451.LIZJ(strLJIJ, aid);
        C817310Vv4 c817310Vv4 = null;
        if (anonymousClass1456LIZJ != null && (c202489144u = anonymousClass1456LIZJ.LIZLLL) != null) {
            this.LJIIIIZZ = c202489144u;
        }
        C202489144u c202489144u2 = this.LJIIIIZZ;
        String enterFrom = this.LIZ.LJ;
        c202489144u2.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        c202489144u2.LJFF = enterFrom;
        String previousPage = this.LIZ.LIZLLL;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (AnonymousClass1454.LIZIZ.LJFF() && (iSimPlayer = this.LIZ.LJII) != null && (videoInfoProvider = iSimPlayer.getVideoInfoProvider()) != null && videoInfoProvider.LJJII() != null) {
            LIZJ(ReleaseAdPlayerReason.ENTER_INTERSTITIAL_AD_FREE_SCENE);
            return;
        }
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null && anonymousClass1456.LIZ != null) {
            if (anonymousClass1456 != null && (aweme = anonymousClass1456.LIZ) != null && (aid2 = aweme.getAid()) != null) {
                str2 = aid2;
            }
            if (AnonymousClass1451.LIZ.contains(str2)) {
                LIZJ(ReleaseAdPlayerReason.DISLIKE_AD);
                return;
            }
        }
        this.LJ = anonymousClass1456LIZJ;
        if (anonymousClass1456LIZJ == null || (playerIntegratedState = anonymousClass1456LIZJ.LIZIZ) == null) {
            playerIntegratedState = PlayerIntegratedState.NOT_INTEGRATED;
        }
        if (playerIntegratedState == PlayerIntegratedState.HAS_INTEGRATED_AD_PLAYING) {
            LJIILLIIL(null, str);
            return;
        }
        if (anonymousClass1456LIZJ != null && (adHintType = anonymousClass1456LIZJ.LIZJ) != null && adHintType != AdHintType.MID_ADS_PLAYING) {
            c817310Vv4 = new C817310Vv4(adHintType);
        }
        LJIIZILJ(c817310Vv4, str);
    }

    @Override // X.InterfaceC1684460tpJ
    public final void LIZJ(final ReleaseAdPlayerReason reason) {
        final PlayerIntegratedState playerIntegratedState;
        Aweme aweme;
        final boolean z;
        Aweme aweme2;
        final boolean z2;
        Aweme aweme3;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData;
        String aid;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        String aid2;
        AnonymousClass1457 anonymousClass1457;
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("manualReleaseAdPlayer, reason: ");
        sb.append(reason.name());
        ALog.i(str, StringBuilderCache.release(sb));
        AnonymousClass1450 anonymousClass1450 = this.LIZ;
        final String enterFrom = anonymousClass1450.LJ;
        final String previousPage = anonymousClass1450.LIZLLL;
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 == null || (playerIntegratedState = anonymousClass1456.LIZIZ) == null) {
            playerIntegratedState = PlayerIntegratedState.NOT_INTEGRATED;
        }
        if (anonymousClass1456 != null) {
            aweme = anonymousClass1456.LIZ;
        } else {
            aweme = null;
        }
        if (aweme != null) {
            z = true;
        } else {
            z = false;
        }
        C20111113fm c20111113fm = this.LJIILIIL;
        if (anonymousClass1456 != null) {
            aweme2 = anonymousClass1456.LIZ;
        } else {
            aweme2 = null;
        }
        if (!c20111113fm.LJI && !c20111113fm.LIZIZ(aweme2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(playerIntegratedState, "playerIntegratedState");
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.13ul
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object obj;
                HashMap map = new HashMap();
                String str2 = enterFrom;
                String str3 = previousPage;
                PlayerIntegratedState playerIntegratedState2 = playerIntegratedState;
                boolean z3 = z;
                boolean z4 = z2;
                ReleaseAdPlayerReason releaseAdPlayerReason = reason;
                map.put("enter_from", str2);
                map.put("previous_page", str3);
                String strName = playerIntegratedState2.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                map.put("player_integrated_state", lowerCase);
                String str4 = ProfileManager.VERSION;
                if (!z3) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map.put("has_ad_data", obj);
                if (!z4) {
                    str4 = "0";
                }
                map.put("is_ad_player_init", str4);
                String lowerCase2 = releaseAdPlayerReason.name().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                map.put(MiPushCommandMessage.KEY_REASON, lowerCase2);
                map.put("interstitial_ad_free_scene", AnonymousClass1454.LIZIZ.LJIIZILJ());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("interstitial_ad_force_release_monitor", map, "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor", "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor$adForceReleaseMonitor$1", "run", "()V", "0");
            }
        });
        if (LJIIIZ() && (anonymousClass1457 = this.LIZJ) != null) {
            anonymousClass1457.g = "other";
        }
        C20111113fm c20111113fm2 = this.LJIILIIL;
        AnonymousClass1456 anonymousClass14562 = this.LJ;
        if (anonymousClass14562 != null) {
            aweme3 = anonymousClass14562.LIZ;
        } else {
            aweme3 = null;
        }
        c20111113fm2.getClass();
        if (c20111113fm2.LJI || c20111113fm2.LIZIZ(aweme3)) {
            c20111113fm2.LJI = false;
            ISimPlayer iSimPlayer = c20111113fm2.LIZ.LJII;
            if (iSimPlayer != null) {
                iSimPlayer.clearMidRollAd();
            }
            c20111113fm2.LJII = true;
            c20111113fm2.LIZLLL.LJ(reason);
        }
        AnonymousClass1456 anonymousClass14563 = this.LJ;
        if (anonymousClass14563 != null && anonymousClass14563.LIZ != null) {
            String str2 = "";
            if (reason == ReleaseAdPlayerReason.DISLIKE_AD) {
                this.LJ = null;
                AnonymousClass1457 anonymousClass14572 = this.LIZJ;
                if (anonymousClass14572 != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                    Aweme aweme4 = this.LIZ.LIZ;
                    if (aweme4 != null && (aid2 = aweme4.getAid()) != null) {
                        str2 = aid2;
                    }
                    mutableLiveData2.setValue(new Pair<>(str2, null));
                    return;
                }
                return;
            }
            if (reason != ReleaseAdPlayerReason.ENTER_INTERSTITIAL_AD_FREE_SCENE) {
                return;
            }
            if (anonymousClass14563 != null) {
                anonymousClass14563.LIZ = null;
                anonymousClass14563.LIZIZ = PlayerIntegratedState.NOT_INTEGRATED;
                anonymousClass14563.LIZJ = AdHintType.MAIN_CONTENT_PLAYING;
            }
            AnonymousClass1457 anonymousClass14573 = this.LIZJ;
            if (anonymousClass14573 == null || (mutableLiveData = anonymousClass14573.c) == null) {
                return;
            }
            Aweme aweme5 = this.LIZ.LIZ;
            if (aweme5 != null && (aid = aweme5.getAid()) != null) {
                str2 = aid;
            }
            mutableLiveData.setValue(new Pair<>(str2, null));
        }
    }

    public final void LJIIZILJ(C817310Vv4 c817310Vv4, String source) {
        MutableLiveData<C817310Vv4> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        View view;
        VideoSurfaceHolder videoSurfaceHolder;
        View view2;
        Intrinsics.checkNotNullParameter(source, "source");
        C202494144z c202494144z = this.LJIIJ;
        c202494144z.getClass();
        View view3 = c202494144z.LJFF;
        View view4 = null;
        if (view3 != null) {
            Object parent = view3.getParent();
            if ((parent instanceof View) && (view = (View) parent) != null && (videoSurfaceHolder = c202494144z.LIZ.LJIIIIZZ) != null && (view2 = videoSurfaceHolder.getView()) != null && c202494144z.LJI != null) {
                float fLIZ = ScreenUtils.LIZ(view2.getContext()) * 4.0f;
                if (view2.getTranslationX() == fLIZ || view.getTranslationX() != fLIZ || view3.getTranslationX() != fLIZ || view3.getVisibility() != 4) {
                    String str = c202494144z.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showMainVideoView, source: ");
                    sb.append(source);
                    ALog.i(str, StringBuilderCache.release(sb));
                    VideoSurfaceHolder videoSurfaceHolder2 = c202494144z.LIZ.LJIIIIZZ;
                    if (videoSurfaceHolder2 != null) {
                        videoSurfaceHolder2.LJIILJJIL();
                    }
                    if (Intrinsics.areEqual(source, "onSwitchSurfaceForAdPlayerChange")) {
                        VideoSurfaceHolder videoSurfaceHolder3 = c202494144z.LIZ.LJIIIIZZ;
                        if (videoSurfaceHolder3 != null) {
                            view4 = videoSurfaceHolder3.getView();
                        }
                        c202494144z.LIZ(view4);
                    }
                }
            }
        }
        AnonymousClass1457 anonymousClass1457 = this.LIZJ;
        if (anonymousClass1457 != null && (mutableLiveData2 = anonymousClass1457.a) != null) {
            mutableLiveData2.setValue(Boolean.FALSE);
        }
        if (c817310Vv4 == null) {
            c817310Vv4 = new C817310Vv4(AdHintType.MAIN_CONTENT_PLAYING);
        }
        AnonymousClass1457 anonymousClass14572 = this.LIZJ;
        if (anonymousClass14572 != null && (mutableLiveData = anonymousClass14572.b) != null) {
            mutableLiveData.setValue(c817310Vv4);
        }
        AnonymousClass1456 anonymousClass1456 = this.LJ;
        if (anonymousClass1456 != null) {
            anonymousClass1456.LIZJ = c817310Vv4.LIZ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(X.C817310Vv4 r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C202491144w.LJIILLIIL(X.0Vv4, java.lang.String):void");
    }

    @Override // X.InterfaceC1682110tlW
    public final void LJIIJ(long j, long j2, String str) {
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        String aid = null;
        if (str != null) {
            Aweme aweme = this.LIZ.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (Intrinsics.areEqual(str, aid) && j2 > 0) {
                this.LJI = j2;
            }
        }
        Aweme aweme2 = this.LIZ.LIZ;
        if (aweme2 != null && (videoInsertionAdConfig = aweme2.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
            long jLongValue = l.longValue();
            if (AnonymousClass1454.LIZIZ.LJFF()) {
                return;
            }
            AnonymousClass1456 anonymousClass1456 = this.LJ;
            if ((anonymousClass1456 == null || anonymousClass1456.LIZ == null) && jLongValue - MLVideoMidAdsSetting.LIZ().LJFF() <= j && j < jLongValue) {
                LJIJI();
            }
        }
    }

    @Override // X.InterfaceC1682110tlW
    public final void LJFF(long j, long j2, String str) {
        Video video;
        VideoInsertionAdConfig videoInsertionAdConfig;
        List<Long> list;
        Long l;
        VideoInsertionAdConfig videoInsertionAdConfig2;
        String aid;
        int i;
        String aid2;
        String aid3;
        Aweme aweme;
        Aweme aweme2;
        C817310Vv4 c817310Vv4;
        Aweme aweme3;
        Long lValueOf = Long.valueOf(j2);
        if (lValueOf.longValue() > 0) {
            String aid4 = null;
            if (1 != 0) {
                lValueOf.longValue();
                Aweme aweme4 = this.LIZ.LIZ;
                if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                    Long lValueOf2 = Long.valueOf(video.getDuration());
                    if (lValueOf2.longValue() > 0) {
                        long jLongValue = lValueOf2.longValue();
                        Aweme aweme5 = this.LIZ.LIZ;
                        if (aweme5 != null && (videoInsertionAdConfig = aweme5.insertionAdConfig) != null && (list = videoInsertionAdConfig.insertTime) != null && (l = (Long) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                            long jLongValue2 = l.longValue();
                            Aweme aweme6 = this.LIZ.LIZ;
                            if (aweme6 != null && (videoInsertionAdConfig2 = aweme6.insertionAdConfig) != null) {
                                long j3 = videoInsertionAdConfig2.forceViewTime;
                                if (str != null) {
                                    AnonymousClass1456 anonymousClass1456 = this.LJ;
                                    if (anonymousClass1456 != null && (aweme3 = anonymousClass1456.LIZ) != null) {
                                        aid = aweme3.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    if (Intrinsics.areEqual(str, aid)) {
                                        i = 0;
                                        LJIILLIIL(LJIILL(jLongValue, jLongValue2, j2, j, j3), "onPlayProgressChanged");
                                    } else {
                                        i = 0;
                                        if (str == null) {
                                            return;
                                        }
                                    }
                                    Aweme aweme7 = this.LIZ.LIZ;
                                    if (aweme7 != null) {
                                        aid2 = aweme7.getAid();
                                    } else {
                                        aid2 = null;
                                    }
                                    if (Intrinsics.areEqual(str, aid2)) {
                                        if (RangesKt___RangesKt.coerceAtLeast(jLongValue2 - MLVideoMidAdsSetting.LIZ().LIZIZ(), 0L) <= j && j < jLongValue2) {
                                            c817310Vv4 = new C817310Vv4(AdHintType.ENTER_MID_ADS_HINT);
                                        } else {
                                            c817310Vv4 = new C817310Vv4(AdHintType.MAIN_CONTENT_PLAYING);
                                        }
                                        LJIIZILJ(c817310Vv4, "onPlayProgressChanged");
                                    }
                                    Aweme aweme8 = this.LIZ.LIZ;
                                    if (aweme8 != null) {
                                        aid3 = aweme8.getAid();
                                    } else {
                                        aid3 = null;
                                    }
                                    if (Intrinsics.areEqual(str, aid3)) {
                                        this.LIZ.LJIIJ.invoke(Long.valueOf(j), Long.valueOf(jLongValue));
                                        return;
                                    }
                                    AnonymousClass1456 anonymousClass14562 = this.LJ;
                                    if (anonymousClass14562 != null && (aweme2 = anonymousClass14562.LIZ) != null) {
                                        aid4 = aweme2.getAid();
                                    }
                                    if (!Intrinsics.areEqual(str, aid4)) {
                                        return;
                                    }
                                    Set<String> set = AnonymousClass1451.LIZ;
                                    AnonymousClass1456 anonymousClass14563 = this.LJ;
                                    if (anonymousClass14563 != null && (aweme = anonymousClass14563.LIZ) != null) {
                                        PlayProgressStruct playProgressStruct = aweme.playProgress;
                                        if (playProgressStruct == null) {
                                            aweme.playProgress = new PlayProgressStruct(Long.valueOf(j), Long.valueOf(System.currentTimeMillis() / 1000), "", Integer.valueOf(i));
                                        } else {
                                            playProgressStruct.playProgress = j;
                                            playProgressStruct.lastModifiedTime = System.currentTimeMillis() / 1000;
                                        }
                                        aweme.progressFrom = 2;
                                    }
                                    this.LIZ.LJIIJ.invoke(Long.valueOf(jLongValue2 + 1000), Long.valueOf(jLongValue));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static C817310Vv4 LJIILL(long j, long j2, long j3, long j4, long j5) {
        long j6 = 1000;
        int i = (int) (j4 / j6);
        boolean z = false;
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((int) (j3 / j6)) - i, 0);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(((int) (j5 / j6)) - i, iCoerceAtLeast);
        float f = (((j2 + j3) + 1000) * 100.0f) / (j + j3);
        AdHintType adHintType = AdHintType.MID_ADS_PLAYING;
        if (iCoerceAtMost <= 0) {
            z = true;
        }
        return new C817310Vv4(adHintType, iCoerceAtLeast, iCoerceAtMost, f, z);
    }
}
