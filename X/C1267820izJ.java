package X;

import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0izJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267820izJ {
    public static final PublishSubject<TriggerEvent> LIZ;

    static {
        PublishSubject<TriggerEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
    }

    public static void LIZ(TriggerEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ.onNext(event);
    }
}
