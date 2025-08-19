package X;

import Y.ACListenerS1S0201000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.05PM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PM extends RecyclerView.Adapter<C05PL> {
    public final FragmentActivity a;
    public final ArrayList<ImageUrlStruct> b;
    public final PublishSubject<Integer> c;
    public final PublishSubject d;
    public final CircleOptions e;
    public final MutableStateFlow<Integer> f;
    public final MutableStateFlow g;
    public final List<Integer> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final boolean LLLLJI(int i) {
        return ((ArrayList) this.h).contains(Integer.valueOf(i));
    }

    public final void LLLLL(int i) {
        if (LLLLJI(i)) {
            ((ArrayList) this.h).remove(Integer.valueOf(i));
        } else {
            ((ArrayList) this.h).add(Integer.valueOf(i));
            this.f.setValue(Integer.valueOf(i));
        }
        this.c.onNext(Integer.valueOf(((ArrayList) this.h).size()));
    }

    public final void LLLLIL(List<Integer> list, boolean z) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            notifyItemChanged(it.next().intValue(), Boolean.valueOf(z));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.getLayoutInflater(), R.layout.__res_0x7f0d3634, parent, false);
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dj__res_0x7f0a1b6c)).setButtonDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f085d31));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C05PL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public C05PM(FragmentActivity activity, List<ImageUrlStruct> imageUrls) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        this.a = activity;
        this.b = new ArrayList<>(imageUrls);
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        this.d = publishSubjectCreate;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UIUtils.dip2Px(activity, 4.0f));
        this.e = builder.build();
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.f = MutableStateFlow;
        this.g = MutableStateFlow;
        this.h = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C2226908hE c2226908hE;
        C05PL holder = (C05PL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.b.setChecked(LLLLJI(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS1S0201000_2(i, this, holder, 51));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0201000_2(i, this, holder, 52));
        ImageUrlStruct imageUrlStruct = this.b.get(i);
        if (!Intrinsics.areEqual(holder.a.getTag(), imageUrlStruct)) {
            holder.a.setTag(imageUrlStruct);
            if (imageUrlStruct != null) {
                c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
            } else {
                c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.callerId("MultiImage");
            lightenImageRequestBuilderLoad.into(holder.a);
            lightenImageRequestBuilderLoad.circle(this.e);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.05PN
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }
            });
        }
        if (i == getItemCount() - 1) {
            View view = holder.itemView;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (marginLayoutParams != null) {
                    marginLayoutParams.rightMargin = UnitUtils.dp2px(16.0d);
                }
            } else {
                marginLayoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        Boolean bool;
        C05PL holder = (C05PL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.onBindViewHolder(holder, i, payloads);
            return;
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) payloads);
        if (!(objFirstOrNull instanceof Boolean) || (bool = (Boolean) objFirstOrNull) == null) {
            return;
        }
        holder.b.setChecked(bool.booleanValue());
    }
}
