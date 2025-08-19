package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.play.PlayingLayersUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.trial.TrailLessonModule;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AppUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* renamed from: X.0Ww1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843380Ww1 extends AbstractC843400Ww3<C843660WwT> implements InterfaceC2362161HRz {
    public SmartImageView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f2410t;
    public DuxButton u;
    public DuxButton v;
    public DuxButton w;
    public DuxButton x;
    public final List<View> y;
    public final List<View> z;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public C843380Ww1() {
        super(C843660WwT.class);
        this.y = new ArrayList();
        this.z = new ArrayList();
    }

    @Override // X.AbstractC843400Ww3, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        Context context;
        InterfaceC843780Wwf interfaceC843780WwfLIZ;
        Intrinsics.checkNotNullParameter(this, "listener");
        QUIManager qUIManager = this.o;
        if (qUIManager != null && (context = qUIManager.context()) != null && (interfaceC843780WwfLIZ = C842160Wu3.LIZ(context)) != null) {
            interfaceC843780WwfLIZ.LIZ(this);
        }
    }

    public final boolean w0() {
        if (!Intrinsics.areEqual(String.valueOf(V()), AccountUtils.LIZ()) && q0()) {
            return false;
        }
        return true;
    }

    public final void v0() {
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        C398460Fd3.LIZ("click_buy", o0().Zk1());
        if (!q0()) {
            return;
        }
        if (C842180Wu5.LIZJ(this) && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            interfaceC843780WwfLIZIZ.LJII(false);
        }
        SmartRouter.buildRoute(AppUtils.LIZ(), r0()).open();
    }

    public final void x0() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ2 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ2 != null && (videoStateInquirer = interfaceC843780WwfLIZIZ2.getVideoStateInquirer()) != null && !videoStateInquirer.isVideoPlayCompleted() && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            interfaceC843780WwfLIZIZ.seek(0.0f);
        }
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ3 = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ3 != null) {
            interfaceC843780WwfLIZIZ3.resume();
        }
        QUIManager uiManager = getQContext().getUiManager();
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        uiManager.setVisibility(PlayingLayersUIModule.class, 0);
        C398460Fd3.LIZ("click_retrial", o0().Zk1());
    }

    @Override // X.AbstractC843400Ww3
    public final void u0() {
        this.r = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.mtb);
        this.s = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3hd_res_0x7f0abf81);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3he_res_0x7f0abf82);
        this.f2410t = duxTextView;
        ((ArrayList) this.y).add(duxTextView);
        ((ArrayList) this.z).add(this.s);
        this.u = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cc3);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cc4);
        this.v = duxButton;
        ((ArrayList) this.y).add(duxButton);
        ((ArrayList) this.z).add(this.u);
        this.w = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cb9);
        this.x = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.cb__res_0x7f0a1397);
        DuxButton duxButton2 = this.w;
        if (duxButton2 != null) {
            duxButton2.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f11142a));
        }
        DuxButton duxButton3 = this.x;
        if (duxButton3 != null) {
            duxButton3.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f11142a));
        }
        ((ArrayList) this.y).add(this.x);
        ((ArrayList) this.z).add(this.w);
        DuxButton duxButton4 = this.u;
        if (duxButton4 != null) {
            ViewGroup.LayoutParams layoutParams = duxButton4.getLayoutParams();
            if (layoutParams != null) {
                if (C842180Wu5.LIZJ(this)) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton4, layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        DuxButton duxButton5 = this.w;
        if (duxButton5 != null) {
            ViewGroup.LayoutParams layoutParams2 = duxButton5.getLayoutParams();
            if (layoutParams2 != null) {
                if (C842180Wu5.LIZJ(this)) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 165, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BalanceExecutionNormalLow.ID, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxButton5, layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        DuxButton duxButton6 = this.u;
        if (duxButton6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton6, new ACListenerS40S0100000_2(this, 1100));
        }
        DuxButton duxButton7 = this.v;
        if (duxButton7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton7, new ACListenerS40S0100000_2(this, 1101));
        }
        DuxButton duxButton8 = this.w;
        if (duxButton8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton8, new ACListenerS40S0100000_2(this, 1102));
        }
        DuxButton duxButton9 = this.x;
        if (duxButton9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton9, new ACListenerS40S0100000_2(this, 1103));
        }
    }

    @Override // X.AbstractC843400Ww3
    public final void s0(QModel qModel) {
        LessonState lessonState;
        C843660WwT c843660WwT = (C843660WwT) qModel;
        if (c843660WwT != null) {
            lessonState = c843660WwT.a;
        } else {
            lessonState = null;
        }
        y0(C842180Wu5.LIZJ(this), lessonState);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.AbstractC843400Ww3, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        Context context;
        InterfaceC843780Wwf interfaceC843780WwfLIZ;
        super.mustBind(qModel, qUIManager);
        QUIManager qUIManager2 = this.o;
        if (qUIManager2 != null && (context = qUIManager2.context()) != null && (interfaceC843780WwfLIZ = C842160Wu3.LIZ(context)) != null) {
            interfaceC843780WwfLIZ.LJIILIIL(this);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (this.p && Intrinsics.areEqual(p0(), Boolean.TRUE) && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            interfaceC843780WwfLIZIZ.setSensorEnabled(true);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) throws JSONException {
        HashMap<String, String> map;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C843660WwT c843660WwT = (C843660WwT) this.n;
        if (c843660WwT != null && Intrinsics.areEqual(c843660WwT.c, Boolean.TRUE) && this.o != null && this.p) {
            y0(C842180Wu5.LIZJ(this), e0());
            if (C842180Wu5.LJI(this) && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
                interfaceC843780WwfLIZIZ.setSensorEnabled(false);
            }
            C843660WwT c843660WwT2 = (C843660WwT) this.n;
            if (c843660WwT2 != null) {
                map = c843660WwT2.e;
            } else {
                map = null;
            }
            C398460Fd3.LIZ("show", map);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        C843660WwT c843660WwT;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (this.p && (c843660WwT = (C843660WwT) this.n) != null && Intrinsics.areEqual(c843660WwT.c, Boolean.TRUE) && this.o != null) {
            y0(C842180Wu5.LIZJ(this), e0());
            if (C842180Wu5.LJI(this) && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
                interfaceC843780WwfLIZIZ.setSensorEnabled(false);
            }
            QUIManager uiManager = this.o;
            Intrinsics.checkNotNull(uiManager);
            Intrinsics.checkNotNullParameter(uiManager, "uiManager");
            uiManager.setVisibility(TrailLessonModule.class, 0);
        }
    }

    public final void y0(boolean z, LessonState lessonState) {
        DuxTextView.TextSpec textSpec;
        List<ImageInfo> squareCoverBlur;
        if (lessonState == null) {
            return;
        }
        if (C842180Wu5.LJIIJ(this)) {
            Iterator it = ((ArrayList) this.y).iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                }
            }
            Iterator it2 = ((ArrayList) this.z).iterator();
            while (it2.hasNext()) {
                View view2 = (View) it2.next();
                if (view2 != null) {
                    ViewExtensionsKt.makeGone(view2);
                }
            }
        } else {
            Iterator it3 = ((ArrayList) this.z).iterator();
            while (it3.hasNext()) {
                View view3 = (View) it3.next();
                if (view3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(view3);
                }
            }
            Iterator it4 = ((ArrayList) this.y).iterator();
            while (it4.hasNext()) {
                View view4 = (View) it4.next();
                if (view4 != null) {
                    ViewExtensionsKt.makeGone(view4);
                }
            }
        }
        LessonTrialType trial = lessonState.getTrial();
        boolean z2 = false;
        if (trial != null && trial.disallowTrial()) {
            z2 = true;
        }
        if (z2) {
            if (w0()) {
                DuxTextView duxTextView = this.s;
                if (duxTextView != null) {
                    duxTextView.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111455));
                }
                DuxTextView duxTextView2 = this.f2410t;
                if (duxTextView2 != null) {
                    duxTextView2.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111455));
                }
            } else {
                DuxTextView duxTextView3 = this.s;
                if (duxTextView3 != null) {
                    duxTextView3.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111408));
                }
                DuxTextView duxTextView4 = this.f2410t;
                if (duxTextView4 != null) {
                    duxTextView4.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111408));
                }
            }
            Course course = m0().hl1().getCourse();
            if (course != null) {
                squareCoverBlur = course.getSquareCoverBlur();
            } else {
                squareCoverBlur = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C843810Wwi.LIZ(squareCoverBlur));
            lightenImageRequestBuilderLoad.into(this.r);
            lightenImageRequestBuilderLoad.display();
            DuxButton duxButton = this.u;
            if (duxButton != null) {
                ViewExtensionsKt.makeGone(duxButton);
            }
            DuxButton duxButton2 = this.v;
            if (duxButton2 != null) {
                ViewExtensionsKt.makeGone(duxButton2);
            }
            SmartImageView smartImageView = this.r;
            if (smartImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(smartImageView);
            }
        } else {
            if (w0()) {
                DuxTextView duxTextView5 = this.s;
                if (duxTextView5 != null) {
                    duxTextView5.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111455));
                }
                DuxTextView duxTextView6 = this.f2410t;
                if (duxTextView6 != null) {
                    duxTextView6.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111455));
                }
            } else {
                DuxTextView duxTextView7 = this.s;
                if (duxTextView7 != null) {
                    duxTextView7.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111456));
                }
                DuxTextView duxTextView8 = this.f2410t;
                if (duxTextView8 != null) {
                    duxTextView8.setText(QPresenterKt.getContext(this).getString(R.string.__res_0x7f111456));
                }
            }
            SmartImageView smartImageView2 = this.r;
            if (smartImageView2 != null) {
                ViewExtensionsKt.makeGone(smartImageView2);
            }
            if (C842180Wu5.LJIIJ(this)) {
                DuxButton duxButton3 = this.v;
                if (duxButton3 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxButton3);
                }
            } else {
                DuxButton duxButton4 = this.u;
                if (duxButton4 != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxButton4);
                }
            }
        }
        DuxTextView duxTextView9 = this.s;
        if (duxTextView9 != null) {
            if (z) {
                textSpec = DuxTextView.TextSpec.H2;
            } else {
                textSpec = DuxTextView.TextSpec.H3;
            }
            duxTextView9.setTextSpec(textSpec);
        }
        DuxTextView duxTextView10 = this.f2410t;
        if (duxTextView10 != null) {
            duxTextView10.setTextSpec(DuxTextView.TextSpec.H2);
        }
        if (w0()) {
            DuxButton duxButton5 = this.w;
            if (duxButton5 != null) {
                ViewExtensionsKt.makeGone(duxButton5);
            }
            DuxButton duxButton6 = this.x;
            if (duxButton6 != null) {
                ViewExtensionsKt.makeGone(duxButton6);
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        LessonState lessonState;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (this.p) {
            C843660WwT c843660WwT = (C843660WwT) this.n;
            if (c843660WwT != null) {
                lessonState = c843660WwT.a;
            } else {
                lessonState = null;
            }
            y0(z, lessonState);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (!this.p || (!videoStateInquirer.isVideoPlayCompleted() && videoStateInquirer.LJII().b != EPPlayerState.STATE_STOPPED)) {
            return false;
        }
        return C842180Wu5.LJI(this);
    }
}
