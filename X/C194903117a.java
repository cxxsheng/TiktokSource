package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.117a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194903117a extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public final MutableLiveData<List<C1033440ctH>> a;
    public final MutableLiveData<Unit> b;
    public final MutableLiveData c;
    public final MutableLiveData d;

    public C194903117a() {
        MutableLiveData<List<C1033440ctH>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData<Unit> mutableLiveData2 = new MutableLiveData<>();
        this.b = mutableLiveData2;
        this.c = mutableLiveData;
        this.d = mutableLiveData2;
    }

    public final void Zk1(List<C1033440ctH> list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSearchFragmentList but data list size = ");
        ArrayList arrayList = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1080120e6Z.LIZ(StringBuilderCache.release(sb));
        MutableLiveData<List<C1033440ctH>> mutableLiveData = this.a;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (!((C1033440ctH) obj).LIZLLL) {
                    arrayList.add(obj);
                }
            }
        }
        mutableLiveData.setValue(arrayList);
    }

    public static boolean Yk1(String str, String str2) {
        if (str == null) {
            return false;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null);
    }
}
