package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.utils.BaseViewModel;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10HK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10HK extends BaseViewModel implements C0BMY {
    public final C0M64<List<Aweme>> e;
    public final C0M64 f;
    public final C0M64<String> g;
    public String h;
    public final MutableLiveData<List<String>> i;
    public final MutableLiveData j;
    public final C0M64<FavoritesFolderInfo> k;
    public final C0M64<Pair<Aweme, Boolean>> l;

    /* renamed from: m, reason: collision with root package name */
    public final C0M64 f3890m;
    public boolean n;
    public final Map<Integer, Aweme> o;

    @Override // X.C0BMY
    public final boolean Za() {
        if (this.o.size() >= 100) {
            return true;
        }
        return false;
    }

    @Override // X.C0BMY
    public final List<Aweme> KV() {
        Collection collectionValues = MapsKt__MapsJVMKt.toSortedMap(this.o).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toMutableList(collectionValues);
    }

    public C10HK() {
        C0M64<List<Aweme>> c0m64 = new C0M64<>();
        this.e = c0m64;
        this.f = c0m64;
        this.g = new C0M64<>();
        this.h = "";
        MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>();
        this.i = mutableLiveData;
        this.j = mutableLiveData;
        this.k = new C0M64<>();
        C0M64<Pair<Aweme, Boolean>> c0m642 = new C0M64<>();
        this.l = c0m642;
        this.f3890m = c0m642;
        this.o = new LinkedHashMap();
    }

    @Override // X.C0BMY
    public final void pu0(int i, Aweme data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            if (Za()) {
                return;
            }
            this.o.put(Integer.valueOf(i), data);
        } else {
            this.o.remove(Integer.valueOf(i));
        }
        this.l.setValue(new Pair<>(data, Boolean.valueOf(z)));
    }
}
