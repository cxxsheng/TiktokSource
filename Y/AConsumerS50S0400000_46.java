package Y;

import X.AbstractC620810OGm;
import X.C1ADA;
import X.C1ADB;
import X.C1ADE;
import X.C1AFJ;
import X.C1AFQ;
import X.C1AFV;
import X.C2180591AFq;
import X.C2180681AFz;
import X.C431340Goz;
import com.bytedance.ies.fluent.datasource.FluentDataSource;
import com.bytedance.ies.fluent.net.RequestType;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class AConsumerS50S0400000_46 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS50S0400000_46 aConsumerS50S0400000_46, Object obj) {
        Ref.BooleanRef registered = (Ref.BooleanRef) aConsumerS50S0400000_46.l0;
        C1AFJ fluentObservable = (C1AFJ) aConsumerS50S0400000_46.l1;
        C1AFQ observer = (C1AFQ) aConsumerS50S0400000_46.l2;
        BehaviorSubject rxObservable = (BehaviorSubject) aConsumerS50S0400000_46.l3;
        Intrinsics.checkNotNullParameter(registered, "$registered");
        Intrinsics.checkNotNullParameter(fluentObservable, "$fluentObservable");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        Intrinsics.checkNotNullParameter(rxObservable, "$rxObservable");
        if (!registered.element) {
            Object objLIZ = fluentObservable.LIZ();
            if (objLIZ != null && !Intrinsics.areEqual(rxObservable.getValue(), objLIZ)) {
                rxObservable.onNext(objLIZ);
            }
            fluentObservable.LJI(observer);
            registered.element = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [RequestParam, X.103y, java.lang.Object] */
    public static final void accept$0(AConsumerS50S0400000_46 aConsumerS50S0400000_46, Object obj) {
        int i;
        boolean z;
        int i2;
        FluentDataSource this$0 = (FluentDataSource) aConsumerS50S0400000_46.l0;
        RequestType requestType = (RequestType) aConsumerS50S0400000_46.l1;
        Object obj2 = aConsumerS50S0400000_46.l2;
        AbstractC620810OGm callback = (AbstractC620810OGm) aConsumerS50S0400000_46.l3;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(requestType, "$requestType");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        List listConvert = this$0.LJFF.convert(obj);
        List listLIZ = new C431340Goz(0, listConvert, requestType, obj, this$0.LJI, this$0.LJIILIIL, false).LIZ(listConvert);
        if (C1ADB.LIZ[requestType.ordinal()] == 1) {
            i = 0;
        } else {
            i = -1;
        }
        if (listLIZ != null && !listLIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1AFV<RequestParam, Item, Response> c1afv = this$0.LJIIIIZZ;
            c1afv.getClass();
            C2180591AFq c2180591AFqLIZ = c1afv.LIZ();
            if (c2180591AFqLIZ != null) {
                int i3 = C1ADA.LIZ[requestType.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        i2 = c2180591AFqLIZ.LJFF;
                    } else {
                        throw new IllegalArgumentException(Intrinsics.stringPlus("invalid requestType: ", requestType));
                    }
                } else {
                    i2 = c2180591AFqLIZ.LJ;
                }
                this$0.LJFF.LIZ();
                if (i2 < 3) {
                    this$0.LJFF.LIZJ(requestType, obj2);
                }
            } else {
                throw new IllegalStateException("extra is null");
            }
        }
        if (listLIZ == null) {
            listLIZ = new ArrayList();
        }
        this$0.LJIIL.LJ(new C2180681AFz(this$0)).LIZIZ(i, listLIZ).LJ(null);
        ?? LIZLLL = this$0.LJFF.LIZLLL(requestType, obj);
        callback.LIZ(LIZLLL, listLIZ);
        if (listLIZ.isEmpty()) {
            this$0.LJII.LIZ(C1ADE.LIZ(requestType, true), obj2);
        } else {
            this$0.LJII.LIZ(C1ADE.LIZIZ(requestType), obj2);
        }
        C1AFV<RequestParam, Item, Response> c1afv2 = this$0.LJIIIIZZ;
        c1afv2.getClass();
        C2180591AFq c2180591AFqLIZ2 = c1afv2.LIZ();
        if (c2180591AFqLIZ2 != null) {
            int i4 = C1ADA.LIZ[requestType.ordinal()];
            if (i4 != 1) {
                if (i4 == 2) {
                    c2180591AFqLIZ2.LIZLLL = LIZLLL;
                    c2180591AFqLIZ2.LIZIZ = obj;
                    c2180591AFqLIZ2.LJII.LIZ();
                    c2180591AFqLIZ2.LJFF = 0;
                }
            } else {
                c2180591AFqLIZ2.LIZJ = LIZLLL;
                c2180591AFqLIZ2.LIZ = obj;
                c2180591AFqLIZ2.LJI.LIZ();
                c2180591AFqLIZ2.LJ = 0;
            }
            this$0.LJIIIZ.LIZIZ(requestType);
            if (LIZLLL == 0) {
                this$0.LJII.LIZ(C1ADE.LIZ(requestType, false), obj2);
                return;
            }
            return;
        }
        throw new IllegalStateException("extra is null");
    }

    public AConsumerS50S0400000_46(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
