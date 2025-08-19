package X;

import Y.ACListenerS7S0201000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0LcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550920LcN extends RecyclerView.Adapter<C0LZL> {
    public final Activity a;
    public final C0LZK b;
    public final String c;
    public final ArrayList<ImageUrlStruct> d;
    public final PublishSubject<Integer> e;
    public final PublishSubject f;
    public final CircleOptions g;
    public final MutableStateFlow<Integer> h;
    public final MutableStateFlow i;
    public final List<Integer> j;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    public final List<ImageUrlStruct> LLLLJI() {
        List<Integer> list = this.j;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.get(it.next().intValue()));
        }
        return arrayList;
    }

    public final boolean LLLLIL(int i) {
        return ((ArrayList) this.j).contains(Integer.valueOf(i));
    }

    public final void LLLLL(int i) {
        if (LLLLIL(i)) {
            ((ArrayList) this.j).remove(Integer.valueOf(i));
        } else {
            ((ArrayList) this.j).add(Integer.valueOf(i));
            this.h.setValue(Integer.valueOf(i));
        }
        this.e.onNext(Integer.valueOf(((ArrayList) this.j).size()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.getLayoutInflater(), R.layout.__res_0x7f0d2639, parent, false);
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rm__res_0x7f0a74ac)).setButtonDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f085a25));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0LZL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String string;
        C2226908hE c2226908hE;
        C0LZL holder = (C0LZL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.a.setChecked(LLLLIL(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0201000_13(this, holder, i, 2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0201000_13(this, holder, i, 3));
        View view = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        Context context = holder.itemView.getContext();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11813b);
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(i + 1);
        view.setContentDescription(StringBuilderCache.release(sb));
        ImageUrlStruct imageUrlStruct = this.d.get(i);
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm9).getTag(), imageUrlStruct)) {
            holder.b.setTag(imageUrlStruct);
            if (imageUrlStruct != null) {
                c2226908hE = new C2226908hE(imageUrlStruct.uri, imageUrlStruct.urlList);
            } else {
                c2226908hE = new C2226908hE("", CollectionsKt__CollectionsKt.emptyList());
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
            lightenImageRequestBuilderLoad.callerId("MultiImage");
            lightenImageRequestBuilderLoad.into(holder.b);
            lightenImageRequestBuilderLoad.circle(this.g);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0L5v
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    String message;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("load ");
                    sb2.append(uri);
                    sb2.append(", failed: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    StringBuilderCache.release(sb2);
                    if (th != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
        if (i == getItemCount() - 1) {
            View view2 = holder.itemView;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.rightMargin = UnitUtils.dp2px(16.0d);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(holder.c);
        if (this.d.get(i).clipType == 5) {
            float f = 20;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f2 = 3;
            layoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            LinearLayout linearLayout = holder.c;
            ImageView imageView = new ImageView(this.a);
            imageView.setImageResource(R.drawable.__res_0x7f0833a5);
            linearLayout.addView(imageView, layoutParams2);
        }
    }

    public C550920LcN(Activity activity, C0LZK eventManager, List<ImageUrlStruct> imageUrls, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(eventManager, "eventManager");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        this.a = activity;
        this.b = eventManager;
        this.c = str;
        this.d = new ArrayList<>(imageUrls);
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        this.f = publishSubjectCreate;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UIUtils.dip2Px(activity, 4.0f));
        this.g = builder.build();
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.h = MutableStateFlow;
        this.i = MutableStateFlow;
        this.j = new ArrayList();
    }
}
