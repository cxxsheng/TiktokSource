package com.bytedance.android.live.broadcast.toolbar.item;

import X.C0B9P;
import X.C0B9R;
import X.C1634230sWI;
import X.InterfaceC1162204Zt;
import X.InterfaceC912590ZkM;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class PreviewWindMillToolbarItem extends PreviewSimpleToolbarItem {
    public final Lazy L;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIJJLI() {
        return LJJIIJZLJL();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIL() {
        return LJJIIJZLJL();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJI() {
        super.LJIJI();
        LJIIJ("已添加", false);
        LJJIIZ(true);
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJIJJ() {
        super.LJIJJ();
        LJIIIZ();
        LJJIIZ(false);
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final void LIZLLL() throws JSONException {
        C0B9P c0b9p = (C0B9P) this.L.getValue();
        if (c0b9p != null) {
            c0b9p.al1(this.h.q);
        }
    }

    public final Map<String, String> LJJIIJZLJL() {
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Pair[] pairArr = new Pair[1];
        C0B9P c0b9p = (C0B9P) this.L.getValue();
        if (c0b9p != null && (interfaceC1162204ZtBl1 = c0b9p.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("have_card", str);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    public static void LJJIIZ(boolean z) {
        InterfaceC912590ZkM featureManager;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
            featureManager.LJIILL("clue_tool_selected", Boolean.valueOf(z), FeatureType.DYNAMIC);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewWindMillToolbarItem(RoomCreateInfo.ConfigItem config, WidgetManager widgetManager, PreviewWidgetContext dataContext) throws JSONException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(7));
        this.L = lazy;
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C0B9R.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(widgetManager))).LIZ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 35), 14));
        C0B9P c0b9p = (C0B9P) lazy.getValue();
        if (c0b9p != null && (interfaceC1162204ZtBl1 = c0b9p.bl1()) != null && (observableOnValueChanged = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 34), 14))) != null) {
            LIZJ(disposableSubscribe);
        }
        C0B9P c0b9p2 = (C0B9P) lazy.getValue();
        if (c0b9p2 != null) {
            c0b9p2.al1(config.q);
        }
    }
}
