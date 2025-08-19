package com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached;

import X.AbstractC1443570nYm;
import X.C1621630sBy;
import X.C192394108n;
import X.C21621519co;
import X.C2277161Dxv;
import X.C2277181Dxx;
import X.C2277201Dxz;
import X.C2277931DzA;
import X.C300850Bk0;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import X.InterfaceC1728110uxi;
import X.InterfaceC1920090zxM;
import X.InterfaceC21621619cp;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS85S0100000_49;
import Y.AConsumerS136S0100000_49;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.interaction.nocleanscreen.titleattached.FormatLiveTitleAttachedUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveTitleAttachedUI extends RipsUI<FormatLiveTitleAttachedLogic, C2277181Dxx> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public CompositeDisposable cd;
    public String currentFollowStatus;
    public AnimationImageView followBtn;
    public Drawable followIcon;
    public final C2277161Dxv followStatusListener;
    public final C192394108n followStatusWatcher;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public DmtToast toast;
    public TextView tvName;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b8d;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C2277181Dxx initialState() {
        return new C2277181Dxx(0);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveTitleAttachedLogic provideLogic() {
        return new FormatLiveTitleAttachedLogic(getInjectionAware());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveTitleAttachedUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
        EventBusWrapper.unregister(this);
        this.followStatusWatcher.LIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.tvName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.tv_name);
        this.followBtn = (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.kxo);
        return viewOnCreateView;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C2277201Dxz event) {
        boolean zAreEqual;
        Intrinsics.checkNotNullParameter(event, "event");
        FormatLivePlayInfo.FollowRelation followRelation = event.LIZ.getFollowRelation();
        if (followRelation != null) {
            zAreEqual = Intrinsics.areEqual(followRelation.isFollowing(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        setFollowBtnVisibility(zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Dxv] */
    public FormatLiveTitleAttachedUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.currentFollowStatus = "";
        this.followStatusWatcher = new C192394108n();
        this.followStatusListener = new InterfaceC1920090zxM() { // from class: X.1Dxv
            @Override // X.InterfaceC1920090zxM
            public final void LIZ(C1920080zxL followStatus) {
                long avatarUid;
                C2277931DzA c2277931DzA;
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.AvatarInfo avatarInfo;
                Intrinsics.checkNotNullParameter(followStatus, "followStatus");
                String str = followStatus.LIZ;
                FormatLiveServiceLogic liveServiceLogic = this.LIZ.getLiveServiceLogic();
                if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
                    avatarUid = avatarInfo.getAvatarUid();
                } else {
                    avatarUid = 0;
                }
                if (Intrinsics.areEqual(str, String.valueOf(avatarUid))) {
                    this.LIZ.currentFollowStatus = String.valueOf(followStatus.LIZIZ);
                    FormatLiveTitleAttachedUI formatLiveTitleAttachedUI = this.LIZ;
                    formatLiveTitleAttachedUI.setFollowBtnVisibility(Intrinsics.areEqual(formatLiveTitleAttachedUI.currentFollowStatus, "0"));
                }
            }
        };
    }

    public final void setFollowBtnVisibility(boolean z) {
        long avatarUid;
        Long longOrNull;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        FormatLiveRoom.AvatarInfo avatarInfo;
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        long jLongValue = 0;
        if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        int i = 8;
        if (avatarUid == 0) {
            AnimationImageView animationImageView = this.followBtn;
            if (animationImageView != null) {
                animationImageView.setVisibility(8);
                return;
            }
            return;
        }
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        if (currentUserIdStr != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr)) != null) {
            jLongValue = longOrNull.longValue();
        }
        if (avatarUid == jLongValue) {
            AnimationImageView animationImageView2 = this.followBtn;
            if (animationImageView2 != null) {
                animationImageView2.setVisibility(8);
                return;
            }
            return;
        }
        AnimationImageView animationImageView3 = this.followBtn;
        if (animationImageView3 != null) {
            if (z) {
                i = 0;
            }
            animationImageView3.setVisibility(i);
        }
    }

    public final void triggerFollow(String str) {
        String value;
        C2277931DzA c2277931DzA;
        InterfaceC1702306eo<String> interfaceC1702306eoNl1;
        String value2;
        C2277931DzA c2277931DzA2;
        InterfaceC1702306eo<String> interfaceC1702306eoMl1;
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        if (iFormatOuterServiceLJIIIIZZ != null) {
            C300850Bk0 c300850Bk0 = new C300850Bk0(str, 1);
            FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
            String str2 = "";
            if (liveServiceLogic == null || (c2277931DzA2 = liveServiceLogic.c) == null || (interfaceC1702306eoMl1 = c2277931DzA2.ml1()) == null || (value = interfaceC1702306eoMl1.getValue()) == null) {
                value = "";
            }
            FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
            if (liveServiceLogic2 != null && (c2277931DzA = liveServiceLogic2.c) != null && (interfaceC1702306eoNl1 = c2277931DzA.nl1()) != null && (value2 = interfaceC1702306eoNl1.getValue()) != null) {
                str2 = value2;
            }
            iFormatOuterServiceLJIIIIZZ.LIZ(new C21621519co("format_live", "name_button", "", value, str2), c300850Bk0, new InterfaceC21621619cp() { // from class: X.1Dxw
                @Override // X.InterfaceC21621619cp
                public final void LIZJ() {
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZ() {
                    AnimationImageView animationImageView = this.LIZ.followBtn;
                    if (animationImageView != null) {
                        animationImageView.setVisibility(8);
                    }
                    DmtToast dmtToast = this.LIZ.toast;
                    if (dmtToast != null) {
                        dmtToast.cancel();
                    }
                    FormatLiveTitleAttachedUI formatLiveTitleAttachedUI = this.LIZ;
                    formatLiveTitleAttachedUI.toast = DmtToast.makeNeutralToast(formatLiveTitleAttachedUI.getMyView().getContext(), "已关注", 1);
                    DmtToast dmtToast2 = this.LIZ.toast;
                    if (dmtToast2 != null) {
                        dmtToast2.show();
                    }
                }

                @Override // X.InterfaceC21621619cp
                public final void LIZIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // X.InterfaceC21621619cp
                public final void onFollowFail(Exception e) {
                    AnimationImageView animationImageView;
                    Intrinsics.checkNotNullParameter(e, "e");
                    FormatLiveTitleAttachedUI formatLiveTitleAttachedUI = this.LIZ;
                    Drawable drawable = formatLiveTitleAttachedUI.followIcon;
                    if (drawable != null && (animationImageView = formatLiveTitleAttachedUI.followBtn) != null) {
                        animationImageView.setImageDrawable(drawable);
                    }
                    DmtToast dmtToast = this.LIZ.toast;
                    if (dmtToast != null) {
                        dmtToast.cancel();
                    }
                    FormatLiveTitleAttachedUI formatLiveTitleAttachedUI2 = this.LIZ;
                    formatLiveTitleAttachedUI2.toast = DmtToast.makeNeutralToast(formatLiveTitleAttachedUI2.getMyView().getContext(), "网络错误", 1);
                    DmtToast dmtToast2 = this.LIZ.toast;
                    if (dmtToast2 != null) {
                        dmtToast2.show();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        String str;
        C2277931DzA c2277931DzA;
        InterfaceC1702506eq interfaceC1702506eq;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        Observable<AbstractC1443570nYm<FormatLiveRoom>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C2277931DzA c2277931DzA3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtVl1;
        String value;
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        C192394108n c192394108n = this.followStatusWatcher;
        c192394108n.getClass();
        EventBusWrapper.register(c192394108n);
        this.followStatusWatcher.LIZ = this.followStatusListener;
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = new CompositeDisposable();
        int iLJJI = C1621630sBy.LJJI();
        if (iLJJI > 0 && (textView2 = this.tvName) != null) {
            textView2.setMaxWidth(iLJJI - C1621630sBy.LIZJ(110.0f));
        }
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA3 = liveServiceLogic.c) != null && (interfaceC1162204ZtVl1 = c2277931DzA3.vl1()) != null && (value = interfaceC1162204ZtVl1.getValue()) != null && value.length() > 0 && (textView = this.tvName) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(value);
            textView.setText(StringBuilderCache.release(sb));
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA2 = liveServiceLogic2.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA2.pl1()) != null && (observableOnValueChanged = interfaceC1162704ZyPl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 67), 27))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        TextView textView3 = this.tvName;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS42S0100000_4(this, 19));
        }
        FormatLiveServiceLogic liveServiceLogic3 = getLiveServiceLogic();
        if (liveServiceLogic3 == null || (c2277931DzA = liveServiceLogic3.c) == null || (interfaceC1702506eq = (InterfaceC1702506eq) c2277931DzA.E.LIZ(c2277931DzA, C2277931DzA.L1[29])) == null || (str = (String) interfaceC1702506eq.getValue()) == null) {
            str = "";
        }
        this.currentFollowStatus = str;
        setFollowBtnVisibility(Intrinsics.areEqual(str, "0"));
        this.followIcon = ContextCompat.getDrawable(myView.getContext(), R.drawable.__res_0x7f08206d);
        AnimationImageView animationImageView = this.followBtn;
        if (animationImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(animationImageView, new ACListenerS85S0100000_49(this, 5));
        }
        EventBusWrapper.register(this);
    }
}
