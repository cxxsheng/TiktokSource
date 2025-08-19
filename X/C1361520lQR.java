package X;

import Y.AObjectS154S0100000_16;
import Y.AObserverS242S0100000_12;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.setting.F2fPageConfigSettings;
import com.ss.android.ugc.aweme.face2face.ui.F2GridLayoutManager;
import com.ss.android.ugc.aweme.face2face.ui.F2fNearbyObjectAdapter;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361520lQR implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Fragment b;
    public F2fNearbyObjectAdapter c;
    public C0X1K d;
    public Context e;
    public final View f;
    public C0GCY g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public final void LIZ(List<Effect> list) {
        boolean z;
        IXrtcProxyService iXrtcProxyServiceLJJIJ;
        F2fNearbyObjectAdapter f2fNearbyObjectAdapter = this.c;
        if (f2fNearbyObjectAdapter != null) {
            f2fNearbyObjectAdapter.setShowFooter(false);
            ArrayList arrayList = new ArrayList();
            C1376950lpK c1376950lpKLIZ = F2fPageConfigSettings.LIZ();
            if (list != null) {
                for (Effect effect : list) {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                    arrayList.add(new C1361490lQO(null, null, effect, 6));
                }
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            if (C156700c6.LIZ) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
            callScope.setHasMatched(true);
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue() && C1381380lwT.LIZ() && (iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ()) != null && iXrtcProxyServiceLJJIJ.LJJII(IXrtcProxyService.GameCallType.WITHOUT_INVITE.getValue())) {
                arrayList.add(new C1361490lQO(c1376950lpKLIZ.LIZ(), c1376950lpKLIZ.LIZIZ(), null, 1));
            }
            if (!arrayList.isEmpty()) {
                if (this.c.H == null) {
                    View view = View.inflate(this.e, R.layout.__res_0x7f0d12fc, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -2));
                    F2fNearbyObjectAdapter f2fNearbyObjectAdapter2 = this.c;
                    f2fNearbyObjectAdapter2.getClass();
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (f2fNearbyObjectAdapter2.H == null) {
                        f2fNearbyObjectAdapter2.H = view;
                    }
                }
                F2fNearbyObjectAdapter f2fNearbyObjectAdapter3 = this.c;
                f2fNearbyObjectAdapter3.getClass();
                ((ArrayList) f2fNearbyObjectAdapter3.z).clear();
                ((ArrayList) f2fNearbyObjectAdapter3.z).addAll(arrayList);
                this.c.notifyDataSetChanged();
            }
        }
    }

    public final void LIZIZ(List<C1361530lQS> list) {
        boolean z;
        int size;
        List arrayList = list;
        F2fNearbyObjectAdapter f2fNearbyObjectAdapter = this.c;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        f2fNearbyObjectAdapter.getClass();
        int i = 1;
        f2fNearbyObjectAdapter.E = true;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = new ArrayList();
        C1361530lQS c1361530lQS = new C1361530lQS();
        c1361530lQS.LIZLLL(-2);
        arrayList2.add(c1361530lQS);
        C1352050lBA c1352050lBA = (C1352050lBA) f2fNearbyObjectAdapter.A.getValue();
        if (c1352050lBA != null && !c1352050lBA.b) {
            c1352050lBA.b = true;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", c1352050lBA.a);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("group_face_to_face_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.face2face.F2fMobViewModel", "com.ss.android.ugc.aweme.face2face.F2fMobViewModel", "mobGroupCreateCellShow", "()V", "0");
        }
        if (zIsEmpty && !SimpleLocationHelper.Companion.isLocationEnabled()) {
            z = true;
        } else {
            z = false;
        }
        C1361140lPp c1361140lPp = (C1361140lPp) f2fNearbyObjectAdapter.B.getValue();
        if (c1361140lPp != null) {
            c1361140lPp.c = z;
        }
        if (z) {
            C1361530lQS c1361530lQS2 = new C1361530lQS();
            c1361530lQS2.LIZLLL(-10);
            arrayList2.add(c1361530lQS2);
        } else if (zIsEmpty) {
            C1361530lQS c1361530lQS3 = new C1361530lQS();
            c1361530lQS3.LIZLLL(-1);
            arrayList2.add(c1361530lQS3);
        }
        arrayList.addAll(0, arrayList2);
        if (!arrayList.isEmpty()) {
            int size2 = f2fNearbyObjectAdapter.y.size();
            if (arrayList.size() > size2) {
                int size3 = arrayList.size() - size2;
                f2fNearbyObjectAdapter.y.addAll(arrayList.subList(size2, arrayList.size()));
                f2fNearbyObjectAdapter.notifyItemRangeInserted(f2fNearbyObjectAdapter.LLLLZLL(), size3);
                f2fNearbyObjectAdapter.notifyItemRangeChanged(f2fNearbyObjectAdapter.LLLLZLL(), f2fNearbyObjectAdapter.y.size());
            } else if (arrayList.size() < f2fNearbyObjectAdapter.y.size() && 1 <= (size = f2fNearbyObjectAdapter.y.size() - arrayList.size())) {
                while (true) {
                    CollectionsKt__MutableCollectionsKt.removeLast(f2fNearbyObjectAdapter.y);
                    f2fNearbyObjectAdapter.notifyItemRemoved(f2fNearbyObjectAdapter.LLLLZLL() + f2fNearbyObjectAdapter.y.size());
                    f2fNearbyObjectAdapter.notifyItemRangeChanged(f2fNearbyObjectAdapter.LLLLZLL(), f2fNearbyObjectAdapter.y.size());
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            f2fNearbyObjectAdapter.y = arrayList;
        }
        f2fNearbyObjectAdapter.notifyItemRangeChanged(f2fNearbyObjectAdapter.LLLLZLL(), f2fNearbyObjectAdapter.y.size());
        this.d.e = this.c.E;
    }

    public C1361520lQR(FragmentActivity fragmentActivity, Fragment fragment, RecyclerView recyclerView, C679370Qe4 view) {
        this.a = fragmentActivity;
        this.b = fragment;
        this.f = view;
        C690330Qvk.Yk1(fragmentActivity);
        MediatorLiveData<Integer> mediatorLiveData = ((C1361610lQa) ViewModelProviders.of(fragmentActivity).get(C1361610lQa.class)).a;
        if (mediatorLiveData.getValue() != null) {
            mediatorLiveData.getValue().intValue();
        }
        fragmentActivity.getLifecycle().addObserver(this);
        final Context context = recyclerView.getContext();
        recyclerView.setLayoutManager(new F2GridLayoutManager(context) { // from class: X.0lQU
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean supportsPredictiveItemAnimations() {
                return false;
            }
        });
        this.e = recyclerView.getContext();
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setSupportsChangeAnimations(false);
        recyclerView.setItemAnimator(defaultItemAnimator);
        F2fNearbyObjectAdapter f2fNearbyObjectAdapter = new F2fNearbyObjectAdapter(this.e);
        this.c = f2fNearbyObjectAdapter;
        Intrinsics.checkNotNullParameter(view, "view");
        f2fNearbyObjectAdapter.G = view;
        f2fNearbyObjectAdapter.notifyItemInserted(0);
        recyclerView.setAdapter(this.c);
        C0X1K c0x1k = new C0X1K((int) UIUtils.dip2Px(this.e, 1.0f));
        this.d = c0x1k;
        c0x1k.b = (int) UIUtils.dip2Px(this.e, 16.0f);
        recyclerView.addItemDecoration(this.d);
        LIZIZ(null);
        C690330Qvk.Yk1(fragmentActivity).a.observe(fragmentActivity, new AObjectS154S0100000_16(this, 46));
        if (C156700c6.LIZ) {
            F2fNearbyObjectAdapter f2fNearbyObjectAdapter2 = this.c;
            if (f2fNearbyObjectAdapter2 != null) {
                f2fNearbyObjectAdapter2.showLoadMoreLoading();
            }
            C848003Cx c848003Cx = (C848003Cx) new ViewModelProvider(fragmentActivity).get(C848003Cx.class);
            c848003Cx.Yk1();
            c848003Cx.a.observe(fragmentActivity, new AObserverS242S0100000_12(this, 10));
            return;
        }
        F2fNearbyObjectAdapter f2fNearbyObjectAdapter3 = this.c;
        if (f2fNearbyObjectAdapter3 == null) {
            return;
        }
        f2fNearbyObjectAdapter3.setShowFooter(false);
    }
}
