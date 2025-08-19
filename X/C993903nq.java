package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C993903nq extends QViewModel implements InterfaceC1102320egN {
    public static final /* synthetic */ int d = 0;
    public final C1131790fRu a;
    public final PublishSubject<Unit> b;
    public final MutableLiveData<Float> c;

    @Override // X.InterfaceC1102320egN
    public final void fX0() {
    }

    @Override // X.InterfaceC1102320egN
    public final void uT() {
        this.b.onNext(Unit.INSTANCE);
    }

    public C993903nq() {
        C1131790fRu c1131790fRu = new C1131790fRu();
        this.a = c1131790fRu;
        if (!((ArrayList) c1131790fRu.LIZ).contains(this)) {
            ((ArrayList) c1131790fRu.LIZ).add(this);
        }
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new MutableLiveData<>(Float.valueOf(0.0f));
    }

    @Override // X.InterfaceC1102320egN
    public final void onProgressUpdate(float f) {
        this.c.setValue(Float.valueOf(f));
    }
}
