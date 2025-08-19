package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCRowStruct;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379270EnC {
    public static final PublishSubject<List<UCRowStruct>> LIZ;

    static {
        PublishSubject<List<UCRowStruct>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
    }
}
