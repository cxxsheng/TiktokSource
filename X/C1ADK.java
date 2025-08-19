package X;

import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.fluent.net.RetryType;
import com.bytedance.ies.fluent.status.RefreshStatus;
import io.reactivex.subjects.PublishSubject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ADK, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1ADK<RequestParam> {
    public final PublishSubject<C1ADL<RequestParam>> LIZ;
    public final PublishSubject<RetryType> LIZIZ;
    public final PublishSubject<Boolean> LIZJ;
    public final PublishSubject<Integer> LIZLLL;
    public RefreshStatus LJ;
    public boolean LJFF;
    public boolean LJI;
    public C10FP LJII;
    public C10FP LJIIIIZZ;
    public C10FP LJIIIZ;

    public C1ADK() {
        PublishSubject<C1ADL<RequestParam>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LIZ = publishSubjectCreate;
        PublishSubject<RetryType> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create()");
        this.LIZIZ = publishSubjectCreate2;
        PublishSubject<Boolean> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create()");
        this.LIZJ = publishSubjectCreate3;
        PublishSubject<Integer> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create()");
        this.LIZLLL = publishSubjectCreate4;
        this.LJ = RefreshStatus.INIT;
    }

    public final void LIZ(C10FP statusType, RequestParam requestparam) {
        Intrinsics.checkNotNullParameter(statusType, "statusType");
        int i = C1AD6.LIZ[statusType.LIZ().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i == 4) {
                    this.LJIIIZ = statusType;
                }
            } else {
                this.LJIIIIZZ = statusType;
            }
        } else {
            this.LJII = statusType;
        }
        this.LIZ.onNext(new C1ADL<>(statusType, requestparam));
    }

    public final void LIZIZ(RequestType requestType, RequestParam requestparam) {
        C10FM c10fm;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        C10FM c10fm2 = C1ADE.LIZ;
        int i = C1AD8.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        c10fm = C1ADE.LJIIL;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    c10fm = C1ADE.LJIIIIZZ;
                }
            } else {
                c10fm = C1ADE.LIZ;
            }
        } else {
            c10fm = C1ADE.LJ;
        }
        int i2 = C1AD6.LIZ[requestType.ordinal()];
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 == 4) {
                    this.LJIIIZ = c10fm;
                }
            } else {
                this.LJIIIIZZ = c10fm;
            }
        } else {
            this.LJII = c10fm;
        }
        this.LIZ.onNext(new C1ADL<>(c10fm, requestparam));
    }
}
