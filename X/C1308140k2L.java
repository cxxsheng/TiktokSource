package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.api.TabGuideApi;
import com.ss.android.ugc.aweme.teen.homepage.bottomview.model.NavConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k2L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308140k2L extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final TabGuideApi a;
    public final MutableLiveData<String> b;
    public final MutableLiveData<UrlModel> c;
    public boolean d;
    public final MutableLiveData<Integer> e;

    public final void Yk1() {
        this.a.clearGuideNav(true, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<BaseResponse>() { // from class: X.0k2H
        });
    }

    public final void Zk1() {
        this.a.getGuideNav().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AbstractC1515405pl<C1308150k2M>() { // from class: X.0k2K
            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.e.setValue(-2);
            }

            @Override // X.AbstractC1515405pl, io.reactivex.Observer
            public final void onNext(Object obj) {
                C1308150k2M response = (C1308150k2M) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                boolean z = false;
                this.a.e.setValue(0);
                NavConfig navConfigLIZ = response.LIZ();
                if (navConfigLIZ != null) {
                    MutableLiveData<String> mutableLiveData = this.a.b;
                    String bubble = navConfigLIZ.getBubble();
                    if (bubble == null) {
                        bubble = "";
                    }
                    mutableLiveData.setValue(bubble);
                    this.a.c.setValue(navConfigLIZ.getIcon());
                    C1308140k2L c1308140k2L = this.a;
                    String bubble2 = navConfigLIZ.getBubble();
                    if (bubble2 == null || bubble2.length() == 0) {
                        z = true;
                    }
                    c1308140k2L.d = !z;
                }
            }
        });
    }

    public C1308140k2L() {
        TabGuideApi.LIZ.getClass();
        C1314940kDJ c1314940kDJ = C1314940kDJ.LIZIZ;
        String API_URL_PREFIX = C782770UgS.LIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX, "API_URL_PREFIX");
        Object objCreate = c1314940kDJ.create(API_URL_PREFIX).create(TabGuideApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.a = (TabGuideApi) objCreate;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }
}
