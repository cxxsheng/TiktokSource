package cn.everphoto.core.cvinfo.logic;

import X.C1876530yp6;
import X.InterfaceC1875460ynN;
import X.InterfaceC1875480ynP;
import Y.AConsumerS124S0100000_37;
import Y.AOSubscribeS778S0100000_37;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EffectPlatformModelConfig {
    public final ArrayList<String> LIZ;
    public final InterfaceC1875460ynN LIZIZ;
    public final String LIZJ;
    public volatile BehaviorSubject<String> LIZLLL;

    public final String LIZIZ() {
        if (!this.LIZIZ.LJ(this.LIZ)) {
            LIZ();
            BehaviorSubject<String> behaviorSubject = this.LIZLLL;
            if (behaviorSubject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                behaviorSubject = null;
            }
            behaviorSubject.blockingFirst();
            return "";
        }
        return "";
    }

    public final void LIZ() {
        synchronized (this) {
            if (this.LIZLLL != null) {
                BehaviorSubject<String> behaviorSubject = this.LIZLLL;
                BehaviorSubject<String> behaviorSubject2 = null;
                if (behaviorSubject == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                    behaviorSubject = null;
                }
                if (!behaviorSubject.hasThrowable()) {
                    BehaviorSubject<String> behaviorSubject3 = this.LIZLLL;
                    if (behaviorSubject3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                    } else {
                        behaviorSubject2 = behaviorSubject3;
                    }
                    if (behaviorSubject2.hasValue() && !this.LIZIZ.LJ(this.LIZ)) {
                    }
                }
            }
            BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
            this.LIZLLL = behaviorSubjectCreate;
            LIZJ();
        }
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config ");
        sb.append(this.LIZJ);
        sb.append(" refresh start");
        C1876530yp6.LIZ("MomentSDK", StringBuilderCache.release(sb));
        Observable.create(new AOSubscribeS778S0100000_37(this, 0)).retry(3L).observeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 2), 2), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 3), 2));
    }

    public EffectPlatformModelConfig(ArrayList requirements, InterfaceC1875480ynP epDependModelEffectPlatformFetchModel) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(epDependModelEffectPlatformFetchModel, "epDependModelEffectPlatformFetchModel");
        this.LIZ = requirements;
        this.LIZIZ = epDependModelEffectPlatformFetchModel;
        String string = requirements.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = string;
    }
}
