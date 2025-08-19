package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view;

import X.AbstractC1443570nYm;
import X.AbstractC649290PSa;
import X.C05F3;
import X.C0C7H;
import X.C0PQ6;
import X.C0PSA;
import X.C0PSB;
import X.C0PSX;
import X.C0PSY;
import X.C0PWP;
import X.C0XNL;
import X.C1068303zq;
import X.C1621630sBy;
import X.C269530Aaa;
import X.C269570Aae;
import X.C269660Aan;
import X.C269790Ab0;
import X.C269950AbG;
import X.C270760AcZ;
import X.C271160AdD;
import X.C298690BgW;
import X.C307620Buv;
import X.C648360POl;
import X.C649200PRr;
import X.C649320PSd;
import X.InterfaceC1162704Zy;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC271150AdC;
import X.InterfaceC649360PSh;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.chorus.ChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentTopBarControlContainer extends AbstractC649290PSa {
    public static final /* synthetic */ int u = 0;
    public boolean q;
    public Disposable r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6716t;

    @Override // X.AbstractC649290PSa, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    private final InterfaceC1698806eF<Integer> getLinkPlayerStateObserver() {
        return (InterfaceC1698806eF) this.f6716t.getValue();
    }

    private final C0PSY getMKtvCoreListener() {
        return (C0PSY) this.s.getValue();
    }

    @Override // X.AbstractC649290PSa
    public final void LIZLLL() {
        TextView businessSwitch = getBusinessSwitch();
        if (businessSwitch != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(businessSwitch, C05F3.LIZ(500L, new ALambdaS889S0100000_5(this, 181)));
        }
        LJIILIIL();
    }

    @Override // X.AbstractC649290PSa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        KtvContext.L1.getClass();
        InterfaceC649360PSh value = C0PWP.LJI().ol1().getValue();
        if (value != null) {
            value.M61(getMKtvCoreListener());
        }
        C0C7H.LJIIJ().LJIIIZ(getLinkPlayerStateObserver());
    }

    @Override // X.AbstractC649290PSa
    public final void LIZIZ() {
        LinearLayout musicOperateContainer = getMusicOperateContainer();
        if (musicOperateContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(musicOperateContainer);
            MusicOperateType musicOperateType = MusicOperateType.ADJUST;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C0PSA c0psaLIZ = C649200PRr.LIZ(musicOperateType, context);
            getOuterInjectCallback().LIZ();
            c0psaLIZ.a = "request_song";
            LIZ(c0psaLIZ, musicOperateType);
            MusicOperateType musicOperateType2 = MusicOperateType.PAUSE_RESTART;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C0PSA c0psaLIZ2 = C649200PRr.LIZ(musicOperateType2, context2);
            getOuterInjectCallback().LIZ();
            c0psaLIZ2.a = "request_song";
            LIZ(c0psaLIZ2, musicOperateType2);
            MusicOperateType musicOperateType3 = MusicOperateType.CHALLENGE;
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            C0PSA c0psaLIZ3 = C649200PRr.LIZ(musicOperateType3, context3);
            getOuterInjectCallback().LIZ();
            c0psaLIZ3.a = "request_song";
            LIZ(c0psaLIZ3, musicOperateType3);
        }
    }

    public final void LJIIJ() {
        Disposable disposableSubscribe;
        PublishSubject<C0PQ6> publishSubject;
        Disposable disposable = this.r;
        if (disposable != null) {
            getCompositeDisposable().remove(disposable);
        }
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value != null && (publishSubject = value.LJIIIZ) != null) {
            disposableSubscribe = publishSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 533), 228));
        } else {
            disposableSubscribe = null;
        }
        this.r = disposableSubscribe;
        if (disposableSubscribe != null) {
            getCompositeDisposable().add(disposableSubscribe);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            r2 = this;
            X.0C7H r0 = X.C0C7H.LJIIJ()
            boolean r0 = r0.LJIIL()
            if (r0 == 0) goto L15
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LIZJ()
            if (r0 != 0) goto L41
        L15:
            boolean r0 = r2.q
            if (r0 != 0) goto L41
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L29
            r0 = 2131861096(0x7f119e68, float:1.9356055E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L29:
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L34
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.BusinessSwitchState r0 = com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.BusinessSwitchState.MULTI_CHORUS
            r1.setTag(r0)
        L34:
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L40
            r0 = 2131258791(0x7f086da7, float:1.8134435E38)
            r1.setBackgroundResource(r0)
        L40:
            return
        L41:
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L51
            r0 = 2131861124(0x7f119e84, float:1.9356112E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            r1.setText(r0)
        L51:
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L5c
            com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.BusinessSwitchState r0 = com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.BusinessSwitchState.NOT_SING
            r1.setTag(r0)
        L5c:
            android.widget.TextView r1 = r2.getBusinessSwitch()
            if (r1 == 0) goto L40
            r0 = 2131258790(0x7f086da6, float:1.8134433E38)
            r1.setBackgroundResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer.LJIIL():void");
    }

    public final void LJIILIIL() {
        KtvMusic music;
        MusicPanel musicPanelLJ;
        KtvMusic music2;
        String strLJIJ;
        String strLJIJ2;
        KtvMusic music3;
        HSImageView musicCoverIv = getMusicCoverIv();
        String strLJIJJ = null;
        if (musicCoverIv != null && (musicPanelLJ = C0PSX.LJ()) != null && (music2 = musicPanelLJ.getMusic()) != null && (strLJIJ = music2.LJIJ()) != null && strLJIJ.length() != 0) {
            MusicPanel musicPanelLJ2 = C0PSX.LJ();
            if (musicPanelLJ2 != null && (music3 = musicPanelLJ2.getMusic()) != null) {
                strLJIJ2 = music3.LJIJ();
            } else {
                strLJIJ2 = null;
            }
            ImageUtil.loadImageWithRadius(musicCoverIv, IImageModel.CC.genBy(strLJIJ2), 0, 4);
        }
        LJIILJJIL(C0PSX.LIZJ(), C0PSX.LIZLLL());
        TextView musicNameTv = getMusicNameTv();
        if (musicNameTv != null) {
            MusicPanel musicPanelLJ3 = C0PSX.LJ();
            if (musicPanelLJ3 != null && (music = musicPanelLJ3.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            }
            musicNameTv.setText(strLJIJJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r5 = this;
            r5.LJIILIIL()
            X.0PV9 r2 = X.C0PV9.LIZ
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = X.C0PSX.LJ()
            r0 = 0
            if (r1 == 0) goto L10
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r1.getMusic()
        L10:
            r2.getClass()
            boolean r4 = X.C0PV9.LIZLLL(r0)
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L67
            X.0Buv r0 = X.C269530Aaa.LIZIZ()
            if (r0 == 0) goto L36
            java.util.List r0 = r0.Zk1()
            if (r0 == 0) goto L36
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L37
        L36:
            r3 = 0
        L37:
            r1 = 8
            if (r3 == 0) goto L83
            if (r4 == 0) goto L83
            boolean r0 = X.C270760AcZ.LJIIIIZZ()
            if (r0 != 0) goto L7f
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIIZ()
            if (r0 != 0) goto L7f
            X.0AdD r0 = X.C298690BgW.f
            r0.getClass()
            boolean r0 = X.C271160AdD.LIZLLL()
            if (r0 != 0) goto L7f
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            boolean r0 = r0.Fl1()
            if (r0 != 0) goto L7f
            r5.LJFF(r1)
            return
        L67:
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            java.util.List r0 = X.C269950AbG.LIZJ(r0)
            if (r0 == 0) goto L36
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L36
            goto L37
        L7f:
            r5.LJFF(r2)
            return
        L83:
            r5.LJFF(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer.LJIIIZ():void");
    }

    public final void LJII(List<MusicPanel> list) {
        int size;
        C0PSB c0psbLJI;
        boolean z = false;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL() && (c0psbLJI = LJI(MusicOperateType.ADJUST)) != null) {
            if (size > 0) {
                KtvContext.L1.getClass();
                if (C0PWP.LJI().Fl1()) {
                    z = true;
                }
            }
            c0psbLJI.LIZIZ(z);
        }
    }

    @Override // X.AbstractC649290PSa, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.KtvComponentTopBarControlContainer", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_KtvComponentTopBarControlContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJJI(C269660Aan c269660Aan) {
        Long lValueOf;
        KtvMusic music;
        MusicPanel musicPanel;
        KtvMusic music2;
        boolean z = false;
        if (!C0C7H.LJIIJ().LJIIL()) {
            Long lValueOf2 = null;
            if (c269660Aan != null && (musicPanel = c269660Aan.LIZ) != null && (music2 = musicPanel.getMusic()) != null) {
                lValueOf = Long.valueOf(music2.LJIILIIL());
            } else {
                lValueOf = null;
            }
            MusicPanel musicPanelLJ = C0PSX.LJ();
            if (musicPanelLJ != null && (music = musicPanelLJ.getMusic()) != null) {
                lValueOf2 = Long.valueOf(music.LJIILIIL());
            }
            if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                if (c269660Aan != null && c269660Aan.LIZIZ) {
                    z = true;
                }
                this.q = z;
                return;
            }
        }
        if (!C0C7H.LJIIJ().LJIIL() && c269660Aan != null) {
            return;
        }
        this.q = false;
    }

    @Override // X.AbstractC649290PSa
    public final void LJ(boolean z) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Pair pair;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        String nickNameFlex;
        KtvMusic music2;
        OrderInfo orderInfoLJJ2;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        InteractiveSongUserInfo topUser;
        String nickNameFlex2;
        MusicPanel musicPanel;
        FrameLayout userInfoContainer = getUserInfoContainer();
        if (userInfoContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(userInfoContainer);
        }
        IImageModel iImageModelInstantiate = null;
        int size = 0;
        if (z) {
            getKtvCommonSingleAvatarView().setVisibility(0);
            FrameLayout userInfoContainer2 = getUserInfoContainer();
            if (userInfoContainer2 != null) {
                userInfoContainer2.addView(getKtvCommonSingleAvatarView());
            }
            C307620Buv.f.getClass();
            String str = "";
            if (C269530Aaa.LIZLLL()) {
                C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                if (c307620BuvLIZIZ != null && (musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) c307620BuvLIZIZ.Zk1())) != null) {
                    topUser = musicPanel.getTopUser();
                } else {
                    topUser = null;
                }
                if (topUser != null) {
                    iImageModelInstantiate = topUser.getAvatarThumbFlex();
                }
                if (!(iImageModelInstantiate instanceof IImageModel) || iImageModelInstantiate == null) {
                    iImageModelInstantiate = IImageModel.CC.instantiate();
                }
                if (topUser != null && (nickNameFlex2 = topUser.getNickNameFlex()) != null) {
                    str = nickNameFlex2;
                }
                pair = new Pair(iImageModelInstantiate, str);
            } else {
                KtvContext.L1.getClass();
                MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
                if (musicPanelLIZ != null && (music2 = musicPanelLIZ.getMusic()) != null && (orderInfoLJJ2 = music2.LJJ()) != null && (interactiveSongUserInfo2 = orderInfoLJJ2.topUser) != null) {
                    iImageModelInstantiate = interactiveSongUserInfo2.getAvatarThumbFlex();
                }
                if (!(iImageModelInstantiate instanceof IImageModel) || iImageModelInstantiate == null) {
                    iImageModelInstantiate = IImageModel.CC.instantiate();
                }
                MusicPanel musicPanelLIZ2 = C269950AbG.LIZ(C0PWP.LJI());
                if (musicPanelLIZ2 != null && (music = musicPanelLIZ2.getMusic()) != null && (orderInfoLJJ = music.LJJ()) != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null && (nickNameFlex = interactiveSongUserInfo.getNickNameFlex()) != null) {
                    str = nickNameFlex;
                }
                pair = new Pair(iImageModelInstantiate, str);
            }
            C1068303zq ktvCommonSingleAvatarView = getKtvCommonSingleAvatarView();
            IImageModel model = (IImageModel) pair.getFirst();
            String userName = (String) pair.getSecond();
            ktvCommonSingleAvatarView.getClass();
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(userName, "userName");
            HSImageView hSImageView = ktvCommonSingleAvatarView.a;
            if (hSImageView != null) {
                ImageUtil.LJIIL(hSImageView, model);
            }
            TextView textView = ktvCommonSingleAvatarView.b;
            if (textView != null) {
                textView.setText(userName);
                return;
            }
            return;
        }
        getKtvCommonStackAvatarView().setVisibility(0);
        FrameLayout userInfoContainer3 = getUserInfoContainer();
        if (userInfoContainer3 != null) {
            userInfoContainer3.addView(getKtvCommonStackAvatarView());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C298690BgW.f.getClass();
        List listLJIIJJI = C271160AdD.LJIIJJI();
        if (listLJIIJJI != null) {
            Iterator it = listLJIIJJI.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next());
            }
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LIZLLL()) {
            Iterator it2 = arrayList2.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = ((C269570Aae) next).LIZ;
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                if (Intrinsics.areEqual(str2, currentUserIdStr)) {
                    if (i >= 0 && i < arrayList2.size()) {
                        arrayList2.add(1, arrayList2.remove(i));
                    }
                } else {
                    i = i2;
                }
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            IImageModel iImageModel = ((C269570Aae) it3.next()).LIZIZ;
            if (iImageModel != null) {
                arrayList.add(iImageModel);
            }
        }
        if (listLJIIJJI != null) {
            size = listLJIIJJI.size();
        }
        Pair pair2 = new Pair(arrayList, Integer.valueOf(size));
        getKtvCommonStackAvatarView().LJIJJLI(String.valueOf(((Number) pair2.getSecond()).intValue()), ((Number) pair2.getSecond()).intValue(), 5, "scene_ktv_component", (List) pair2.getFirst());
    }

    public final void LJIIIIZZ(boolean z) {
        int size;
        C0PSB c0psb;
        C298690BgW.f.getClass();
        List listLJIIJJI = C271160AdD.LJIIJJI();
        if (listLJIIJJI != null) {
            size = listLJIIJJI.size();
        } else {
            size = 0;
        }
        boolean z2 = true;
        if (size > 1) {
            z2 = false;
        }
        LJ(z2);
        if (!C270760AcZ.LJIIIIZZ() && !KtvUtilsKt.LJIIIZ()) {
            if (C271160AdD.LIZLLL()) {
                if (z) {
                    TextView businessSwitch = getBusinessSwitch();
                    if (businessSwitch != null) {
                        businessSwitch.setVisibility(8);
                    }
                    C0PSB c0psbLJI = LJI(MusicOperateType.ADJUST);
                    if (c0psbLJI != null) {
                        c0psbLJI.LJ(0);
                    }
                    C0PSB c0psbLJI2 = LJI(MusicOperateType.PAUSE_RESTART);
                    if (c0psbLJI2 != null) {
                        c0psbLJI2.LJ(0);
                    }
                    C0PSB c0psbLJI3 = LJI(MusicOperateType.CHALLENGE);
                    if (c0psbLJI3 != null) {
                        c0psbLJI3.LJ(8);
                    }
                } else {
                    TextView businessSwitch2 = getBusinessSwitch();
                    if (businessSwitch2 != null) {
                        businessSwitch2.setVisibility(0);
                    }
                    LJIIL();
                    if (C271160AdD.LIZJ()) {
                        C0PSB c0psbLJI4 = LJI(MusicOperateType.ADJUST);
                        if (c0psbLJI4 != null) {
                            c0psbLJI4.LJ(0);
                        }
                    } else {
                        C0PSB c0psbLJI5 = LJI(MusicOperateType.ADJUST);
                        if (c0psbLJI5 != null) {
                            c0psbLJI5.LJ(8);
                        }
                    }
                    C0PSB c0psbLJI6 = LJI(MusicOperateType.PAUSE_RESTART);
                    if (c0psbLJI6 != null) {
                        c0psbLJI6.LJ(8);
                    }
                    C0PSB c0psbLJI7 = LJI(MusicOperateType.CHALLENGE);
                    if (c0psbLJI7 != null) {
                        c0psbLJI7.LJ(8);
                    }
                }
            } else {
                if (z) {
                    TextView businessSwitch3 = getBusinessSwitch();
                    if (businessSwitch3 != null) {
                        businessSwitch3.setVisibility(8);
                    }
                    C0PSB c0psbLJI8 = LJI(MusicOperateType.ADJUST);
                    if (c0psbLJI8 != null) {
                        c0psbLJI8.LJ(0);
                    }
                    C0PSB c0psbLJI9 = LJI(MusicOperateType.PAUSE_RESTART);
                    if (c0psbLJI9 != null) {
                        c0psbLJI9.LJ(0);
                    }
                } else {
                    LJFF(8);
                }
                C0PSB c0psbLJI10 = LJI(MusicOperateType.CHALLENGE);
                if (c0psbLJI10 != null) {
                    c0psbLJI10.LJ(8);
                }
            }
        } else {
            C307620Buv.f.getClass();
            if (C269530Aaa.LIZLLL() && C270760AcZ.LJIIIIZZ()) {
                TextView businessSwitch4 = getBusinessSwitch();
                if (businessSwitch4 != null) {
                    businessSwitch4.setVisibility(8);
                }
                C0PSB c0psbLJI11 = LJI(MusicOperateType.ADJUST);
                if (c0psbLJI11 != null) {
                    c0psbLJI11.LJ(0);
                }
                C0PSB c0psbLJI12 = LJI(MusicOperateType.PAUSE_RESTART);
                if (c0psbLJI12 != null) {
                    c0psbLJI12.LJ(0);
                }
                C0PSB c0psbLJI13 = LJI(MusicOperateType.CHALLENGE);
                if (c0psbLJI13 != null) {
                    c0psbLJI13.LJ(8);
                }
            } else if (C271160AdD.LIZLLL()) {
                if (z) {
                    TextView businessSwitch5 = getBusinessSwitch();
                    if (businessSwitch5 != null) {
                        businessSwitch5.setVisibility(8);
                    }
                    C0PSB c0psbLJI14 = LJI(MusicOperateType.ADJUST);
                    if (c0psbLJI14 != null) {
                        c0psbLJI14.LJ(0);
                    }
                    C0PSB c0psbLJI15 = LJI(MusicOperateType.PAUSE_RESTART);
                    if (c0psbLJI15 != null) {
                        c0psbLJI15.LJ(0);
                    }
                    C0PSB c0psbLJI16 = LJI(MusicOperateType.CHALLENGE);
                    if (c0psbLJI16 != null) {
                        c0psbLJI16.LJ(8);
                    }
                } else {
                    TextView businessSwitch6 = getBusinessSwitch();
                    if (businessSwitch6 != null) {
                        businessSwitch6.setVisibility(0);
                    }
                    LJIIL();
                    if (C271160AdD.LIZJ()) {
                        C0PSB c0psbLJI17 = LJI(MusicOperateType.ADJUST);
                        if (c0psbLJI17 != null) {
                            c0psbLJI17.LJ(0);
                        }
                    } else {
                        C0PSB c0psbLJI18 = LJI(MusicOperateType.ADJUST);
                        if (c0psbLJI18 != null) {
                            c0psbLJI18.LJ(8);
                        }
                    }
                    C0PSB c0psbLJI19 = LJI(MusicOperateType.PAUSE_RESTART);
                    if (c0psbLJI19 != null) {
                        c0psbLJI19.LJ(0);
                    }
                    C0PSB c0psbLJI20 = LJI(MusicOperateType.CHALLENGE);
                    if (c0psbLJI20 != null) {
                        c0psbLJI20.LJ(8);
                    }
                }
            } else {
                TextView businessSwitch7 = getBusinessSwitch();
                if (businessSwitch7 != null) {
                    businessSwitch7.setVisibility(8);
                }
                if (z) {
                    C0PSB c0psbLJI21 = LJI(MusicOperateType.ADJUST);
                    if (c0psbLJI21 != null) {
                        c0psbLJI21.LJ(0);
                    }
                } else {
                    C0PSB c0psbLJI22 = LJI(MusicOperateType.ADJUST);
                    if (c0psbLJI22 != null) {
                        c0psbLJI22.LJ(8);
                    }
                }
                C0PSB c0psbLJI23 = LJI(MusicOperateType.PAUSE_RESTART);
                if (c0psbLJI23 != null) {
                    c0psbLJI23.LJ(0);
                }
                C0PSB c0psbLJI24 = LJI(MusicOperateType.CHALLENGE);
                if (c0psbLJI24 != null) {
                    c0psbLJI24.LJ(0);
                }
            }
        }
        if (getMusicOperateContainer() != null) {
            for (KeyEvent.Callback callback : getMusicOperateViewMap().values()) {
                if ((callback instanceof C0PSB) && (c0psb = (C0PSB) callback) != null) {
                    c0psb.LIZIZ(z);
                }
            }
        }
    }

    public final void LJIILJJIL(long j, long j2) {
        long j3 = j2 - j;
        if (j3 <= 0) {
            j3 = 0;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss", Locale.US);
        TextView musicTimeTv = getMusicTimeTv();
        if (musicTimeTv != null) {
            musicTimeTv.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e1b, simpleDateFormat.format(Long.valueOf(j3))));
        }
    }

    public KtvComponentTopBarControlContainer(C649320PSd c649320PSd, Context context) {
        C269660Aan c269660AanFd;
        InterfaceC1702406ep<ChorusViewModel> interfaceC1702406epBl1;
        ChorusViewModel value;
        MutableLiveData<Boolean> mutableLiveData;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl12;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe2;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl13;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged2;
        Disposable disposableSubscribe3;
        Disposable disposableLl1;
        InterfaceC1702406ep<InterfaceC271150AdC> interfaceC1702406epZk1;
        InterfaceC271150AdC value2;
        super(c649320PSd, context);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 425));
        this.f6716t = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 424));
        C298690BgW.f.getClass();
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        List<MusicPanel> value3 = null;
        if (c298690BgWLIZ != null && (interfaceC1702406epZk1 = c298690BgWLIZ.Zk1()) != null && (value2 = interfaceC1702406epZk1.getValue()) != null) {
            c269660AanFd = value2.Fd();
        } else {
            c269660AanFd = null;
        }
        LJIIJJI(c269660AanFd);
        LJFF(8);
        KtvContext.L1.getClass();
        Disposable disposableSubscribe4 = C0PWP.LJI().nl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 527), 228));
        if (disposableSubscribe4 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, getCompositeDisposable());
        }
        LJIIJ();
        InterfaceC649360PSh value4 = C0PWP.LJI().ol1().getValue();
        if (value4 != null) {
            value4.tl(this, new ALambdaS899S0100000_15(this, 528));
        }
        InterfaceC649360PSh value5 = C0PWP.LJI().ol1().getValue();
        if (value5 != null) {
            value5.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state"), getMKtvCoreListener(), false);
        }
        LJIIIZ();
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && (disposableLl1 = c648360POlLIZ.ll1(null, false, new AConsumerS102S0100000_15(this, 232))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, getCompositeDisposable());
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl13 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyAl13.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 529), 228))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, getCompositeDisposable());
        }
        Disposable disposableSubscribe5 = C0PWP.LJI().gl1().onValueChanged().subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 530), 228));
        if (disposableSubscribe5 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe5, getCompositeDisposable());
        }
        LJIIIIZZ(C0PWP.LJI().Fl1());
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS102S0100000_15(this, 233));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, getCompositeDisposable());
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe2 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 531), 228))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, getCompositeDisposable());
        }
        C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ2 != null && (interfaceC1162704ZyAl12 = c307620BuvLIZIZ2.al1()) != null) {
            value3 = interfaceC1162704ZyAl12.getValue();
        }
        LJII(value3);
        C307620Buv c307620BuvLIZIZ3 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ3 != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ3.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 532), 228))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        C271160AdD.LJIIIIZZ(this, new AObjectS153S0100000_15(this, 143));
        C307620Buv c307620BuvLIZIZ4 = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ4 != null && (interfaceC1702406epBl1 = c307620BuvLIZIZ4.bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null && (mutableLiveData = value.c) != null) {
            mutableLiveData.observe(this, new AObjectS145S0100000_5(this, 19));
        }
        Disposable disposableLJII = C271160AdD.LJII(new AConsumerS102S0100000_15(this, 231));
        if (disposableLJII != null) {
            RxUtilKt.LIZIZ(disposableLJII, getCompositeDisposable());
        }
        C271160AdD.LJIIIZ(this, new AObjectS153S0100000_15(this, 142));
        C0C7H.LJIIJ().LJI(getLinkPlayerStateObserver());
    }
}
