package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10CP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10CP extends AndroidViewModel {
    public final List<C15KJ> a;
    public final MutableLiveData<Pair<Integer, SkyEyeContentConfig>> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10CP(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new ArrayList();
        this.b = new MutableLiveData<>();
    }
}
