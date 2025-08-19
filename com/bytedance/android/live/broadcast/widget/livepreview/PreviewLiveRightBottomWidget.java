package com.bytedance.android.live.broadcast.widget.livepreview;

import X.C1300804wF;
import X.C1301004wH;
import X.C1423170n1s;
import X.C1442200nWZ;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.dialog.PreviewToolbarButton;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS129S1100000_3;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreviewLiveRightBottomWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public C1300804wF q;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveMoreWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, r[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewLiveRightBottomWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        RecyclerView recyclerView;
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNm1;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        super.onCreate();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup instanceof RecyclerView) {
            recyclerView = (RecyclerView) viewGroup;
        } else {
            recyclerView = null;
        }
        ArrayList arrayList = new ArrayList();
        StartLiveViewModel startLiveViewModelZh = zh();
        if (startLiveViewModelZh != null && (interfaceC1162204ZtVl1 = startLiveViewModelZh.vl1()) != null) {
            DataContextExtensionKt.LIZ(interfaceC1162204ZtVl1, new ALambdaS503S0200000_30((List) arrayList, (List<C1442200nWZ>) this, (PreviewLiveRightBottomWidget) 51));
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1423170n1s c1423170n1s = C1423170n1s.LIZ;
        objectRef.element = c1423170n1s.getValue().LIZLLL();
        Boolean boolLIZJ = c1423170n1s.getValue().LIZJ();
        if (boolLIZJ != null) {
            zBooleanValue = boolLIZJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String strLJI = c1423170n1s.getValue().LJI();
        String strLIZIZ = c1423170n1s.getValue().LIZIZ();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.KTV, null, null, false, 6));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.GIFT_VOTE, null, null, false, 6));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.LOTTERY, null, new ALambdaS476S0200000_3(this, (PreviewLiveRightBottomWidget) objectRef, (Ref.ObjectRef<String>) 4), zBooleanValue, 2));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.WISH, null, null, false, 6));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.FANS_ENVELOPE, null, new ALambdaS129S1100000_3(this, strLJI, 1), false, 10));
        arrayList2.add(new C1442200nWZ(PreviewToolbarButton.GIFT_MENU, null, new ALambdaS129S1100000_3(this, strLIZIZ, 2), false, 10));
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aca2);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ac9b);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11ac9a);
        Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f11aca8);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1301004wH(R.drawable.__res_0x7f087028, strLJJIII, true), new C1301004wH(R.drawable.__res_0x7f087022, strLJJIII2, true), new C1301004wH(R.drawable.__res_0x7f08701e, strLJJIII3, false), new C1301004wH(R.drawable.__res_0x7f087030, strLJJIII4, false));
        StartLiveViewModel startLiveViewModelZh2 = zh();
        if (startLiveViewModelZh2 != null && (interfaceC1162204ZtNm1 = startLiveViewModelZh2.nm1()) != null) {
            DataContextExtensionKt.LIZ(interfaceC1162204ZtNm1, new ALambdaS503S0200000_30(this, (PreviewLiveRightBottomWidget) listMutableListOf, (List<C1301004wH>) 52));
        }
        C1300804wF c1300804wF = new C1300804wF(listMutableListOf, new ALambdaS226S0300000_3(this, (PreviewLiveRightBottomWidget) arrayList2, (List<C1442200nWZ>) arrayList, (List<C1442200nWZ>) 2));
        this.q = c1300804wF;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1300804wF);
        }
    }
}
