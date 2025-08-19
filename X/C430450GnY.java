package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.shortvideo.exclude.ListViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430450GnY extends ListViewModel<Object> {
    public final CommonPanelParams e;
    public final MutableLiveData<Pair<Object, Integer>> f;
    public final MutableLiveData<String> g;
    public final MutableLiveData<Unit> h;

    public C430450GnY(CommonPanelParams commonPanelParams) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.e = commonPanelParams;
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
    }
}
