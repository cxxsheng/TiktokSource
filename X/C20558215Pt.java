package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20558215Pt extends RecyclerView.Adapter<C0QTA> {
    public final C0QT7 a;
    public final Lazy b;
    public StatTagItem c;
    public boolean d;
    public RecyclerView e;
    public String f;
    public Function0<Boolean> g;

    public final List<StatTagItem> LLLLIL() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLIL().size();
    }

    public C20558215Pt(C20558115Ps onStatClickListener) {
        Intrinsics.checkNotNullParameter(onStatClickListener, "onStatClickListener");
        this.a = onStatClickListener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(16));
    }

    public final void LLLLJI(List<StatTagItem> itemList, StatTagItem checkedItem) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(checkedItem, "checkedItem");
        LLLLIL().clear();
        LLLLIL().addAll(itemList);
        this.c = checkedItem;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C0QTA.e;
        C0QT7 onIStatClickListener = this.a;
        Intrinsics.checkNotNullParameter(onIStatClickListener, "onIStatClickListener");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0QTA(companion.get(context).getView(R.layout.__res_0x7f0d0c8c, null, false), onIStatClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        int dp;
        final C0QTA holder = (C0QTA) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < LLLLIL().size()) {
            StatTagItem statItem = LLLLIL().get(i);
            StatTagItem statTagItem = this.c;
            holder.getClass();
            Intrinsics.checkNotNullParameter(statItem, "statItem");
            holder.b = statItem;
            holder.c = statTagItem;
            if (holder.getLayoutPosition() == 0) {
                dp = 0;
            } else {
                dp = ExtensionsKt.getDp(7);
            }
            View view = holder.itemView;
            view.setPadding(dp, view.getPaddingTop(), ExtensionsKt.getDp(7), view.getPaddingBottom());
            String name = statItem.getName();
            int length = name.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (Intrinsics.areEqual(String.valueOf(name.charAt(i2)), " ")) {
                    if (i2 != -1) {
                        SpannableString spannableString = new SpannableString(statItem.getName());
                        if (holder.h2()) {
                            TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(holder.itemView.getContext(), R.style.__res_0x7f1206bd);
                            TextAppearanceSpan textAppearanceSpan2 = new TextAppearanceSpan(holder.itemView.getContext(), R.style.__res_0x7f1206ba);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan, 0, i2, 33);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan2, i2, statItem.getName().length(), 33);
                        } else {
                            TextAppearanceSpan textAppearanceSpan3 = new TextAppearanceSpan(holder.itemView.getContext(), R.style.__res_0x7f1206be);
                            TextAppearanceSpan textAppearanceSpan4 = new TextAppearanceSpan(holder.itemView.getContext(), R.style.__res_0x7f1206bc);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan3, 0, i2, 33);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textAppearanceSpan4, i2, statItem.getName().length(), 33);
                        }
                        TextView textView = holder.d;
                        if (textView != null) {
                            textView.setText(spannableString, TextView.BufferType.SPANNABLE);
                        }
                    }
                } else {
                    i2++;
                }
            }
            TextView textView2 = holder.d;
            if (textView2 != null) {
                textView2.setTextSize(2, 14.0f);
            }
            TextView textView3 = holder.d;
            if (textView3 != null) {
                textView3.setTypeface(Typeface.create("sans-serif-medium", 0));
            }
            if (holder.h2()) {
                TextView textView4 = holder.d;
                if (textView4 != null) {
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView4.setTextColor(companion.getColor(context, R.color.__res_0x7f06199c));
                }
            } else {
                TextView textView5 = holder.d;
                if (textView5 != null) {
                    ResourceHelper.Companion companion2 = ResourceHelper.Companion;
                    Context context2 = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    textView5.setTextColor(companion2.getColor(context2, R.color.__res_0x7f06081f));
                }
            }
            TextView textView6 = holder.d;
            if (textView6 != null) {
                textView6.setText(statItem.getName());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS53S0100000_16(holder, 22));
        }
        if (!this.d) {
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: X.15Pu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    boolean zBooleanValue;
                    Boolean boolInvoke;
                    RecyclerView recyclerView = this.a.e;
                    RecyclerView.LayoutManager layoutManager = null;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    }
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int i3 = i;
                        C20558215Pt c20558215Pt = this.a;
                        C0QTA c0qta = holder;
                        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        if (iFindLastVisibleItemPosition == i3 && !c20558215Pt.d) {
                            C15UM c15um = C15UM.LIZ;
                            String str = c20558215Pt.f;
                            Function0<Boolean> function0 = c20558215Pt.g;
                            if (function0 != null && (boolInvoke = function0.invoke()) != null) {
                                zBooleanValue = boolInvoke.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            int size = c20558215Pt.LLLLIL().size();
                            c15um.getClass();
                            C15UM.LJI(c0qta.itemView.getContext(), zBooleanValue, iFindLastVisibleItemPosition + 1, size, str);
                            c20558215Pt.d = true;
                        }
                    }
                }
            });
        }
    }
}
