package com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui;

import O.O;
import X.C0XNL;
import X.C1616290s3M;
import X.C1621630sBy;
import X.C653730Pdo;
import X.C902550ZMc;
import X.InterfaceC1616530s3k;
import X.RunnableC1616390s3W;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IMatchHotMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.HotMsgType;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.utils.MatchLogHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GroupMsgView extends FrameLayout {
    public final int A;
    public final int B;
    public boolean C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public GroupAnimType I;

    /* renamed from: J, reason: collision with root package name */
    public Boolean f6655J;
    public Disposable K;
    public final ViewGroup a;
    public GroupType b;
    public final ViewGroup c;
    public final HSImageView d;
    public final ViewGroup e;
    public final ViewGroup f;
    public final HSImageView g;
    public final TextView h;
    public boolean i;
    public final TextView j;
    public final TextView k;
    public InterfaceC1616530s3k l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f6656m;
    public AnimatorSet n;
    public AnimatorSet o;
    public AnimatorSet p;
    public AnimatorSet q;
    public AnimatorSet r;
    public AnimatedDrawable2 s;

    /* renamed from: t, reason: collision with root package name */
    public long f6657t;
    public RunnableC1616390s3W u;
    public int v;
    public int w;
    public int x;
    public final Integer y;
    public final int z;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class GroupType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GroupType[] $VALUES;
        public static final GroupType LEFT;
        public static final GroupType RIGHT;
        public final int value;

        public static EnumEntries<GroupType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GroupType[] values() {
            return (GroupType[]) $VALUES.clone();
        }

        static {
            GroupType groupType = new GroupType("LEFT", 0, 0);
            LEFT = groupType;
            GroupType groupType2 = new GroupType("RIGHT", 1, 1);
            RIGHT = groupType2;
            GroupType[] groupTypeArr = {groupType, groupType2};
            $VALUES = groupTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(groupTypeArr);
        }

        public static GroupType valueOf(String str) {
            return (GroupType) Enum.valueOf(GroupType.class, str);
        }

        public GroupType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean getBattleEnd() {
        return this.G;
    }

    public final boolean getDismissed() {
        return this.H;
    }

    public final boolean getEntered() {
        return this.E;
    }

    public final Boolean getImgLoadStatus() {
        return this.f6655J;
    }

    public final Disposable getLoadBgDisposable() {
        return this.K;
    }

    public final GroupAnimType getPos() {
        return this.I;
    }

    public final boolean getWebpEntered() {
        return this.F;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class GroupAnimType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GroupAnimType[] $VALUES;
        public static final GroupAnimType DOWN;
        public static final GroupAnimType TOP;

        public static EnumEntries<GroupAnimType> getEntries() {
            return $ENTRIES;
        }

        public static GroupAnimType[] values() {
            return (GroupAnimType[]) $VALUES.clone();
        }

        static {
            GroupAnimType groupAnimType = new GroupAnimType("TOP", 0);
            TOP = groupAnimType;
            GroupAnimType groupAnimType2 = new GroupAnimType("DOWN", 1);
            DOWN = groupAnimType2;
            GroupAnimType[] groupAnimTypeArr = {groupAnimType, groupAnimType2};
            $VALUES = groupAnimTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(groupAnimTypeArr);
        }

        public static GroupAnimType valueOf(String str) {
            return (GroupAnimType) Enum.valueOf(GroupAnimType.class, str);
        }

        public GroupAnimType(String str, int i) {
        }
    }

    private final float getBattleInPos() {
        int left;
        if (this.b == GroupType.LEFT) {
            left = (-this.z) + this.B;
        } else {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                left = (viewGroup.getLeft() + this.z) - this.B;
            } else {
                return 0.0f;
            }
        }
        return left;
    }

    private final float getBattleInWithWebpPos() {
        int left;
        if (this.b == GroupType.LEFT) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return 0.0f;
            }
            left = viewGroup.getLeft() + this.B;
        } else {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            left = viewGroup2.getLeft() - this.B;
        }
        return left;
    }

    private final float getBattleOutPos() {
        int left;
        if (this.b == GroupType.LEFT) {
            left = -this.z;
        } else {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                left = viewGroup.getLeft() + this.z;
            } else {
                return 0.0f;
            }
        }
        return left;
    }

    private final float getBattleOutWithWebpPos() {
        int left;
        if (this.b == GroupType.LEFT) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return 0.0f;
            }
            left = viewGroup.getLeft();
        } else {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            left = viewGroup2.getLeft();
        }
        return left;
    }

    private final float getContainerDownPos() {
        int top;
        if (this.b == GroupType.LEFT) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return 0.0f;
            }
            top = viewGroup.getTop() + this.A;
        } else {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            top = viewGroup2.getTop();
        }
        return top;
    }

    private final float getContainerUpPos() {
        int top;
        if (this.b == GroupType.LEFT) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return 0.0f;
            }
            top = viewGroup.getTop();
        } else {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            top = viewGroup2.getTop() - this.A;
        }
        return top;
    }

    private final float getEnterAnimEndPos() {
        int left;
        if (this.b == GroupType.LEFT) {
            left = (-this.z) + this.B;
        } else {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                left = (viewGroup.getLeft() + this.z) - this.B;
            } else {
                return 0.0f;
            }
        }
        return left;
    }

    public final long getCurCombo() {
        try {
            return Long.parseLong(this.k.getText().toString());
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.ui.gro25", "gcur1com15", "java/lang/NumberFormatException", ProfileManager.VERSION);
            return 0L;
        }
    }

    private final float getEnterAnimStartPos() {
        int width;
        int i;
        if (this.b == GroupType.LEFT) {
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return 0.0f;
            }
            i = -viewGroup.getWidth();
        } else {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return 0.0f;
            }
            int left = viewGroup2.getLeft();
            ViewGroup viewGroup3 = this.a;
            if (viewGroup3 != null) {
                width = viewGroup3.getWidth();
            } else {
                width = 0;
            }
            i = left + width;
        }
        return i;
    }

    public final void LJI() {
        if (Intrinsics.areEqual(this.f6655J, Boolean.FALSE)) {
            InterfaceC1616530s3k interfaceC1616530s3k = this.l;
            if (interfaceC1616530s3k != null) {
                interfaceC1616530s3k.LIZ();
                return;
            }
            return;
        }
        int i = this.D + 1;
        this.D = i;
        if (i != 2) {
            return;
        }
        this.f6655J = Boolean.TRUE;
        InterfaceC1616530s3k interfaceC1616530s3k2 = this.l;
        if (interfaceC1616530s3k2 == null) {
            return;
        }
        interfaceC1616530s3k2.LIZIZ();
    }

    public final void LIZ() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        this.E = true;
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setAlpha(1.0f);
        }
        AnimatedDrawable2 animatedDrawable2 = this.s;
        if (animatedDrawable2 != null) {
            animatedDrawable2.jumpToFrame(animatedDrawable2.getFrameCount() - 1);
        }
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            return;
        }
        C1616290s3M.LIZLLL(viewGroup2, getBattleOutPos(), getBattleInWithWebpPos(), 0L, 0.66f, 0.0f, 0.34f).start();
        this.F = true;
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0s3o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ();
            }
        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void LIZIZ() {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            return;
        }
        animatorArr[0] = C1616290s3M.LIZLLL(viewGroup, getBattleInWithWebpPos(), getBattleOutWithWebpPos(), 1000L, 0.84f, 0.0f, 0.16f);
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            return;
        }
        animatorArr[1] = C1616290s3M.LIZLLL(viewGroup2, getBattleOutWithWebpPos(), getBattleInWithWebpPos(), 1000L, 0.84f, 0.0f, 0.16f);
        animatorSet.playSequentially(animatorArr);
        this.o = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3Z
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.getDismissed()) {
                    this.a.setBattleEnd(true);
                    InterfaceC1616530s3k interfaceC1616530s3k = this.a.l;
                    if (interfaceC1616530s3k != null) {
                        interfaceC1616530s3k.LIZJ();
                    }
                }
            }
        });
        AnimatorSet animatorSet2 = this.o;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void LIZJ() {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        View view = this.a;
        if (view == null) {
            view = new View(getContext());
        }
        animatorArr[0] = C1616290s3M.LIZLLL(view, getBattleInPos(), getBattleOutPos(), 1000L, 0.84f, 0.0f, 0.16f);
        View view2 = this.a;
        if (view2 == null) {
            view2 = new View(getContext());
        }
        animatorArr[1] = C1616290s3M.LIZLLL(view2, getBattleOutPos(), getBattleInPos(), 1000L, 0.84f, 0.0f, 0.16f);
        animatorSet.playSequentially(animatorArr);
        this.q = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3a
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.getDismissed()) {
                    this.a.setBattleEnd(true);
                    InterfaceC1616530s3k interfaceC1616530s3k = this.a.l;
                    if (interfaceC1616530s3k != null) {
                        interfaceC1616530s3k.LIZJ();
                    }
                }
            }
        });
        AnimatorSet animatorSet2 = this.q;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final Float LIZLLL() {
        TextPaint paint;
        TextView textView = this.h;
        CharSequence text = null;
        if (textView == null || (paint = textView.getPaint()) == null) {
            return null;
        }
        TextView textView2 = this.h;
        if (textView2 != null) {
            text = textView2.getText();
        }
        return Float.valueOf(paint.measureText(String.valueOf(text)) + this.k.getPaint().measureText(this.k.getText().toString()) + this.j.getPaint().measureText(this.j.getText().toString()) + C1621630sBy.LIZJ(71.0f));
    }

    public final void LJII() {
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            return;
        }
        animatorArr[0] = C1616290s3M.LIZ(viewGroup);
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            return;
        }
        animatorArr[1] = C1616290s3M.LIZLLL(viewGroup2, getEnterAnimStartPos(), getEnterAnimEndPos(), 1250L, 0.14f, 1.0f, 0.34f);
        animatorSet.playTogether(animatorArr);
        this.f6656m = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3b
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.getDismissed()) {
                    this.a.setEntered(true);
                    InterfaceC1616530s3k interfaceC1616530s3k = this.a.l;
                    if (interfaceC1616530s3k != null) {
                        interfaceC1616530s3k.LIZLLL();
                    }
                }
            }
        });
        AnimatorSet animatorSet2 = this.f6656m;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void LJIIIIZZ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.u);
        AnimatorSet animatorSet = new AnimatorSet();
        this.r = animatorSet;
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            animatorSet.play(ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f));
        }
        AnimatorSet animatorSet2 = this.r;
        if (animatorSet2 != null) {
            animatorSet2.setDuration(300L);
        }
        AnimatorSet animatorSet3 = this.r;
        if (animatorSet3 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0s3c
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.setDismissed(true);
                    InterfaceC1616530s3k interfaceC1616530s3k = this.a.l;
                    if (interfaceC1616530s3k != null) {
                        interfaceC1616530s3k.onEnd();
                    }
                }
            });
        }
        AnimatorSet animatorSet4 = this.r;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    public final void LJIIL() {
        this.l = null;
        this.x = 1;
        this.w = 1;
        LJ(this.f6656m);
        LJ(this.n);
        LJ(this.o);
        LJ(this.p);
        LJ(this.q);
        LJ(this.r);
        TimonTransmit.android_view_View_removeCallbacks(this, this.u);
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            viewGroup.clearAnimation();
        }
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 != null) {
            viewGroup2.clearAnimation();
        }
        Disposable disposable = this.K;
        if (disposable != null) {
            disposable.dispose();
        }
        clearAnimation();
    }

    public final void LJIILJJIL() {
        Animatable animatable;
        long j;
        DraweeController controller;
        AnimatorSet animatorSet = new AnimatorSet();
        Animator[] animatorArr = new Animator[2];
        HSImageView hSImageView = this.g;
        if (hSImageView == null) {
            return;
        }
        animatorArr[0] = C1616290s3M.LIZ(hSImageView);
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            return;
        }
        Animator animatorLIZLLL = C1616290s3M.LIZLLL(viewGroup, getBattleOutPos(), getBattleInWithWebpPos(), 1000L, 0.66f, 0.0f, 0.34f);
        int frameCount = 1;
        animatorArr[1] = animatorLIZLLL;
        animatorSet.playTogether(animatorArr);
        this.p = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3Y
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!this.a.getDismissed()) {
                    this.a.setWebpEntered(true);
                    InterfaceC1616530s3k interfaceC1616530s3k = this.a.l;
                    if (interfaceC1616530s3k != null) {
                        interfaceC1616530s3k.LJ();
                    }
                    this.a.v = 0;
                }
            }
        });
        HSImageView hSImageView2 = this.g;
        AnimatedDrawable2 animatedDrawable2 = null;
        if (hSImageView2 != null && (controller = hSImageView2.getController()) != null) {
            animatable = controller.getAnimatable();
        } else {
            animatable = null;
        }
        if (animatable instanceof AnimatedDrawable2) {
            animatedDrawable2 = (AnimatedDrawable2) animatable;
        }
        this.s = animatedDrawable2;
        if (animatedDrawable2 != null) {
            long loopDurationMs = animatedDrawable2.getLoopDurationMs();
            AnimatedDrawable2 animatedDrawable22 = this.s;
            if (animatedDrawable22 != null) {
                frameCount = animatedDrawable22.getFrameCount();
            }
            j = loopDurationMs / frameCount;
        } else {
            j = 50;
        }
        this.f6657t = j;
        TimonTransmit.android_view_View_post(this, this.u);
        AnimatorSet animatorSet2 = this.p;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() {
        /*
            r5 = this;
            r0 = 1
            r5.x = r0
            r5.w = r0
            X.0rCJ r2 = X.C1578090r3k.LJ()
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView$GroupType r0 = r5.b
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView$GroupType r1 = com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView.GroupType.LEFT
            r3 = 0
            if (r0 != r1) goto L7c
            if (r2 == 0) goto L8f
            X.04Zt r0 = r2.EI0()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo r0 = (com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo) r0
            if (r0 == 0) goto L8f
            com.bytedance.android.live.api.IImageModel r4 = r0.b
        L22:
            com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView$GroupType r0 = r5.b
            if (r0 != r1) goto L69
            if (r2 == 0) goto L38
            X.04Zt r0 = r2.EI0()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo r0 = (com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo) r0
            if (r0 == 0) goto L38
            com.bytedance.android.live.api.IImageModel r3 = r0.a
        L38:
            if (r4 == 0) goto La7
            if (r3 == 0) goto La7
            X.0s3n r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.0s3n
                static {
                    /*
                        X.0s3n r0 = new X.0s3n
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0s3n) X.0s3n.LIZ X.0s3n
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1616560s3n.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        java.lang.String r1 = "通过fresco完成重试"
                        java.lang.String r0 = "live_enable_new_type_img_download"
                        r3.<init>(r0, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1616560s3n.<init>():void");
                }
            }
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L91
            io.reactivex.Observable r1 = com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIJ(r4)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.0s3P r0 = new X.0s3P
            r0.<init>()
            r1.subscribe(r0)
            com.bytedance.android.live.core.widget.HSImageView r1 = r5.g
            X.0s3R r0 = new X.0s3R
            r0.<init>()
            com.bytedance.android.live.core.utils.ImageLoader.LIZLLL(r1, r3, r0)
            return
        L69:
            if (r2 == 0) goto L38
            X.04Zt r0 = r2.EI0()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo r0 = (com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo) r0
            if (r0 == 0) goto L38
            com.bytedance.android.live.api.IImageModel r3 = r0.c
            goto L38
        L7c:
            if (r2 == 0) goto L8f
            X.04Zt r0 = r2.EI0()
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo r0 = (com.bytedance.android.livesdk.interactivity.api.publicscreen.api.MatchChatInfo) r0
            if (r0 == 0) goto L8f
            com.bytedance.android.live.api.IImageModel r4 = r0.d
            goto L22
        L8f:
            r4 = r3
            goto L22
        L91:
            com.bytedance.android.live.core.widget.HSImageView r2 = r5.d
            android.content.Context r0 = X.C1621630sBy.LJI()
            boolean r1 = X.C1639130seC.LIZ(r0)
            X.0s3O r0 = new X.0s3O
            r0.<init>(r5, r4)
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIJI(r2, r4, r1, r0)
            r5.LJIIJJI(r3)
            return
        La7:
            java.lang.String r0 = "GroupMsgView image load failed. bg is null or icon is null"
            X.C1616160s39.LIZIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.f6655J = r0
            X.0s3k r0 = r5.l
            if (r0 == 0) goto Lb7
            r0.LIZ()
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.match.ui.GroupMsgView.LJIIJ():void");
    }

    public final void setBattleEnd(boolean z) {
        this.G = z;
    }

    public final void setCallback(InterfaceC1616530s3k interfaceC1616530s3k) {
        this.l = interfaceC1616530s3k;
    }

    public final void setDismissed(boolean z) {
        this.H = z;
    }

    public final void setEntered(boolean z) {
        this.E = z;
    }

    public final void setImgLoadStatus(Boolean bool) {
        this.f6655J = bool;
    }

    public final void setLoadBgDisposable(Disposable disposable) {
        this.K = disposable;
    }

    public final void setWebpEntered(boolean z) {
        this.F = z;
    }

    public final void setPos(GroupAnimType groupAnimType) {
        Intrinsics.checkNotNullParameter(groupAnimType, "<set-?>");
        this.I = groupAnimType;
    }

    public static void LJ(AnimatorSet animatorSet) {
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.cancel();
        }
    }

    public final void LJIIJJI(final IImageModel iImageModel) {
        String str;
        List<String> urls;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (iImageModel != null && (urls = iImageModel.getUrls()) != null) {
            str = urls.get(0);
        } else {
            str = null;
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(str));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0s3Q
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String id, Throwable throwable) {
                Intrinsics.checkNotNullParameter(id, "id");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (C902550ZMc.LIZ.getValue().intValue() > 1) {
                    Integer num = this.LIZ.y;
                    Intrinsics.checkNotNullExpressionValue(num, "access$getTryTimes$p(...)");
                    int iIntValue = num.intValue();
                    int i = this.LIZ.w;
                    if (1 <= i && i < iIntValue) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GroupMsgView image load FAILED. icon webp load failed. Now retry !! Exception is ");
                        sb.append(throwable.getMessage());
                        C1616160s39.LIZIZ(StringBuilderCache.release(sb));
                        Boolean bool = MatchLogHelper.LIZ;
                        MatchLogHelper.LIZIZ(HotMsgType.ConfrontMsg, 1, String.valueOf(this.LIZ.w), String.valueOf(throwable.getMessage()));
                        GroupMsgView groupMsgView = this.LIZ;
                        groupMsgView.w++;
                        groupMsgView.LJIIJJI(iImageModel);
                        return;
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GroupMsgView image load FAILED. icon webp load failed. That's all. exception is ");
                sb2.append(throwable.getMessage());
                C1616160s39.LIZIZ(StringBuilderCache.release(sb2));
                Boolean bool2 = MatchLogHelper.LIZ;
                MatchLogHelper.LIZIZ(HotMsgType.ConfrontMsg, 1, String.valueOf(this.LIZ.w), String.valueOf(throwable.getMessage()));
                GroupMsgView groupMsgView2 = this.LIZ;
                groupMsgView2.f6655J = Boolean.FALSE;
                InterfaceC1616530s3k interfaceC1616530s3k = groupMsgView2.l;
                if (interfaceC1616530s3k == null) {
                    return;
                }
                interfaceC1616530s3k.LIZ();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                C1616160s39.LIZ("GroupMsgView icon webp image load SUCCESS.");
                Boolean bool = MatchLogHelper.LIZ;
                MatchLogHelper.LIZJ(HotMsgType.ConfrontMsg, 1, String.valueOf(this.LIZ.w));
                this.LIZ.LJI();
            }
        });
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            hSImageView.setController(abstractDraweeControllerBuild);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.ui.gro25", "com_bytedance_android_livesdk_interactivity_publicscreen_topcontainer_match_ui_GroupMsgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(IMatchHotMessage iMatchHotMessage) {
        String content;
        if (!this.i) {
            this.i = true;
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(getContext().getAssets(), "font/ttlive_base_gift_combo_font.ttf");
                this.j.setTypeface(typefaceCreateFromAsset);
                this.k.setTypeface(typefaceCreateFromAsset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.top4.mat3.ui.gro25", "lofon", "java/lang/Exception", ProfileManager.VERSION);
                this.i = false;
                String info = O.C("load font asset exception: ", e.getMessage());
                Intrinsics.checkNotNullParameter(info, "info");
                ALogger.e("MatchMsgTAG", info);
            }
        }
        TextView textView = this.h;
        Long lValueOf = null;
        if (textView != null) {
            if (iMatchHotMessage != null) {
                content = iMatchHotMessage.getContent();
            } else {
                content = null;
            }
            textView.setText(content);
        }
        TextView textView2 = this.k;
        if (textView2 != null) {
            if (iMatchHotMessage != null) {
                lValueOf = Long.valueOf(iMatchHotMessage.getCount());
            }
            textView2.setText(String.valueOf(lValueOf));
        }
    }

    public final void LJIILIIL(final GroupAnimType type) {
        AnimatorSet animatorSet;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == GroupAnimType.TOP) {
            animatorSet = new AnimatorSet();
            Animator[] animatorArr = new Animator[1];
            ViewGroup viewGroup = this.a;
            if (viewGroup == null) {
                return;
            }
            animatorArr[0] = C1616290s3M.LJ(viewGroup, getContainerDownPos(), getContainerUpPos());
            animatorSet.playSequentially(animatorArr);
        } else {
            animatorSet = new AnimatorSet();
            Animator[] animatorArr2 = new Animator[1];
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                return;
            }
            animatorArr2[0] = C1616290s3M.LJ(viewGroup2, getContainerUpPos(), getContainerDownPos());
            animatorSet.playSequentially(animatorArr2);
        }
        this.n = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0s3f
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.setPos(type);
            }
        });
        AnimatorSet animatorSet2 = this.n;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void LJFF(Long l, boolean z) {
        String string;
        ViewGroup viewGroup;
        int iFloatValue;
        TextView textView = this.k;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        textView.setText(string);
        ViewGroup viewGroup2 = this.c;
        int iFloatValue2 = 0;
        if (viewGroup2 != null) {
            Float fLIZLLL = LIZLLL();
            if (fLIZLLL != null) {
                iFloatValue = (int) fLIZLLL.floatValue();
            } else {
                iFloatValue = 0;
            }
            C653730Pdo.LIZ(viewGroup2, iFloatValue);
        }
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            Float fLIZLLL2 = LIZLLL();
            if (fLIZLLL2 != null) {
                iFloatValue2 = (int) fLIZLLL2.floatValue();
            }
            C653730Pdo.LIZ(hSImageView, iFloatValue2);
        }
        if (!this.C) {
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 != null) {
                viewGroup3.setPivotX(0.0f);
            }
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                viewGroup4.setPivotY(viewGroup4.getHeight());
            }
            this.C = true;
        }
        if (!z && (viewGroup = this.f) != null) {
            float pivotX = viewGroup.getPivotX();
            ViewGroup viewGroup5 = this.f;
            if (viewGroup5 != null) {
                ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.15f, 1.0f, 1.15f, pivotX, viewGroup5.getPivotY());
                scaleAnimation.setDuration(50L);
                scaleAnimation.setFillAfter(true);
                scaleAnimation.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.83f, 0.83f));
                ViewGroup viewGroup6 = this.f;
                if (viewGroup6 != null) {
                    float pivotX2 = viewGroup6.getPivotX();
                    ViewGroup viewGroup7 = this.f;
                    if (viewGroup7 != null) {
                        final ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.15f, 1.0f, 1.15f, 1.0f, pivotX2, viewGroup7.getPivotY());
                        scaleAnimation2.setDuration(200L);
                        scaleAnimation2.setFillAfter(true);
                        scaleAnimation2.setInterpolator(PathInterpolatorCompat.create(0.17f, 0.17f, 0.83f, 0.83f));
                        scaleAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0s3g
                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public final void onAnimationEnd(Animation animation) {
                                ViewGroup viewGroup8 = this.a.f;
                                if (viewGroup8 != null) {
                                    viewGroup8.startAnimation(scaleAnimation2);
                                }
                            }
                        });
                        ViewGroup viewGroup8 = this.f;
                        if (viewGroup8 != null) {
                            viewGroup8.startAnimation(scaleAnimation);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0s3W] */
    public GroupMsgView(Context context, AttributeSet attributeSet) {
        GroupType groupType;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        GroupType groupType2 = GroupType.LEFT;
        this.b = groupType2;
        this.f6657t = 50L;
        this.w = 1;
        this.x = 1;
        this.y = C902550ZMc.LIZ.getValue();
        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c84);
        this.z = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c80);
        this.A = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c83);
        this.B = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c7f);
        C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c82);
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c81);
        GroupAnimType groupAnimType = GroupAnimType.TOP;
        this.I = groupAnimType;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4244, this);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_d_res_0x7f0a4585);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xe8);
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0a2_res_0x7f0aab8c);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr8);
        this.e = viewGroup;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4_l_res_0x7f0aca72);
        this.g = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kr3);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.krz);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e87});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            if (typedArrayObtainStyledAttributes.getInt(0, 0) == 0) {
                groupType = groupType2;
            } else {
                groupType = GroupType.RIGHT;
            }
            this.b = groupType;
            if (groupType == groupType2) {
                if (hSImageView != null) {
                    LayoutParamExtensionsKt.LJIIIZ(hSImageView, 3);
                }
                this.I = groupAnimType;
            } else if (groupType == GroupType.RIGHT) {
                if (hSImageView != null) {
                    LayoutParamExtensionsKt.LJIIIZ(hSImageView, 5);
                }
                this.I = GroupAnimType.DOWN;
                if (viewGroup != null) {
                    LayoutParamExtensionsKt.LJIIL(viewGroup, iLJIIIIZZ);
                }
            }
        }
        this.u = new Runnable() { // from class: X.0s3W
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int frameCount;
                GroupMsgView groupMsgView = this.a;
                int i = groupMsgView.v;
                AnimatedDrawable2 animatedDrawable2 = groupMsgView.s;
                if (animatedDrawable2 != null) {
                    frameCount = animatedDrawable2.getFrameCount() - 1;
                } else {
                    frameCount = 0;
                }
                if (i < frameCount) {
                    this.a.v++;
                } else {
                    this.a.v = 0;
                }
                GroupMsgView groupMsgView2 = this.a;
                AnimatedDrawable2 animatedDrawable22 = groupMsgView2.s;
                if (animatedDrawable22 != null) {
                    animatedDrawable22.jumpToFrame(groupMsgView2.v);
                }
                GroupMsgView groupMsgView3 = this.a;
                TimonTransmit.android_view_View_postDelayed(groupMsgView3, groupMsgView3.u, groupMsgView3.f6657t);
            }
        };
    }
}
