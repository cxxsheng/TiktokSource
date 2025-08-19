package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.topcontrol;

import X.AbstractC1443570nYm;
import X.C05F3;
import X.C0C62;
import X.C0CCE;
import X.C0PR0;
import X.C0PR1;
import X.C0PR3;
import X.C0PSC;
import X.C0PSE;
import X.C0PSP;
import X.C0PSQ;
import X.C0PVZ;
import X.C0PWP;
import X.C0PWW;
import X.C1615680s2N;
import X.C1634230sWI;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269830Ab4;
import X.C270760AcZ;
import X.C271160AdD;
import X.C298690BgW;
import X.C307620Buv;
import X.C309360Bxj;
import X.C648360POl;
import X.C649220PRt;
import X.C649230PRu;
import X.C649240PRv;
import X.C649260PRx;
import X.C649270PRy;
import X.C649280PRz;
import X.C650330PWa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentControlTopBarWidget extends C0PR3 {
    public final InterfaceC649360PSh d;
    public final TopPauseStartFunctionItem g;
    public final C649270PRy i;
    public final C649260PRx k;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f6717m;
    public ImageView n;
    public ImageView o;
    public View p;
    public final boolean e = true;
    public final C649220PRt f = new C649220PRt("shortcut");
    public final C649240PRv h = new C649240PRv(this, "shortcut");
    public final C649280PRz j = new Object() { // from class: X.0PRz
    };
    public final TopChallengeFunctionItem l = new TopChallengeFunctionItem(true);
    public final CompositeDisposable q = new CompositeDisposable();

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (this.e) {
            return R.layout.__res_0x7f0d3d8d;
        }
        return R.layout.__res_0x7f0d3d84;
    }

    @Override // X.C0PR3, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C0PSC c0pscLIZIZ;
        super.onDestroy();
        this.g.getClass();
        this.k.getClass();
        getClass();
        this.h.getClass();
        this.i.LJI.dispose();
        TopChallengeFunctionItem topChallengeFunctionItem = this.l;
        topChallengeFunctionItem.getClass();
        if (C0PR0.d != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null) {
            c0pscLIZIZ.Wp(topChallengeFunctionItem);
        }
        topChallengeFunctionItem.d.clear();
        this.q.dispose();
    }

    public final void Kg() {
        ImageView imageView = (ImageView) findViewById(R.id.jpd);
        this.n = imageView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        C649260PRx c649260PRx = this.k;
        ImageView imageView2 = this.n;
        c649260PRx.LIZLLL = imageView2;
        if (imageView2 != null) {
            UtilityKotlinExtentionsKt.LJI(imageView2);
        }
        ImageView imageView3 = c649260PRx.LIZLLL;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, C05F3.LIZ(500L, new ALambdaS899S0100000_15(c649260PRx, 545)));
        }
        InterfaceC649360PSh interfaceC649360PSh = c649260PRx.LIZIZ;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.Yg0(c649260PRx.LIZ, new AObjectS153S0100000_15(c649260PRx, 148), false);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe2;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe3;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged;
        Disposable disposableSubscribe4;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr2;
        Disposable disposableSubscribe5;
        ViewGroup.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        View view;
        ViewGroup.LayoutParams layoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ConstraintLayout.LayoutParams layoutParams6;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl12;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged2;
        InterfaceC918970Zue interfaceC918970Zue;
        ViewGroup.LayoutParams layoutParams7;
        super.onCreate();
        this.f6717m = (ImageView) findViewById(R.id.jpc);
        this.o = (ImageView) findViewById(R.id.jpb);
        this.p = findViewById(R.id.jpe);
        C649220PRt c649220PRt = this.f;
        ImageView imageView = (ImageView) findViewById(R.id.jo6);
        c649220PRt.LIZIZ = imageView;
        if (imageView != null) {
            UtilityKotlinExtentionsKt.LJI(imageView);
        }
        ImageView imageView2 = c649220PRt.LIZIZ;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(c649220PRt, 540)));
        }
        KtvContext.L1.getClass();
        RxUtilKt.LIZIZ(C0PWP.LJI().gl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c649220PRt, 541), 239)), c649220PRt.LIZJ);
        TopPauseStartFunctionItem topPauseStartFunctionItem = this.g;
        topPauseStartFunctionItem.LJ = this.f6717m;
        topPauseStartFunctionItem.LIZ();
        InterfaceC649360PSh interfaceC649360PSh = topPauseStartFunctionItem.LIZIZ;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.Yg0(topPauseStartFunctionItem.LIZ, new AObjectS153S0100000_15(topPauseStartFunctionItem, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), false);
        }
        if ((C270760AcZ.LJIIIIZZ() || KtvUtilsKt.LJ()) && C0PSE.LIZJ()) {
            this.l.LIZIZ(this.contentView);
        } else {
            Kg();
        }
        if (this.e) {
            View viewFindViewById = findViewById(R.id.wxm);
            C0PSP.e.getClass();
            if (C0PSQ.LJ()) {
                viewFindViewById.setVisibility(0);
                ImageView imageView3 = this.n;
                if (imageView3 != null) {
                    imageView3.setVisibility(0);
                }
                ImageView imageView4 = this.f6717m;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            } else {
                viewFindViewById.setVisibility(8);
                ImageView imageView5 = this.n;
                if (imageView5 != null) {
                    imageView5.setVisibility(8);
                }
                ImageView imageView6 = this.f6717m;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
                ImageView imageView7 = this.o;
                if (imageView7 != null) {
                    layoutParams7 = imageView7.getLayoutParams();
                } else {
                    layoutParams7 = null;
                }
                Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                layoutParams8.rightMargin = 0;
                ImageView imageView8 = this.o;
                if (imageView8 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView8, layoutParams8);
                }
            }
        } else {
            ImageView imageView9 = this.f6717m;
            if (imageView9 != null) {
                imageView9.setVisibility(0);
            }
        }
        C649240PRv c649240PRv = this.h;
        ImageView imageView10 = (ImageView) findViewById(R.id.jpk);
        c649240PRv.LIZJ = imageView10;
        if (imageView10 != null) {
            UtilityKotlinExtentionsKt.LJI(imageView10);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView10, C05F3.LIZ(500L, new ALambdaS899S0100000_15(c649240PRv, 546)));
        }
        c649240PRv.LIZ();
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null) {
            c648360POlLIZ.ll1(c649240PRv.LIZ, false, new AConsumerS102S0100000_15(c649240PRv, ReportExperiment.MASK_REPORT));
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl12 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyAl12.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged2.as(C1634230sWI.LJFF(c649240PRv.LIZ))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c649240PRv, 547), 241));
        }
        C649270PRy c649270PRy = this.i;
        View viewFindViewById2 = findViewById(R.id.jpb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        ImageView iconView = (ImageView) viewFindViewById2;
        c649270PRy.getClass();
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        c649270PRy.LJFF = iconView;
        UtilityKotlinExtentionsKt.LJI(iconView);
        ImageView imageView11 = c649270PRy.LJFF;
        if (imageView11 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView11, C05F3.LIZ(500L, new ALambdaS899S0100000_15(c649270PRy, 543)));
        }
        if (!this.e) {
            C0PSP.e.getClass();
            if (C0PSQ.LJ()) {
                ImageView imageView12 = this.n;
                if (imageView12 != null) {
                    imageView12.setVisibility(0);
                }
                if (!C270760AcZ.LJIIIIZZ()) {
                    ImageView imageView13 = this.n;
                    if (imageView13 != null) {
                        layoutParams3 = imageView13.getLayoutParams();
                    } else {
                        layoutParams3 = null;
                    }
                    if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                        layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    } else {
                        layoutParams4 = null;
                    }
                    ImageView imageView14 = this.n;
                    if (imageView14 != null) {
                        if (layoutParams4 != null) {
                            layoutParams4.endToEnd = 0;
                            layoutParams4.rightToRight = 0;
                            layoutParams4.endToStart = -1;
                            layoutParams4.rightToLeft = -1;
                        } else {
                            layoutParams4 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView14, layoutParams4);
                    }
                    View view2 = this.p;
                    if (view2 != null) {
                        layoutParams5 = view2.getLayoutParams();
                    } else {
                        layoutParams5 = null;
                    }
                    if (layoutParams5 instanceof ConstraintLayout.LayoutParams) {
                        layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5;
                    } else {
                        layoutParams6 = null;
                    }
                    View view3 = this.p;
                    if (view3 != null) {
                        if (layoutParams6 != null) {
                            layoutParams6.rightToRight = 0;
                            layoutParams6.rightToLeft = -1;
                        } else {
                            layoutParams6 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams6);
                    }
                }
            } else {
                if (!C270760AcZ.LJIIIIZZ()) {
                    View viewFindViewById3 = findViewById(R.id.jpb);
                    if (viewFindViewById3 != null) {
                        layoutParams = viewFindViewById3.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                        layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = null;
                    }
                    if (viewFindViewById3 != null) {
                        if (layoutParams2 != null) {
                            layoutParams2.endToEnd = 0;
                            layoutParams2.rightToRight = 0;
                            layoutParams2.endToStart = -1;
                            layoutParams2.rightToLeft = -1;
                        } else {
                            layoutParams2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById3, layoutParams2);
                    }
                }
                ImageView imageView15 = this.n;
                if (imageView15 != null) {
                    imageView15.setVisibility(4);
                }
            }
            if (C270760AcZ.LJIIIIZZ() && C269830Ab4.LJ() && (view = this.p) != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        }
        C649280PRz c649280PRz = this.j;
        View viewFindViewById4 = findViewById(R.id.jo__res_0x7f0a4235);
        c649280PRz.getClass();
        if (!C270760AcZ.LJIIIIZZ()) {
            if (viewFindViewById4 != null) {
                viewFindViewById4.setVisibility(8);
            }
        } else if (viewFindViewById4 != null) {
            viewFindViewById4.setVisibility(0);
            UtilityKotlinExtentionsKt.LJI(viewFindViewById4);
            viewFindViewById4.setTag(Boolean.TRUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, C05F3.LIZ(500L, AFLambdaS357S0000000_5.get$arr$(104)));
        }
        Jg(C0PWP.LJI().Fl1());
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 236));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, this.q);
        }
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (observableObserveCurrentUserAttr2 = iMiddlewareUserCenterUser2.observeCurrentUserAttr()) != null && (disposableSubscribe5 = observableObserveCurrentUserAttr2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 537), 237))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe5, this.q);
        }
        C271160AdD c271160AdD = C298690BgW.f;
        AObjectS153S0100000_15 aObjectS153S0100000_15 = new AObjectS153S0100000_15(this, 145);
        c271160AdD.getClass();
        C271160AdD.LJIIIIZZ(this, aObjectS153S0100000_15);
        C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ2 != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ2.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 538), 237))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.q);
        }
        if (this.e) {
            if (C270760AcZ.LJIIIIZZ() || KtvUtilsKt.LJ()) {
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJJI = C309360Bxj.LJIIJJI(this);
                if (interfaceC1591810rPsLJIIJJI != null && (room = interfaceC1591810rPsLJIIJJI.getRoom()) != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) {
                    C0C62 c0c62LJI = C309360Bxj.LJI(this);
                    if (c0c62LJI != null && (interfaceC1702406epLJJ = c0c62LJI.LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value3.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 539), 237))) != null) {
                        this.q.add(disposableSubscribe2);
                    }
                } else {
                    C0C62 c0c62LJI2 = C309360Bxj.LJI(this);
                    if (c0c62LJI2 != null && (interfaceC1702406epLLIIZ = c0c62LJI2.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 535), 237))) != null) {
                        this.q.add(disposableSubscribe);
                    }
                }
            }
            if (!C270760AcZ.LJIIIIZZ() && C0PSE.LIZJ() && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe3 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 536), 237))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.q);
            }
        }
    }

    public final void Lg(boolean z) {
        if (z) {
            this.l.LIZIZ(this.contentView);
            ImageView imageView = this.n;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.l.b;
        if (imageView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(imageView2);
        }
        Kg();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0PRz] */
    public KtvComponentControlTopBarWidget(InterfaceC649360PSh interfaceC649360PSh) {
        this.d = interfaceC649360PSh;
        this.g = new TopPauseStartFunctionItem(this, interfaceC649360PSh, new C649230PRu(R.drawable.__res_0x7f086e07, R.drawable.__res_0x7f086e02), "shortcut");
        this.i = new C649270PRy(this, interfaceC649360PSh, false, true, "shortcut");
        this.k = new C649260PRx(this, interfaceC649360PSh, "shortcut");
    }

    public final void Jg(boolean z) {
        ImageView imageView;
        C0PVZ curState;
        boolean z2;
        Integer numValueOf;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        if (!this.e) {
            if (!C270760AcZ.LJIIIIZZ() && !com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIIZ() && !z) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else {
                ViewGroup viewGroup2 = this.containerView;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
            }
        }
        this.f.LIZ(z);
        getClass();
        C0PSP.e.getClass();
        if (C0PSQ.LJ()) {
            this.k.LIZIZ(z);
        } else {
            this.g.getClass();
        }
        this.h.getClass();
        C649270PRy c649270PRy = this.i;
        if (z) {
            c649270PRy.getClass();
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.o) != null) {
                mutableLiveData.observe(c649270PRy.LIZ, new AObjectS153S0100000_15(c649270PRy, 146));
            }
            InterfaceC649360PSh interfaceC649360PSh = c649270PRy.LIZIZ;
            MusicPanel musicPanelLIZIZ = null;
            if (interfaceC649360PSh != null && (curState = interfaceC649360PSh.getCurState()) != null && (musicPanelLIZIZ = curState.LIZIZ()) != null && com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZI(musicPanelLIZIZ)) {
                ImageView imageView2 = c649270PRy.LJFF;
                if (imageView2 != null) {
                    imageView2.setAlpha(1.0f);
                }
                ImageView imageView3 = c649270PRy.LJFF;
                if (imageView3 != null) {
                    imageView3.setTag(Boolean.TRUE);
                }
                KtvContext.L1.getClass();
                InterfaceC649050PRc value2 = C0PWP.LJI().tl1().getValue();
                if (value2 != null && (numValueOf = Integer.valueOf(value2.LIZJ())) != null && numValueOf.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c649270PRy.LIZ(z2);
            } else {
                ImageView imageView4 = c649270PRy.LJFF;
                if (imageView4 != null) {
                    imageView4.setAlpha(0.5f);
                }
                ImageView imageView5 = c649270PRy.LJFF;
                if (imageView5 != null) {
                    imageView5.setTag(Boolean.FALSE);
                }
                if (musicPanelLIZIZ != null) {
                    if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIILL(musicPanelLIZIZ)) {
                        ImageView imageView6 = c649270PRy.LJFF;
                        if (imageView6 != null) {
                            imageView6.setSelected(true);
                        }
                    } else if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIILJJIL(musicPanelLIZIZ) && (imageView = c649270PRy.LJFF) != null) {
                        imageView.setSelected(false);
                    }
                }
            }
        } else {
            ImageView imageView7 = c649270PRy.LJFF;
            if (imageView7 != null) {
                imageView7.setAlpha(0.5f);
            }
            ImageView imageView8 = c649270PRy.LJFF;
            if (imageView8 != null) {
                imageView8.setTag(Boolean.FALSE);
            }
            ImageView imageView9 = c649270PRy.LJFF;
            if (imageView9 != null) {
                imageView9.setSelected(false);
            }
        }
        ImageView imageView10 = c649270PRy.LJFF;
        if (imageView10 != null) {
            if (imageView10.isSelected()) {
                if (c649270PRy.LIZLLL) {
                    imageView10.setBackgroundResource(R.drawable.__res_0x7f086e01);
                    return;
                } else {
                    if (!c649270PRy.LIZJ) {
                        return;
                    }
                    C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(imageView10.getContext());
                    c1615680s2NLJIIJJI.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_component_top_bar_origin_open_ic_new.png");
                    c1615680s2NLJIIJJI.LJFF(imageView10);
                    return;
                }
            }
            if (c649270PRy.LIZLLL) {
                imageView10.setBackgroundResource(R.drawable.__res_0x7f086e00);
            } else {
                if (!c649270PRy.LIZJ) {
                    return;
                }
                C1615680s2N c1615680s2NLJIIJJI2 = C1615680s2N.LJIIJJI(imageView10.getContext());
                c1615680s2NLJIIJJI2.LJII("https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ktv_component_top_bar_origin_close_ic_new.png");
                c1615680s2NLJIIJJI2.LJFF(imageView10);
            }
        }
    }
}
