package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.gamecp.cloudgame_impl.download.RequestStage;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.121y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC197319121y {
    public String LIZ = "";
    public final MutableLiveData<C19545211Sd> LIZIZ = new MutableLiveData<>();
    public final MutableLiveData<C197316121v> LIZJ = new MutableLiveData<>();
    public BehaviorSubject<C19720011yt> LIZLLL;
    public volatile RequestStage LJ;

    public AbstractC197319121y() {
        BehaviorSubject<C19720011yt> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZLLL = behaviorSubjectCreate;
        this.LJ = RequestStage.IDLE;
    }
}
