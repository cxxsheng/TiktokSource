package com.bytedance.android.live.componentsmarket.impl.components.anchorinfo;

import X.AbstractC1443570nYm;
import X.AbstractC1778606r7;
import X.C04YG;
import X.C0C7G;
import X.C1464280o6B;
import X.C1485210odw;
import X.C1528505rs;
import X.C1559205wp;
import X.C1621630sBy;
import X.C1635900sYz;
import X.C1654906Tg;
import X.C1690206cr;
import X.C1778506r6;
import X.C1779206rD;
import X.C1781506ra;
import X.C1929207aJ;
import X.C1929307aK;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1419010mvA;
import X.InterfaceC1485280oe3;
import X.InterfaceC1614080rzn;
import X.InterfaceC1631406Kf;
import X.InterfaceC1668106Yi;
import X.InterfaceC2291911Egc;
import X.InterfaceC918970Zue;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS143S0100000_3;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.componentsmarket.impl.components.anchorinfo.CommonMergeAnchorInfoWidget;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ClearScreenEvent;
import com.bytedance.android.livesdk.chatroom.event.LiveLoginEvent;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.FollowLog;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.RecommendSourceLog;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.user.FollowWithVerifyParams;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.android.livesdkapi.depend.model.live.RoomPlatformComponentsData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeAnchorInfo, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class CommonMergeAnchorInfoWidget extends AbstractC1778606r7<C1778506r6> implements InterfaceC1631406Kf, Observer<KVData>, ViewModelProvider.Factory, InterfaceC1668106Yi {
    public static final /* synthetic */ int y = 0;
    public ConstraintLayout c;
    public HSImageView d;
    public TextView e;
    public HSImageView f;
    public View g;
    public TextView h;
    public ProgressBar i;
    public ImageView j;
    public FrameLayout k;
    public FragmentActivity q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5736t;
    public LiveRecyclableWidget u;
    public InterfaceC1614080rzn v;
    public final CompositeDisposable l = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5735m = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 19));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 20));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 21));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 22));
    public final Lazy w = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(10));
    public final CompositeDisposable x = new CompositeDisposable();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37b9;
    }

    @Override // X.AbstractC1778606r7, com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        if (LiveAccessibilityHelper.LJIIIZ(this.context)) {
            LiveAccessibilityHelper.LJIILIIL(this.c);
        }
    }

    @Override // X.AbstractC1778606r7, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.x.clear();
        this.l.clear();
        this.u = null;
        UIUtils.setViewVisibility(this.f, 8);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // X.InterfaceC1631406Kf
    public final List<Class<? extends C1528505rs>> Cc() {
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{ClearScreenEvent.class, C1559205wp.class});
        }
        return CollectionsKt__CollectionsJVMKt.listOf(C1559205wp.class);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.06rB, X.1Egc] */
    @Override // X.AbstractC1778606r7
    public final void Ig() {
        LiveAccessibilityHelper.LIZLLL(this.c, new AccessibilityDelegateCompat() { // from class: X.07Rj
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                CharSequence text;
                String str;
                User owner;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                TextView textView = this.a.e;
                if (textView != null) {
                    text = textView.getText();
                } else {
                    text = null;
                }
                sb.append((Object) text);
                sb.append(' ');
                Room room = this.a.b;
                if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
                    str = "已关注";
                } else {
                    str = "未关注";
                }
                sb.append(str);
                info.setContentDescription(StringBuilderCache.release(sb));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                boolean zPerformAccessibilityAction = super.performAccessibilityAction(host, i, bundle);
                if (i == 64 && C1905007Rl.LIZ && !C1905007Rl.LIZJ) {
                    C1905007Rl.LIZ();
                }
                return zPerformAccessibilityAction;
            }
        });
        final ?? r2 = new InterfaceC2291911Egc() { // from class: X.06rB
            @Override // X.InterfaceC2291911Egc
            public final void onTouchExplorationStateChanged(boolean z) {
                if (z) {
                    LiveAccessibilityHelper.LJIILIIL(this.a.c);
                }
            }
        };
        LiveAccessibilityHelper.LJ(this.context, r2);
        ConstraintLayout constraintLayout = this.c;
        if (constraintLayout != null) {
            constraintLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.06r9
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    LiveAccessibilityHelper.LJIIL(this.a.context, r2);
                }
            });
        }
    }

    public final void Ah() {
        View view;
        View view2;
        InterfaceC1162204Zt<Room> room;
        RoomContext dataContext = getDataContext();
        Room value = null;
        if (dataContext != null && (room = dataContext.getRoom()) != null) {
            value = room.getValue();
        }
        if (C1654906Tg.LIZJ(value)) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                enableSubWidgetManager();
                if (this.u == null) {
                    LiveRecyclableWidget unionAnchorInfoWidget = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).getUnionAnchorInfoWidget(false);
                    this.u = unionAnchorInfoWidget;
                    if (unionAnchorInfoWidget != null) {
                        enableSubWidgetManager();
                        WidgetManager widgetManager = this.subWidgetManager;
                        if (widgetManager != null) {
                            widgetManager.load(this.containerView, (Widget) this.u, false);
                        }
                    }
                }
                View view3 = this.contentView;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view3);
                }
                LiveRecyclableWidget liveRecyclableWidget = this.u;
                if (liveRecyclableWidget != null && (view2 = liveRecyclableWidget.contentView) != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                    return;
                }
                return;
            }
        }
        View view4 = this.contentView;
        if (view4 != null) {
            UtilityKotlinExtentionsKt.LJIL(view4);
        }
        LiveRecyclableWidget liveRecyclableWidget2 = this.u;
        if (liveRecyclableWidget2 == null || (view = liveRecyclableWidget2.contentView) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(view);
    }

    public final void Ch() {
        HSImageView hSImageView;
        User owner;
        boolean z;
        long j;
        boolean z2 = false;
        ((ImageView) this.n.getValue()).setVisibility(0);
        ((ImageView) this.o.getValue()).setVisibility(0);
        Room room = (Room) this.dataCenter.get("data_room");
        if (room != null && (owner = room.getOwner()) != null) {
            if (C1781506ra.LIZ.getValue().booleanValue()) {
                C1778506r6 c1778506r6 = (C1778506r6) this.a;
                if (c1778506r6 != null) {
                    z = c1778506r6.f;
                    z2 = c1778506r6.h;
                } else {
                    z = false;
                }
                if (c1778506r6 != null) {
                    j = c1778506r6.g;
                } else {
                    j = 0;
                }
                FollowUtil.LIZLLL(z, z2, j, owner, "MediaAnchor-updateUiOnLoad", room, new ALambdaS887S0100000_3(this, 48));
            } else if (owner.isFollowing()) {
                vh();
            } else {
                zh();
            }
        }
        if (isScreenLandscape() && (hSImageView = this.d) != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // X.AbstractC1778606r7
    public final void Kg() {
        HSImageView hSImageView;
        String str;
        float fLJIIIZ;
        C1779206rD liveHotSpotInfo;
        this.contentView.setBackgroundResource(R.drawable.__res_0x7f085f91);
        TextView textView = this.e;
        if (textView != null) {
            Room room = this.b;
            if (room != null && (liveHotSpotInfo = room.getLiveHotSpotInfo()) != null) {
                str = liveHotSpotInfo.LIZ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(60.0f);
            } else {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(90.0f);
            }
            textView.setMaxWidth((int) fLJIIIZ);
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setTypeface(null, 1);
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            textView4.setCompoundDrawables(null, null, null, null);
        }
        if (isScreenLandscape() && (hSImageView = this.d) != null) {
            hSImageView.setVisibility(8);
        }
    }

    public final void vh() {
        NextLiveData<Boolean> nextLiveData;
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ((View) this.n.getValue()).setAlpha(0.0f);
        ((View) this.o.getValue()).setAlpha(1.0f);
        ((View) this.p.getValue()).setVisibility(0);
        ((View) this.p.getValue()).setAlpha(1.0f);
        C1778506r6 c1778506r6 = (C1778506r6) this.a;
        if (c1778506r6 != null && (nextLiveData = c1778506r6.e) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            View view = this.g;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        }
    }

    public final void zh() {
        boolean z;
        FrameLayout frameLayout;
        FrameLayout frameLayout2 = this.k;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (frameLayout = this.k) != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.g;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(0);
        }
        ((View) this.n.getValue()).setAlpha(1.0f);
        ((View) this.o.getValue()).setAlpha(0.0f);
        ((View) this.p.getValue()).setVisibility(8);
    }

    @Override // X.AbstractC1778606r7
    public final void Jg() {
        boolean z;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomAvator roomAvator;
        RoomPlatformComponentsData roomPlatformComponentsData2;
        RoomAvator roomAvator2;
        long followStatus;
        RoomPlatformComponentsData roomPlatformComponentsData3;
        RoomAvator roomAvator3;
        NextLiveData<IImageModel> nextLiveData;
        NextLiveData<String> nextLiveData2;
        NextLiveData<IImageModel> nextLiveData3;
        C1778506r6 c1778506r6 = (C1778506r6) this.a;
        if (c1778506r6 != null && (nextLiveData3 = c1778506r6.b) != null) {
            nextLiveData3.observe(this, new AObjectS143S0100000_3(this, 4));
        }
        C1778506r6 c1778506r62 = (C1778506r6) this.a;
        if (c1778506r62 != null && (nextLiveData2 = c1778506r62.c) != null) {
            nextLiveData2.observe(this, new AObjectS143S0100000_3(this, 5));
        }
        C1778506r6 c1778506r63 = (C1778506r6) this.a;
        if (c1778506r63 != null && (nextLiveData = c1778506r63.d) != null) {
            nextLiveData.observe(this, new AObjectS143S0100000_3(this, 6));
        }
        C1778506r6 c1778506r64 = (C1778506r6) this.a;
        if (c1778506r64 != null) {
            Room room = this.b;
            if (room != null && (roomPlatformComponentsData3 = room.roomPlatformComponentsData) != null && (roomAvator3 = roomPlatformComponentsData3.getRoomAvator()) != null) {
                followStatus = roomAvator3.getFollowStatus();
            } else {
                followStatus = 0;
            }
            c1778506r64.g = followStatus;
        }
        C1778506r6 c1778506r65 = (C1778506r6) this.a;
        if (c1778506r65 != null) {
            c1778506r65.f = FollowUtil.LIZIZ(Long.valueOf(c1778506r65.g));
        }
        Room room2 = this.b;
        boolean invalidFollowStatus = false;
        if (room2 != null && (roomPlatformComponentsData2 = room2.roomPlatformComponentsData) != null && (roomAvator2 = roomPlatformComponentsData2.getRoomAvator()) != null && roomAvator2.getFollowReportScene() == RoomAvator.FollowReportScene.FollowReportSceneVS.getScene()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1778506r6 c1778506r66 = (C1778506r6) this.a;
            if (c1778506r66 != null) {
                HashMap<String, String> followExtraParamsMap = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.VS_USER_INFO);
                Intrinsics.checkNotNullParameter(followExtraParamsMap, "<set-?>");
                c1778506r66.i = followExtraParamsMap;
            }
        } else {
            C1778506r6 c1778506r67 = (C1778506r6) this.a;
            if (c1778506r67 != null) {
                HashMap<String, String> followExtraParamsMap2 = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.MEDIA_USER_INFO);
                Intrinsics.checkNotNullParameter(followExtraParamsMap2, "<set-?>");
                c1778506r67.i = followExtraParamsMap2;
            }
        }
        C1778506r6 c1778506r68 = (C1778506r6) this.a;
        if (c1778506r68 != null) {
            Room room3 = this.b;
            if (room3 != null && (roomPlatformComponentsData = room3.roomPlatformComponentsData) != null && (roomAvator = roomPlatformComponentsData.getRoomAvator()) != null) {
                invalidFollowStatus = roomAvator.getInvalidFollowStatus();
            }
            c1778506r68.h = invalidFollowStatus;
        }
    }

    @Override // X.AbstractC1778606r7
    public final void th() {
        RoomContext dataContext;
        InterfaceC1162704Zy<Room> interactionDataPrepared;
        Observable<AbstractC1443570nYm<Room>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162704Zy<Room> interactionDataPrepared2;
        Room room = this.b;
        User owner = null;
        if (room != null) {
            owner = room.getOwner();
        }
        this.r = false;
        if (owner != null) {
            Room room2 = this.b;
            if (room2 != null) {
                wh(room2);
            }
            this.x.add(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().followStateChanged(owner.getIdStr()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 45), 28), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(23), 28)));
        }
        RoomContext dataContext2 = getDataContext();
        if ((dataContext2 == null || (interactionDataPrepared2 = dataContext2.getInteractionDataPrepared()) == null || interactionDataPrepared2.getValue() == null) && (dataContext = getDataContext()) != null && (interactionDataPrepared = dataContext.getInteractionDataPrepared()) != null && (observableOnValueChanged = interactionDataPrepared.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 46), 28));
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observeForever("data_login_event", this);
        dataCenter.observe("cmd_update_live_hotspot_show", this);
        dataCenter.observe("data_union_room_change", this);
    }

    @Override // X.AbstractC1778606r7
    public final void uh() {
        boolean hasFansClub;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomAvator roomAvator;
        RoomPlatformComponentsData roomPlatformComponentsData2;
        RoomAvator roomAvator2;
        String nickName;
        RoomPlatformComponentsData roomPlatformComponentsData3;
        RoomAvator roomAvator3;
        IImageModel avatar;
        RoomPlatformComponentsData roomPlatformComponentsData4;
        RoomAvator roomAvator4;
        C1778506r6 c1778506r6 = (C1778506r6) this.a;
        IImageModel authenticationInfo = null;
        if (c1778506r6 != null) {
            Room room = this.b;
            if (room != null && (roomPlatformComponentsData4 = room.roomPlatformComponentsData) != null && (roomAvator4 = roomPlatformComponentsData4.getRoomAvator()) != null) {
                avatar = roomAvator4.getAvatar();
            } else {
                avatar = null;
            }
            c1778506r6.b.setValue(avatar);
        }
        C1778506r6 c1778506r62 = (C1778506r6) this.a;
        if (c1778506r62 != null) {
            Room room2 = this.b;
            if (room2 == null || (roomPlatformComponentsData3 = room2.roomPlatformComponentsData) == null || (roomAvator3 = roomPlatformComponentsData3.getRoomAvator()) == null || (nickName = roomAvator3.getNickName()) == null) {
                nickName = "";
            }
            c1778506r62.c.setValue(nickName);
        }
        C1778506r6 c1778506r63 = (C1778506r6) this.a;
        if (c1778506r63 != null) {
            Room room3 = this.b;
            if (room3 != null && (roomPlatformComponentsData2 = room3.roomPlatformComponentsData) != null && (roomAvator2 = roomPlatformComponentsData2.getRoomAvator()) != null) {
                authenticationInfo = roomAvator2.getAuthenticationInfo();
            }
            c1778506r63.d.setValue(authenticationInfo);
        }
        C1778506r6 c1778506r64 = (C1778506r6) this.a;
        if (c1778506r64 != null) {
            Room room4 = this.b;
            if (room4 != null && (roomPlatformComponentsData = room4.roomPlatformComponentsData) != null && (roomAvator = roomPlatformComponentsData.getRoomAvator()) != null) {
                hasFansClub = roomAvator.getHasFansClub();
            } else {
                hasFansClub = false;
            }
            c1778506r64.e.setValue(Boolean.valueOf(hasFansClub));
        }
    }

    public final void Bh() {
        NextLiveData<Boolean> nextLiveData;
        HSImageView hSImageView;
        ProgressBar progressBar = this.i;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.j;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.06wa
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                if (animatable instanceof AnimatedDrawable2) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    animatedDrawable2.getFrameCount();
                    final CommonMergeAnchorInfoWidget commonMergeAnchorInfoWidget = this.LIZ;
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.06wb
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            ((ImageView) commonMergeAnchorInfoWidget.f5735m.getValue()).setVisibility(8);
                        }
                    });
                }
            }
        };
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri((String) this.w.getValue());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        ((GenericDraweeHierarchy) ((DraweeView) this.f5735m.getValue()).getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        ((DraweeView) this.f5735m.getValue()).setController(abstractDraweeControllerBuild);
        ((ImageView) this.f5735m.getValue()).setVisibility(0);
        View viewFindViewById = findViewById(R.id.r___res_0x7f0a78d0);
        View viewFindViewById2 = findViewById(R.id.jef);
        View viewFindViewById3 = findViewById(R.id.jee);
        viewFindViewById3.setAlpha(0.0f);
        viewFindViewById3.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewFindViewById3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(150L);
        objectAnimatorOfFloat3.setStartDelay(1000L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
        if (isScreenLandscape() && (hSImageView = this.d) != null) {
            hSImageView.setVisibility(8);
        }
        C1778506r6 c1778506r6 = (C1778506r6) this.a;
        if (c1778506r6 != null && (nextLiveData = c1778506r6.e) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
            View view = this.g;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        }
    }

    public final void Dh() {
        final User owner;
        String idStr;
        String requestId;
        Long lValueOf;
        String labels;
        HashMap<String, String> map;
        LiveMode streamType;
        Object obj;
        C1464280o6B value;
        Long lValueOf2;
        String strLJIILLIIL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
        if (!isViewValid()) {
            return;
        }
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("action_type", "follow");
            bundle.putString("source", "live");
            bundle.putString("v1_source", "follow");
            this.r = true;
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            Context context = this.context;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("follow");
            builder.setSource("live");
            builder.setFromType(1);
            interfaceC1485280oe3User.login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        Room room = this.b;
        String idString = null;
        if (room != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        FollowWithVerifyParams.BuilderForKt builderForKt = new FollowWithVerifyParams.BuilderForKt();
        if (owner != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        builderForKt.setUserId(idStr);
        FollowWithVerifyParams.BuilderForKt builderForKt2 = builderForKt;
        Room room2 = this.b;
        if (room2 == null || (requestId = room2.getRequestId()) == null) {
            requestId = "";
        }
        builderForKt2.setRequestId(requestId);
        builderForKt2.setEnterLiveSource(this.s);
        builderForKt2.setFromLabel("live");
        Room room3 = this.b;
        if (room3 != null) {
            lValueOf = Long.valueOf(room3.getId());
        } else {
            lValueOf = null;
        }
        Intrinsics.checkNotNull(lValueOf);
        builderForKt2.setRoomId(lValueOf.longValue());
        Room room4 = this.b;
        if (room4 != null) {
            labels = room4.getLabels();
        } else {
            labels = null;
        }
        builderForKt2.setRoomLabels(labels);
        FollowWithVerifyParams.BuilderForKt builderForKt3 = builderForKt2;
        builderForKt3.setActivity(this.q);
        FollowWithVerifyParams.BuilderForKt builderForKt4 = builderForKt3;
        builderForKt4.setPage("live_detail");
        C1778506r6 c1778506r6 = (C1778506r6) this.a;
        if (c1778506r6 != null) {
            map = c1778506r6.i;
        } else {
            map = null;
        }
        builderForKt4.setExtraParams(map);
        FollowWithVerifyParams.BuilderForKt builderForKt5 = builderForKt4;
        builderForKt5.setScene("follow");
        ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().followWithRobotVerify(builderForKt5.build()).observeOn(AndroidSchedulers.mainThread()).compose(getAutoUnbindTransformer()).subscribe(new io.reactivex.Observer<C1485210odw>() { // from class: X.06r4
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.l.add(d);
            }

            @Override // io.reactivex.Observer
            public final void onNext(C1485210odw c1485210odw) {
                String idStr2;
                C1485210odw pair = c1485210odw;
                Intrinsics.checkNotNullParameter(pair, "pair");
                this.a.xh(pair);
                FragmentActivity fragmentActivity = this.a.q;
                User user = owner;
                if (user != null) {
                    idStr2 = user.getIdStr();
                } else {
                    idStr2 = null;
                }
                C1781206rX.LIZ(fragmentActivity, idStr2);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (!this.a.isViewValid()) {
                    return;
                }
                UIUtils.setViewVisibility(this.a.h, 0);
                ProgressBar progressBar = this.a.i;
                if (progressBar != null) {
                    progressBar.setVisibility(8);
                }
                ExceptionUtils.handleException(this.a.context, e);
            }
        });
        UIUtils.setViewVisibility(this.h, 4);
        ProgressBar progressBar = this.i;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        if (isScreenPortrait() && !this.f5736t) {
            return;
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("growth_deepevent", ProfileManager.VERSION);
            Room room5 = this.b;
            if (room5 != null) {
                streamType = room5.getStreamType();
            } else {
                streamType = null;
            }
            map2.put("live_type", C0C7G.LIZ(streamType));
            String str = "0";
            if (!LivePluginProperties.LIVE_IS_CLEAR_SCREEN_OPTIMIZE.LIZ().booleanValue()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map2.put("is_screen_clear", obj);
            map2.putAll(C0C7G.LIZIZ(this.b));
            C1929207aJ.w.getClass();
            C1929207aJ c1929207aJLIZ = C1929307aK.LIZ();
            if (c1929207aJLIZ != null && (interfaceC1162704ZyJl1 = c1929207aJLIZ.jl1()) != null) {
                value = interfaceC1162704ZyJl1.getValue();
            } else {
                value = null;
            }
            if (value != null) {
                lValueOf2 = Long.valueOf(value.LJIILL());
            } else {
                lValueOf2 = null;
            }
            map2.put("game_id", String.valueOf(lValueOf2));
            if (value != null) {
                strLJIILLIIL = value.LJIILLIIL();
            } else {
                strLJIILLIIL = null;
            }
            map2.put("game_name", String.valueOf(strLJIILLIIL));
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
                str = ProfileManager.VERSION;
            }
            map2.put("if_clear_mode", str);
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Object[] objArr = new Object[6];
            objArr[0] = LiveShareLog.class;
            if (owner != null) {
                idString = owner.getIdString();
            }
            Intrinsics.checkNotNull(idString);
            objArr[1] = new FollowLog("live", idString, 1);
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_interact";
            c274780Aj3.LIZIZ = "live_detail";
            objArr[2] = c274780Aj3;
            objArr[3] = Room.class;
            objArr[4] = RecommendSourceLog.class;
            objArr[5] = LiveAdLog.inst();
            iLiveLoggerLIZLLL.sendLog("livesdk_follow", map2, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.anc12.com143", "lowanfol", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.AbstractC1778606r7
    public final C1778506r6 Lg(FragmentActivity cxt) {
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        return (C1778506r6) getViewModel(C1778506r6.class, this);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return !DataCenterExtensionsKt.isPortrait(dataCenter, true);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new C1778506r6(0);
    }

    @Override // X.InterfaceC1631406Kf
    public void onEvent(C1528505rs event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C1559205wp) {
            int i = ((C1559205wp) event).LIZ;
            ConstraintLayout constraintLayout = this.c;
            if (constraintLayout != null) {
                constraintLayout.setTranslationY(i);
                return;
            }
            return;
        }
        if (!(event instanceof ClearScreenEvent)) {
            return;
        }
        int i2 = 0;
        if (!VrUtils.LJIILLIIL(this.dataCenter, false) || (view = this.contentView) == null) {
            return;
        }
        if (((ClearScreenEvent) event).cleared) {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    public final void wh(Room room) {
        int i;
        HSImageView hSImageView;
        boolean z;
        long j;
        if (room == null) {
            return;
        }
        boolean z2 = false;
        if (C1781506ra.LIZ.getValue().booleanValue()) {
            C1778506r6 c1778506r6 = (C1778506r6) this.a;
            if (c1778506r6 != null) {
                z = c1778506r6.f;
                z2 = c1778506r6.h;
            } else {
                z = false;
            }
            if (c1778506r6 != null) {
                j = c1778506r6.g;
            } else {
                j = 0;
            }
            FollowUtil.LIZLLL(z, z2, j, room.getOwner(), "MediaAnchor-handleChanged", room, new ALambdaS887S0100000_3(this, 44));
        } else {
            View view = this.g;
            if (view != null) {
                C1778506r6 c1778506r62 = (C1778506r6) this.a;
                if (c1778506r62 != null && c1778506r62.f) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
            View view2 = this.g;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            C1778506r6 c1778506r63 = (C1778506r6) this.a;
            if (c1778506r63 != null && c1778506r63.f) {
                UIUtils.setViewVisibility(findViewById(R.id.space), 0);
            }
            Ch();
        }
        if (isScreenLandscape() && (hSImageView = this.d) != null) {
            hSImageView.setVisibility(8);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String idStr;
        User owner;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != 256598095) {
                if (iHashCode != 506917167) {
                    if (iHashCode == 560852175 && key.equals("data_union_room_change")) {
                        Ah();
                        return;
                    }
                    return;
                }
                if (!key.equals("data_login_event")) {
                    return;
                }
                LiveLoginEvent liveLoginEvent = (LiveLoginEvent) kVData.getData();
                Intrinsics.checkNotNull(liveLoginEvent);
                if (!liveLoginEvent.success) {
                    return;
                }
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                Room room = this.b;
                if (room != null && (owner = room.getOwner()) != null) {
                    idStr = owner.getIdStr();
                } else {
                    idStr = null;
                }
                ((InterfaceC1419010mvA) interfaceC1485280oe3User.queryUserWithIdExt(idStr).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(24), 4)).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 47), 28), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(25), 28));
                return;
            }
            if (!key.equals("cmd_update_live_hotspot_show")) {
                return;
            }
            if (Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                TextView textView = this.e;
                if (textView == null) {
                    return;
                }
                textView.setMaxWidth((int) UIUtils.dip2Px(this.q, 60.0f));
                return;
            }
            TextView textView2 = this.e;
            if (textView2 == null) {
                return;
            }
            textView2.setMaxWidth((int) UIUtils.dip2Px(this.q, 90.0f));
        }
    }

    @Override // X.AbstractC1778606r7, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        this.d = (HSImageView) findViewById(R.id.alt);
        this.c = (ConstraintLayout) findViewById(R.id._0_a_res_0x7f0ab12e);
        this.e = (TextView) findViewById(R.id.amx);
        this.f = (HSImageView) findViewById(R.id.avy);
        this.g = findViewById(R.id.jcp);
        this.h = (TextView) findViewById(R.id.jbj);
        this.i = (ProgressBar) findViewById(R.id.jc__res_0x7f0a4052);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id._45i_res_0x7f0ac9a1);
        this.k = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        View view = this.g;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIL(view);
        }
        TextView textView = this.h;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 305));
        }
        ImageView imageView = (ImageView) findViewById(R.id.jeb);
        this.j = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 306));
        }
        View view2 = this.contentView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 32));
        }
    }

    @Override // X.AbstractC1778606r7, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1614080rzn interfaceC1614080rzn;
        if (isScreenLandscape() && C1654906Tg.LIZJ(this.b)) {
            ViewGroup containerView = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
            UtilityKotlinExtentionsKt.LJIJI(containerView);
        } else {
            ViewGroup containerView2 = this.containerView;
            Intrinsics.checkNotNullExpressionValue(containerView2, "containerView");
            UtilityKotlinExtentionsKt.LJIL(containerView2);
        }
        Context context = this.context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.q = (FragmentActivity) context;
        TextView textView = this.h;
        int i = 0;
        if (textView != null) {
            textView.setVisibility(0);
        }
        this.v = C1635900sYz.LIZJ();
        this.s = (String) this.dataCenter.get("log_enter_live_source", "");
        this.contentView.setBackgroundResource(R.drawable.__res_0x7f085f91);
        this.contentView.setPadding(0, 0, 0, 0);
        UIUtils.setLayoutParams(this.d, UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18));
        Ah();
        try {
            View view = this.g;
            if (view != null) {
                view.setBackgroundResource(0);
            }
            ((ImageView) findViewById(R.id.r___res_0x7f0a78d0)).setAlpha(1.0f);
            ((ImageView) findViewById(R.id.jef)).setAlpha(0.0f);
            ((ImageView) findViewById(R.id.r___res_0x7f0a78d0)).setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086308));
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setTextColor(C1621630sBy.LJ(R.color.white));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.com47.im.com7.anc12.com143", "sefolvsty", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        super.onLoad(objArr);
        C1690206cr.LJII = this.containerView;
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            if (isScreenLandscape()) {
                i = 8;
            }
            hSImageView.setVisibility(i);
        }
        FrameLayout frameLayout = this.k;
        if (frameLayout != null && (interfaceC1614080rzn = this.v) != null) {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            interfaceC1614080rzn.Zl0(context2, dataCenter, frameLayout, true, true);
        }
        Ch();
    }

    public final void xh(C1485210odw c1485210odw) {
        boolean z;
        FrameLayout frameLayout;
        HSImageView hSImageView;
        long followStatus;
        RoomPlatformComponentsData roomPlatformComponentsData;
        RoomAvator roomAvator;
        RoomPlatformComponentsData roomPlatformComponentsData2;
        RoomAvator roomAvator2;
        User owner;
        if (!isViewValid()) {
            return;
        }
        this.dataCenter.get("data_room");
        if (c1485210odw != null) {
            Room room = this.b;
            if (room != null && (owner = room.getOwner()) != null) {
                owner.setFollowStatus(c1485210odw.getFollowStatus());
            }
            Room room2 = this.b;
            if (room2 != null && (roomPlatformComponentsData2 = room2.roomPlatformComponentsData) != null && (roomAvator2 = roomPlatformComponentsData2.getRoomAvator()) != null) {
                roomAvator2.setFollowStatus(c1485210odw.getFollowStatus());
            }
            C1778506r6 c1778506r6 = (C1778506r6) this.a;
            if (c1778506r6 != null) {
                Room room3 = this.b;
                if (room3 != null && (roomPlatformComponentsData = room3.roomPlatformComponentsData) != null && (roomAvator = roomPlatformComponentsData.getRoomAvator()) != null) {
                    followStatus = roomAvator.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                c1778506r6.g = followStatus;
            }
            C1778506r6 c1778506r62 = (C1778506r6) this.a;
            if (c1778506r62 != null) {
                c1778506r62.f = FollowUtil.LIZIZ(Long.valueOf(c1778506r62.g));
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (c1485210odw != null && c1485210odw.getFollowStatus() == 0) {
            z = true;
        } else {
            z = false;
        }
        dataCenter.lambda$put$1("data_is_followed", Boolean.valueOf(!z));
        if (c1485210odw != null && c1485210odw.getFollowStatus() == 0) {
            findViewById(R.id.r___res_0x7f0a78d0).setAlpha(1.0f);
            findViewById(R.id.jef).setAlpha(0.0f);
            findViewById(R.id.jee).setVisibility(8);
            TextView textView = this.h;
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (isScreenLandscape() && (hSImageView = this.d) != null) {
                hSImageView.setVisibility(8);
            }
            FrameLayout frameLayout2 = this.k;
            if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && (frameLayout = this.k) != null) {
                UtilityKotlinExtentionsKt.LJIJI(frameLayout);
            }
            View view = this.g;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIL(view);
                return;
            }
            return;
        }
        Bh();
    }
}
