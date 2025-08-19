package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6H extends AndroidViewModel {
    public static final /* synthetic */ int c = 0;
    public final MutableLiveData<Map<String, AccountCountDownView>> a;
    public final MutableLiveData<Map<String, Boolean>> b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0V6H(Application app2) {
        super(app2);
        Intrinsics.checkNotNullParameter(app2, "app");
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
    }
}
