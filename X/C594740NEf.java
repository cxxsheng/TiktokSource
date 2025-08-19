package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0NEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594740NEf extends QViewModel {
    public String b;
    public List<String> c;
    public final Map<String, Object> a = new LinkedHashMap();
    public final QLiveData<Boolean> d = new QLiveData<>();
    public final C594750NEg e = new C594750NEg(0);

    public final String getPreviousPage() {
        String str;
        Object obj = ((LinkedHashMap) this.a).get("previous_page");
        if ((obj instanceof String) && (str = (String) obj) != null) {
            return str;
        }
        Object obj2 = ((LinkedHashMap) this.a).get("enter_from");
        if (!(obj2 instanceof String)) {
            return null;
        }
        return (String) obj2;
    }
}
