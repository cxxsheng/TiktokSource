package com.bytedance.android.live.broadcastgame.xplay.floatwindow;

import X.AbstractC1587520rIx;
import X.C06W1;
import X.C079C;
import X.C0PBC;
import X.C0XNL;
import X.C1440100nTB;
import X.C1460770o0W;
import X.C1461730o24;
import X.C1464310o6E;
import X.C1468500oCz;
import X.C1468510oD0;
import X.C1478970oTs;
import X.C1635900sYz;
import X.C1752906my;
import X.C21210417sh;
import X.C21210517si;
import X.C2359291HGy;
import X.C279740Ar3;
import X.InterfaceC1588860rL7;
import Y.ACListenerS42S0200000_30;
import Y.ACListenerS67S0100000_30;
import Y.AConsumerS117S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.api.IPublicScreenService;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class XplayFloatWindowView extends ConstraintLayout {
    public boolean a;
    public final CompositeDisposable b;
    public C1460770o0W c;
    public ViewHolder d;
    public IMessageManager e;
    public C1461730o24 f;
    public final C1468500oCz g;
    public final C1468510oD0 h;
    public boolean i;
    public boolean j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ViewState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ViewState[] $VALUES;
        public static final ViewState InteractiveCollapsed;
        public static final ViewState InteractiveExpanded;
        public static final ViewState NonInteractive;

        public static EnumEntries<ViewState> getEntries() {
            return $ENTRIES;
        }

        public static ViewState[] values() {
            return (ViewState[]) $VALUES.clone();
        }

        static {
            ViewState viewState = new ViewState("InteractiveExpanded", 0);
            InteractiveExpanded = viewState;
            ViewState viewState2 = new ViewState("InteractiveCollapsed", 1);
            InteractiveCollapsed = viewState2;
            ViewState viewState3 = new ViewState("NonInteractive", 2);
            NonInteractive = viewState3;
            ViewState[] viewStateArr = {viewState, viewState2, viewState3};
            $VALUES = viewStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(viewStateArr);
        }

        public static ViewState valueOf(String str) {
            return (ViewState) Enum.valueOf(ViewState.class, str);
        }

        public ViewState(String str, int i) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewHolder viewHolder = this.d;
        if (viewHolder != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewHolder.LJIIJ);
            IMessageManager iMessageManager = this.e;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(this.f);
            }
        }
        this.b.clear();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0o24] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        ViewHolder viewHolder;
        C1460770o0W c1460770o0W;
        IWRDSMessageManager iWRDSMessageManager;
        ViewGroup viewGroup;
        View childAt;
        super.onAttachedToWindow();
        final ViewHolder viewHolder2 = this.d;
        if (viewHolder2 != null && (c1460770o0W = this.c) != null) {
            IPublicScreenService iPublicScreenService = (IPublicScreenService) ServiceManager.getService(IPublicScreenService.class);
            if (iPublicScreenService != null) {
                DataCenter dataCenter = c1460770o0W.LIZ;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewCreateFloatTextMessageView = iPublicScreenService.createFloatTextMessageView(dataCenter, context, false, true, new ALambdaS914S0100000_30(this, 733));
                if ((viewCreateFloatTextMessageView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCreateFloatTextMessageView) != null && (childAt = viewGroup.getChildAt(0)) != null) {
                    int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(6);
                    childAt.setPadding(iLJIIIZ, 0, iLJIIIZ, iLJIIIZ);
                    if (childAt instanceof RecyclerView) {
                        childAt.setTag("messageRecyclerView");
                    }
                }
                ViewGroup viewGroup2 = viewHolder2.LJIIJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                viewGroup2.addView(viewCreateFloatTextMessageView);
            } else {
                XplayLog.LIZIZ("XplayFloatWindowView", "failed to obtain IPublicScreenService");
            }
            this.f = new OnMessageListener() { // from class: X.0o24
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    XplayFloatWindowView.ViewHolder viewHolder3;
                    RoomStatsMessage roomStatsMessage;
                    if (iMessage != null && Intrinsics.areEqual(iMessage.getMessageMethod(), "WebcastRoomStatsMessage") && (viewHolder3 = viewHolder2) != null) {
                        String displayMiddle = null;
                        if ((iMessage instanceof RoomStatsMessage) && (roomStatsMessage = (RoomStatsMessage) iMessage) != null) {
                            displayMiddle = roomStatsMessage.getDisplayMiddle();
                        }
                        if (!TextUtils.isEmpty(displayMiddle)) {
                            viewHolder3.LJIIIIZZ.setText(displayMiddle);
                        }
                    }
                }
            };
            IMessageManager iMessageManager = (IMessageManager) c1460770o0W.LIZ.get("data_message_manager");
            this.e = iMessageManager;
            if (iMessageManager != null) {
                C1461730o24 c1461730o24 = this.f;
                if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
                    iWRDSMessageManager.addWRDSMessageListener("WebcastRoomStatsMessage", c1461730o24);
                }
            }
        }
        C1460770o0W c1460770o0W2 = this.c;
        if (c1460770o0W2 == null || (viewHolder = this.d) == null) {
            return;
        }
        RxUtilKt.LIZIZ(C0PBC.LIZJ(c1460770o0W2.LIZIZ).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(viewHolder, 732), 319)), this.b);
    }

    public final void D1(C1478970oTs offset) {
        C1468500oCz c1468500oCz = this.g;
        c1468500oCz.getClass();
        Intrinsics.checkNotNullParameter(offset, "offset");
        RectF rectFLIZLLL = c1468500oCz.LIZLLL();
        rectFLIZLLL.offset(offset.LIZIZ().floatValue(), offset.LIZJ().floatValue());
        C1468500oCz.LIZIZ(rectFLIZLLL, c1468500oCz.LIZJ());
        C21210517si.LJ(c1468500oCz.LIZ, new C1478970oTs(rectFLIZLLL.left, rectFLIZLLL.top));
    }

    public final void H1(int i) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1460770o0W c1460770o0W = this.c;
        if (c1460770o0W != null) {
            E1(linkedHashMap, c1460770o0W);
        }
        linkedHashMap.put("click_location", String.valueOf(i));
        C2359291HGy.LIZLLL().sendLog("livesdk_barrage_clear_screen_page_click", linkedHashMap, Room.class);
    }

    public final class ViewHolder {
        public final C1460770o0W LIZ;
        public ViewState LIZIZ;
        public final CompositeDisposable LIZJ;
        public final DuxTextView LIZLLL;
        public final NoMoreSpaceTextView LJ;
        public final FrameLayout LJFF;
        public final View LJI;
        public final ViewGroup LJII;
        public final DuxTextView LJIIIIZZ;
        public final View LJIIIZ;
        public final ViewGroup LJIIJ;
        public final float LJIIJJI;
        public final float LJIIL;
        public final float LJIILIIL;
        public final float LJIILJJIL;
        public final float LJIILL;
        public boolean LJIILLIIL;
        public final Queue<AbstractC1587520rIx<?>> LJIIZILJ;
        public boolean LJIJ;
        public InterfaceC1588860rL7<AbstractC1587520rIx<?>> LJIJI;
        public final /* synthetic */ XplayFloatWindowView LJIJJ;

        public final void LIZJ(ViewState state) {
            Intrinsics.checkNotNullParameter(state, "state");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchState ");
            sb.append(state);
            sb.append(" (");
            sb.append(state.ordinal());
            sb.append(')');
            XplayLog.LIZ("XplayFloatWindowView", StringBuilderCache.release(sb));
            this.LIZJ.clear();
            this.LIZIZ = state;
            int i = C1440100nTB.LIZ[state.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        LIZ(false, true);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                LIZ(false, false);
                return;
            }
            LIZ(true, false);
        }

        public final void LIZ(final boolean z, final boolean z2) {
            int i;
            float f;
            float f2;
            final float f3;
            float f4;
            this.LJIILLIIL = true;
            Drawable background = this.LJIIIZ.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            if (z) {
                i = 12;
            } else {
                i = 15;
            }
            float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(i);
            if (z) {
                f = 1.0f;
                f2 = 0.0f;
            } else {
                f = 0.0f;
                f2 = -180.0f;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(background, "cornerRadius", fLJIIIZ);
            final int width = this.LJIIJ.getWidth();
            final int height = this.LJIIJ.getHeight();
            if (z) {
                f3 = this.LJIIJJI;
            } else if (z2) {
                f3 = this.LJIILIIL;
            } else {
                f3 = this.LJIIL;
            }
            if (z) {
                f4 = this.LJIILJJIL;
            } else {
                f4 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            final float f5 = f4;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0cuO
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    float fFloatValue = ((Float) animatedValue).floatValue();
                    int i2 = width;
                    float f6 = i2 + ((f3 - i2) * fFloatValue);
                    int i3 = height;
                    float f7 = i3 + ((f5 - i3) * fFloatValue);
                    ViewGroup viewGroup = this.LJIIJ;
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    layoutParams.width = (int) f6;
                    layoutParams.height = (int) f7;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
                    if (z) {
                        fFloatValue = 1 - fFloatValue;
                    }
                    XplayFloatWindowView.ViewHolder viewHolder = this;
                    viewHolder.LIZLLL.setPadding(0, 0, (int) (viewHolder.LJIILL * fFloatValue), 0);
                }
            });
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIIJ, (Property<ViewGroup, Float>) View.ALPHA, f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJII, (Property<ViewGroup, Float>) View.ALPHA, f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.LJI, (Property<View, Float>) View.ROTATION, f2);
            final View childAt = this.LJIIJ.getChildAt(0);
            AnimatorSet animatorSet = new AnimatorSet();
            final XplayFloatWindowView xplayFloatWindowView = this.LJIJJ;
            animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            animatorSet.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0o0X
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    XplayFloatWindowView.ViewHolder viewHolder = this;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) viewHolder.LJIIJJI, (int) viewHolder.LJIILJJIL, Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    this.LJIIJ.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    this.LJIIJ.setBackground(new BitmapDrawable(xplayFloatWindowView.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    View view = childAt;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    RecyclerView recyclerView;
                    RecyclerView.Adapter adapter;
                    View view = childAt;
                    if (view != null) {
                        view.setVisibility(0);
                        this.LJIIJ.setBackground(null);
                    }
                    if (z2) {
                        this.LIZLLL.setText("开启直播间清屏");
                        this.LIZLLL.setAlpha(1.0f);
                        this.LJFF.setForeground(null);
                        this.LJI.setVisibility(8);
                    } else {
                        this.LIZLLL.setText("取消清屏");
                        this.LIZLLL.setAlpha(0.8f);
                        this.LJFF.setForeground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f087337));
                        this.LJI.setVisibility(0);
                    }
                    if (z && (recyclerView = (RecyclerView) this.LJIIJ.findViewWithTag("messageRecyclerView")) != null && (adapter = recyclerView.getAdapter()) != null) {
                        recyclerView.smoothScrollToPosition(adapter.getItemCount());
                    }
                    this.LJIILLIIL = false;
                }
            });
            RxUtilKt.LIZIZ(RxUtilKt.LIZ(animatorSet, true), this.LIZJ);
            animatorSet.start();
        }

        public final void LIZIZ(IPublicScreenService iPublicScreenService, InterfaceC1588860rL7<AbstractC1587520rIx<?>> interfaceC1588860rL7) {
            Queue<AbstractC1587520rIx<?>> queue = this.LJIIZILJ;
            if (!queue.isEmpty()) {
                LinkedList linkedList = (LinkedList) queue;
                IBaseLiveMessage iBaseLiveMessage = ((AbstractC1587520rIx) linkedList.poll()).LIZIZ;
                Intrinsics.checkNotNullExpressionValue(iBaseLiveMessage, "getMessage(...)");
                iPublicScreenService.renderLiveMessageWithPublicScreenProcessor(iBaseLiveMessage, this.LJ, interfaceC1588860rL7);
                this.LJ.setVisibility(0);
                final boolean z = !linkedList.isEmpty();
                final ALambdaS304S0300000_30 aLambdaS304S0300000_30 = new ALambdaS304S0300000_30(this, (ViewHolder) iPublicScreenService, (IPublicScreenService) interfaceC1588860rL7, (InterfaceC1588860rL7<AbstractC1587520rIx<?>>) 8);
                final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, (Property<NoMoreSpaceTextView, Float>) View.ALPHA, 0.0f);
                objectAnimatorOfFloat.setDuration(250L);
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lJ2
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        aLambdaS304S0300000_30.invoke();
                        if (!z) {
                            this.LJ.setVisibility(8);
                            this.LJIJ = false;
                        }
                    }
                });
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJ, (Property<NoMoreSpaceTextView, Float>) View.TRANSLATION_Y, -UtilityKotlinExtentionsKt.LJIIIZ(8), 0.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.LJ, (Property<NoMoreSpaceTextView, Float>) View.ALPHA, 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0lJ1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        long j;
                        NoMoreSpaceTextView noMoreSpaceTextView = this.a.LJ;
                        final ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                        Runnable runnable = new Runnable() { // from class: X.0lJ0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                objectAnimator.start();
                            }
                        };
                        if (z) {
                            j = 500;
                        } else {
                            j = 1000;
                        }
                        TimonTransmit.android_view_View_postDelayed(noMoreSpaceTextView, runnable, j);
                    }
                });
                animatorSet.setDuration(250L);
                animatorSet.start();
                this.LJIJ = true;
                return;
            }
            this.LJIJ = false;
        }

        public ViewHolder(final XplayFloatWindowView xplayFloatWindowView, XplayFloatWindowView rootView, C1460770o0W floatWindowContext) {
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(floatWindowContext, "floatWindowContext");
            this.LJIJJ = xplayFloatWindowView;
            this.LIZ = floatWindowContext;
            this.LIZJ = new CompositeDisposable();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5ce_res_0x7f0acb5c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            this.LIZLLL = duxTextView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5ch_res_0x7f0acb5f);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.LJ = (NoMoreSpaceTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5ci_res_0x7f0acb60);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            this.LJFF = frameLayout;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5cg_res_0x7f0acb5e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5cb_res_0x7f0acb59);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            this.LJII = viewGroup;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5cd_res_0x7f0acb5b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
            this.LJIIIIZZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5cf_res_0x7f0acb5d);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._5ck_res_0x7f0acb62);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
            this.LJIIJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
            this.LJIIJJI = UtilityKotlinExtentionsKt.LJIIIZ(230);
            this.LJIIL = UtilityKotlinExtentionsKt.LJIIIZ(86);
            this.LJIILIIL = UtilityKotlinExtentionsKt.LJIIIZ(119);
            this.LJIILJJIL = UtilityKotlinExtentionsKt.LJIIIZ(146);
            this.LJIILL = UtilityKotlinExtentionsKt.LJIIIZ(2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS67S0100000_30(this, 14));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS42S0200000_30(this, xplayFloatWindowView, 7));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView.ViewHolder.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    Integer num;
                    anonymousClass3.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    DataCenter dataCenter = ViewHolder.this.LIZ.LIZ;
                    int iIntValue = 0;
                    if (dataCenter != null && (num = (Integer) dataCenter.get("data_member_count", (String) 0)) != null) {
                        iIntValue = num.intValue();
                    }
                    IRoom iRoomLJ = C079C.LJ(ViewHolder.this.LIZ.LIZ);
                    C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
                    if (c06w1LJIIIZ != null) {
                        c06w1LJIIIZ.sY(xplayFloatWindowView.getContext(), -1, iRoomLJ, String.valueOf(iIntValue), jCurrentTimeMillis, null, AFLambdaS388S0000000_30.get$arr$(158));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView$ViewHolder$3", "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowView$ViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            LiveImageUtils.loadImage((HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(xplayFloatWindowView, R.id._5cj_res_0x7f0acb61), floatWindowContext.LIZJ.LJII.LJ);
            this.LJIIZILJ = new LinkedList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0oD0 r4 = r6.h
            r4.getClass()
            int r1 = r7.getAction()
            r3 = 1
            if (r1 == 0) goto L4f
            r0 = 2
            if (r1 != r0) goto L55
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r4.LIZJ
            float r1 = X.C21210417sh.LIZ(r1, r0)
            int r0 = r4.LIZ
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L55
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZIZ = r0
            com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView r0 = r4.LIZLLL
            r0.requestDisallowInterceptTouchEvent(r3)
            com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView r0 = r4.LIZLLL
            r0.getClass()
            com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView r2 = r4.LIZLLL
            X.0oTs r1 = X.C21210517si.LIZJ(r7)
            X.0oTs r0 = r4.LIZJ
            X.0oTs r0 = X.C21210417sh.LIZIZ(r1, r0)
            r2.D1(r0)
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L79
            boolean r5 = r0.booleanValue()
            goto L5a
        L4f:
            X.0oTs r0 = X.C21210517si.LIZJ(r7)
            r4.LIZJ = r0
        L55:
            boolean r3 = super.onInterceptTouchEvent(r7)
            goto L44
        L5a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L6c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L78
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L6c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L6c
            if (r0 == 0) goto L78
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L6c
            return r5
        L6c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView"
            java.lang.String r0 = "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L78:
            return r5
        L79:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1468510oD0 c1468510oD0 = this.h;
        c1468510oD0.getClass();
        int action = event.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        zOnTouchEvent = super.onTouchEvent(event);
                    } else {
                        C1468500oCz c1468500oCz = c1468510oD0.LIZLLL.g;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz.LIZ, c1468500oCz.LIZLLL);
                    }
                } else {
                    C1478970oTs c1478970oTsLIZIZ = C21210417sh.LIZIZ(C21210517si.LIZJ(event), c1468510oD0.LIZIZ);
                    c1468510oD0.LIZIZ = C21210517si.LIZJ(event);
                    c1468510oD0.LIZLLL.D1(c1478970oTsLIZIZ);
                }
            } else {
                C1468500oCz c1468500oCz2 = c1468510oD0.LIZLLL.g;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz2.LIZ, c1468500oCz2.LIZLLL);
                c1468510oD0.LIZLLL.performClick();
            }
        } else {
            c1468510oD0.LIZIZ = C21210517si.LIZJ(event);
            c1468510oD0.LIZLLL.requestDisallowInterceptTouchEvent(true);
            c1468510oD0.LIZLLL.getClass();
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.fl.XplayFloatWindowView", "com_bytedance_android_live_broadcastgame_xplay_floatwindow_XplayFloatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XplayFloatWindowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void E1(Map map, C1460770o0W c1460770o0W) {
        map.put("is_clear_screen", C279740Ar3.LIZIZ(c1460770o0W.LIZIZ.getValue().booleanValue()));
        C1464310o6E c1464310o6E = c1460770o0W.LIZJ.LJII;
        map.put("game_name", c1464310o6E.LIZJ);
        map.put("game_app_id", c1464310o6E.LIZIZ);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1460770o0W c1460770o0W = this.c;
            if (c1460770o0W != null) {
                E1(linkedHashMap, c1460770o0W);
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_barrage_clear_screen_page_show", linkedHashMap, Room.class);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XplayFloatWindowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new CompositeDisposable();
        this.g = new C1468500oCz(this);
        this.h = new C1468510oD0(this);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.j) {
            this.j = false;
            C1468500oCz c1468500oCz = this.g;
            c1468500oCz.LJ(c1468500oCz.LIZLLL);
            if (this.g.LIZ().LIZJ().floatValue() == 0.0f) {
                C1468500oCz c1468500oCz2 = this.g;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz2.LIZ, c1468500oCz2.LIZLLL);
                XplayLog.LIZ("XplayFloatWindowView", "window position restored");
            } else {
                XplayLog.LIZ("XplayFloatWindowView", "window position restore failed, moving to default position");
                C1468500oCz c1468500oCz3 = this.g;
                int[] iArr = c1468500oCz3.LJ;
                if (iArr == null) {
                    float fLIZ = C1752906my.LIZ(getContext(), 132.0f);
                    C1468500oCz c1468500oCz4 = this.g;
                    C1478970oTs c1478970oTs = new C1478970oTs(0.0f, fLIZ);
                    c1468500oCz4.getClass();
                    RectF rectFLIZLLL = c1468500oCz4.LIZLLL();
                    rectFLIZLLL.offsetTo(c1478970oTs.LIZIZ().floatValue(), c1478970oTs.LIZJ().floatValue());
                    C1468500oCz.LIZIZ(rectFLIZLLL, c1468500oCz4.LIZJ());
                    C21210517si.LJ(c1468500oCz4.LIZ, new C1478970oTs(rectFLIZLLL.left, rectFLIZLLL.top));
                    C1468500oCz c1468500oCz5 = this.g;
                    if (c1468500oCz5.LJ == null) {
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz5.LIZ, iArr2);
                        c1468500oCz5.LJ = iArr2;
                    }
                } else {
                    c1468500oCz3.LJ(iArr);
                }
                this.g.LIZ();
                C1468500oCz c1468500oCz6 = this.g;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz6.LIZ, c1468500oCz6.LIZLLL);
            }
        }
        if (this.i) {
            this.i = false;
            C1478970oTs c1478970oTsLIZ = this.g.LIZ();
            Intrinsics.checkNotNullParameter(c1478970oTsLIZ, "<this>");
            if (c1478970oTsLIZ.LIZIZ().floatValue() == 0.0f && c1478970oTsLIZ.LIZJ().floatValue() == 0.0f) {
                return;
            }
            XplayLog.LIZ("XplayFloatWindowView", "constrain after window resize");
            C1468500oCz c1468500oCz7 = this.g;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1468500oCz7.LIZ, c1468500oCz7.LIZLLL);
        }
    }
}
