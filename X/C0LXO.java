package X;

import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXO {
    public static final PublishSubject<C0LXR> LIZ;
    public static final PublishSubject<QRStyleModel> LIZIZ;

    static {
        PublishSubject<C0LXR> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
        PublishSubject<QRStyleModel> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZIZ = publishSubjectCreate2;
    }
}
