package X;

import com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579620r6D {
    public int LIZ;
    public final PublishSubject<Integer> LIZIZ;
    public final int LIZJ;
    public final PublishSubject<Integer> LIZLLL;
    public C1580340r7N LJ;
    public long LJFF;
    public boolean LJI;

    public C1579620r6D() {
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = -1;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZLLL = publishSubjectCreate2;
        this.LJI = true;
    }

    public final void LIZ(int i) {
        if (i == this.LIZ) {
            return;
        }
        this.LIZ = i;
        this.LIZIZ.onNext(Integer.valueOf(i));
    }

    public final void onEvent(C1579670r6I event) {
        InterfaceC1579640r6F interfaceC1579640r6F;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == IMessageListManager.MessageChangeType.INSERT_BOTTOM && (interfaceC1579640r6F = event.LJ) != null && interfaceC1579640r6F.LIZIZ()) {
            this.LJFF = System.currentTimeMillis();
            if (this.LJI) {
                LIZ(this.LIZ + 1);
            }
        }
    }
}
