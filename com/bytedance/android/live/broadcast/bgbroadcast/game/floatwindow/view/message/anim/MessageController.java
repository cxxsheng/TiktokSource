package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim;

import X.AbstractC1456330ntM;
import X.AbstractC1461350o1S;
import X.C08US;
import X.C08UW;
import X.C1457080nuZ;
import X.C1457110nuc;
import X.C1458880nxT;
import X.C1459130nxs;
import X.C1461300o1N;
import X.C1461310o1O;
import X.C1621630sBy;
import X.InterfaceC1461410o1Y;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.Spannable;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.BaseMessageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class MessageController {
    public final String LIZ;
    public final Context LIZIZ;
    public final C1458880nxT LIZJ;
    public final int LIZLLL;
    public final C1459130nxs LJ;
    public final Function1<ViewSize, Unit> LJFF;
    public State LJI;
    public final C1457110nuc LJII;
    public final FrameLayout LJIIIIZZ;
    public final FrameLayout LJIIIZ;
    public final C1461310o1O LJIIJ;
    public AbstractC1456330ntM LJIIJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State GONE;
        public static final State NORMAL;
        public static final State SPECIAL;
        public static final State VISIBLE;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("VISIBLE", 0);
            VISIBLE = state;
            State state2 = new State("NORMAL", 1);
            NORMAL = state2;
            State state3 = new State("SPECIAL", 2);
            SPECIAL = state3;
            State state4 = new State("GONE", 3);
            GONE = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final void LIZLLL() {
        this.LIZJ.LJFF(ViewSize.LJ);
        this.LJII.setVisibility(8);
        this.LJIIIIZZ.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIIZZ);
        this.LJIIIZ.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" hideContainerView");
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
    }

    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" onShow");
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
        this.LJI = State.VISIBLE;
        AbstractC1456330ntM abstractC1456330ntM = this.LJIIJJI;
        if (abstractC1456330ntM != null) {
            LJIIIIZZ(abstractC1456330ntM);
        }
    }

    public final void LJII() {
        int i;
        int i2 = 0;
        this.LJII.setVisibility(0);
        this.LJII.setAlpha(1.0f);
        FrameLayout frameLayout = this.LJIIIIZZ;
        if (this.LJI == State.NORMAL) {
            i = 0;
        } else {
            i = 8;
        }
        frameLayout.setVisibility(i);
        FrameLayout frameLayout2 = this.LJIIIZ;
        if (this.LJI != State.SPECIAL) {
            i2 = 8;
        }
        frameLayout2.setVisibility(i2);
    }

    public final void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" MessageController onHide");
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
        this.LJI = State.GONE;
        C1461300o1N c1461300o1N = this.LJIIJ.LJIIIIZZ;
        Iterator<AbstractC1461350o1S> it = c1461300o1N.LIZJ.iterator();
        while (it.hasNext()) {
            AbstractC1461350o1S next = it.next();
            InterfaceC1461410o1Y listener = c1461300o1N.LIZ;
            next.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((ArrayList) next.LIZJ).remove(listener);
            next.LIZIZ(Reason.CLEAR);
        }
        c1461300o1N.LIZJ.clear();
        LIZLLL();
    }

    public final void LIZJ(View view) {
        if (this.LIZLLL == 2) {
            view.measure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
            if (view.getMeasuredWidth() != 0) {
                this.LJFF.invoke(new ViewSize((int) C1621630sBy.LJJIJ(view.getMeasuredWidth()), 40, false, false));
            } else {
                this.LJFF.invoke(ViewSize.LJI);
            }
        }
    }

    public final void LJ(MessageSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" hideSpecialMessage source ");
        sb.append(source);
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
        AbstractC1456330ntM abstractC1456330ntM = this.LJIIJJI;
        if (abstractC1456330ntM != null && source == abstractC1456330ntM.LJFF()) {
            this.LJIIJJI = null;
            if (this.LJI == State.SPECIAL) {
                this.LJI = State.VISIBLE;
            }
            LIZLLL();
        }
    }

    public final void LIZIZ(Spannable message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" addNormalMessage cur state ");
        sb.append(this.LJI);
        sb.append("，addTeamPlayMessage:");
        sb.append((Object) message);
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
        State state = this.LJI;
        if (state != State.GONE && state != State.SPECIAL) {
            this.LJI = State.NORMAL;
            C1458880nxT c1458880nxT = this.LIZJ;
            ViewSize viewSize = ViewSize.LJ;
            c1458880nxT.LJFF(ViewSize.LJIIJJI);
            LJII();
            this.LJIIJ.LIZ(new C08UW(MessageSource.COMMENT, message));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(" addNormalMessage state: ");
        sb2.append(this.LJI);
        sb2.append(" return");
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.AbstractC1587520rIx<?> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = " addNormalMessage cur state "
            r1.append(r0)
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r0 = r5.LJI
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "MessageController"
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog.LIZIZ(r2, r0)
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r1 = r5.LJI
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController.State.GONE
            if (r1 == r0) goto La3
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController.State.SPECIAL
            if (r1 == r0) goto La3
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController.State.NORMAL
            r5.LJI = r0
            X.0nxT r1 = r5.LIZJ
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize.LJ
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize.LJIIJJI
            r1.LJFF(r0)
            r5.LJII()
            T extends com.bytedance.android.live.base.model.message.IBaseLiveMessage r4 = r6.LIZIZ
            java.lang.String r0 = "getMessage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            boolean r0 = r4 instanceof com.bytedance.android.livesdk.message.model.GiftMessage
            r3 = 1
            if (r0 == 0) goto L8a
            r1 = r4
            com.bytedance.android.livesdk.message.model.GiftMessage r1 = (com.bytedance.android.livesdk.message.model.GiftMessage) r1
            int r0 = r1.getClientGiftSource()
            if (r0 != r3) goto L77
            com.bytedance.android.livesdk.gift.model.Gift r0 = r1.getGift()
            if (r0 == 0) goto L77
            com.bytedance.android.livesdk.gift.model.Gift r0 = r1.getGift()
        L5a:
            if (r0 != 0) goto L6a
        L5c:
            boolean r0 = r4 instanceof com.bytedance.android.live.base.model.message.IRoomMessage
            if (r0 == 0) goto L96
            com.bytedance.android.live.base.model.message.IRoomMessage r4 = (com.bytedance.android.live.base.model.message.IRoomMessage) r4
            if (r4 == 0) goto L96
            boolean r0 = r4.isGiftTypeMessage()
            if (r0 != r3) goto L96
        L6a:
            X.0o1O r2 = r5.LJIIJ
            X.08UY r1 = new X.08UY
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource.GIFT_INFO
            r1.<init>(r0, r6)
            r2.LIZ(r1)
            return
        L77:
            java.lang.Class<com.bytedance.android.live.core.gift.IGiftCoreService> r0 = com.bytedance.android.live.core.gift.IGiftCoreService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.core.gift.IGiftCoreService r2 = (com.bytedance.android.live.core.gift.IGiftCoreService) r2
            if (r2 == 0) goto L5c
            long r0 = r1.getGiftId()
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r2.findLiteGiftById(r0)
            goto L5a
        L8a:
            boolean r0 = r4 instanceof com.bytedance.android.live.base.model.message.IGiftGroupMessage
            if (r0 == 0) goto L5c
            r0 = r4
            com.bytedance.android.live.base.model.message.IGiftGroupMessage r0 = (com.bytedance.android.live.base.model.message.IGiftGroupMessage) r0
            com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol r0 = r0.getRealGift()
            goto L5a
        L96:
            X.0o1O r2 = r5.LJIIJ
            X.08UX r1 = new X.08UX
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource.COMMENT
            r1.<init>(r0, r6)
            r2.LIZ(r1)
            return
        La3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = " addNormalMessage state: "
            r1.append(r0)
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController$State r0 = r5.LJI
            r1.append(r0)
            java.lang.String r0 = " return"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog.LIZIZ(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.message.anim.MessageController.LIZ(X.0rIx):void");
    }

    public final void LJIIIIZZ(AbstractC1456330ntM message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" showSpecialMessage cur state ");
        sb.append(this.LJI);
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
        if (this.LJI == State.GONE) {
            if (message.LJFF().getLevel() == 1) {
                this.LJIIJJI = message;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZ);
            sb2.append(" showSpecialMessage message level ");
            sb2.append(message.LJFF().getLevel());
            FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb2));
            return;
        }
        if (Intrinsics.areEqual(this.LJIIJJI, message) && this.LJI == State.SPECIAL) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.LIZ);
            sb3.append(" showSpecialMessage same message");
            FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb3));
            return;
        }
        this.LJI = State.SPECIAL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIZ);
        this.LJIIJJI = message;
        this.LIZJ.LJFF(ViewSize.LJIIJJI);
        LJII();
        final BaseMessageView baseMessageViewLIZ = C08US.LIZ(this.LIZIZ, message, this.LIZLLL);
        if (baseMessageViewLIZ != null) {
            baseMessageViewLIZ.setVisibility(8);
            LIZJ(baseMessageViewLIZ);
            this.LJII.setClickable(true);
            this.LJIIIZ.addView(baseMessageViewLIZ);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(baseMessageViewLIZ, "translationY", -100.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(Math.max(this.LJ.LJI, 100L));
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08fn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    baseMessageViewLIZ.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MessageController(String scene, Context context, ViewGravity gravity, C1458880nxT messageWindow, C1457080nuZ dataContext, int i, C1459130nxs duration, Function1<? super ViewSize, Unit> safeBorderChecker) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        Intrinsics.checkNotNullParameter(messageWindow, "messageWindow");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(safeBorderChecker, "safeBorderChecker");
        this.LIZ = scene;
        this.LIZIZ = context;
        this.LIZJ = messageWindow;
        this.LIZLLL = i;
        this.LJ = duration;
        this.LJFF = safeBorderChecker;
        this.LJI = State.GONE;
        C1457110nuc c1457110nuc = messageWindow.g;
        this.LJII = c1457110nuc;
        FrameLayout normalLayout = c1457110nuc.getNormalLayout();
        this.LJIIIIZZ = normalLayout;
        this.LJIIIZ = messageWindow.g.getSpecialLayout();
        this.LJIIJ = new C1461310o1O(context, normalLayout, gravity, duration, dataContext, i, new ALambdaS914S0100000_30(this, 53), new ALambdaS861S0100000_30(this, 35));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" init duration:");
        sb.append(duration);
        FloatWindowDebugLog.LIZIZ("MessageController", StringBuilderCache.release(sb));
    }
}
