package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.CollectTabVideoManageViewModel$doDeleteRequestOpt$2;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546840LPz extends ViewModel implements C10JL, InterfaceC410620Fwf {
    public final C0M64 a;
    public final C0M64 b;
    public Aweme c;
    public int d;
    public C2262441DaB e;

    @Override // X.C10JL
    public final Aweme G4() {
        return this.c;
    }

    @Override // X.C10JL
    public final C0M64 Mz0() {
        return this.b;
    }

    @Override // X.C10JL
    public final int P8() {
        return this.d;
    }

    public C546840LPz() {
        C0M64 c0m64 = new C0M64();
        this.a = c0m64;
        this.b = c0m64;
    }

    @Override // X.C10JL
    public final List<Aweme> getItems() {
        List<Aweme> items;
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null || (items = c2262441DaB.getItems()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return items;
    }

    @Override // X.C10JL
    public final boolean hasMore() {
        Boolean boolValueOf;
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB != null) {
            boolValueOf = Boolean.valueOf(c2262441DaB.isHasMore());
        } else {
            boolValueOf = null;
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.C10JL
    public final void onDestroy() {
        this.a.setValue(null);
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB != null) {
            c2262441DaB.clearNotifyListener(this);
        }
        this.e = null;
        this.c = null;
    }

    @Override // X.C10JL
    public final void LJJIIJZLJL() {
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null) {
            return;
        }
        if (!c2262441DaB.isLoading()) {
            c2262441DaB.sendRequest(1);
        }
        this.a.setValue(new C0LRZ(LoadStatus.LOADING, c2262441DaB.getItems(), 12));
    }

    @Override // X.C10JL
    public final void loadMore() {
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null) {
            return;
        }
        if (!c2262441DaB.isLoading()) {
            c2262441DaB.sendRequest(4);
        }
        this.a.setValue(new C0LRZ(LoadStatus.LOADING_MORE, c2262441DaB.getItems(), 12));
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        C0LRZ c0lrz;
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null) {
            return;
        }
        int listQueryType = c2262441DaB.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 4) {
                c0lrz = new C0LRZ(LoadStatus.DEFAULT, c2262441DaB.getItems(), 12);
            } else {
                c0lrz = new C0LRZ(LoadStatus.LOADING_MORE_SUCCESS, c2262441DaB.getItems(), 12);
            }
        } else if (c2262441DaB.isDataEmpty()) {
            c0lrz = new C0LRZ(LoadStatus.EMPTY, c2262441DaB.getItems(), 12);
        } else {
            c0lrz = new C0LRZ(LoadStatus.SUCCESS, c2262441DaB.getItems(), 12);
        }
        this.a.setValue(c0lrz);
    }

    public final void Yk1(C2262441DaB model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.e = model;
        model.addNotifyListener(this);
        AbsPostAwemeModel.LastRequestResult lastRequestResult = model.c;
        if (lastRequestResult == AbsPostAwemeModel.LastRequestResult.SUCCESS) {
            onSuccess();
        } else {
            if (lastRequestResult != AbsPostAwemeModel.LastRequestResult.FAILED) {
                return;
            }
            onFailed(null);
        }
    }

    @Override // X.C10JL
    public final void aH(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null) {
            return;
        }
        List listLIZ = C414301cY.LIZ(data);
        JsonObject jsonObject = new JsonObject();
        for (Aweme aweme : data) {
            jsonObject.addProperty(aweme.getAid(), Integer.valueOf(aweme.getAwemeType()));
        }
        this.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE, null, 14));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C546780LPt(CoroutineExceptionHandler.Key, this, data)), null, new CollectTabVideoManageViewModel$doDeleteRequestOpt$2(c2262441DaB, listLIZ, jsonObject, this, data, null), 2, null);
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        C0LRZ c0lrz;
        C2262441DaB c2262441DaB = this.e;
        if (c2262441DaB == null) {
            return;
        }
        int listQueryType = c2262441DaB.getListQueryType();
        if (listQueryType != 1) {
            if (listQueryType != 4) {
                c0lrz = new C0LRZ(LoadStatus.DEFAULT, c2262441DaB.getItems(), 12);
            } else {
                c0lrz = new C0LRZ(LoadStatus.LOADING_MORE_FAILED, c2262441DaB.getItems(), 12);
            }
        } else if (c2262441DaB.isDataEmpty()) {
            c0lrz = new C0LRZ(LoadStatus.EMPTY, c2262441DaB.getItems(), 12);
        } else {
            c0lrz = new C0LRZ(LoadStatus.FAILED, c2262441DaB.getItems(), 12);
        }
        this.a.setValue(c0lrz);
    }
}
