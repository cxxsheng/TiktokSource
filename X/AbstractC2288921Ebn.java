package X;

import X.AbstractC2288941Ebp;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import com.lynx.tasm.behavior.ui.list.ListViewHolder;
import com.lynx.tasm.behavior.ui.list.UIList;
import com.lynx.tasm.behavior.ui.list.UIListAdapter;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2288921Ebn<T extends AbstractC2288941Ebp> extends UIListAdapter {
    public final T a;

    public void LLLLIL(ListViewHolder listViewHolder) {
    }

    public final void LLLLJI(JavaOnlyMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ReadableArray array = map.getArray("itemkeys");
        if (array instanceof JavaOnlyArray) {
            T t2 = this.a;
            JavaOnlyArray javaOnlyArray = (JavaOnlyArray) array;
            t2.getClass();
            Intrinsics.checkNotNullParameter(javaOnlyArray, "<set-?>");
            t2.LIZIZ = javaOnlyArray;
            return;
        }
        SearchTool.LIZJ("itemKeys cast error");
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((ListViewHolder) viewHolder, i);
    }

    @Override // com.lynx.tasm.behavior.ui.list.UIListAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(viewGroup, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2288921Ebn(UIList list, AppearEventCourier eventManager, T data) {
        super(list, eventManager);
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
