package X;

import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286640B5f {
    public static final BehaviorSubject<C286750B5q> LIZ;

    static {
        BehaviorSubject<C286750B5q> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C286750B5q(true, new LinkedHashMap()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LIZ = behaviorSubjectCreateDefault;
    }
}
