package com.bytedance.alligator.tools.now.camera.notes;

import X.C0GX6;
import X.C0SOF;
import X.C13463058o;
import X.C1771850w6G;
import X.C1772870w7u;
import X.C1772900w7x;
import X.C1772930w80;
import X.C1773020w89;
import X.C1795780wir;
import X.C370590EYc;
import X.C706770RhA;
import X.InterfaceC1372650liO;
import X.InterfaceC1772740w7h;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS219S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentBubble;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.KeyboardMonitor;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NotesMomentTextComponent implements InterfaceC1772740w7h {
    public final Context a;
    public final LifecycleOwner b;
    public final View c;
    public final ViewGroup d;
    public final View e;
    public final View f;
    public final SmartCircleImageView g;
    public final NowCameraStageViewModel h;
    public final NowPublishViewModel i;
    public final CoroutineScope j;
    public final Function0<Unit> k;
    public final Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final int f5239m;
    public Companion.NotesKeyboardStatus n;
    public int o;
    public Job p;
    public KeyboardMonitor q;
    public C1772900w7x r;
    public final FrameLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f5240t;
    public final TextView u;
    public final NotesMomentBubble v;
    public ValueAnimator w;

    @Override // X.InterfaceC1772740w7h
    public final void hide() {
        LJI(false);
    }

    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class NotesKeyboardStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ NotesKeyboardStatus[] $VALUES;
            public static final NotesKeyboardStatus HAS_HIDDEN;
            public static final NotesKeyboardStatus HAS_POPPED_UP;
            public static final NotesKeyboardStatus NEED_BLOCK;
            public static final NotesKeyboardStatus WILL_AUTO_POP_UP;
            public static final NotesKeyboardStatus WILL_POP_UP_DUE_TO_CLICKING;

            public static EnumEntries<NotesKeyboardStatus> getEntries() {
                return $ENTRIES;
            }

            public static NotesKeyboardStatus[] values() {
                return (NotesKeyboardStatus[]) $VALUES.clone();
            }

            static {
                NotesKeyboardStatus notesKeyboardStatus = new NotesKeyboardStatus("WILL_AUTO_POP_UP", 0);
                WILL_AUTO_POP_UP = notesKeyboardStatus;
                NotesKeyboardStatus notesKeyboardStatus2 = new NotesKeyboardStatus("WILL_POP_UP_DUE_TO_CLICKING", 1);
                WILL_POP_UP_DUE_TO_CLICKING = notesKeyboardStatus2;
                NotesKeyboardStatus notesKeyboardStatus3 = new NotesKeyboardStatus("HAS_POPPED_UP", 2);
                HAS_POPPED_UP = notesKeyboardStatus3;
                NotesKeyboardStatus notesKeyboardStatus4 = new NotesKeyboardStatus("HAS_HIDDEN", 3);
                HAS_HIDDEN = notesKeyboardStatus4;
                NotesKeyboardStatus notesKeyboardStatus5 = new NotesKeyboardStatus("NEED_BLOCK", 4);
                NEED_BLOCK = notesKeyboardStatus5;
                NotesKeyboardStatus[] notesKeyboardStatusArr = {notesKeyboardStatus, notesKeyboardStatus2, notesKeyboardStatus3, notesKeyboardStatus4, notesKeyboardStatus5};
                $VALUES = notesKeyboardStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(notesKeyboardStatusArr);
            }

            public static NotesKeyboardStatus valueOf(String str) {
                return (NotesKeyboardStatus) Enum.valueOf(NotesKeyboardStatus.class, str);
            }

            public NotesKeyboardStatus(String str, int i) {
            }
        }
    }

    @Override // X.InterfaceC1772740w7h
    public final void LIZIZ() {
        Job job = this.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        C1772870w7u.LIZLLL(this.v);
    }

    public final boolean LIZJ() {
        MomentTabState curTab;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData;
        TabIndexChangeEvent value;
        NowCameraStageViewModel nowCameraStageViewModel = this.h;
        if (nowCameraStageViewModel != null && (mutableLiveData = nowCameraStageViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
            curTab = value.getCurTab();
        } else {
            curTab = null;
        }
        if (curTab == MomentTabState.NOTES_MOMENT) {
            return true;
        }
        return false;
    }

    public final Job LIZLLL() {
        this.n = Companion.NotesKeyboardStatus.WILL_AUTO_POP_UP;
        return BuildersKt__Builders_commonKt.launch$default(this.j, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new NotesMomentTextComponent$delayToShowSoftInput$1(this, null), 2, null);
    }

    public final boolean LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("forceHideKeyboard, keyboardStatus -> ");
        sb.append(this.n);
        C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
        Job job = this.p;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        int i = C1772930w80.LIZ[this.n.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2 && i != 3) {
            if (i == 4) {
                this.n = Companion.NotesKeyboardStatus.NEED_BLOCK;
                ThreadExtensionKt.LIZLLL(200L, new ALambdaS866S0100000_35(this, 19));
            }
        } else {
            LJIIIIZZ(false);
        }
        return false;
    }

    public final void LJII() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v.setPivotX(r1.getWidth() / 2.0f);
        this.v.setPivotY(((r2.getHeight() + this.g.getTop()) + (this.g.getHeight() / 2.0f)) - this.v.getBottom());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS219S0100000_35(this, 3));
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.setDuration(350L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS219S0100000_35(this, 2));
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(350L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.start();
    }

    @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$1", f = "NotesMomentTextComponent.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotesMomentTextComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$1$1", f = "NotesMomentTextComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentTextComponent$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00601 extends SuspendLambda implements Function2<C370590EYc, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ NotesMomentTextComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00601(NotesMomentTextComponent notesMomentTextComponent, Continuation<? super C00601> continuation) {
                super(2, continuation);
                this.this$0 = notesMomentTextComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00601(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C370590EYc c370590EYc, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c370590EYc, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                    C1773020w89.LJIIIZ(this.this$0.s, NowCameraRatio.One2One);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = C1773020w89.LJ;
                C00601 c00601 = new C00601(NotesMomentTextComponent.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(mutableStateFlow, c00601, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void LJ(final float f) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w82
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                float translationY = this.a.e.getTranslationY();
                float f2 = f - translationY;
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = translationY + (f2 * ((Float) animatedValue).floatValue());
                this.a.e.setTranslationY(fFloatValue);
                this.a.f.setTranslationY(fFloatValue);
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
    }

    public final void LJIIIIZZ(boolean z) {
        Object systemService = this.a.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (z) {
            this.v.e.requestFocus();
        } else {
            inputMethodManager.hideSoftInputFromWindow(this.v.e.getWindowToken(), 0);
        }
    }

    @Override // X.InterfaceC1772740w7h
    public final void LIZ(boolean z) {
        NowPublishViewModel nowPublishViewModel = this.i;
        if (nowPublishViewModel != null) {
            nowPublishViewModel.u.setValue("");
        }
        this.v.setBubbleText("");
        if (z) {
            if (this.g.getWidth() != 0 && this.g.getHeight() != 0) {
                C1772870w7u.LJIIL(this.v);
                LJII();
                this.p = LIZLLL();
                return;
            } else {
                C1772870w7u.LIZLLL(this.v);
                C1772870w7u.LIZLLL(this.g);
                TimonTransmit.android_view_View_post(this.v, new Runnable() { // from class: X.0w81
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException {
                        C1772870w7u.LJIIL(this.a.g);
                        this.a.g.onVisibilityAggregated(true);
                        C1772870w7u.LJIIL(this.a.v);
                        this.a.LJII();
                        NotesMomentTextComponent notesMomentTextComponent = this.a;
                        notesMomentTextComponent.p = notesMomentTextComponent.LIZLLL();
                    }
                });
                return;
            }
        }
        if (C1772870w7u.LJ(this.v)) {
            C1772870w7u.LIZLLL(this.v);
            TimonTransmit.android_view_View_post(this.v, new Runnable() { // from class: X.0w87
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(true);
                }
            });
        } else {
            LJI(true);
        }
        this.p = LIZLLL();
    }

    public final void LJI(final boolean z) {
        TimeInterpolator linearInterpolator;
        long j;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.v.setPivotX(r1.getWidth() / 2.0f);
        this.v.setPivotY(((r4.getHeight() + this.g.getTop()) + (this.g.getHeight() / 2.0f)) - this.v.getBottom());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w7w
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                NotesMomentBubble notesMomentBubble = this.a.v;
                if (z) {
                    f = (-60) * (1 - fFloatValue);
                } else {
                    f = (-60) * fFloatValue;
                }
                notesMomentBubble.setRotation(f);
                NotesMomentBubble notesMomentBubble2 = this.a.v;
                if (z) {
                    f2 = fFloatValue;
                } else {
                    f2 = 1 - fFloatValue;
                }
                notesMomentBubble2.setAlpha(f2);
                if (!z && !booleanRef.element && fFloatValue > 0.6d) {
                    NowCameraStageViewModel nowCameraStageViewModel = this.a.h;
                    if (nowCameraStageViewModel != null) {
                        nowCameraStageViewModel.l.LJI(Unit.INSTANCE);
                    }
                    booleanRef.element = true;
                }
            }
        });
        if (z) {
            linearInterpolator = new OvershootInterpolator();
        } else {
            linearInterpolator = new LinearInterpolator();
        }
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        if (z) {
            j = 350;
        } else {
            j = 250;
        }
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w86
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                C1772870w7u.LJIIL(this.a.v);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w85
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (z) {
                    C1772870w7u.LIZLLL(this.v);
                } else {
                    C1772870w7u.LJIIL(this.v);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0w7v
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NotesMomentTextComponent b;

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
                NowCameraStageViewModel nowCameraStageViewModel;
                if (z) {
                    C1772870w7u.LJIIL(this.b.v);
                } else {
                    C1772870w7u.LIZLLL(this.b.v);
                }
                if (!z && !booleanRef.element && (nowCameraStageViewModel = this.b.h) != null) {
                    nowCameraStageViewModel.l.LJI(Unit.INSTANCE);
                }
            }

            {
                this.b = this;
            }
        });
        this.w = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [X.0w7x] */
    public NotesMomentTextComponent(Context context, FragmentActivity activity, LifecycleOwner lifecycleOwner, View view, ViewGroup notesMomentLayout, View notesMomentContentBg, View notesMomentContent, SmartCircleImageView notesMomentImageView, Pair<Integer, Integer> colors, NowCameraStageViewModel nowCameraStageViewModel, NowPublishViewModel nowPublishViewModel, CoroutineScope coroutineScope, Function0<Unit> afterKeyboardShow, Function0<Unit> afterKeyboardHide) {
        int i;
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(notesMomentLayout, "notesMomentLayout");
        Intrinsics.checkNotNullParameter(notesMomentContentBg, "notesMomentContentBg");
        Intrinsics.checkNotNullParameter(notesMomentContent, "notesMomentContent");
        Intrinsics.checkNotNullParameter(notesMomentImageView, "notesMomentImageView");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(afterKeyboardShow, "afterKeyboardShow");
        Intrinsics.checkNotNullParameter(afterKeyboardHide, "afterKeyboardHide");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = view;
        this.d = notesMomentLayout;
        this.e = notesMomentContentBg;
        this.f = notesMomentContent;
        this.g = notesMomentImageView;
        this.h = nowCameraStageViewModel;
        this.i = nowPublishViewModel;
        this.j = coroutineScope;
        this.k = afterKeyboardShow;
        this.l = afterKeyboardHide;
        this.f5239m = C706770RhA.LJIILIIL(context);
        this.n = Companion.NotesKeyboardStatus.HAS_HIDDEN;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.s = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f5240t = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.u = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        NotesMomentBubble notesMomentBubble = (NotesMomentBubble) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.v = notesMomentBubble;
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(notesMomentLayout, new ACListenerS40S0100000_2(this, 32));
        frameLayout.setBackgroundColor(colors.getSecond().intValue());
        textView.setText(context.getString(R.string.__res_0x7f116459, Integer.valueOf(C1795780wir.LIZ().LJIIIIZZ().LIZJ())));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (C1795780wir.LIZ().LJIIIIZZ().LJIJJ()) {
                i = 78;
            } else {
                i = 51;
            }
            marginLayoutParams.topMargin = C0SOF.LIZ(i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
            notesMomentBubble.LIZ(C1795780wir.LIZ().LJIIIIZZ().LIZJ() * 2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(notesMomentBubble, new ACListenerS40S0100000_2(this, 31));
            notesMomentBubble.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0w7y
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    NotesMomentTextComponent.Companion.NotesKeyboardStatus notesKeyboardStatus;
                    if (z && this.a.LIZJ() && (notesKeyboardStatus = this.a.n) != NotesMomentTextComponent.Companion.NotesKeyboardStatus.NEED_BLOCK) {
                        if (notesKeyboardStatus != NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_AUTO_POP_UP) {
                            C1771850w6G.LIZ("NotesMoment", "setOnFocusChangeListener keyboardStatus -> WILL_POP_UP_DUE_TO_CLICKING");
                            this.a.n = NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_POP_UP_DUE_TO_CLICKING;
                        }
                        C1771850w6G.LIZ("NotesMoment", "setOnFocusChangeListener");
                        Object systemService = this.a.a.getSystemService("input_method");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        ((InputMethodManager) systemService).showSoftInput(this.a.v.e, 2);
                    }
                }
            });
            notesMomentBubble.e.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0w83
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView2, int i2, KeyEvent keyEvent) {
                    if (i2 != 0) {
                        return false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("actionId -> ");
                    sb.append(i2);
                    C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
                    this.a.LJIIIIZZ(false);
                    return true;
                }
            });
            ((ArrayList) notesMomentBubble.h).add(new NotesMomentTextComponent$initBubble$4(this));
            if (nowCameraStageViewModel != null) {
                MutableLiveData<TabIndexChangeEvent> mutableLiveData2 = nowCameraStageViewModel.i;
                if (mutableLiveData2 != null) {
                    mutableLiveData2.observe(lifecycleOwner, new C13463058o(new ALambdaS919S0100000_35(this, 15)));
                }
                MutableLiveData mutableLiveData3 = nowCameraStageViewModel.k;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.observe(lifecycleOwner, new C13463058o(new ALambdaS919S0100000_35(this, 16)));
                }
                MutableLiveData<Boolean> mutableLiveData4 = nowCameraStageViewModel.o;
                if (mutableLiveData4 != null) {
                    mutableLiveData4.observe(lifecycleOwner, new C13463058o(new ALambdaS919S0100000_35(this, 17)));
                }
            }
            if (nowPublishViewModel != null && (mutableLiveData = nowPublishViewModel.v) != null) {
                mutableLiveData.observe(lifecycleOwner, new C13463058o(new ALambdaS919S0100000_35(this, 18)));
            }
            this.q = C0GX6.LIZ(activity);
            this.r = new InterfaceC1372650liO() { // from class: X.0w7x
                @Override // X.InterfaceC1372650liO
                public final void onKeyboardHeightChanged(int i2) {
                    Job job;
                    NotesMomentTextComponent notesMomentTextComponent = this.LIZ;
                    if (i2 != notesMomentTextComponent.o) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("键盘高度变化 height -> ");
                        sb.append(i2);
                        sb.append(", keyboardStatus -> ");
                        sb.append(notesMomentTextComponent.n);
                        C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb));
                        if (i2 > 0) {
                            if (notesMomentTextComponent.n == NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_AUTO_POP_UP) {
                                C1771900w6L.LIZ("moment_notes_keyboard_show", new C942780aX3().LIZ);
                            }
                            NotesMomentTextComponent.Companion.NotesKeyboardStatus notesKeyboardStatus = notesMomentTextComponent.n;
                            NotesMomentTextComponent.Companion.NotesKeyboardStatus notesKeyboardStatus2 = NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_POPPED_UP;
                            if (notesKeyboardStatus != notesKeyboardStatus2) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("键盘弹起，height -> ");
                                sb2.append(i2);
                                C1771850w6G.LIZ("NotesMoment", StringBuilderCache.release(sb2));
                                notesMomentTextComponent.n = notesKeyboardStatus2;
                            }
                            notesMomentTextComponent.k.invoke();
                            int top = notesMomentTextComponent.f.getTop();
                            if (notesMomentTextComponent.d.getMeasuredHeight() - notesMomentTextComponent.f5239m < top + notesMomentTextComponent.f.getMeasuredHeight() + i2) {
                                C1771850w6G.LIZ("NotesMoment", "键盘高度变化，根布局高度 < 文字发布页顶部坐标 + 文字发布页高度 + 键盘高度，布局需要抬升");
                                int i3 = notesMomentTextComponent.f5239m;
                                notesMomentTextComponent.LJ(((top - i3) - ((((r7 - i3) - r2) - i2) / 2)) * (-1));
                            } else {
                                C1771850w6G.LIZ("NotesMoment", "键盘高度变化，根布局高度 >= 文字发布页顶部坐标 + 文字发布页高度 + 键盘高度，布局回到原位");
                                notesMomentTextComponent.LJ(0.0f);
                            }
                            notesMomentTextComponent.o = i2;
                            return;
                        }
                        NotesMomentTextComponent.Companion.NotesKeyboardStatus notesKeyboardStatus3 = notesMomentTextComponent.n;
                        NotesMomentTextComponent.Companion.NotesKeyboardStatus notesKeyboardStatus4 = NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_AUTO_POP_UP;
                        if (notesKeyboardStatus3 != notesKeyboardStatus4 && notesKeyboardStatus3 != NotesMomentTextComponent.Companion.NotesKeyboardStatus.WILL_POP_UP_DUE_TO_CLICKING && notesKeyboardStatus3 != NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_POPPED_UP) {
                            return;
                        }
                        if (notesKeyboardStatus3 == notesKeyboardStatus4 && (job = notesMomentTextComponent.p) != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        C1771850w6G.LIZ("NotesMoment", "键盘隐藏");
                        notesMomentTextComponent.l.invoke();
                        notesMomentTextComponent.n = NotesMomentTextComponent.Companion.NotesKeyboardStatus.HAS_HIDDEN;
                        notesMomentTextComponent.v.e.clearFocus();
                        notesMomentTextComponent.LJ(0.0f);
                        notesMomentTextComponent.o = i2;
                    }
                }
            };
            lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0w7z
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                    Intrinsics.checkNotNullParameter(source, "source");
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event == Lifecycle.Event.ON_RESUME) {
                        final NotesMomentTextComponent notesMomentTextComponent = this.a;
                        TimonTransmit.android_view_View_post(notesMomentTextComponent.f, new Runnable() { // from class: X.0w84
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                KeyboardMonitor keyboardMonitor = notesMomentTextComponent.q;
                                C1772900w7x c1772900w7x = null;
                                if (keyboardMonitor == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                                    keyboardMonitor = null;
                                }
                                keyboardMonitor.LJI();
                                KeyboardMonitor keyboardMonitor2 = notesMomentTextComponent.q;
                                if (keyboardMonitor2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                                    keyboardMonitor2 = null;
                                }
                                C1772900w7x c1772900w7x2 = notesMomentTextComponent.r;
                                if (c1772900w7x2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitorListener");
                                } else {
                                    c1772900w7x = c1772900w7x2;
                                }
                                keyboardMonitor2.LIZ(c1772900w7x);
                            }
                        });
                    }
                    KeyboardMonitor keyboardMonitor = null;
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        KeyboardMonitor keyboardMonitor2 = this.a.q;
                        if (keyboardMonitor2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                            keyboardMonitor2 = null;
                        }
                        C1772900w7x c1772900w7x = this.a.r;
                        if (c1772900w7x == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitorListener");
                            c1772900w7x = null;
                        }
                        keyboardMonitor2.LJ(c1772900w7x);
                    }
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        KeyboardMonitor keyboardMonitor3 = this.a.q;
                        if (keyboardMonitor3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("keyboardMonitor");
                        } else {
                            keyboardMonitor = keyboardMonitor3;
                        }
                        keyboardMonitor.LJFF();
                    }
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
