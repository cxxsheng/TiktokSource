package X;

import Y.AConsumerS97S0100000_9;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import com.ss.android.ugc.aweme.shortvideo.cocreate.api.ICoSearchApi;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoSearchUser;
import com.ss.android.ugc.aweme.shortvideo.exclude.ListViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C430390GnS extends ListViewModel<Object> {
    public final CommonPanelParams e;
    public final CoCreateMobParam f;
    public String g;
    public final List<CoSearchUser> h;
    public final CompositeDisposable i;
    public final List<CoSearchUser> j;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.i.dispose();
    }

    public final void search(String str) {
        this.g = str;
        if (str != null) {
            ((LiveData) this.b.getValue()).setValue(1);
            ((ArrayList) this.h).clear();
            ((ArrayList) this.j).clear();
            ICoSearchApi.LIZ.getClass();
            this.i.add(C430410GnU.LIZ().searchCoCreateUser(str, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 485), 50), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 486), 50)));
        }
    }

    public C430390GnS(CommonPanelParams commonPanelParams, CoCreateMobParam coCreateMobParam) {
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        this.e = commonPanelParams;
        this.f = coCreateMobParam;
        this.h = new ArrayList();
        this.i = new CompositeDisposable();
        this.j = new ArrayList();
    }
}
