package com.bytedance.android.livesdk.chatroom.widget;

import X.C04YG;
import X.C1566805y3;
import X.C1635900sYz;
import X.C1654906Tg;
import X.C1688206cX;
import X.C1694706da;
import X.C1781506ra;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1614080rzn;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.AuthenticationInfo;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.UnionAnchorWidget;
import com.bytedance.android.livesdk.common.MarqueeTextView;
import com.bytedance.android.livesdk.common.MinMaxWidthLinearLayout;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS6S0000200_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

@PlayerViewControl(key = PlayerViewControl.KEY.PortraitTopAnchor, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class VSAnchorInfoWidget extends LiveRecyclableWidget implements InterfaceC1668106Yi, Observer<KVData> {
    public HSImageView a;
    public TextView b;
    public TextView c;
    public View d;
    public View e;
    public HSImageView f;
    public ProgressBar g;
    public FrameLayout h;
    public MinMaxWidthLinearLayout i;
    public MarqueeTextView j;
    public HSImageView k;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1614080rzn f6413m;
    public Room o;
    public UnionAnchorWidget q;
    public final CompositeDisposable l = new CompositeDisposable();
    public final int n = 32;
    public long p = -1;
    public final AObjectS143S0100000_3 r = new AObjectS143S0100000_3(this, 104);
    public final VSAnchorInfoWidget$timerListener$1 s = new RoomTimer.Listener() { // from class: com.bytedance.android.livesdk.chatroom.widget.VSAnchorInfoWidget$timerListener$1
        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final String getTag() {
            return "VSAnchorInfoWidget";
        }

        @Override // com.bytedance.android.livesdk.chatroom.ui.RoomTimer.Listener
        public final boolean onTick(long j, long j2, int i) {
            long j3 = j * j2;
            if (j3 >= ImSdkSlowDbOpCostLimitSettings.DEFAULT && i == 0) {
                VSAnchorInfoWidget vSAnchorInfoWidget = this.LIZ;
                MarqueeTextView marqueeTextView = vSAnchorInfoWidget.j;
                if (marqueeTextView != null) {
                    marqueeTextView.startMarqueeIfNeed(new ALambdaS887S0100000_3(vSAnchorInfoWidget, 712));
                }
                return true;
            }
            if (j3 >= 110000 && i == 1) {
                VSAnchorInfoWidget vSAnchorInfoWidget2 = this.LIZ;
                MarqueeTextView marqueeTextView2 = vSAnchorInfoWidget2.j;
                if (marqueeTextView2 != null) {
                    marqueeTextView2.startMarqueeIfNeed(new ALambdaS887S0100000_3(vSAnchorInfoWidget2, 713));
                }
                return true;
            }
            return false;
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d434b;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Kg() {
        TextView textView = this.c;
        ProgressBar progressBar = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsAnchorFollow");
            textView = null;
        }
        textView.setVisibility(0);
        ProgressBar progressBar2 = this.g;
        if (progressBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowProgress");
        } else {
            progressBar = progressBar2;
        }
        progressBar.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1702406ep<RoomTimer> interfaceC1702406epHm1;
        RoomTimer value;
        MarqueeTextView marqueeTextView = this.j;
        if (marqueeTextView != null) {
            marqueeTextView.cancelAnimation();
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epHm1 = roomContextLIZLLL.Hm1()) != null && (value = interfaceC1702406epHm1.getValue()) != null) {
            value.removeListener(this.s);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.q = null;
        this.l.clear();
    }

    public final void th() {
        View view = this.d;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowContainer");
            view = null;
        }
        view.setVisibility(0);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFansClubContainer");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        View view3 = this.e;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
        } else {
            view2 = view3;
        }
        UtilityKotlinExtentionsKt.LJIJI(view2);
    }

    public final void Jg() {
        View view;
        View view2;
        if (C1654906Tg.LIZJ(this.o)) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                if (this.q == null) {
                    this.q = new UnionAnchorWidget(false);
                    enableSubWidgetManager();
                    WidgetManager widgetManager = this.subWidgetManager;
                    if (widgetManager != null) {
                        widgetManager.load(this.containerView, (Widget) this.q, false);
                    }
                }
                View view3 = this.contentView;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view3);
                }
                View view4 = this.contentView;
                if (view4 != null) {
                    LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(2), view4);
                }
                View view5 = this.contentView;
                if (view5 != null) {
                    LayoutParamExtensionsKt.LJIIJJI(view5, UtilityKotlinExtentionsKt.LJIIJ(2));
                }
                UnionAnchorWidget unionAnchorWidget = this.q;
                if (unionAnchorWidget != null && (view2 = unionAnchorWidget.contentView) != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                    return;
                }
                return;
            }
        }
        UnionAnchorWidget unionAnchorWidget2 = this.q;
        if (unionAnchorWidget2 != null && (view = unionAnchorWidget2.contentView) != null) {
            UtilityKotlinExtentionsKt.LJIJI(view);
        }
        View view6 = this.contentView;
        if (view6 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(view6);
    }

    public final void Lg() {
        Room room;
        Room room2;
        View view = this.d;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowContainer");
            view = null;
        }
        view.setVisibility(8);
        Room room3 = this.o;
        if (room3 != null && room3.isMergeVSRoom() && (((room = this.o) != null && !room.allowGift()) || ((room2 = this.o) != null && !room2.allowFansClub()))) {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
            } else {
                view2 = view3;
            }
            UtilityKotlinExtentionsKt.LJIL(view2);
            return;
        }
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFansClubContainer");
        } else {
            view2 = frameLayout;
        }
        view2.setVisibility(0);
    }

    public final void uh() {
        ImageModel avatarMedium;
        String remarkNameOrNickname;
        FollowInfo followInfo;
        Long lValueOf;
        AuthenticationInfo authenticationInfo;
        ImageModel imageModel;
        String remarkNameOrNickname2;
        InterfaceC1702406ep<RoomTimer> interfaceC1702406epHm1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUn1;
        String remarkNameOrNickname3;
        Room room = this.o;
        if (room != null) {
            HSImageView hSImageView = this.a;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsAnchorAvatar");
                hSImageView = null;
            }
            User owner = room.getOwner();
            if (owner != null) {
                avatarMedium = owner.getAvatarMedium();
            } else {
                avatarMedium = null;
            }
            ImageLoader.LIZ(hSImageView, avatarMedium, UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18));
            if (C1688206cX.LIZ()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43d_res_0x7f0ac948);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._43e_res_0x7f0ac949);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                this.i = (MinMaxWidthLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qi2);
                this.j = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qi1);
                this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.qi3);
                MinMaxWidthLinearLayout minMaxWidthLinearLayout = this.i;
                if (minMaxWidthLinearLayout != null) {
                    minMaxWidthLinearLayout.setVisibility(0);
                }
                ConstraintSet constraintSet = new ConstraintSet();
                ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.root);
                constraintSet.clone(constraintLayout);
                constraintSet.connect(R.id._45m_res_0x7f0ac9a5, 1, R.id.qi2, 2);
                constraintSet.connect(R.id._45i_res_0x7f0ac9a1, 1, R.id.qi2, 2);
                constraintSet.applyTo(constraintLayout);
                MinMaxWidthLinearLayout minMaxWidthLinearLayout2 = this.i;
                if (minMaxWidthLinearLayout2 != null) {
                    minMaxWidthLinearLayout2.setMinWidth(UtilityKotlinExtentionsKt.LJIIJ(48));
                }
                MarqueeTextView marqueeTextView = this.j;
                if (marqueeTextView != null) {
                    marqueeTextView.setMaxWidth(UtilityKotlinExtentionsKt.LJIIJ(59));
                }
            }
            if (C1688206cX.LIZ()) {
                C04YG c04yg = RoomContext.R9;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
                if (roomContextLIZLLL != null && (interfaceC1162204ZtUn1 = roomContextLIZLLL.un1()) != null && interfaceC1162204ZtUn1.getValue().booleanValue()) {
                    MarqueeTextView marqueeTextView2 = this.j;
                    if (marqueeTextView2 != null) {
                        User owner2 = room.getOwner();
                        if (owner2 != null) {
                            remarkNameOrNickname3 = owner2.getRemarkNameOrNickname();
                        } else {
                            remarkNameOrNickname3 = null;
                        }
                        marqueeTextView2.setTextWithEllipsis(remarkNameOrNickname3);
                    }
                } else {
                    MarqueeTextView marqueeTextView3 = this.j;
                    if (marqueeTextView3 != null) {
                        User owner3 = room.getOwner();
                        if (owner3 != null) {
                            remarkNameOrNickname2 = owner3.getRemarkNameOrNickname();
                        } else {
                            remarkNameOrNickname2 = null;
                        }
                        marqueeTextView3.setTextWithFading(remarkNameOrNickname2);
                    }
                }
                RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
                if (roomContextLIZLLL2 != null && (interfaceC1702406epHm1 = roomContextLIZLLL2.Hm1()) != null) {
                    if (!interfaceC1702406epHm1.hasValue()) {
                        interfaceC1702406epHm1.LIZJ(new ALambdaS6S0000200_3(111L, 1000L, 5));
                    }
                    interfaceC1702406epHm1.LIZ(new ALambdaS887S0100000_3(this, 711));
                }
                MarqueeTextView marqueeTextView4 = this.j;
                if (marqueeTextView4 != null) {
                    marqueeTextView4.setOnClickListener(new ALambdaS887S0100000_3(this, 709));
                }
            } else {
                TextView textView = this.b;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vsAnchorName");
                    textView = null;
                }
                User owner4 = room.getOwner();
                if (owner4 != null) {
                    remarkNameOrNickname = owner4.getRemarkNameOrNickname();
                } else {
                    remarkNameOrNickname = null;
                }
                textView.setText(remarkNameOrNickname);
            }
            User owner5 = room.getOwner();
            if (owner5 != null && (authenticationInfo = owner5.mAuthenticationInfo) != null && (imageModel = authenticationInfo.authenticationBadge) != null) {
                if (C1688206cX.LIZ()) {
                    ImageLoader.LJFF(this.k, imageModel);
                    HSImageView hSImageView2 = this.k;
                    if (hSImageView2 != null) {
                        hSImageView2.setVisibility(0);
                    }
                } else {
                    HSImageView hSImageView3 = this.f;
                    if (hSImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vsVerifyIcon");
                        hSImageView3 = null;
                    }
                    ImageLoader.LJFF(hSImageView3, imageModel);
                    HSImageView hSImageView4 = this.f;
                    if (hSImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("vsVerifyIcon");
                        hSImageView4 = null;
                    }
                    hSImageView4.setVisibility(0);
                }
            } else {
                HSImageView hSImageView5 = this.k;
                if (hSImageView5 != null) {
                    hSImageView5.setVisibility(8);
                }
                HSImageView hSImageView6 = this.f;
                if (hSImageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vsVerifyIcon");
                    hSImageView6 = null;
                }
                hSImageView6.setVisibility(8);
            }
            if (C1781506ra.LIZ.getValue().booleanValue()) {
                FollowUtil.LIZJ(room.getOwner(), "VSAnchorInfoWidget", room, true, new ALambdaS887S0100000_3(this, 710));
                return;
            }
            User owner6 = room.getOwner();
            if (owner6 != null && owner6.getFollowInfo() != null && (followInfo = owner6.getFollowInfo()) != null && (lValueOf = Long.valueOf(followInfo.followStatus)) != null && (1 == lValueOf.longValue() || 2 == lValueOf.longValue())) {
                Lg();
                return;
            } else {
                th();
                return;
            }
        }
        ALogger.e("VSAnchorInfoWidget", "vs_episode_info_widget load info failed cause of empty null data");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        String key = t2.getKey();
        if (key.hashCode() == 560852175 && key.equals("data_union_room_change")) {
            Jg();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PadConfigUtils.LIZJ()) {
            boolean z = false;
            if (configuration != null && configuration.orientation == 1) {
                z = true;
            }
            Ig(z);
        }
    }

    public final void Ig(boolean z) {
        FrameLayout.LayoutParams layoutParams;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ() && (layoutParams = (FrameLayout.LayoutParams) this.contentView.getLayoutParams()) != null) {
            if (!z) {
                layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(24);
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            } else {
                layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(22);
                layoutParams.topMargin = 0;
                layoutParams.bottomMargin = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        DataCenter dataCenter;
        Room room;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (!DataCenterExtensionsKt.isPortrait(dataCenter2, true) && (dataCenter = this.dataCenter) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && room.isMergeVSRoom()) {
            return true;
        }
        C1566805y3 c1566805y3 = VSDataContext.f6253m;
        DataCenter dataCenter3 = this.dataCenter;
        c1566805y3.getClass();
        VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter3);
        if (vSDataContextLIZIZ == null) {
            return false;
        }
        C951570alE c951570alE = vSDataContextLIZIZ.b;
        KProperty<?>[] kPropertyArr = VSDataContext.n;
        if (!((Boolean) ((InterfaceC1162304Zu) c951570alE.LIZ(vSDataContextLIZIZ, kPropertyArr[0])).getValue()).booleanValue()) {
            return false;
        }
        return ((Boolean) ((InterfaceC1162304Zu) vSDataContextLIZIZ.c.LIZ(vSDataContextLIZIZ, kPropertyArr[3])).getValue()).booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162704Zy<Room> interactionDataPrepared;
        InterfaceC918970Zue interfaceC918970Zue;
        String currentUserIdStr;
        this.contentView.setVisibility(0);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.o = DataCenterExtensionsKt.room(dataCenter);
        this.f6413m = C1635900sYz.LIZJ();
        UserCenter userCenter = (UserCenter) this.dataCenter.get("data_user_center");
        Room room = this.o;
        FrameLayout frameLayout = null;
        if (room != null) {
            String ownerUserIdString = room.getOwnerUserIdString();
            if (userCenter != null) {
                currentUserIdStr = userCenter.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            Intrinsics.areEqual(ownerUserIdString, currentUserIdStr);
        }
        View view = this.contentView;
        if (view != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._42__res_0x7f0ac944);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43d_res_0x7f0ac948);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43b_res_0x7f0ac946);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43e_res_0x7f0ac949);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.f = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45n_res_0x7f0ac9a6);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.g = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45m_res_0x7f0ac9a5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45o_res_0x7f0ac9a7);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View view2 = this.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsFollowContainer");
                view2 = null;
            }
            view2.setVisibility(8);
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
                view3 = null;
            }
            view3.setVisibility(8);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._45i_res_0x7f0ac9a1);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            this.h = frameLayout2;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsFansClubContainer");
                frameLayout2 = null;
            }
            frameLayout2.setVisibility(8);
            this.i = (MinMaxWidthLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qi2);
            this.j = (MarqueeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qi1);
            this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qi3);
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            if (!DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                HSImageView hSImageView = this.a;
                if (hSImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vsAnchorAvatar");
                    hSImageView = null;
                }
                hSImageView.setVisibility(8);
                float f = 2;
                this.contentView.setPadding((int) UtilityKotlinExtentionsKt.LJIIIZ(f), 0, (int) UtilityKotlinExtentionsKt.LJIIIZ(f), 0);
            } else {
                HSImageView hSImageView2 = this.a;
                if (hSImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("vsAnchorAvatar");
                    hSImageView2 = null;
                }
                hSImageView2.setVisibility(0);
                this.contentView.setPadding(0, 0, (int) UtilityKotlinExtentionsKt.LJIIIZ(2), 0);
            }
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            Ig(DataCenterExtensionsKt.isPortrait(dataCenter3, true));
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("data_keyboard_status", this.r);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new ACListenerS41S0100000_3(this, 173));
        View view4 = this.e;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsFollowedContainer");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new View.OnClickListener() { // from class: X.04eo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view5) {
                ViewEventTracker.onViewClick(view5);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view5);
                } else {
                    OperateMonitor.onClick(view5, ViewOnClickListenerC1192704eo.class.getName());
                    LIZ(this, view5);
                }
            }

            public static void LIZ(ViewOnClickListenerC1192704eo viewOnClickListenerC1192704eo, View view5) {
                String simpleName;
                viewOnClickListenerC1192704eo.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1192704eo.toString());
                        sb.append(',');
                        if (view5 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view5.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.VSAnchorInfoWidget$initEvent$2", "com_bytedance_android_livesdk_chatroom_widget_VSAnchorInfoWidget$initEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Disposable disposableSubscribe = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().followStateChanged().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 707), 457), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(448), 457));
        if (disposableSubscribe != null) {
            this.l.add(disposableSubscribe);
        }
        TextView textView = this.c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vsAnchorFollow");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0100000_3(this, 174));
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter5 = this.dataCenter;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter5);
        if (roomContextLIZ != null && (interactionDataPrepared = roomContextLIZ.getInteractionDataPrepared()) != null && interactionDataPrepared.getValue() == null && (interfaceC918970Zue = (InterfaceC918970Zue) interactionDataPrepared.onValueChanged().as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 708), 457));
        }
        uh();
        DataCenter dataCenter6 = this.dataCenter;
        if (dataCenter6 != null) {
            dataCenter6.observe("data_union_room_change", this);
        }
        C1694706da.LJI = this.containerView;
        Jg();
        InterfaceC1614080rzn interfaceC1614080rzn = this.f6413m;
        if (interfaceC1614080rzn != null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            DataCenter dataCenter7 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter7, "dataCenter");
            FrameLayout frameLayout3 = this.h;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("vsFansClubContainer");
            } else {
                frameLayout = frameLayout3;
            }
            interfaceC1614080rzn.Zl0(context, dataCenter7, frameLayout, true, true);
        }
    }
}
