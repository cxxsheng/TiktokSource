package Y;

import X.AbstractC21647719h2;
import X.C03VX;
import X.C1021840caZ;
import X.C956303hm;
import X.InterfaceC1021830caY;
import X.InterfaceC1057950dWo;
import X.InterfaceC1659530tB6;
import X.RunnableC8382039d;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.gamecp_business_impl.service.cloudgame.feedalien.instantplay.presenter.DirectPlayCGCardPresenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.component.AntiAddictionComponent;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.profile.mainfragment.MFProfileComponent;
import com.ss.android.ugc.aweme.poi.ugc.component.PoiUgcRateListEmptyView;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class AObjectS63S0200000_1 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        ((Observer) aObjectS63S0200000_1.l0).onChanged(obj);
        ((LiveData) aObjectS63S0200000_1.l1).removeObserver(aObjectS63S0200000_1);
    }

    public static final void onChanged$3(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        ((Function2) aObjectS63S0200000_1.l0).invoke(obj, ((LiveData) aObjectS63S0200000_1.l1).getValue());
    }

    public static final void onChanged$4(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        ((Function2) aObjectS63S0200000_1.l0).invoke(((LiveData) aObjectS63S0200000_1.l1).getValue(), obj);
    }

    public static final void onChanged$5(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        ((Observer) aObjectS63S0200000_1.l0).onChanged(obj);
        ((LiveData) aObjectS63S0200000_1.l1).removeObserver(aObjectS63S0200000_1);
    }

    public static final void onChanged$6(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            MutableLiveData mutableLiveData = (MutableLiveData) aObjectS63S0200000_1.l0;
            PoiUgcRateListEmptyView poiUgcRateListEmptyView = (PoiUgcRateListEmptyView) aObjectS63S0200000_1.l1;
            try {
                int iOptInt = jSONObject.optInt("poi_lynx_view_height");
                if (iOptInt > 1) {
                    mutableLiveData.removeObserver(aObjectS63S0200000_1);
                    poiUgcRateListEmptyView.LJJJLIIL(iOptInt);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.com3.PoiUgcRateListEmptyView$observerLynxViewHeight$1$1$1", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static final void onChanged$0(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        Pair pair = (Pair) obj;
        Object first = pair.getFirst();
        boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
        if (Intrinsics.areEqual(first, ((DirectPlayCGCardPresenter) aObjectS63S0200000_1.l0).T()) && zBooleanValue) {
            DirectPlayCGCardPresenter directPlayCGCardPresenter = (DirectPlayCGCardPresenter) aObjectS63S0200000_1.l0;
            try {
                if (Intrinsics.areEqual(((FeedItemFragmentVM) directPlayCGCardPresenter.getQContext().vmOfFragment(FeedItemFragmentVM.class, (Fragment) aObjectS63S0200000_1.l1)).C3.getValue(), Boolean.TRUE)) {
                    C956303hm.LIZ("画面加载超时，可进游戏直接体验", 48);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.clo1.fee7.ins2.pre.DirectPlayCGCardPresenter$observeVM$4", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static final void onChanged$2(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                List<Aweme> listV3 = ((InterfaceC1659530tB6) aObjectS63S0200000_1.l0).feedDataContext().v3();
                int size = listV3.size() - 1;
                int iLJJLIL = ((AntiAddictionComponent) aObjectS63S0200000_1.l1).LJJLIL();
                if (iLJJLIL <= size) {
                    while (true) {
                        if (C03VX.LIZ(listV3.get(size))) {
                            if (size != ((AntiAddictionComponent) aObjectS63S0200000_1.l1).LJJLIL()) {
                                AntiAddictionComponent antiAddictionComponent = (AntiAddictionComponent) aObjectS63S0200000_1.l1;
                                antiAddictionComponent.k.post(new RunnableC8382039d(antiAddictionComponent, listV3.get(size)));
                            }
                        } else if (size == iLJJLIL) {
                            break;
                        } else {
                            size--;
                        }
                    }
                }
                CrashlyticsWrapper.log(4, "AntiAddiction_Test", "删除防沉迷蒙层");
            }
        }
    }

    public static final void onChanged$7(AObjectS63S0200000_1 aObjectS63S0200000_1, Object obj) {
        if (Intrinsics.areEqual(((AbstractC21647719h2) aObjectS63S0200000_1.l0).getPagerNameByIndex(((Number) obj).intValue()), "page_profile")) {
            ((MFProfileComponent) aObjectS63S0200000_1.l1).getClass();
            InterfaceC1057950dWo searchEntranceAbility = SearchEntranceService.INSTANCE.getSearchEntranceAbility();
            if (searchEntranceAbility != null) {
                searchEntranceAbility.LJLJJI();
            }
            ((MFProfileComponent) aObjectS63S0200000_1.l1).a = true;
            InterfaceC1021830caY interfaceC1021830caY = C1021840caZ.LIZ;
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                topTabAbility.getViewModel().c.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        ((MFProfileComponent) aObjectS63S0200000_1.l1).a = false;
        InterfaceC1021830caY interfaceC1021830caY2 = C1021840caZ.LIZ;
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 == null) {
            return;
        }
        topTabAbility2.getViewModel().c.setValue(Boolean.FALSE);
    }

    public AObjectS63S0200000_1(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
