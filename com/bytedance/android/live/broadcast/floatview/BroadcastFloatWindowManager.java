package com.bytedance.android.live.broadcast.floatview;

import X.C07S2;
import X.C1408400me3;
import X.C1457720nvb;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450060njF;
import Y.AConsumerS117S0100000_30;
import Y.AUListenerS29S0101000_30;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.app.NotificationManagerCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatMessageView;
import com.bytedance.android.live.broadcast.floatview.BroadcastFloatWindowManager;
import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class BroadcastFloatWindowManager implements InterfaceC1450060njF {
    public static final Lazy<BroadcastFloatWindowManager> LJIIIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS328S0000000_30.get$arr$(132));
    public NotificationManagerCompat LIZ;
    public NotificationManager LIZIZ;
    public Notification LIZJ;
    public View LIZLLL;
    public BroadcastFloatMessageView LJ;
    public Disposable LJFF;
    public ValueAnimator LJI;
    public Boolean LJII;
    public int LJIIIIZZ;

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class BroadcastAudioFloatViewConfig {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ BroadcastAudioFloatViewConfig[] $VALUES;
            public static final BroadcastAudioFloatViewConfig TAG_BROADCAST_FLOAT_MSG_VIEW;
            public static final BroadcastAudioFloatViewConfig TAG_BROADCAST_FLOAT_TIP_VIEW;
            public static final BroadcastAudioFloatViewConfig TAG_BROADCAST_FLOAT_VIEW;
            public final int height;
            public final int moveType;
            public final boolean showEnter;
            public final String tag;
            public final int width;
            public final int x;
            public final int y;

            public static EnumEntries<BroadcastAudioFloatViewConfig> getEntries() {
                return $ENTRIES;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getMoveType() {
                return this.moveType;
            }

            public final boolean getShowEnter() {
                return this.showEnter;
            }

            public final String getTag() {
                return this.tag;
            }

            public final int getWidth() {
                return this.width;
            }

            public final int getX() {
                return this.x;
            }

            public final int getY() {
                return this.y;
            }

            public static BroadcastAudioFloatViewConfig[] values() {
                return (BroadcastAudioFloatViewConfig[]) $VALUES.clone();
            }

            static {
                BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig = new BroadcastAudioFloatViewConfig("TAG_BROADCAST_FLOAT_VIEW", 0, "broadcast_video_float_view", C1621630sBy.LJJI() - C1621630sBy.LIZJ(72.0f), C1621630sBy.LJIL() - C1621630sBy.LIZJ(200.0f), C1621630sBy.LIZJ(60.0f), C1621630sBy.LIZJ(60.0f), 3, true);
                TAG_BROADCAST_FLOAT_VIEW = broadcastAudioFloatViewConfig;
                BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig2 = new BroadcastAudioFloatViewConfig("TAG_BROADCAST_FLOAT_TIP_VIEW", 1, "broadcast_video_float_tip_view", C1621630sBy.LJJI() - C1621630sBy.LIZJ(214.0f), C1621630sBy.LJIL() - C1621630sBy.LIZJ(191.0f), C1621630sBy.LIZJ(134.0f), C1621630sBy.LIZJ(42.0f), 5, false);
                TAG_BROADCAST_FLOAT_TIP_VIEW = broadcastAudioFloatViewConfig2;
                BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig3 = new BroadcastAudioFloatViewConfig("TAG_BROADCAST_FLOAT_MSG_VIEW", 2, "broadcast_video_float_msg_view", C1621630sBy.LJJI() - C1621630sBy.LIZJ(275.0f), C1621630sBy.LJIL() - C1621630sBy.LIZJ(200.0f), C1621630sBy.LIZJ(195.0f), C1621630sBy.LIZJ(60.0f), 5, false);
                TAG_BROADCAST_FLOAT_MSG_VIEW = broadcastAudioFloatViewConfig3;
                BroadcastAudioFloatViewConfig[] broadcastAudioFloatViewConfigArr = {broadcastAudioFloatViewConfig, broadcastAudioFloatViewConfig2, broadcastAudioFloatViewConfig3};
                $VALUES = broadcastAudioFloatViewConfigArr;
                $ENTRIES = EnumEntriesKt.enumEntries(broadcastAudioFloatViewConfigArr);
            }

            public static BroadcastAudioFloatViewConfig valueOf(String str) {
                return (BroadcastAudioFloatViewConfig) Enum.valueOf(BroadcastAudioFloatViewConfig.class, str);
            }

            public BroadcastAudioFloatViewConfig(String str, int i, String str2, int i2, int i3, int i4, int i5, int i6, boolean z) {
                this.tag = str2;
                this.x = i2;
                this.y = i3;
                this.width = i4;
                this.height = i5;
                this.moveType = i6;
                this.showEnter = z;
            }
        }

        public static BroadcastFloatWindowManager LIZ() {
            return BroadcastFloatWindowManager.LJIIIZ.getValue();
        }
    }

    @Override // X.InterfaceC1450060njF
    public final boolean LIZ() {
        return PermissionUtil.hasOverlayPermission(C1621630sBy.LJI());
    }

    @Override // X.InterfaceC1450060njF
    public final int LIZJ() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtDl1 = broadcastFloatContextLIZ.dl1()) != null) {
            return interfaceC1162204ZtDl1.getValue().intValue();
        }
        return 0;
    }

    @Override // X.InterfaceC1450060njF
    public final long LIZLLL() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtZk1 = broadcastFloatContextLIZ.Zk1()) != null) {
            return interfaceC1162204ZtZk1.getValue().longValue();
        }
        return 0L;
    }

    public static LiveFloatWindow LJI(Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig) {
        return (LiveFloatWindow) LiveFloatWindowManager.get(broadcastAudioFloatViewConfig.getTag());
    }

    @Override // X.InterfaceC1450060njF
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PermissionUtil.jumpOverlayPermissionPage(context);
    }

    public static void LJII(Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig) {
        LiveFloatWindow liveFloatWindowLJI;
        LiveFloatWindow liveFloatWindowLJI2 = LJI(broadcastAudioFloatViewConfig);
        if (liveFloatWindowLJI2 != null && liveFloatWindowLJI2.isShowing() && (liveFloatWindowLJI = LJI(broadcastAudioFloatViewConfig)) != null) {
            liveFloatWindowLJI.hide();
        }
    }

    public final PendingIntent LJFF(Context context) {
        Intent intent = new Intent(context, (Class<?>) ((IMiddlewareHostApp) ServiceManager.LJIIJ(IMiddlewareHostApp.class)).getHostActivity(5));
        intent.addFlags(536870912);
        if (C1408400me3.LIZ.getValue().booleanValue()) {
            intent.addFlags(67108864);
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, 67108864);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent, 0);
    }

    @Override // X.InterfaceC1450060njF
    public final boolean LIZIZ(IRoom iRoom) {
        LiveMode streamType;
        if (PermissionUtil.hasOverlayPermission(C1621630sBy.LJI()) && C1457720nvb.LIZIZ() != BroadcastFloatContext.FloatStatus.DESTROY && C1457720nvb.LIZIZ() != BroadcastFloatContext.FloatStatus.NONE && C07S2.LIZ.getValue().booleanValue() && LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK.LIZ().booleanValue()) {
            if (iRoom != null) {
                streamType = iRoom.getStreamType();
            } else {
                streamType = null;
            }
            if (streamType == LiveMode.AUDIO) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(final Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig, final View view) {
        LiveFloatWindow liveFloatWindowLJI;
        LiveFloatWindow liveFloatWindowLJI2 = LJI(broadcastAudioFloatViewConfig);
        if ((liveFloatWindowLJI2 == null || !liveFloatWindowLJI2.isShowing()) && PermissionUtil.hasOverlayPermission(C1621630sBy.LJI())) {
            if (LiveFloatWindowManager.get(broadcastAudioFloatViewConfig.getTag()) == null) {
                LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C1621630sBy.LJI());
                builderWith.setView(view);
                builderWith.setWidth(broadcastAudioFloatViewConfig.getWidth());
                builderWith.setHeight(broadcastAudioFloatViewConfig.getHeight());
                builderWith.setTag(broadcastAudioFloatViewConfig.getTag());
                builderWith.setMoveType(broadcastAudioFloatViewConfig.getMoveType());
                builderWith.setMargin(C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(200.0f));
                builderWith.setMoveStyle(300L, new AccelerateDecelerateInterpolator());
                builderWith.setDesktopShow(true);
                builderWith.setX(broadcastAudioFloatViewConfig.getX());
                builderWith.setY(broadcastAudioFloatViewConfig.getY());
                builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0nvZ
                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onMoveEnd() {
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
                        int iIntValue;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
                        super.onMoveEnd();
                        BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
                        if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtBl1 = broadcastFloatContextLIZ.bl1()) != null) {
                            BroadcastFloatContext broadcastFloatContextLIZ2 = C1457720nvb.LIZ();
                            if (broadcastFloatContextLIZ2 != null && (interfaceC1162204ZtBl12 = broadcastFloatContextLIZ2.bl1()) != null) {
                                iIntValue = interfaceC1162204ZtBl12.getValue().intValue();
                            } else {
                                iIntValue = 0;
                            }
                            interfaceC1162204ZtBl1.setValue(Integer.valueOf(iIntValue + 1));
                        }
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onClick() throws PendingIntent.CanceledException {
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
                        super.onClick();
                        BroadcastFloatWindowManager broadcastFloatWindowManager = this.LIZ;
                        BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig2 = BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_TIP_VIEW;
                        broadcastFloatWindowManager.getClass();
                        BroadcastFloatWindowManager.LJII(broadcastAudioFloatViewConfig2);
                        BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig3 = broadcastAudioFloatViewConfig;
                        if (broadcastAudioFloatViewConfig3 == BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_VIEW || broadcastAudioFloatViewConfig3 == BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW) {
                            BroadcastFloatWindowManager broadcastFloatWindowManager2 = this.LIZ;
                            Context context = view.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            broadcastFloatWindowManager2.getClass();
                            if (!PermissionUtil.canBackgroundStart(context)) {
                                LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                                builder.LJI(R.string.__res_0x7f11b1e8);
                                builder.LJFF(R.string.__res_0x7f119723);
                                builder.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0nvc
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i) {
                                        dialogInterface.dismiss();
                                    }
                                });
                                builder.LJIIIIZZ(true);
                                return;
                            }
                            BroadcastFloatContext broadcastFloatContextLIZ = C1457720nvb.LIZ();
                            if (broadcastFloatContextLIZ != null && (interfaceC1162204ZtAl1 = broadcastFloatContextLIZ.al1()) != null) {
                                interfaceC1162204ZtAl1.setValue(Boolean.TRUE);
                            }
                            PendingIntent pendingIntentLJFF = broadcastFloatWindowManager2.LJFF(context);
                            if (pendingIntentLJFF == null) {
                                return;
                            }
                            pendingIntentLJFF.send();
                        }
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onEnterEnd() {
                        super.onEnterEnd();
                        if (broadcastAudioFloatViewConfig == BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_VIEW && C1457720nvb.LIZIZ() == BroadcastFloatContext.FloatStatus.SHOWING) {
                            BroadcastFloatWindowManager broadcastFloatWindowManager = this.LIZ;
                            BroadcastFloatMessageView broadcastFloatMessageView = broadcastFloatWindowManager.LJ;
                            if (broadcastFloatMessageView != null) {
                                broadcastFloatWindowManager.getClass();
                                broadcastFloatWindowManager.LJIIIIZZ(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW, broadcastFloatMessageView);
                            }
                            BroadcastFloatWindowManager broadcastFloatWindowManager2 = this.LIZ;
                            View view2 = broadcastFloatWindowManager2.LIZLLL;
                            if (view2 != null) {
                                broadcastFloatWindowManager2.getClass();
                                PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_AUDIO_FLOAT_CLICK_TIP;
                                if (pluginProperty.LIZ().booleanValue()) {
                                    C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                                    broadcastFloatWindowManager2.LJIIIIZZ(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_TIP_VIEW, view2);
                                    broadcastFloatWindowManager2.LJFF = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(broadcastFloatWindowManager2, 144), 92), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(34), 92));
                                }
                            }
                        }
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onPosUpdate(int i, int i2) {
                        boolean zAreEqual;
                        int iLIZJ;
                        LiveFloatWindow liveFloatWindowLJI3;
                        ValueAnimator valueAnimator;
                        int i3;
                        super.onPosUpdate(i, i2);
                        final BroadcastFloatWindowManager broadcastFloatWindowManager = this.LIZ;
                        BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig broadcastAudioFloatViewConfig2 = broadcastAudioFloatViewConfig;
                        broadcastFloatWindowManager.getClass();
                        int i4 = C1457710nva.LIZ[broadcastAudioFloatViewConfig2.ordinal()];
                        if (i4 != 1) {
                            if (i4 != 2 && i4 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            if (i > (C1621630sBy.LJJI() - C1621630sBy.LIZJ(60.0f)) / 2) {
                                zAreEqual = Intrinsics.areEqual(broadcastFloatWindowManager.LJII, Boolean.FALSE);
                                broadcastFloatWindowManager.LJII = Boolean.TRUE;
                                iLIZJ = i - C1621630sBy.LIZJ(203.0f);
                            } else {
                                zAreEqual = Intrinsics.areEqual(broadcastFloatWindowManager.LJII, Boolean.TRUE);
                                broadcastFloatWindowManager.LJII = Boolean.FALSE;
                                iLIZJ = i + C1621630sBy.LIZJ(68.0f);
                            }
                            broadcastFloatWindowManager.LJIIIIZZ = iLIZJ;
                            if (zAreEqual) {
                                BroadcastFloatMessageView broadcastFloatMessageView = broadcastFloatWindowManager.LJ;
                                if (broadcastFloatMessageView != null) {
                                    broadcastFloatMessageView.f5598m = Intrinsics.areEqual(broadcastFloatWindowManager.LJII, Boolean.FALSE);
                                    int childCount = broadcastFloatMessageView.getChildCount();
                                    for (int i5 = 0; i5 < childCount; i5++) {
                                        View childAt = broadcastFloatMessageView.getChildAt(i5);
                                        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                                        if (broadcastFloatMessageView.f5598m) {
                                            i3 = 8388611;
                                        } else {
                                            i3 = 8388613;
                                        }
                                        LayoutParamExtensionsKt.LJIIIZ(childAt, i3);
                                    }
                                    broadcastFloatMessageView.postInvalidate();
                                }
                                if (!Intrinsics.areEqual((Object) null, Boolean.valueOf(Intrinsics.areEqual(broadcastFloatWindowManager.LJII, Boolean.FALSE)))) {
                                    ValueAnimator valueAnimator2 = broadcastFloatWindowManager.LJI;
                                    if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = broadcastFloatWindowManager.LJI) != null) {
                                        valueAnimator.cancel();
                                    }
                                    LiveFloatWindow liveFloatWindowLJI4 = BroadcastFloatWindowManager.LJI(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW);
                                    if (liveFloatWindowLJI4 != null) {
                                        int x = liveFloatWindowLJI4.getX();
                                        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, 1.0f);
                                        broadcastFloatWindowManager.LJI = valueAnimatorOfFloat;
                                        if (valueAnimatorOfFloat != null) {
                                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS29S0101000_30(x, broadcastFloatWindowManager, 4));
                                        }
                                        ValueAnimator valueAnimator3 = broadcastFloatWindowManager.LJI;
                                        if (valueAnimator3 != null) {
                                            TimonTransmit.android_animation_Animator_addListener(valueAnimator3, new AnimatorListenerAdapter() { // from class: X.0nvm
                                                public DelegateAnimatorListener _d_p;

                                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                                public final void onAnimationEnd(Animator animation) {
                                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                                    ValueAnimator valueAnimator4 = broadcastFloatWindowManager.LJI;
                                                    if (valueAnimator4 != null) {
                                                        valueAnimator4.removeAllUpdateListeners();
                                                    }
                                                    ValueAnimator valueAnimator5 = broadcastFloatWindowManager.LJI;
                                                    if (valueAnimator5 != null) {
                                                        valueAnimator5.removeAllListeners();
                                                    }
                                                    broadcastFloatWindowManager.LJI = null;
                                                }
                                            });
                                        }
                                        ValueAnimator valueAnimator4 = broadcastFloatWindowManager.LJI;
                                        if (valueAnimator4 != null) {
                                            valueAnimator4.setDuration(300L);
                                        }
                                        ValueAnimator valueAnimator5 = broadcastFloatWindowManager.LJI;
                                        if (valueAnimator5 != null) {
                                            valueAnimator5.setInterpolator(new AccelerateDecelerateInterpolator());
                                        }
                                        ValueAnimator valueAnimator6 = broadcastFloatWindowManager.LJI;
                                        if (valueAnimator6 != null) {
                                            valueAnimator6.start();
                                        }
                                    }
                                }
                            } else {
                                ValueAnimator valueAnimator7 = broadcastFloatWindowManager.LJI;
                                if ((valueAnimator7 == null || !valueAnimator7.isRunning()) && (liveFloatWindowLJI3 = BroadcastFloatWindowManager.LJI(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW)) != null) {
                                    liveFloatWindowLJI3.updateX(iLIZJ);
                                }
                            }
                            int iLIZJ2 = i2 + C1621630sBy.LIZJ(0.0f);
                            LiveFloatWindow liveFloatWindowLJI5 = BroadcastFloatWindowManager.LJI(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_MSG_VIEW);
                            if (liveFloatWindowLJI5 != null) {
                                liveFloatWindowLJI5.updateY(iLIZJ2);
                            }
                        }
                        BroadcastFloatWindowManager.LJII(BroadcastFloatWindowManager.Companion.BroadcastAudioFloatViewConfig.TAG_BROADCAST_FLOAT_TIP_VIEW);
                    }
                });
                if (broadcastAudioFloatViewConfig.getShowEnter()) {
                    builderWith.setShowEnterAnimator(300L, new AccelerateDecelerateInterpolator());
                }
                Intrinsics.checkNotNull(builderWith);
                LiveFloatWindow liveFloatWindowLJI3 = LJI(broadcastAudioFloatViewConfig);
                if (liveFloatWindowLJI3 != null && liveFloatWindowLJI3.isShowing() && (liveFloatWindowLJI = LJI(broadcastAudioFloatViewConfig)) != null) {
                    liveFloatWindowLJI.dismiss();
                }
                builderWith.build();
            }
            LiveFloatWindow liveFloatWindowLJI4 = LJI(broadcastAudioFloatViewConfig);
            if (liveFloatWindowLJI4 != null) {
                liveFloatWindowLJI4.show();
            }
        }
    }
}
