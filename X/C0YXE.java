package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import kotlin.Pair;

/* renamed from: X.0YXE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YXE extends QViewModel {
    public final QArchLiveData<Boolean> a = new QArchLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final QArchLiveData<Boolean> c = new QArchLiveData<>();
    public final QArchLiveData<MLChannelPlayableCardModel> d = new QArchLiveData<>();
    public final QArchLiveData<Boolean> e;
    public final QArchLiveData<Boolean> f;
    public final QArchLiveData<Pair<String, Boolean>> g;
    public final QArchLiveData<Pair<String, Boolean>> h;
    public final QArchLiveData<Integer> i;
    public final QArchLiveData<Boolean> j;
    public final QArchLiveData<Long> k;
    public final QArchLiveData<Long> l;

    public C0YXE() {
        Boolean bool = Boolean.FALSE;
        this.e = new QArchLiveData<>(bool);
        this.f = new QArchLiveData<>(bool);
        this.g = new QArchLiveData<>();
        this.h = new QArchLiveData<>();
        this.i = new QArchLiveData<>();
        this.j = new QArchLiveData<>(bool);
        this.k = new QArchLiveData<>();
        this.l = new QArchLiveData<>();
    }
}
