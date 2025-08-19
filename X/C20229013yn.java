package X;

import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListActivity;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListResponse;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.13yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20229013yn extends Fragment implements C0XH9<AddressInfo>, SceneInterface {
    public RecyclerView c;
    public Button d;
    public DmtTextView e;
    public DmtTextView f;
    public DmtLoadingLayout g;
    public DmtTextView h;
    public DmtTextView j;
    public Button k;
    public C20850016bf l;

    /* renamed from: m, reason: collision with root package name */
    public C19922412qR f4119m;
    public final List<AddressInfo> n = new ArrayList();
    public BaseListPresenter o;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/address/fragment/AddressListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AddressListFragment";
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<AddressInfo> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<AddressInfo> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
        this.g.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        BaseListPresenter baseListPresenter = this.o;
        if (baseListPresenter != null) {
            baseListPresenter.unBindModel();
            this.o.unBindView();
        }
        super.onDestroy();
    }

    public final void refresh() {
        BaseListPresenter baseListPresenter = this.o;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        this.g.setVisibility(8);
        ((AddressListActivity) getActivity()).X3(true, null, true);
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        this.g.setVisibility(8);
        this.c.setVisibility(8);
        this.d.setVisibility(8);
        this.h.setVisibility(0);
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.f.setVisibility(8);
        this.e.setText(getActivity().getString(R.string.__res_0x7f116116));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0G80, X.12qR] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.o = new BaseListPresenter();
        ?? r1 = new AbstractC1023460cdB<AddressInfo, AddressListResponse>() { // from class: X.12qR
            public int a;
            public final List<AddressInfo> b = new ArrayList();
            public boolean c = false;

            @Override // X.AbstractC1023460cdB
            public final List<AddressInfo> getItems() {
                return this.b;
            }

            @Override // X.AbstractC1023460cdB
            public final boolean isHasMore() {
                return this.c;
            }

            @Override // X.C0G80
            public final boolean checkParams(Object... objArr) {
                if (objArr != null && objArr.length == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1023460cdB
            public final void refreshList(Object... objArr) {
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new C13E1(0), 0);
            }

            @Override // X.AbstractC1023460cdB
            public final void loadMoreList(Object... objArr) {
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new C13E1(this.a), 0);
            }

            @Override // X.C0G80
            public final void handleData(Object obj) {
                AddressListResponse addressListResponse = (AddressListResponse) obj;
                if (addressListResponse != null && !CollectionUtils.isEmpty(addressListResponse.LJJLIIIJLJLI())) {
                    this.c = addressListResponse.isHasMore();
                    this.a = addressListResponse.getCursor();
                    if (this.mListQueryType == 1) {
                        ((ArrayList) this.b).clear();
                    }
                    ((ArrayList) this.b).addAll(addressListResponse.LJJLIIIJLJLI());
                    return;
                }
                this.c = false;
                this.a = 0;
                ((ArrayList) this.b).clear();
            }
        };
        this.f4119m = r1;
        this.o.bindModel(r1);
        this.o.LJJ(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ox3), new ACListenerS40S0100000_2(this, 4677));
        this.e = (DmtTextView) findViewById(R.id.oyw);
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id._31_res_0x7f0a0504);
        this.f = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 4678));
        this.g = (DmtLoadingLayout) findViewById(R.id.pyb);
        this.c = (RecyclerView) findViewById(R.id.vp__res_0x7f0a8e5b);
        this.d = (Button) findViewById(R.id.be9);
        this.h = (DmtTextView) findViewById(R.id._6__res_0x7f0a0585);
        this.j = (DmtTextView) findViewById(R.id._67_res_0x7f0a0582);
        Button button = (Button) findViewById(R.id.bl9);
        this.k = button;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 4679));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new DebounceOnClickListener() { // from class: X.13yo
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                int i;
                AmeSSActivity ameSSActivity = (AmeSSActivity) this.a.getActivity();
                if (ameSSActivity == null) {
                    return;
                }
                Intent intent = new Intent();
                C20229013yn c20229013yn = this.a;
                C20850016bf c20850016bf = c20229013yn.l;
                if (c20850016bf != null) {
                    i = c20850016bf.c;
                } else {
                    i = 0;
                }
                intent.putExtra("ChooseAddressExtra", (Serializable) ((ArrayList) c20229013yn.n).get(i));
                ameSSActivity.setResult(BuildConfig.VERSION_CODE, intent);
                ameSSActivity.finish();
            }
        });
        this.c.setLayoutManager(new LinearLayoutManager(getActivity()));
        C20850016bf c20850016bf = new C20850016bf((AddressListActivity) getActivity(), this.n);
        this.l = c20850016bf;
        this.c.setAdapter(c20850016bf);
        refresh();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<AddressInfo> list, boolean z) {
        this.g.setVisibility(8);
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.h.setVisibility(8);
        this.j.setVisibility(8);
        this.k.setVisibility(8);
        this.f.setVisibility(0);
        this.e.setText(getActivity().getString(R.string.__res_0x7f116116));
        C20850016bf c20850016bf = this.l;
        c20850016bf.a.clear();
        c20850016bf.a.addAll(list);
        c20850016bf.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d126e, viewGroup, false);
    }
}
