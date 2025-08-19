package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS80S0101000_43;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IListRivalsSearchData;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.common.utility.Lists;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.1765, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1765 extends AnonymousClass1766 {
    public final boolean LIZLLL;
    public final MutableLiveData<List<String>> LJ;
    public final MutableLiveData<List<IRivalsSearchAnchorInfo>> LJFF;
    public final MutableLiveData<IListRivalsSearchData> LJI;
    public final MutableLiveData<IRivalRankRecommendResponse> LJII;
    public final MutableLiveData<Boolean> LJIIIIZZ;
    public final List<MutableLiveData<?>> LJIIIZ;
    public List<String> LJIIJ;
    public final List<IRivalsSearchAnchorInfo> LJIIJJI;
    public IRivalExtraInfo LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final MutableLiveData<Boolean> LJIILLIIL;
    public final MutableLiveData<Boolean> LJIIZILJ;
    public String LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public final boolean LJIJJLI;
    public final SearchSourceFlag LJIL;
    public final InterfaceC1641580si9 LJJ;
    public final CompositeDisposable LJJI;
    public boolean LJJIFFI;
    public final String LJJII;
    public final InterfaceC20920216mz LJJIII;
    public final C210100173n LJJIIJ;
    public final InterfaceC20941316qO LJJIIJZLJL;
    public final C175U LJJIIZ;

    public final Map<String, List<String>> LJFF() {
        return (Map) AnonymousClass1768.LJJLIIIJJI.getValue(null, AnonymousClass1768.LIZ[61]);
    }

    public final int LJI() {
        if (!this.LIZLLL && this.LJIL != SearchSourceFlag.INVITE_LINKING) {
            return 0;
        }
        return 1;
    }

    public final void LJ() {
        this.LJIIJ.clear();
        Map<String, List<String>> mapLJFF = LJFF();
        mapLJFF.put(String.valueOf(this.LJJII), this.LJIIJ);
        AnonymousClass1768.LJJIJIIJIL(mapLJFF);
        this.LJ.postValue(this.LJIIJ);
    }

    @Override // X.C309550By2
    public final void LIZIZ() {
        this.LIZ = null;
        ((ArrayList) this.LJIIJJI).clear();
        this.LJIILJJIL = true;
        this.LJIJI = 0;
        this.LJIJ = "";
        InterfaceC20920216mz interfaceC20920216mz = this.LJJIII;
        if (interfaceC20920216mz != null) {
            interfaceC20920216mz.tG0(7, this.LJJIIJ);
            this.LJJIII.tG0(1, this.LJJIIJ);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.LJJIIJZLJL;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.LJJIIZ);
        }
        this.LJJI.clear();
    }

    public final void LJII() {
        Map<String, List<String>> mapLJFF = LJFF();
        String str = this.LJJII;
        if (str != null && mapLJFF.containsKey(str)) {
            String str2 = this.LJJII;
            str2.toString();
            List<String> list = mapLJFF.get(str2);
            Intrinsics.checkNotNull(list);
            this.LJIIJ = list;
        } else if (this.LJJII != null && mapLJFF.isEmpty()) {
            Preference preference = AnonymousClass1768.LJJLIIIJJIZ;
            KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
            if (!Lists.isEmpty((List) preference.getValue(null, kPropertyArr[62]))) {
                this.LJIIJ = (List) preference.getValue(null, kPropertyArr[62]);
                String str3 = this.LJJII;
                str3.toString();
                mapLJFF.put(str3, this.LJIIJ);
                AnonymousClass1768.LJJIJIIJIL(mapLJFF);
                preference.setValue(null, kPropertyArr[62], new ArrayList());
            }
        }
        this.LJ.postValue(this.LJIIJ);
    }

    public final void LJIIIIZZ(LifecycleOwner lifecycleOwner) {
        Iterator it = ((ArrayList) this.LJIIIZ).iterator();
        while (it.hasNext()) {
            LiveData liveData = (LiveData) it.next();
            Intrinsics.checkNotNull(lifecycleOwner);
            liveData.removeObservers(lifecycleOwner);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.16q7, X.175U] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.16sy, X.173n] */
    public AnonymousClass1765(final AnonymousClass1761 anonymousClass1761, boolean z, SearchSourceFlag searchSourceFlag) {
        boolean z2;
        boolean z3;
        new AnonymousClass1762<C175H>(anonymousClass1761) { // from class: X.1766
        };
        Intrinsics.checkNotNullParameter(searchSourceFlag, "searchSourceFlag");
        this.LIZLLL = z;
        MutableLiveData<List<String>> mutableLiveData = new MutableLiveData<>();
        this.LJ = mutableLiveData;
        MutableLiveData<List<IRivalsSearchAnchorInfo>> mutableLiveData2 = new MutableLiveData<>();
        this.LJFF = mutableLiveData2;
        MutableLiveData<IListRivalsSearchData> mutableLiveData3 = new MutableLiveData<>();
        this.LJI = mutableLiveData3;
        MutableLiveData<IRivalRankRecommendResponse> mutableLiveData4 = new MutableLiveData<>();
        this.LJII = mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5 = new MutableLiveData<>();
        this.LJIIIIZZ = mutableLiveData5;
        ArrayList arrayList = new ArrayList();
        this.LJIIIZ = arrayList;
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIILIIL = "";
        this.LJIILJJIL = true;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this.LJIILLIIL = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this.LJIIZILJ = mutableLiveData7;
        this.LJIJ = "";
        this.LJIL = SearchSourceFlag.UNDEFINE;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
        this.LJJ = interfaceC1641580si9;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJJI = compositeDisposable;
        this.LJJII = C1639270seQ.LIZ(((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser());
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        this.LJJIII = interfaceC20920216mzLIZ;
        ?? r5 = new C20934316pG() { // from class: X.173n
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Z(C20962016tj params, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                AnonymousClass1765 anonymousClass1765 = this.a;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                AnonymousClass1765 anonymousClass1765 = this.a;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void W7(C20987616xr params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                AnonymousClass1765 anonymousClass1765 = this.a;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void x3(C20987616xr applyParams, IAnchorApplyData applyResult, long j, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(applyParams, "applyParams");
                Intrinsics.checkNotNullParameter(applyResult, "applyResult");
                super.x3(applyParams, applyResult, j, abstractC20957716t2);
                AnonymousClass1765 anonymousClass1765 = this.a;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
                super.S4(params, j, _inviteResult, abstractC20957716t2);
                ((C175H) this.a.LIZJ).HV(params.LJII, params, (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class));
                AnonymousClass1765 anonymousClass1765 = this.a;
                anonymousClass1765.LJJIFFI = false;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.LIZLLL(th);
                ((C175H) this.a.LIZJ).GV(th);
                AnonymousClass1765 anonymousClass1765 = this.a;
                anonymousClass1765.LJJIFFI = false;
                if (anonymousClass1765.LJIJJLI) {
                    anonymousClass1765.LJIIIIZZ.postValue(Boolean.TRUE);
                }
            }
        };
        this.LJJIIJ = r5;
        ?? r3 = new C20868316ec() { // from class: X.175U
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                this.a.LJIIIIZZ.postValue(Boolean.TRUE);
            }
        };
        this.LJJIIZ = r3;
        this.LJIL = searchSourceFlag;
        SearchSourceFlag searchSourceFlag2 = SearchSourceFlag.MAIN_LINK;
        if (searchSourceFlag != searchSourceFlag2 && searchSourceFlag != SearchSourceFlag.INVITE_LINKING) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.LJIJJLI = z2;
        arrayList.add(mutableLiveData2);
        arrayList.add(mutableLiveData);
        arrayList.add(mutableLiveData6);
        arrayList.add(mutableLiveData3);
        arrayList.add(mutableLiveData7);
        arrayList.add(mutableLiveData4);
        arrayList.add(mutableLiveData5);
        if (interfaceC1641580si9 != null) {
            C2481609hD.LIZIZ.getClass();
            compositeDisposable.add(interfaceC1641580si9.i91(C2481609hD.LIZJ, false, null).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 219), 449)));
        }
        if (interfaceC20920216mzLIZ != 0) {
            if (searchSourceFlag == searchSourceFlag2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                interfaceC20920216mzLIZ.gx0(7, r5);
            } else if (searchSourceFlag == SearchSourceFlag.INVITE_LINKING) {
                interfaceC20920216mzLIZ.gx0(7, r5);
                if (!C20864816e3.LIZ()) {
                    interfaceC20920216mzLIZ.gx0(1, r5);
                }
            } else {
                interfaceC20920216mzLIZ.gx0(C20891516iM.LIZ(), r5);
            }
        }
        if (C20901916k2.LJJIZ() != null) {
            InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
            Intrinsics.checkNotNull(interfaceC210069172iLJJIZ);
            InterfaceC20941316qO linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter();
            this.LJJIIJZLJL = linkUserCenter;
            Intrinsics.checkNotNull(linkUserCenter);
            linkUserCenter.LJIJ(r3);
        }
    }

    public final void LJIIIZ(int i, int i2, String queryWord, String searchId, String activityName, boolean z) {
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(queryWord, "queryWord");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        int i3 = 0;
        if (z) {
            this.LJ.setValue(null);
            Iterator<String> it = this.LJIIJ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next, queryWord)) {
                    this.LJIIJ.remove(queryWord);
                    break;
                }
            }
            this.LJIIJ.add(0, queryWord);
            if (this.LJIIJ.size() > 10) {
                this.LJIIJ.remove(r1.size() - 1);
            }
            Map<String, List<String>> mapLJFF = LJFF();
            mapLJFF.put(String.valueOf(this.LJJII), this.LJIIJ);
            AnonymousClass1768.LJJIJIIJIL(mapLJFF);
            this.LJIILIIL = queryWord;
            this.LJIJI = 0;
            this.LJIJJ = i2;
            this.LJIILJJIL = true;
            this.LJIJ = "";
            ((ArrayList) this.LJIIJJI).clear();
        } else {
            this.LJIIZILJ.postValue(Boolean.valueOf(this.LJIILJJIL));
        }
        if (this.LJIILJJIL && !this.LJIILL) {
            this.LJIILL = true;
            this.LJIILLIIL.postValue(Boolean.valueOf(z));
            if (this.LJIJJLI) {
                i3 = 2;
            }
            Observable<ExtraResponse<IListRivalsSearchData, Extra>> observableSearchRivals = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).searchRivals(queryWord, i, i2, searchId, activityName, i3);
            if (observableSearchRivals != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableSearchRivals.as(LIZJ())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS80S0101000_43(i2, this, 5), 455), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 223), 456));
            }
        }
    }
}
