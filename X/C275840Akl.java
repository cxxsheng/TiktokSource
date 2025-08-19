package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Akl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275840Akl extends ViewModel {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f1360t = 0;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public Room h;
    public boolean i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1361m;
    public boolean n;
    public boolean p;
    public final NextLiveData r;
    public FeedExtra s;
    public NextLiveData a = new NextLiveData();
    public NextLiveData b = new NextLiveData();
    public NextLiveData c = new NextLiveData();
    public Map<Long, VerticalTypeInfo> j = new LinkedHashMap();
    public ArrayList<Long> k = new ArrayList<>();
    public List<Room> l = new ArrayList();
    public boolean o = true;
    public List<Long> q = new ArrayList();

    public C275840Akl() {
        NextLiveData nextLiveData = new NextLiveData();
        nextLiveData.setValue(Boolean.FALSE);
        this.r = nextLiveData;
        FeedExtra feedExtra = new FeedExtra();
        feedExtra.o = false;
        this.s = feedExtra;
    }

    public final boolean Zk1(long j) {
        List<Room> list = this.l;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Room) it.next()).getRoomId()));
        }
        return arrayList.contains(Long.valueOf(j));
    }

    public final void Yk1(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.removeObservers(activity);
        this.b.removeObservers(activity);
        this.c.removeObservers(activity);
        this.a = new NextLiveData();
        this.b = new NextLiveData();
        this.c = new NextLiveData();
        this.e = false;
        this.f = false;
        this.k = new ArrayList<>();
        this.g = 0L;
        this.i = false;
        this.j = new LinkedHashMap();
        this.l = new ArrayList();
        this.h = null;
        this.f1361m = false;
        this.n = false;
        this.o = true;
        this.p = false;
        this.q = new ArrayList();
        FeedExtra feedExtra = new FeedExtra();
        feedExtra.o = false;
        this.s = feedExtra;
    }
}
