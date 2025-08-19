package X;

import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1069070dok implements QModel {
    public final int a;
    public final QPresenter b;
    public final boolean c;
    public final long d;
    public Dialog e;
    public Fragment f;
    public View g;
    public final SparseArray<ArrayList<AbstractC1069140dor>> h;
    public final SparseArray<ArrayList<C1069070dok>> i;
    public final Map<QPresenter, QModel> j;
    public final List<QUIModule> k;
    public AbstractC1069060doj l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2889m;

    public C1069070dok() {
        this(0, (QPresenter) null, 7);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public boolean LIZLLL() {
        return this.f2889m;
    }

    public C1069070dok LIZIZ(int i, AbstractC1069140dor channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (this.h.get(i) == null) {
            this.h.put(i, new ArrayList<>());
        }
        this.h.get(i).add(channel);
        return this;
    }

    public C1069070dok LIZJ(C1069070dok item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.i.get(i) == null) {
            this.i.put(i, new ArrayList<>());
        }
        this.i.get(i).add(item);
        return this;
    }

    public /* synthetic */ C1069070dok(int i, QPresenter qPresenter, int i2) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? new C1065020diD() : qPresenter, false);
    }

    public C1069070dok(int i, QPresenter presenter, boolean z) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.a = i;
        this.b = presenter;
        this.c = z;
        this.d = System.currentTimeMillis();
        this.h = new SparseArray<>();
        this.i = new SparseArray<>();
        this.j = new LinkedHashMap();
        this.k = new ArrayList();
        this.f2889m = true;
    }
}
