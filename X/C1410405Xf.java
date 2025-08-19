package X;

import Y.ACListenerS7S0101000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1410405Xf extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final /* synthetic */ int f = 0;
    public final InterfaceC1410305Xe a;
    public final int b;
    public final List<String> c;
    public boolean d;
    public boolean e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b != 1) {
            return 0;
        }
        if (i == 0) {
            return 1001;
        }
        if (i != ((ArrayList) this.c).size() - 1) {
            return 0;
        }
        return 1002;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.05Xh
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) != 1001 && this.LIZ.getItemViewType(i) != 1002) {
                        return 1;
                    }
                    return ((GridLayoutManager) layoutManager).getSpanCount();
                }
            });
        }
    }

    public C1410405Xf(InterfaceC1410305Xe listener, int i) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = i;
        this.c = new ArrayList();
    }

    public final void LLLLIL(List<String> list, boolean z) {
        if (!list.isEmpty()) {
            ((ArrayList) this.c).clear();
            if (this.b == 1) {
                ((ArrayList) this.c).add("");
                ((ArrayList) this.c).addAll(list);
                ((ArrayList) this.c).add("");
            } else {
                ((ArrayList) this.c).addAll(list);
            }
            this.d = z;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof C1410705Xi) && (holder instanceof C1410505Xg)) {
            if (this.a != null && (view = holder.itemView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS7S0101000_2(i, this, 56));
            }
            ((C1410505Xg) holder).a.setText((CharSequence) ((ArrayList) this.c).get(i));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.b == 1) {
            if (i != 1001) {
                if (i != 1002) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd3, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C1410505Xg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                final LinearLayout linearLayout = new LinearLayout(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, 10));
                return new RecyclerView.ViewHolder(linearLayout) { // from class: X.05Xi
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(linearLayout);
                        Intrinsics.checkNotNullParameter(linearLayout, "view");
                    }
                };
            }
            final LinearLayout linearLayout2 = new LinearLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, new ViewGroup.LayoutParams(-1, 50));
            return new RecyclerView.ViewHolder(linearLayout2) { // from class: X.05Xi
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout2);
                    Intrinsics.checkNotNullParameter(linearLayout2, "view");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1dd4, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1410505Xg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
