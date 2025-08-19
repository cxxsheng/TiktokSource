package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.162L, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C162L extends RecyclerView.Adapter<C162R<?>> {
    public static final /* synthetic */ int h = 0;
    public final LifecycleOwner a;
    public final PoiViewModel b;
    public final List<Object> c;
    public final C162S<PoiItem> d;
    public String e;
    public String f;
    public boolean g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C162R holder = (C162R) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        C162R holder = (C162R) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.detachView();
        super.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = ((ArrayList) this.c).get(i);
        if (obj instanceof PoiItem) {
            return 1;
        }
        if (obj instanceof C162Z) {
            return 2;
        }
        return super.getItemViewType(i);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.162J, X.162S, X.162S<com.bytedance.ug.sdk.poi.model.PoiItem>] */
    public C162L(LifecycleOwner lifecycleOwner, PoiViewModel poiViewModel) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(poiViewModel, "poiViewModel");
        this.a = lifecycleOwner;
        this.b = poiViewModel;
        this.c = new ArrayList();
        ?? r1 = new C162J<T>() { // from class: X.162S
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
            }
        };
        r1.e = new C162T<PoiItem>() { // from class: X.162I
            @Override // X.C162T
            public final void LIZ(C162P<PoiItem> data) {
                IMPoiStruct iMPoiStruct;
                long jLJ;
                String str;
                Intrinsics.checkNotNullParameter(data, "data");
                IMPoiStruct[] iMPoiStructArr = this.LIZ.b.k;
                if (iMPoiStructArr != null) {
                    int length = iMPoiStructArr.length;
                    for (int i = 0; i < length; i++) {
                        iMPoiStruct = iMPoiStructArr[i];
                        if (Intrinsics.areEqual(iMPoiStruct.getPoiId(), data.LIZ.a)) {
                            break;
                        }
                    }
                    iMPoiStruct = null;
                } else {
                    iMPoiStruct = null;
                }
                C162L c162l = this.LIZ;
                String str2 = c162l.f;
                boolean z = c162l.g;
                int i2 = data.LIZJ;
                String str3 = data.LIZ.a;
                if (str2 != null) {
                    if (z) {
                        jLJ = -1;
                    } else {
                        jLJ = C1754620veT.LJ(str2);
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("conversation_id", str2);
                    if (z) {
                        str = "group";
                    } else {
                        str = "private";
                    }
                    eventMapBuilderNewBuilder.appendParam("chat_type", str);
                    if (str3 == null) {
                        str3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", str3);
                    eventMapBuilderNewBuilder.appendParam("search_result_order", i2);
                    if (jLJ > 0) {
                        eventMapBuilderNewBuilder.appendParam("to_user_id", jLJ);
                    }
                    if (iMPoiStruct != null) {
                        eventMapBuilderNewBuilder.appendParam("poi_device_distance", iMPoiStruct.getDistanceMeter());
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("location_search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiListAdapter", "com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiListAdapter", "logChatLocationSearchResultShow", "(Ljava/lang/String;ZILjava/lang/String;Lcom/ss/android/ugc/aweme/im/sdk/chat/location/impoi/IMPoiStruct;)V", "0");
                }
            }
        };
        this.d = r1;
    }

    public final void LLLLIL(String str, List list) {
        this.e = str;
        if (list == null) {
            list = new ArrayList();
        }
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(list);
        if (!list.isEmpty()) {
            Integer value = this.b.f.getValue();
            if (value != null) {
                value.intValue();
            }
            ((ArrayList) this.c).add(new Object() { // from class: X.162Z
            });
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b84, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C162M(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b85, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C162N(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0124  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r14, int r15) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C162L.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
