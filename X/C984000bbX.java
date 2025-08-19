package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.model.ElementGuideBubbleStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.ActionConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.EntranceStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.PanelItemStruct;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.model.TopToolsEntranceStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984000bbX extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public NearbyPageType a;
    public final MutableLiveData<TopToolsEntranceStruct> b;
    public final MutableLiveData c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Pair<ElementGuideBubbleStruct, Boolean>> e;
    public final MutableLiveData<ElementGuideBubbleStruct> f;

    public final boolean Yk1() {
        Boolean boolValueOf;
        TopToolsEntranceStruct value = this.b.getValue();
        if (value != null) {
            boolValueOf = Boolean.valueOf(value.getFromSetting());
        } else {
            boolValueOf = null;
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    public C984000bbX() {
        MutableLiveData<TopToolsEntranceStruct> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        this.d = new MutableLiveData<>(-1);
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(String str) {
        TopToolsEntranceStruct topToolsEntranceStruct;
        List<EntranceStruct> itemList;
        List<PanelItemStruct> detailList;
        Object next;
        if (str != null && (topToolsEntranceStruct = (TopToolsEntranceStruct) this.c.getValue()) != null && (itemList = topToolsEntranceStruct.getItemList()) != null) {
            Iterator<T> it = itemList.iterator();
            while (it.hasNext()) {
                ActionConfig action = ((EntranceStruct) it.next()).getAction();
                if (action != null && (detailList = action.getDetailList()) != null) {
                    Iterator<T> it2 = detailList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(str, ((PanelItemStruct) next).getShowName())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    PanelItemStruct panelItemStruct = (PanelItemStruct) next;
                    if (panelItemStruct != null) {
                        panelItemStruct.setHasUndertaken(true);
                    }
                }
            }
        }
    }
}
