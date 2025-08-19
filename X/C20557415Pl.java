package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20557415Pl extends RecyclerView.Adapter<C0QT9> {
    public final C0QT7 a;
    public final Lazy b;
    public StatTagItem c;
    public RecyclerView d;
    public CommentViewModelV2 e;
    public final Lazy f;

    public final List<StatTagItem> LLLLIL() {
        return (List) this.b.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLIL().size();
    }

    public C20557415Pl(C20557515Pm onTagClickListener) {
        Intrinsics.checkNotNullParameter(onTagClickListener, "onTagClickListener");
        this.a = onTagClickListener;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(17));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(68));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        boolean z;
        String strLJJJJIZL;
        Map linkedHashMap;
        CommentParams commentParams;
        C15Q7 c15q7LJIL;
        Map<String, String> map;
        C0QT9 holder = (C0QT9) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        StatTagItem statTagItem = holder.b;
        if (statTagItem != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(statTagItem.getName());
            sb.append(statTagItem.getId());
            String strRelease = StringBuilderCache.release(sb);
            if (!((List) this.f.getValue()).contains(strRelease)) {
                CommentViewModelV2 commentViewModelV2 = this.e;
                if (commentViewModelV2 != null && (map = commentViewModelV2.q) != null && (!map.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zH2 = holder.h2();
                C15UM c15um = C15UM.LIZ;
                Context context = holder.itemView.getContext();
                int layoutPosition = 1 + holder.getLayoutPosition();
                CommentViewModelV2 commentViewModelV22 = this.e;
                if (commentViewModelV22 == null || (strLJJJJIZL = commentViewModelV22.LJJJJIZL()) == null) {
                    strLJJJJIZL = "";
                }
                CommentViewModelV2 commentViewModelV23 = this.e;
                if (commentViewModelV23 == null || (c15q7LJIL = commentViewModelV23.LJIL()) == null || (linkedHashMap = c15q7LJIL.LJII) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                c15um.getClass();
                C15UM.LJIL(context, statTagItem, layoutPosition, z, "comment_card", zH2, "2", strLJJJJIZL, linkedHashMap);
                C0D3C c0d3c = C0D3C.LIZ;
                CommentViewModelV2 commentViewModelV24 = this.e;
                if (commentViewModelV24 != null) {
                    commentParams = commentViewModelV24.u;
                } else {
                    commentParams = null;
                }
                c0d3c.getClass();
                C0D3C.LIZJ(commentParams);
                ((List) this.f.getValue()).add(strRelease);
            }
        }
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
        int i2 = C0QT9.e;
        C0QT7 onIStatClickListener = this.a;
        Intrinsics.checkNotNullParameter(onIStatClickListener, "onIStatClickListener");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C0QT9(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0c86, null, false), onIStatClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2;
        int iLIZIZ;
        int i3;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0QT9 holder = (C0QT9) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < LLLLIL().size()) {
            StatTagItem statItem = LLLLIL().get(i);
            StatTagItem statTagItem = this.c;
            int size = LLLLIL().size() - 1;
            holder.getClass();
            Intrinsics.checkNotNullParameter(statItem, "statItem");
            holder.b = statItem;
            holder.c = statTagItem;
            if (holder.getLayoutPosition() == 0) {
                i2 = 16;
            } else {
                i2 = 8;
            }
            int iLIZIZ2 = C357840Dtj.LIZIZ(i2);
            if (holder.getLayoutPosition() == size) {
                iLIZIZ = C357840Dtj.LIZIZ(16);
            } else {
                iLIZIZ = 0;
            }
            TextView tagTextTv = holder.d;
            Intrinsics.checkNotNullExpressionValue(tagTextTv, "tagTextTv");
            ViewGroup.LayoutParams layoutParams = tagTextTv.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart(iLIZIZ2);
                marginLayoutParams.setMarginEnd(iLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(tagTextTv, marginLayoutParams);
            }
            StatTagItem statTagItem2 = holder.b;
            if (statTagItem2 != null) {
                if (holder.h2()) {
                    holder.d.setText(statTagItem2.getName());
                    TextView textView = holder.d;
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = holder.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06199c));
                    holder.d.setBackgroundResource(R.drawable.__res_0x7f0818f5);
                } else if (!statTagItem2.isStat()) {
                    holder.d.setBackgroundResource(R.drawable.__res_0x7f0818f6);
                    String name = statItem.getName();
                    int length = name.length();
                    int i4 = 0;
                    while (true) {
                        if (i4 < length) {
                            if (Intrinsics.areEqual(String.valueOf(name.charAt(i4)), " ")) {
                                break;
                            } else {
                                i4++;
                            }
                        } else {
                            i4 = -1;
                            break;
                        }
                    }
                    SpannableString spannableString = new SpannableString(statTagItem2.getName());
                    if (statTagItem2.getSentiment() <= 0) {
                        i3 = R.style.__res_0x7f1206c3;
                    } else {
                        i3 = R.style.__res_0x7f1206c1;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(holder.d.getContext(), i3), 0, i4, 33);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new TextAppearanceSpan(holder.d.getContext(), R.style.__res_0x7f1206c2), i4, statTagItem2.getName().length(), 33);
                    holder.d.setText(spannableString, TextView.BufferType.SPANNABLE);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS53S0100000_16(holder, 169));
        }
    }
}
