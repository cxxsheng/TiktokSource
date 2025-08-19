package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.face2face.event.Face2FaceAdvertisementActivityInfo;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361140lPp extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public boolean c;
    public final PublishSubject<Face2FaceAdvertisementActivityInfo> e;
    public final MutableLiveData<Unit> a = new MutableLiveData<>();
    public final MutableLiveData<Unit> b = new MutableLiveData<>();
    public final MutableLiveData<Integer> d = new MutableLiveData<>();

    public C1361140lPp() {
        new MutableLiveData();
        PublishSubject<Face2FaceAdvertisementActivityInfo> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
    }
}
