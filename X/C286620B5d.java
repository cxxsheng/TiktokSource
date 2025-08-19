package X;

import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286620B5d {
    public static boolean LIZ = true;
    public static final BehaviorSubject<C286750B5q> LIZIZ;

    static {
        BehaviorSubject<C286750B5q> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C286750B5q(true, new LinkedHashMap()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LIZIZ = behaviorSubjectCreateDefault;
    }
}
