package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.C0AYT;
import X.C0PUY;
import X.C0PX9;
import X.C0Q6Y;
import X.C0XNL;
import X.C307640Bux;
import X.InterfaceC1616790s4A;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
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
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.KtvRoomUIResource;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;

/* loaded from: classes8.dex */
public final class KtvMvSingerInfoView extends ConstraintLayout {
    public HSImageView a;
    public HSImageView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public View h;
    public int i;
    public KtvRoomViewModel j;
    public final KtvRoomUIResource k;
    public KtvContext l;

    public final KtvContext getKtvContext() {
        return this.l;
    }

    public final void setKtvContext(KtvContext ktvContext) {
        this.l = ktvContext;
    }

    public final void H1(long j) {
        String str = new SimpleDateFormat("mm:ss", Locale.US).format(Long.valueOf(j));
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountDownTv");
            textView = null;
        }
        textView.setText(str);
    }

    public final void I1(Integer num) {
        TextView textView = this.g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerHotInfoTv");
            textView = null;
        }
        textView.setText(String.valueOf(num));
    }

    public final void setSingingInfoVisibility(boolean z) {
        int i;
        View view = this.h;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.KtvMvSingerInfoView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_KtvMvSingerInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(MicPosTagInfo micPosTagInfo) {
        TextView textView = null;
        if (micPosTagInfo != null) {
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
                textView2 = null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.c;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
                textView3 = null;
            }
            IImageModel bgColorImg = micPosTagInfo.getBgColorImg();
            Intrinsics.checkNotNull(bgColorImg, "null cannot be cast to non-null type com.bytedance.android.live.api.IImageModel");
            KtvUtilsKt.LJIIIZ(textView3, bgColorImg);
            String positionTagName = micPosTagInfo.getPositionTagName();
            if (positionTagName != null) {
                TextView textView4 = this.c;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
                } else {
                    textView4.setText(positionTagName);
                }
            }
            if (!TextUtils.isEmpty(micPosTagInfo.getTextColor())) {
                TextView textView5 = this.c;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
                } else {
                    textView = textView5;
                }
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(micPosTagInfo.getTextColor()));
                return;
            }
            return;
        }
        TextView textView6 = this.c;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerTagTv");
        } else {
            textView = textView6;
        }
        textView.setVisibility(8);
    }

    public final void L1(String str) {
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

    public final void P1(String str) {
        boolean zFl1;
        KtvContext ktvContext = this.l;
        if (ktvContext != null) {
            zFl1 = ktvContext.Fl1();
        } else {
            zFl1 = false;
        }
        TextView textView = null;
        if (zFl1) {
            TextView textView2 = this.e;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                textView2 = null;
            }
            textView2.setMaxEms(4);
        } else {
            TextView textView3 = this.e;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                textView3 = null;
            }
            textView3.setMaxEms(5);
        }
        TextView textView4 = this.e;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
        } else {
            textView = textView4;
        }
        textView.setText(str);
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Pdf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView5 = this.a.e;
                TextView textView6 = null;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                    textView5 = null;
                }
                textView5.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                if (KtvSettingHelper.LJIJJLI()) {
                    TextView textView7 = this.a.e;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                        textView7 = null;
                    }
                    textView7.setMarqueeRepeatLimit(3);
                }
                TextView textView8 = this.a.e;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                    textView8 = null;
                }
                textView8.setSingleLine(true);
                TextView textView9 = this.a.e;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                    textView9 = null;
                }
                textView9.setSelected(true);
                TextView textView10 = this.a.e;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                    textView10 = null;
                }
                textView10.setEnabled(true);
                TextView textView11 = this.a.e;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                    textView11 = null;
                }
                textView11.setFocusable(true);
                TextView textView12 = this.a.e;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSongNameTv");
                } else {
                    textView6 = textView12;
                }
                textView6.setFocusableInTouchMode(true);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMvSingerInfoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMvSingerInfoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = C0Q6Y.LIZ();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3da4, this);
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = textView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountDownTv");
            textView = null;
        }
        textView.setText("00:00");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n3i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        HSImageView hSImageView = this.a;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerAvatarIv");
            hSImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS43S0100000_6(this, 288));
        TextView textView3 = this.g;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSingerHotInfoTv");
        } else {
            textView2 = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS43S0100000_6(this, 289));
    }

    public final void D1(LifecycleOwner lifecycleOwner, KtvRoomViewModel ktvRoomViewModel, CompositeDisposable mCompositeDisposable) {
        InterfaceC1616790s4A<Object> interfaceC1616790s4ARl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        NextLiveData<Pair<Boolean, C0PUY>> nextLiveData;
        MutableLiveData<C0PX9> mutableLiveData;
        NextLiveData<C0AYT> nextLiveData2;
        MutableLiveData<C0PX9> mutableLiveData2;
        MutableLiveData<C0PX9> mutableLiveData3;
        MutableLiveData<C0PX9> mutableLiveData4;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(mCompositeDisposable, "mCompositeDisposable");
        this.j = ktvRoomViewModel;
        if (ktvRoomViewModel != null && (mutableLiveData4 = ktvRoomViewModel.C) != null) {
            C307640Bux.LIZ(mutableLiveData4, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView$onAttach$1
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZ = (String) obj2;
                }
            }, new AObjectS145S0100000_5(this, 20));
        }
        KtvRoomViewModel ktvRoomViewModel2 = this.j;
        if (ktvRoomViewModel2 != null && (mutableLiveData3 = ktvRoomViewModel2.C) != null) {
            C307640Bux.LIZ(mutableLiveData3, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView$onAttach$3
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LIZIZ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZIZ = (String) obj2;
                }
            }, new AObjectS145S0100000_5(this, 21));
        }
        KtvRoomViewModel ktvRoomViewModel3 = this.j;
        if (ktvRoomViewModel3 != null && (mutableLiveData2 = ktvRoomViewModel3.C) != null) {
            C307640Bux.LIZ(mutableLiveData2, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView$onAttach$5
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0PX9) obj).LIZJ;
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZJ = (IImageModel) obj2;
                }
            }, new AObjectS153S0100000_15(this, 161));
        }
        KtvRoomViewModel ktvRoomViewModel4 = this.j;
        if (ktvRoomViewModel4 != null && (nextLiveData2 = ktvRoomViewModel4.j) != null) {
            nextLiveData2.observe(lifecycleOwner, new AObjectS145S0100000_5(this, 22));
        }
        KtvRoomViewModel ktvRoomViewModel5 = this.j;
        if (ktvRoomViewModel5 != null && (mutableLiveData = ktvRoomViewModel5.C) != null) {
            C307640Bux.LIZ(mutableLiveData, lifecycleOwner, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMvSingerInfoView$onAttach$8
                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0PX9) obj).LIZLLL);
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                public void set(Object obj, Object obj2) {
                    ((C0PX9) obj).LIZLLL = ((Boolean) obj2).booleanValue();
                }
            }, new AObjectS153S0100000_15(this, 162));
        }
        KtvRoomViewModel ktvRoomViewModel6 = this.j;
        if (ktvRoomViewModel6 != null && (nextLiveData = ktvRoomViewModel6.f6758m) != null) {
            nextLiveData.observe(lifecycleOwner, new AObjectS153S0100000_15(this, BalanceExecutionNormalLow.ID));
        }
        KtvContext ktvContext = this.l;
        if (ktvContext != null && (interfaceC1616790s4ARl1 = ktvContext.rl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ARl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15(this, 261))) != null) {
            mCompositeDisposable.add(disposableSubscribe);
        }
    }
}
