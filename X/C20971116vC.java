package X;

import Y.AObjectS180S0100000_43;
import Y.AObjectS94S0200000_43;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revlink.impl.multianchor.dynamic.FormatType;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20971116vC extends LiveWidget {
    public final InterfaceC20944616qv a;
    public boolean b;
    public C17MI c;
    public final MutableLiveData<List<IAnchorLinkUser>> d;
    public final C20868216eb e;
    public final CompositeDisposable f;
    public final HashMap<String, LiveData<?>> g;
    public final Map<String, LiveData<Pair<String, JSONObject>>> h;
    public final AObjectS180S0100000_43 i;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C17MI c17mi = this.c;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.f.dispose();
        InterfaceC20944616qv interfaceC20944616qv = this.a;
        if (interfaceC20944616qv != null) {
            interfaceC20944616qv.LJII(this.e);
        }
        for (String str : this.g.keySet()) {
            Intrinsics.checkNotNullExpressionValue(str, "next(...)");
            LiveData liveData = (LiveData) ((LinkedHashMap) this.h).get(str);
            if (liveData != null) {
                liveData.removeObserver(this.i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014a  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20971116vC.onCreate():void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.16eb] */
    public C20971116vC(AnchorLinkUserCenterV2 anchorLinkUserCenterV2) {
        this.a = anchorLinkUserCenterV2;
        MutableLiveData<List<IAnchorLinkUser>> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        this.e = new C20868316ec() { // from class: X.16eb
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
                this.a.d.setValue(list);
            }
        };
        this.f = new CompositeDisposable();
        HashMap<String, LiveData<?>> map = new HashMap<>();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(mutableLiveData, new AObjectS94S0200000_43((Object) null, (MediatorLiveData<Integer>) mediatorLiveData, (InterfaceC20901816k1) 9));
        map.put("link_anchor_list_v2", mediatorLiveData);
        this.g = map;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), C20972216vN.LIZIZ((LiveData) entry.getValue(), (String) entry.getKey(), FormatType.NEW));
        }
        this.h = linkedHashMap;
        this.i = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 156);
    }
}
