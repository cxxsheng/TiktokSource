package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.CommentEditOutData;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0cyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036530cyG extends QViewModel {
    public static final /* synthetic */ int F = 0;
    public C1035890cxE a;
    public InterfaceC1038170d0u b;
    public InterfaceC1035380cwP c;
    public InterfaceC1036670cyU d;
    public InterfaceC1050720dL9 e;
    public AbstractC1054300dQv f;
    public InterfaceC1052820dOX g;
    public C1036780cyf h;
    public boolean i;
    public int k;
    public boolean l;
    public boolean z;
    public String j = "";

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Lifecycle.Event> f2825m = new MutableLiveData<>();
    public final MutableLiveData<Boolean> n = new MutableLiveData<>();
    public final MutableLiveData<String> o = new MutableLiveData<>();
    public final C0FDI<Aweme> p = new C0FDI<>();
    public final MutableLiveData<Integer> q = new MutableLiveData<>();
    public final MutableLiveData<Integer> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f2826t = new MutableLiveData<>();
    public final MutableLiveData<Integer> u = new MutableLiveData<>();
    public final MutableLiveData<Boolean> v = new MutableLiveData<>();
    public final MutableLiveData<Integer> w = new MutableLiveData<>();
    public final MutableLiveData<Boolean> x = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, Boolean>> y = new MutableLiveData<>(new Pair(0, Boolean.TRUE));
    public final MutableLiveData<Pair<Boolean, Integer>> A = new MutableLiveData<>();
    public final MutableLiveData<Integer> B = new MutableLiveData<>();
    public final MutableLiveData<Integer> C = new MutableLiveData<>();
    public final MutableLiveData<Pair<Integer, CommentEditOutData>> D = new MutableLiveData<>();
    public final MutableLiveData<String> E = new MutableLiveData<>();

    public final List<Aweme> Zk1() {
        List list = (List) this.p.getValue();
        if (list != null) {
            return CollectionsKt___CollectionsKt.toList(list);
        }
        return null;
    }

    public final void al1(int i, Integer num) {
        if (num == null) {
            C1035890cxE c1035890cxE = this.a;
            if (c1035890cxE != null) {
                c1035890cxE.notifyItemChanged(i);
                return;
            }
            return;
        }
        C1035890cxE c1035890cxE2 = this.a;
        if (c1035890cxE2 == null) {
            return;
        }
        c1035890cxE2.notifyItemMoved(i, num.intValue());
    }

    public final void Yk1(final C1036850cym c1036850cym, final Aweme aweme, final boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentFeedViewModel_deleteData");
        transmitHandler.post(new Runnable() { // from class: X.0cx6
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                int iIndexOf;
                Object orNull;
                List list = (List) this.a.p.getValue();
                boolean z2 = false;
                if (list != null) {
                    iIndexOf = list.indexOf(aweme);
                    if (iIndexOf < 0) {
                        return;
                    }
                } else {
                    iIndexOf = 0;
                }
                List list2 = (List) this.a.p.getValue();
                if (list2 != null && iIndexOf == list2.size() - 1) {
                    z2 = true;
                }
                C1035890cxE c1035890cxE = this.a.a;
                if (c1035890cxE != null) {
                    c1035890cxE.notifyItemRemoved(iIndexOf);
                }
                C0FDI<Aweme> c0fdi = this.a.p;
                List list3 = (List) c0fdi.getValue();
                if (list3 == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(list3, iIndexOf)) == null) {
                    orNull = aweme;
                }
                c0fdi.a.remove(orNull);
                c0fdi.postValue(c0fdi.a);
                this.a.A.setValue(new Pair<>(Boolean.valueOf(z), Integer.valueOf(iIndexOf)));
                if (z) {
                    C1036530cyG c1036530cyG = this.a;
                    C1036850cym c1036850cym2 = c1036850cym;
                    c1036530cyG.getClass();
                    Aweme aweme2 = null;
                    if (z2) {
                        if (c1036850cym2 != null) {
                            List list4 = (List) c1036530cyG.p.getValue();
                            if (list4 != null) {
                                aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list4, iIndexOf - 1);
                            }
                            c1036850cym2.a = aweme2;
                        }
                    } else if (c1036850cym2 != null) {
                        List list5 = (List) c1036530cyG.p.getValue();
                        if (list5 != null) {
                            aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list5, iIndexOf);
                        }
                        c1036850cym2.a = aweme2;
                    }
                }
                EventBus.getDefault().post(new C2007707my(iIndexOf));
            }
        });
    }
}
