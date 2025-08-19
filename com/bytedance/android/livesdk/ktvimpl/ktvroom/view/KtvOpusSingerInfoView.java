package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.C0AYT;
import X.C0PV5;
import X.C0PX9;
import X.C0Q6Y;
import X.C0XNL;
import X.C307640Bux;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702406ep;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.KtvRoomUIResource;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes8.dex */
public final class KtvOpusSingerInfoView extends ConstraintLayout {
    public HSImageView a;
    public HSImageView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public View f;
    public int g;
    public KtvRoomViewModel h;
    public final KtvRoomUIResource i;
    public KtvContext j;

    public final KtvContext getKtvContext() {
        return this.j;
    }

    public final void setKtvContext(KtvContext ktvContext) {
        this.j = ktvContext;
    }

    public final void setSingingInfoVisibility(boolean z) {
        int i;
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingingInfoContainer");
            view = null;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void H1(Integer num) {
        TextView textView = this.e;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerHotInfoTv");
            textView = null;
        }
        textView.setText(String.valueOf(num));
        TextView textView3 = this.e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerHotInfoTv");
        } else {
            textView2 = textView3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("礼物数");
        sb.append(num);
        LiveAccessibilityHelper.LIZ(textView2, StringBuilderCache.release(sb));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.KtvOpusSingerInfoView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_KtvOpusSingerInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void I1(String str) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        MicPosTagInfo micPosTagInfo;
        String idString;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        MicPosTagInfo micPosTagInfo2 = null;
        if (iInteractService != null && (linkUserInfoCenter = iInteractService.getLinkUserInfoCenter()) != null && (onlineUserList = linkUserInfoCenter.getOnlineUserList()) != null) {
            LinkPlayerInfo linkPlayerInfo = null;
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : onlineUserList) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(str, idString)) {
                    linkPlayerInfo = (LinkPlayerInfo) iLinkPlayerInfoBridge;
                }
            }
            if (linkPlayerInfo != null && (micPosTagInfo = linkPlayerInfo.micPosTagInfo) != null && micPosTagInfo.getTagType() > 0) {
                if (linkPlayerInfo != null) {
                    micPosTagInfo2 = linkPlayerInfo.micPosTagInfo;
                }
                E1(micPosTagInfo2);
                return;
            }
        }
        E1(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvOpusSingerInfoView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = C0Q6Y.LIZ();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3dac, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n3i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        HSImageView hSImageView = this.a;
        TextView textView = null;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerAvatarIv");
            hSImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS43S0100000_6(this, 290));
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerHotInfoTv");
        } else {
            textView = textView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 287));
    }

    public final void E1(MicPosTagInfo micPosTagInfo) {
        boolean zIsAnchor;
        boolean zIsAdmin;
        KtvContext ktvContext;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InterfaceC1702406ep<C0PV5> interfaceC1702406epFl1;
        C0PV5 value;
        KtvContext ktvContext2 = this.j;
        if (ktvContext2 != null && (interfaceC1702406epFl1 = ktvContext2.fl1()) != null && (value = interfaceC1702406epFl1.getValue()) != null) {
            zIsAnchor = value.isAnchor();
        } else {
            zIsAnchor = false;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            zIsAdmin = iMiddlewareUserCenterUser.isAdmin();
        } else {
            zIsAdmin = false;
        }
        TextView textView = null;
        if (micPosTagInfo == null || (((ktvContext = this.j) != null && ktvContext.Fl1()) || zIsAnchor || zIsAdmin)) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView3 = this.c;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
            textView3 = null;
        }
        textView3.setVisibility(0);
        TextView textView4 = this.c;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
            textView4 = null;
        }
        IImageModel bgColorImg = micPosTagInfo.getBgColorImg();
        if (!(bgColorImg instanceof IImageModel)) {
            bgColorImg = null;
        }
        KtvUtilsKt.LJIIIZ(textView4, bgColorImg);
        String positionTagName = micPosTagInfo.getPositionTagName();
        if (positionTagName != null) {
            TextView textView5 = this.c;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
            } else {
                textView5.setText(positionTagName);
            }
        }
        if (TextUtils.isEmpty(micPosTagInfo.getTextColor())) {
            return;
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
        } else {
            textView = textView6;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(micPosTagInfo.getTextColor()));
    }

    public final void D1(LifecycleOwner lifecycleOwner, KtvRoomViewModel ktvRoomViewModel, CompositeDisposable mCompositeDisposable) {
        InterfaceC1616790s4A<Object> interfaceC1616790s4ARl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        MutableLiveData<C0PX9> mutableLiveData;
        NextLiveData<C0AYT> nextLiveData;
        MutableLiveData<C0PX9> mutableLiveData2;
        MutableLiveData<C0PX9> mutableLiveData3;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mCompositeDisposable, "mCompositeDisposable");
        this.h = ktvRoomViewModel;
        if (ktvRoomViewModel != null && (mutableLiveData3 = ktvRoomViewModel.C) != null) {
            C307640Bux.LIZ(mutableLiveData3, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView$onAttach$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZ = (String) obj2;
                }
            }, new AObjectS145S0100000_5(this, 23));
        }
        KtvRoomViewModel ktvRoomViewModel2 = this.h;
        if (ktvRoomViewModel2 != null && (mutableLiveData2 = ktvRoomViewModel2.C) != null) {
            C307640Bux.LIZ(mutableLiveData2, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView$onAttach$3
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LIZJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZJ = (IImageModel) obj2;
                }
            }, new AObjectS153S0100000_15(this, 163));
        }
        KtvRoomViewModel ktvRoomViewModel3 = this.h;
        if (ktvRoomViewModel3 != null && (nextLiveData = ktvRoomViewModel3.j) != null) {
            nextLiveData.observe(lifecycleOwner, new AObjectS145S0100000_5(this, 24));
        }
        KtvRoomViewModel ktvRoomViewModel4 = this.h;
        if (ktvRoomViewModel4 != null && (mutableLiveData = ktvRoomViewModel4.C) != null) {
            C307640Bux.LIZ(mutableLiveData, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvOpusSingerInfoView$onAttach$6
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0PX9) obj).LIZLLL);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZLLL = ((Boolean) obj2).booleanValue();
                }
            }, new AObjectS153S0100000_15(this, 164));
        }
        KtvContext ktvContext = this.j;
        if (ktvContext != null && (interfaceC1616790s4ARl1 = ktvContext.rl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ARl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15(this, 264))) != null) {
            mCompositeDisposable.add(disposableSubscribe);
        }
    }
}
