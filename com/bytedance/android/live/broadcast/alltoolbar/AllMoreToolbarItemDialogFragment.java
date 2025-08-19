package com.bytedance.android.live.broadcast.alltoolbar;

import X.C06SL;
import X.C1441520nVT;
import X.C1449760nil;
import X.C1449800nip;
import X.C1449810niq;
import X.C1449850niu;
import X.C1449870niw;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C2359291HGy;
import X.InterfaceC1461790o2A;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class AllMoreToolbarItemDialogFragment extends LiveDialogFragment {
    public static final C1449800nip Companion = new Object() { // from class: X.0nip
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public LiveMode currentLiveMode;
    public final C1449870niw mAdapter;
    public final Map<C1449760nil, Integer> mToolItemVisibilityChangeCount;
    public final List<C1449760nil> mToolbarItemDataList;
    public final List<C1449760nil> mVisibleToolbarItemList;
    public boolean needVisibilityRefresh;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/alltoolbar/AllMoreToolbarItemDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AllMoreToolbarItemDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void dismissWithoutLog() {
        super.dismiss();
        RxBus.LIZJ().LIZ(new C1449810niq());
    }

    private final void logDismiss() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_close", getLogCommonParams(), new Object[0]);
    }

    private final void logShow() {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_open", getLogCommonParams(), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        RxBus.LIZJ().LIZ(new C1449810niq());
        logDismiss();
    }

    public AllMoreToolbarItemDialogFragment() {
        setNoTitleAndCancelOutside(true);
        this.mToolbarItemDataList = new ArrayList();
        this.mVisibleToolbarItemList = new ArrayList();
        this.mAdapter = new C1449870niw();
        this.mToolItemVisibilityChangeCount = new LinkedHashMap();
        this.currentLiveMode = LiveMode.VIDEO;
    }

    private final Map<String, String> getLogCommonParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", C1441520nVT.LIZLLL()), TuplesKt.to("event_page", "live_take_page"), TuplesKt.to("live_type", C1441520nVT.LJII(this.currentLiveMode)));
    }

    private final void initView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(C1621630sBy.LJI(), 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.0nim
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                this.LIZ.mVisibleToolbarItemList.get(i).getClass();
                int i2 = C1449860niv.LIZ;
                throw null;
            }
        });
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.aj2);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(this.mAdapter);
        }
    }

    public final void refreshAdapterVisibility() {
        if (this.needVisibilityRefresh) {
            for (Map.Entry<C1449760nil, Integer> entry : this.mToolItemVisibilityChangeCount.entrySet()) {
                int iIntValue = entry.getValue().intValue();
                if (iIntValue > 0) {
                    this.mVisibleToolbarItemList.add(entry.getKey());
                    CollectionsKt__MutableCollectionsJVMKt.sort(this.mVisibleToolbarItemList);
                    this.mAdapter.setData(this.mVisibleToolbarItemList);
                } else if (iIntValue < 0) {
                    this.mVisibleToolbarItemList.remove(entry.getKey());
                    CollectionsKt__MutableCollectionsJVMKt.sort(this.mVisibleToolbarItemList);
                    this.mAdapter.setData(this.mVisibleToolbarItemList);
                }
            }
            this.mToolItemVisibilityChangeCount.clear();
            this.needVisibilityRefresh = false;
        }
    }

    public final void setLiveMode(LiveMode liveMode) {
        this.currentLiveMode = liveMode;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b98);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nis
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, C1621630sBy.LIZJ(484.0f));
            window.setGravity(80);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void handleItemContainerGone(C1449760nil c1449760nil) {
        int iIntValue;
        if (!this.mToolbarItemDataList.contains(c1449760nil)) {
            return;
        }
        Integer num = this.mToolItemVisibilityChangeCount.get(c1449760nil);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.mToolItemVisibilityChangeCount.put(c1449760nil, Integer.valueOf(iIntValue - 1));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.aj2);
        if (view_$_findCachedViewById != null && !this.needVisibilityRefresh) {
            this.needVisibilityRefresh = true;
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nin
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.refreshAdapterVisibility();
                }
            });
        }
    }

    public final void handleItemContainerVisible(C1449760nil c1449760nil) {
        int iIntValue;
        if (!this.mToolbarItemDataList.contains(c1449760nil)) {
            return;
        }
        Integer num = this.mToolItemVisibilityChangeCount.get(c1449760nil);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        this.mToolItemVisibilityChangeCount.put(c1449760nil, Integer.valueOf(iIntValue + 1));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.aj2);
        if (view_$_findCachedViewById != null && !this.needVisibilityRefresh) {
            this.needVisibilityRefresh = true;
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nio
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.refreshAdapterVisibility();
                }
            });
        }
    }

    public final void setToolbarItemDataList(List<C1449760nil> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.mToolbarItemDataList.clear();
        this.mVisibleToolbarItemList.clear();
        this.mToolbarItemDataList.addAll(list);
        Iterator<T> it = this.mToolbarItemDataList.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        List<C1449760nil> list2 = this.mVisibleToolbarItemList;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list.iterator();
        if (!it2.hasNext()) {
            list2.addAll(arrayList);
            this.mAdapter.setData(this.mVisibleToolbarItemList);
        } else {
            it2.next().getClass();
            int i = C1449850niu.LIZ;
            throw null;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        logShow();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C06SL.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 17), 18));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3e09, viewGroup, false);
    }
}
