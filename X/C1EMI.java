package X;

import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EMI, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EMI implements C04Y7 {
    public static final C1EMI LIZ = new C1EMI();
    public static final PublishSubject<RotateInnerRequest<?>> LIZIZ;
    public static final PublishSubject LIZJ;

    @Override // X.C04Y7
    public final PublishSubject LIZ() {
        return LIZJ;
    }

    static {
        PublishSubject<RotateInnerRequest<?>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
        LIZJ = publishSubjectCreate;
    }

    @Override // X.C04Y7
    public final void LIZIZ(C1EMS orientation, Function1 function1) {
        Object second;
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        C1EMK c1emk = new C1EMK();
        function1.invoke(c1emk);
        RotateInnerRequest<?> rotateInnerRequest = new RotateInnerRequest<>(String.valueOf(System.currentTimeMillis()), orientation, c1emk);
        SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
        simpleAlogArgsBuilder.LIZLLL("ScreenRotation");
        simpleAlogArgsBuilder.LIZJ("request rotate");
        int i = 0;
        Pair[] pairArr = {TuplesKt.to("orientation", rotateInnerRequest.LIZLLL), TuplesKt.to("rotateType", rotateInnerRequest.LIZIZ), TuplesKt.to("source", rotateInnerRequest.LIZ), TuplesKt.to("payload", rotateInnerRequest.LIZJ)};
        do {
            Pair pair = pairArr[i];
            if (pair != null && (second = pair.getSecond()) != null) {
                simpleAlogArgsBuilder.LIZ(second, (String) pair.getFirst());
            }
            i++;
        } while (i < 4);
        C07R0.LIZ(simpleAlogArgsBuilder.LIZIZ());
        LIZIZ.onNext(rotateInnerRequest);
    }
}
