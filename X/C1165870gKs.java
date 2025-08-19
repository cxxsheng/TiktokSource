package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.SearchSugResponse;
import com.ss.android.ugc.aweme.discover.model.request.SearchSugRequest;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165870gKs extends C2244551CmQ<C0G80<SearchSugResponse>, InterfaceC1165880gKt> implements Observer<SearchSugResponse> {
    public final SuggestViewModel a;
    public final TransmitHandler b;
    public final SearchEnterParam c;
    public long d;
    public final String e;
    public final Deque<C1166410gLk> f;
    public FragmentActivity g;
    public String h;
    public SearchSugRequest i;
    public final RunnableC1165550gKM j;
    public final C1165610gKS k;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        Object data;
        T t2 = this.mModel;
        if (t2 != 0) {
            data = t2.getData();
        } else {
            data = null;
        }
        this.a.el1().setValue(data);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        SearchSugResponse searchSugResponse = (SearchSugResponse) obj;
        if (this.mView != 0) {
            C1167100gMr c1167100gMrLIZ = C1165900gKv.LIZ(this.h);
            c1167100gMrLIZ.getClass();
            if (!Intrinsics.areEqual(c1167100gMrLIZ, C1165890gKu.LIZ)) {
                c1167100gMrLIZ.LIZLLL = 0;
                c1167100gMrLIZ.LJ = 0;
            }
            if (searchSugResponse != null) {
                C1972707hK.LIZ.LJII(searchSugResponse.getLogPb(), searchSugResponse.getRequestId());
                ((InterfaceC1165880gKt) this.mView).Ld1(searchSugResponse);
                return;
            }
            ((InterfaceC1165880gKt) this.mView).D1();
            c1167100gMrLIZ.LIZ();
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        this.a.el1().setValue(null);
        C1167100gMr c1167100gMrLIZ = C1165900gKv.LIZ(this.h);
        c1167100gMrLIZ.getClass();
        if (!Intrinsics.areEqual(c1167100gMrLIZ, C1165890gKu.LIZ)) {
            c1167100gMrLIZ.LIZLLL = 1;
            c1167100gMrLIZ.LJ = 1;
        }
        c1167100gMrLIZ.LIZ();
    }

    public C1165870gKs(Fragment fragment) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchSugPresenter_<init>_mHandler");
        this.b = transmitHandler;
        this.c = null;
        this.d = 0L;
        this.f = new LinkedList();
        this.j = new RunnableC1165550gKM(this);
        this.k = new C1165610gKS();
        if (fragment.getActivity() != null) {
            SuggestViewModel suggestViewModel = (SuggestViewModel) ViewModelProviders.of(fragment.getActivity()).get(SuggestViewModel.class);
            this.a = suggestViewModel;
            suggestViewModel.el1().observe(fragment, this);
            this.c = C1168140gOX.LJIJJLI(fragment.getActivity());
        }
        bindModel(new C1167040gMl(this));
        this.e = "";
    }

    public final void LJJJJL(SearchSugResponse searchSugResponse, String str) {
        String enterSearchFrom = this.c.getEnterSearchFrom();
        if (!"homepage_hot".equals(enterSearchFrom) && !"homepage_familiar".equals(enterSearchFrom) && !"familiar_search_result".equals(enterSearchFrom)) {
            return;
        }
        PrivacySettingManager privacySettingManagerLJIIIIZZ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ();
        if (!privacySettingManagerLJIIIIZZ.canBeSearchedByPhoneNumberEnable() || TextUtils.isEmpty(privacySettingManagerLJIIIIZZ.searchPhoneNumberSugHint()) || !privacySettingManagerLJIIIIZZ.checkPhoneNumber(str)) {
            return;
        }
        List listLJJLIIIJLJLI = searchSugResponse.LJJLIIIJLJLI();
        if (listLJJLIIIJLJLI == null) {
            listLJJLIIIJLJLI = new ArrayList();
        }
        if (!listLJJLIIIJLJLI.isEmpty() && listLJJLIIIJLJLI.get(0) != null && ((SearchSugEntity) listLJJLIIIJLJLI.get(0)).LIZ() != null && Objects.equals(((SearchSugEntity) listLJJLIIIJLJLI.get(0)).LIZ(), str)) {
            return;
        }
        SearchSugEntity searchSugEntity = new SearchSugEntity();
        searchSugEntity.LJIILL();
        searchSugEntity.LJIIJ(str);
        searchSugEntity.LJIILJJIL(new SugExtraInfo());
        searchSugEntity.LJIIJJI(new HashMap());
        ArrayList arrayList = new ArrayList();
        Position position = new Position();
        position.setBegin(0);
        position.setEnd(str.length() - 1);
        arrayList.add(position);
        searchSugEntity.LJIILIIL(arrayList);
        listLJJLIIIJLJLI.add(0, searchSugEntity);
    }
}
