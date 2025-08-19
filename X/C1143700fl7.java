package X;

import android.animation.Animator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.goldbooster.ExtKt;
import com.ss.android.ugc.aweme.goldbooster.entrance.IncomeEntrance;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.EntranceComponents;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.OperateLevel;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143700fl7 implements IOperatorGenerator, Animator.AnimatorListener {
    public static final TreeMap<OperateLevel, AbstractC1143730flA> a = new TreeMap<>(new Comparator() { // from class: X.02Zf
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t2, T t3) {
            return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((OperateLevel) t2).LIZ), Float.valueOf(((OperateLevel) t3).LIZ));
        }
    });
    public static final HashMap<EntranceComponents, AbstractC1143730flA> b = new HashMap<>();
    public static final BehaviorSubject<TipsData> c;
    public static final BehaviorSubject<IconData> d;
    public static final BehaviorSubject<LottieData> e;
    public DelegateAnimatorListener _d_p;

    static {
        BehaviorSubject<TipsData> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        c = behaviorSubjectCreate;
        BehaviorSubject<IconData> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        d = behaviorSubjectCreate2;
        BehaviorSubject<LottieData> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        e = behaviorSubjectCreate3;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        b.get(EntranceComponents.Lottie);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        b.get(EntranceComponents.Lottie);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        b.get(EntranceComponents.Lottie);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        b.get(EntranceComponents.Lottie);
    }

    public static void LIZLLL(EntranceComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        if (b.get(components) != null) {
            return;
        }
        Iterator<Map.Entry<OperateLevel, AbstractC1143730flA>> it = a.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1143770flE interfaceC1143770flE = it.next().getValue().LJ;
            if (interfaceC1143770flE != null) {
                interfaceC1143770flE.LIZ(components);
            }
        }
    }

    public static void LJ(IData iData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post ");
        sb.append(iData);
        C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb));
        Class<?> cls = iData.getClass();
        if (Intrinsics.areEqual(cls, TipsData.class)) {
            BehaviorSubject<TipsData> behaviorSubject = c;
            Intrinsics.checkNotNull(iData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.entrance.model.TipsData");
            behaviorSubject.onNext(iData);
        } else if (Intrinsics.areEqual(cls, IconData.class)) {
            BehaviorSubject<IconData> behaviorSubject2 = d;
            Intrinsics.checkNotNull(iData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData");
            behaviorSubject2.onNext(iData);
        } else {
            if (!Intrinsics.areEqual(cls, LottieData.class)) {
                return;
            }
            BehaviorSubject<LottieData> behaviorSubject3 = e;
            Intrinsics.checkNotNull(iData, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.entrance.model.LottieData");
            behaviorSubject3.onNext(iData);
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperatorGenerator
    public final synchronized IOperator LIZ(final OperateLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
        TreeMap<OperateLevel, AbstractC1143730flA> treeMap = a;
        AbstractC1143730flA abstractC1143730flA = treeMap.get(level);
        if (abstractC1143730flA != null) {
            AbstractC1143730flA abstractC1143730flA2 = abstractC1143730flA;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reuse Operator ");
            sb.append(level);
            C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb));
            return abstractC1143730flA2;
        }
        AbstractC1143730flA abstractC1143730flA3 = new AbstractC1143730flA(level, this) { // from class: X.0fl8
            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final boolean LIZIZ(EntranceComponents components) {
                Intrinsics.checkNotNullParameter(components, "components");
                this.LIZIZ.getClass();
                return Intrinsics.areEqual(C1143700fl7.b.get(components), this);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v4, types: [X.0flB] */
            @Override // X.AbstractC1143730flA, com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final void LIZJ(final C1143750flC c1143750flC) {
                OperateLevel level2 = this.LIZ;
                Intrinsics.checkNotNullParameter(level2, "level");
                OperateLevel.Companion.getClass();
                if (Intrinsics.areEqual(level2, OperateLevel.LIZJ)) {
                    c1143750flC = new InterfaceC1143770flE() { // from class: X.0flB
                        @Override // X.InterfaceC1143770flE
                        public final boolean LIZ(EntranceComponents components) {
                            InterfaceC1143900flR interfaceC1143900flR;
                            Intrinsics.checkNotNullParameter(components, "components");
                            if (components == EntranceComponents.Tips && (interfaceC1143900flR = IncomeEntrance.LIZIZ) != null) {
                                interfaceC1143900flR.onTipsHide();
                            }
                            InterfaceC1143770flE interfaceC1143770flE = c1143750flC;
                            if (interfaceC1143770flE != null) {
                                return interfaceC1143770flE.LIZ(components);
                            }
                            return false;
                        }
                    };
                }
                this.LJ = c1143750flC;
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final boolean recoverDefault(EntranceComponents component) {
                Intrinsics.checkNotNullParameter(component, "component");
                synchronized (this.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("try recoverDefault Operator = ");
                    sb2.append(this.LIZ);
                    sb2.append(" component = ");
                    sb2.append(component.name());
                    C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb2));
                    HashMap<EntranceComponents, AbstractC1143730flA> map = C1143700fl7.b;
                    if (Intrinsics.areEqual(map.get(component), this)) {
                        int i = C1143720fl9.LIZ[component.ordinal()];
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    C1143700fl7.e.onNext((LottieData) ExtKt.LIZLLL.getValue());
                                }
                            } else {
                                C1143700fl7.d.onNext(ExtKt.LIZ());
                            }
                        } else {
                            C1143700fl7.c.onNext((TipsData) ExtKt.LIZJ.getValue());
                        }
                        map.remove(component);
                        C1143700fl7.LIZLLL(component);
                        return true;
                    }
                    return false;
                }
            }

            @Override // com.ss.android.ugc.aweme.goldbooster_api.entrance.IOperator
            public final <T extends IData> boolean operate(T data) {
                Intrinsics.checkNotNullParameter(data, "data");
                synchronized (this.LIZIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Operation operator = ");
                    sb2.append(this.LIZ);
                    sb2.append(" data = ");
                    sb2.append(data);
                    sb2.append(" component = ");
                    sb2.append(data.LIZ().name());
                    C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb2));
                    if (!C1143700fl7.LIZIZ(data, this)) {
                        C779860Ubl.LIZ("gold_entrance", "can not operate");
                        return false;
                    }
                    HashMap<EntranceComponents, AbstractC1143730flA> map = C1143700fl7.b;
                    if (map.get(data.LIZ()) == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("component[");
                        sb3.append(data.LIZ().name());
                        sb3.append("] holder is null");
                        C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb3));
                        C1143700fl7.LJ(data);
                        map.put(data.LIZ(), this);
                        return true;
                    }
                    AbstractC1143730flA abstractC1143730flA4 = map.get(data.LIZ());
                    if (abstractC1143730flA4 != null && this.LIZ.LIZ >= abstractC1143730flA4.LIZ.LIZ) {
                        C1143700fl7.LJ(data);
                        if (!Intrinsics.areEqual(this, abstractC1143730flA4)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("operator change, level is ");
                            sb4.append(this.LIZ);
                            C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb4));
                            EntranceComponents component = data.LIZ();
                            Intrinsics.checkNotNullParameter(component, "component");
                            map.put(data.LIZ(), this);
                        }
                        return true;
                    }
                    C779860Ubl.LIZ("gold_entrance", "operate Failed");
                    return false;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(level, this);
                Intrinsics.checkNotNullParameter(level, "level");
                Intrinsics.checkNotNullParameter(this, "proxy");
            }
        };
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create new Operator ");
        sb2.append(level);
        C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb2));
        treeMap.put(level, abstractC1143730flA3);
        return abstractC1143730flA3;
    }

    public static boolean LIZIZ(IData data, AbstractC1143730flA operator) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(operator, "operator");
        AbstractC1143730flA abstractC1143730flA = b.get(data.LIZ());
        if (abstractC1143730flA != null && operator.LIZ.LIZ < abstractC1143730flA.LIZ.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("currentOperator = ");
            sb.append(abstractC1143730flA.LIZ);
            sb.append("\ntargetOperator = ");
            sb.append(operator.LIZ);
            C779860Ubl.LIZ("gold_entrance", StringBuilderCache.release(sb));
            return false;
        }
        return true;
    }
}
