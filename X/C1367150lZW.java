package X;

import Y.ACListenerS54S0100000_17;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS155S0100000_17;
import Y.AObserverS259S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.view.widget.ScrollCenterLayoutManager;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0lZW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367150lZW implements ByteXGenericLifecycleObserver {
    public final ImageView a;
    public final View b;
    public final TabLayout c;
    public final RecyclerView d;
    public final AppCompatActivity e;
    public ScrollCenterLayoutManager f;
    public C1367070lZO g;
    public final EditContextModel i;
    public final EditReportModel j;
    public FilterBean k;
    public FilterBean l;
    public final C0SYB o;
    public final InterfaceC1368210lbE p;
    public boolean q;
    public final C0SYA r;
    public final C0SY9 s;
    public final List<EffectCategoryResponse> h = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3276m = null;
    public final AConsumerS116S0100000_29 n = new AConsumerS116S0100000_29(this, 194);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            removeListener();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void removeListener() {
        C0SYB c0syb = this.o;
        if (c0syb != null) {
            ((C0SY5) c0syb).LIZ.removeListener();
        }
        Disposable disposable = this.f3276m;
        if (disposable != null) {
            disposable.dispose();
            this.f3276m = null;
        }
    }

    public final int LIZJ(int i) {
        List<T> list = this.g.f3277m;
        if (CollectionUtils.isEmpty(list)) {
            return -1;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((FilterBean) list.get(i2)).getId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public final void LIZIZ(FilterBean filterBean) {
        TabLayout tabLayout;
        C1374850llw tabAt;
        C1367070lZO c1367070lZO = this.g;
        c1367070lZO.getClass();
        int id = filterBean.getId();
        List<T> list = c1367070lZO.f3277m;
        int i = 0;
        if (!CollectionUtils.isEmpty(list)) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (id == ((FilterBean) list.get(i2)).getId()) {
                    if (i2 != -1) {
                        C1367070lZO c1367070lZO2 = this.g;
                        if (c1367070lZO2 != null) {
                            List<T> list2 = c1367070lZO2.f3277m;
                            int i3 = 0;
                            while (i < list2.size() && i < i2) {
                                if (((FilterBean) list2.get(i)).getName().equals("LINE")) {
                                    i3++;
                                }
                                i++;
                            }
                            i = i3;
                        }
                        if (this.c.getSelectedTabPosition() != i && (tabLayout = this.c) != null && (tabAt = tabLayout.getTabAt(i)) != null) {
                            tabAt.LIZIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LIZ(boolean z) {
        int i;
        FilterBean filterBean;
        C0SYA c0sya = this.r;
        if (c0sya != null) {
            C727230SXu c727230SXu = ((C0SY6) c0sya).LIZ;
            if (z) {
                c727230SXu.h = null;
            }
            FilterBeautySeekBar filterBeautySeekBar = c727230SXu.g;
            if (!z && (filterBean = c727230SXu.h) != null && c727230SXu.r.LIZ(filterBean) != 0.0f) {
                i = 0;
            } else {
                i = 8;
            }
            filterBeautySeekBar.setVisibility(i);
        }
        this.q = z;
        AppCompatActivity appCompatActivity = this.e;
        Boolean boolValueOf = Boolean.valueOf(z);
        C505910Jly c505910Jly = (C505910Jly) ViewModelProviders.of(appCompatActivity).get(C505910Jly.class);
        if (c505910Jly.d == null) {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            c505910Jly.d = mutableLiveData;
            mutableLiveData.setValue(Boolean.valueOf(C2268221DjV.LIZ().LJIJJLI().getDisableFilter(false)));
        }
        c505910Jly.d.setValue(boolValueOf);
        this.a.setSelected(z);
        C0SY9 c0sy9 = this.s;
        if (c0sy9 != null) {
            if (z) {
                this.g.LLLLLJIL(true);
            } else if (((C0SY7) c0sy9).LIZ.h != null) {
                this.g.LLLLLJIL(false);
                return;
            } else {
                this.g.LLLLLJIL(true);
                return;
            }
        } else {
            this.g.LLLLLJIL(z);
            if (!z) {
                return;
            }
        }
        if (this.c.getCurSelectedTab() != null && (this.c.getCurSelectedTab().LJ instanceof C1369710lde)) {
            this.c.getCurSelectedTab().LJ.setSelected(false);
        }
        this.c.unSelectTab();
    }

    public C1367150lZW(AppCompatActivity appCompatActivity, C0SYB c0syb, InterfaceC1368210lbE interfaceC1368210lbE, LinearLayout linearLayout, EditReportModel editReportModel, EditContextModel editContextModel, boolean z, C0SY6 c0sy6, C0SY7 c0sy7) {
        List listEmptyList;
        this.p = interfaceC1368210lbE;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.io6);
        this.d = recyclerView;
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ipi);
        this.c = tabLayout;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.ljz);
        this.a = imageView;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id.zvs);
        this.r = c0sy6;
        this.s = c0sy7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS54S0100000_17(this, 89));
        this.e = appCompatActivity;
        this.o = c0syb;
        this.j = editReportModel;
        this.i = editContextModel;
        tabLayout.setTabMargin(12);
        tabLayout.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lZU
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw c1374850llw, boolean z2) {
                C0SYB c0syb2;
                if (c1374850llw != null && c1374850llw.LJ != null && c1374850llw.LIZLLL < ((ArrayList) this.LIZ.h).size()) {
                    View view = c1374850llw.LJ;
                    if (view instanceof C1369710lde) {
                        ((C1369710lde) view).LIZ(false);
                    }
                    EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ((ArrayList) this.LIZ.h).get(c1374850llw.LIZLLL);
                    if (effectCategoryResponse != null && (c0syb2 = this.LIZ.o) != null) {
                        ((C0SY5) c0syb2).LIZ.LIZIZ(effectCategoryResponse.getId(), effectCategoryResponse.getTagsUpdateTime(), new IUpdateTagListener() { // from class: X.0lZV
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
                            public final void onFinally() {
                            }
                        });
                    }
                }
            }
        });
        ScrollCenterLayoutManager scrollCenterLayoutManager = new ScrollCenterLayoutManager(recyclerView.getContext());
        this.f = scrollCenterLayoutManager;
        recyclerView.setLayoutManager(scrollCenterLayoutManager);
        C1367070lZO c1367070lZO = new C1367070lZO(c0syb, interfaceC1368210lbE);
        this.g = c1367070lZO;
        if (c1367070lZO.p != z) {
            c1367070lZO.p = z;
            c1367070lZO.notifyDataSetChanged();
        }
        List list = (List) interfaceC1368210lbE.LJIIL().LIZIZ().getValue();
        C1367070lZO c1367070lZO2 = this.g;
        if (list != null) {
            listEmptyList = DataFunctionsKt.LJFF(list);
        } else {
            listEmptyList = Collections.emptyList();
        }
        c1367070lZO2.f3277m = listEmptyList;
        this.g.setShowFooter(false);
        recyclerView.setAdapter(this.g);
        interfaceC1368210lbE.LJIIL().LIZIZ().observe(appCompatActivity, new AObserverS259S0100000_29(this, 129));
        recyclerView.addOnScrollListener(new ASListenerS19S0100000_29(this, 32));
        C1367070lZO c1367070lZO3 = this.g;
        c1367070lZO3.q = new C1367100lZR(this);
        c1367070lZO3.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0lZX
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C1374850llw tabAt;
                super.onItemRangeInserted(i, i2);
                C1367150lZW c1367150lZW = this.LIZ;
                int iLIZ = C1367170lZY.LIZ(c1367150lZW.g, c1367150lZW.f.findFirstVisibleItemPosition());
                TabLayout tabLayout2 = c1367150lZW.c;
                if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(iLIZ)) != null) {
                    tabAt.LIZIZ();
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C1374850llw tabAt;
                super.onItemRangeRemoved(i, i2);
                C1367150lZW c1367150lZW = this.LIZ;
                int iLIZ = C1367170lZY.LIZ(c1367150lZW.g, c1367150lZW.f.findFirstVisibleItemPosition());
                TabLayout tabLayout2 = c1367150lZW.c;
                if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(iLIZ)) != null) {
                    tabAt.LIZIZ();
                }
            }
        });
        ((C505910Jly) ViewModelProviders.of(appCompatActivity).get(C505910Jly.class)).Yk1().observe(appCompatActivity, new AObserverS259S0100000_29(this, 128));
        AObjectS155S0100000_17 aObjectS155S0100000_17 = new AObjectS155S0100000_17(this, 229);
        C505910Jly c505910Jly = (C505910Jly) ViewModelProviders.of(appCompatActivity).get(C505910Jly.class);
        if (c505910Jly.c == null) {
            c505910Jly.c = new MutableLiveData<>();
        }
        c505910Jly.c.observe(appCompatActivity, aObjectS155S0100000_17);
        LIZ(false);
        appCompatActivity.getLifecycle().addObserver(this);
    }
}
