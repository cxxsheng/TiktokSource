package X;

import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303660jv7 extends ViewModel {
    public static final /* synthetic */ int l = 0;
    public final C1303680jv9 a = new C1303680jv9();
    public final MutableLiveData<List<C1303730jvE>> b = new MutableLiveData<>();
    public final MutableLiveData<String> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Triple<Integer, Float, Integer>> e = new MutableLiveData<>();
    public final MutableLiveData<Integer> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<Object> h = new MutableLiveData<>();
    public final MutableLiveData<String> i = new MutableLiveData<>();
    public final MutableLiveData<String> j = new MutableLiveData<>();
    public String k;

    public final int Yk1(String str) {
        List<C1303730jvE> value = this.b.getValue();
        if (value == null) {
            return 0;
        }
        int size = value.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(str, value.get(i).LIZIZ)) {
                return i;
            }
        }
        return 0;
    }

    public final String getPagerNameByIndex(int i) {
        List<C1303730jvE> value = this.b.getValue();
        if (value == null || i < 0 || i >= value.size()) {
            return "";
        }
        String str = value.get(i).LIZIZ;
        Intrinsics.checkNotNullExpressionValue(str, "getPageName(...)");
        return str;
    }

    public final boolean isCurrentPager(String pageName) {
        String pagerNameByIndex;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C1303680jv9 c1303680jv9 = this.a;
        if (!c1303680jv9.a) {
            pagerNameByIndex = "";
        } else {
            pagerNameByIndex = getPagerNameByIndex(Integer.valueOf(c1303680jv9.b.getValue()).intValue());
        }
        return TextUtils.equals(pageName, pagerNameByIndex);
    }
}
