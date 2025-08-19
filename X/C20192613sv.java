package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13sv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20192613sv extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4115m = 0;
    public String a = "0";
    public String b = "0";
    public C20223513xu c = new C20223513xu();
    public C20191513sk d = new C20191513sk();
    public List<? extends FollowFeed> e = CollectionsKt__CollectionsKt.emptyList();
    public final MutableLiveData<Triple<Integer, Float, Integer>> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final MutableLiveData<Integer> h = new MutableLiveData<>();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final MutableLiveData<Boolean> j = new MutableLiveData<>();
    public final MutableLiveData<Boolean> k = new MutableLiveData<>(Boolean.FALSE);
    public boolean l;

    @JvmStatic
    public static final C20192613sv Yk1(FragmentActivity fragmentActivity) {
        return C782140UfR.LIZ(fragmentActivity);
    }
}
