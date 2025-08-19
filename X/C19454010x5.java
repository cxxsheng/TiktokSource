package X;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19454010x5 extends ViewModel {
    public List<String> e;
    public C1299610joa f;
    public final NextLiveData<Integer> a = new NextLiveData<>();
    public final NextLiveData<Integer> b = new NextLiveData<>();
    public final NextLiveData<Integer> c = new NextLiveData<>();
    public final NextLiveData<Integer> d = new NextLiveData<>();
    public final C19454110x6 g = new C19454110x6();

    public final boolean Yk1(String tabName) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (this.e != null && this.a.getValue() != null) {
            Integer value = this.a.getValue();
            Intrinsics.checkNotNull(value);
            int iIntValue = value.intValue();
            List<String> list = this.e;
            Intrinsics.checkNotNull(list);
            if (iIntValue < list.size()) {
                List<String> list2 = this.e;
                Intrinsics.checkNotNull(list2);
                Integer value2 = this.a.getValue();
                Intrinsics.checkNotNull(value2);
                return TextUtils.equals(list2.get(value2.intValue()), tabName);
            }
            return false;
        }
        return false;
    }
}
