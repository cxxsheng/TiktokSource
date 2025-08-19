package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoVolumeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1AHQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHQ extends C1334770kjI {
    public final MutableLiveData<Aweme> b = new MutableLiveData<>();
    public final MutableLiveData<Aweme> c = new MutableLiveData<>();
    public final List<C414000G5b> d = new ArrayList();
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public boolean g;
    public final MutableLiveData<Boolean> h;
    public int i;
    public final Map<String, Long> j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f4562m;

    public C1AHQ() {
        Boolean bool = Boolean.FALSE;
        this.e = new MutableLiveData<>(bool);
        boolean z = true;
        if (((Number) LearningFeedVideoVolumeExperiment.LIZ.getValue()).intValue() != 1 && !LearningFeedVideoVolumeExperiment.LIZIZ) {
            z = false;
        }
        this.f = new MutableLiveData<>(Boolean.valueOf(z));
        this.h = new MutableLiveData<>(bool);
        this.j = new LinkedHashMap();
        this.l = "default";
    }
}
