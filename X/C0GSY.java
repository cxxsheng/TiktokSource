package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0GSY, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSY extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final float h;
    public final Function0<Unit> a;
    public final Function1<AICreationLoraImageCheckResult, Unit> b;
    public final List<C0GSZ> c;
    public final int d;
    public final int e;
    public int f;
    public int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.f == 0) {
            return ((ArrayList) this.c).size() + 1;
        }
        return ((ArrayList) this.c).size();
    }

    static {
        float f;
        DisplayMetrics displayMetrics;
        if (AICreationCreateProcessOpt.LIZ()) {
            f = 8;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 12;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        h = TypedValue.applyDimension(1, f, displayMetrics);
    }

    public final List<Pair<String, AICreationLoraImageCheckResult>> LLLLIL() {
        List<C0GSZ> list = this.c;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C0GSZ c0gsz : list) {
            arrayList.add(new Pair(c0gsz.LIZJ, c0gsz.LIZ));
        }
        return arrayList;
    }

    public final void LLLLJI(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = this.d;
            marginLayoutParams.height = this.e;
            marginLayoutParams2 = marginLayoutParams;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.f == 0 && i == ((ArrayList) this.c).size()) {
            return -1;
        }
        return ((C0GSZ) ((ArrayList) this.c).get(i)).LIZLLL;
    }

    public final void LLLLL(List<Pair<String, AICreationLoraImageCheckResult>> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.f = 0;
        this.g = 0;
        if (((ArrayList) newList).isEmpty()) {
            ((ArrayList) this.c).clear();
            notifyDataSetChanged();
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newList, 10));
        for (Pair<String, AICreationLoraImageCheckResult> pair : newList) {
            AICreationLoraImageCheckResult second = pair.getSecond();
            int i = this.g;
            this.g = i + 1;
            arrayList.add(new C0GSZ(second, i, pair.getFirst(), 0));
        }
        List list = CollectionsKt___CollectionsKt.toList(this.c);
        ((ArrayList) this.c).clear();
        ((ArrayList) this.c).addAll(arrayList);
        DiffUtil.calculateDiff(new C419990GSc(list, arrayList), false).dispatchUpdatesTo(this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C419980GSb) {
            C0GSZ c0gsz = (C0GSZ) ((ArrayList) this.c).get(i);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C1898770zOy.LIZ(c0gsz.LIZ.d, true));
            C419980GSb c419980GSb = (C419980GSb) holder;
            lightenImageRequestBuilderLoad.into(c419980GSb.a);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(h);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.display();
            View view = c419980GSb.b;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, this, c0gsz, 144));
            return;
        }
        if (holder instanceof C419970GSa) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C1898770zOy.LIZ(((C0GSZ) ((ArrayList) this.c).get(i)).LIZ.d, true));
            C419970GSa c419970GSa = (C419970GSa) holder;
            lightenImageRequestBuilderLoad2.into(c419970GSa.a);
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            builderNewBuilder2.cornersRadius(h);
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
            lightenImageRequestBuilderLoad2.display();
            c419970GSa.b.setText(((C0GSZ) ((ArrayList) this.c).get(i)).LIZ.b);
            return;
        }
        if (!(holder instanceof C420000GSd)) {
            return;
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(itemView, this, 979));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (AICreationCreateProcessOpt.LIZ()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9b, parent, false);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9a, parent, false);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                LLLLJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0GSd
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                    }
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9c, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            LLLLJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C419970GSa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        }
        if (AICreationCreateProcessOpt.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9e, parent, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d9d, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        LLLLJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C419980GSb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GSY(Context context, Function0<Unit> onAddClick, Function1<? super AICreationLoraImageCheckResult, Unit> onItemRemoved) {
        int iLJIIIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onAddClick, "onAddClick");
        Intrinsics.checkNotNullParameter(onItemRemoved, "onItemRemoved");
        this.a = onAddClick;
        this.b = onItemRemoved;
        this.c = new ArrayList();
        if (AICreationCreateProcessOpt.LIZ()) {
            iLJIIIZ = ((C706770RhA.LJIIIZ(context) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 3)) / 4;
        } else {
            iLJIIIZ = ((C706770RhA.LJIIIZ(context) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * 2)) / 3;
        }
        this.d = iLJIIIZ;
        this.e = iLJIIIZ;
    }
}
