package X;

import Y.ACListenerS9S0101000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lOy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360610lOy extends RecyclerView.Adapter<C1360620lOz> {
    public final Function1<Effect, Unit> a;
    public final List<C1355100lG5> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1360610lOy(Function1<? super Effect, Unit> onItemClick) {
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        this.a = onItemClick;
        this.b = CollectionsKt__CollectionsKt.mutableListOf(new C1355100lG5(2, true));
    }

    public final void LLLLJI(Effect effect) {
        int i;
        String effectId;
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Integer num = null;
        if (Intrinsics.areEqual(effect.getEffectId(), "default")) {
            Iterator<C1355100lG5> it = this.b.iterator();
            i = 0;
            while (it.hasNext()) {
                Effect effect2 = it.next().LIZIZ;
                if (effect2 == null || !C8356038d.LIZ(effect2)) {
                    i++;
                }
            }
            return;
        }
        Iterator<C1355100lG5> it2 = this.b.iterator();
        i = 0;
        while (it2.hasNext()) {
            Effect effect3 = it2.next().LIZIZ;
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
            if (!Intrinsics.areEqual(effectId, effect.getEffectId())) {
                i++;
            }
        }
        return;
        if (i >= 0) {
            int i2 = 0;
            for (Object obj : this.b) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1355100lG5 c1355100lG5 = (C1355100lG5) obj;
                if (i2 == i) {
                    z = true;
                } else {
                    z = false;
                }
                c1355100lG5.LIZ = z;
                i2 = i3;
            }
            int i4 = this.c;
            this.c = i;
            Integer numValueOf = Integer.valueOf(i4);
            if (numValueOf.intValue() >= 0) {
                num = numValueOf;
            }
            if (num != null) {
                notifyItemChanged(num.intValue(), "selection_changed");
            }
            notifyItemChanged(i, "selection_changed");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d44ac, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1360620lOz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C1360620lOz holder, int i) {
        String str;
        String name;
        String name2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        UrlModel icon_url;
        List<String> url_list;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1355100lG5 data = this.b.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Effect effect = data.LIZIZ;
        if (effect != null && (icon_url = effect.getIcon_url()) != null && (url_list = icon_url.getUrl_list()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) url_list);
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            AVFrescoHelper.bindImage(holder.a, str);
        } else {
            AVFrescoHelper.bindDrawableResource(holder.a, R.drawable.__res_0x7f0805aa);
        }
        SimpleDraweeView simpleDraweeView = holder.a;
        StringBuilder sb = StringBuilderCache.get();
        Effect effect2 = data.LIZIZ;
        if (effect2 != null) {
            name = effect2.getName();
        } else {
            name = null;
        }
        sb.append(name);
        sb.append(holder.itemView.getContext().getString(R.string.__res_0x7f110e92));
        simpleDraweeView.setContentDescription(StringBuilderCache.release(sb));
        TextView textView = holder.b;
        Effect effect3 = data.LIZIZ;
        if (effect3 != null) {
            name2 = effect3.getName();
        } else {
            name2 = null;
        }
        textView.setText(name2);
        if (holder.getAdapterPosition() != holder.d.b.size() - 1) {
            ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd((int) C556170Lkq.LIZIZ(4));
            }
        }
        if (data.LIZ) {
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(holder.itemView.getContext(), R.color.white));
            holder.b.setTypeface(null, 1);
            holder.b.setFocusable(true);
            holder.b.setFocusableInTouchMode(true);
            holder.b.requestFocus();
            holder.c.setVisibility(0);
        } else {
            holder.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A6FFFFFF"));
            holder.b.setTypeface(null, 0);
            holder.b.setFocusable(false);
            holder.b.setFocusableInTouchMode(false);
            holder.c.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS9S0101000_4(i, this, 9));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1360620lOz holder = (C1360620lOz) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        onBindViewHolder(holder, i);
    }
}
