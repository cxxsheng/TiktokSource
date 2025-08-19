package X;

import Y.ACListenerS1S0301000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.058V, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C058V extends RecyclerView.Adapter<C058U> {
    public final Context a;
    public final List<C058X> b;
    public int c;
    public int d;
    public int e;
    public int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C058V(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ed1, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C058U(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C058U holder = (C058U) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C058X functionItem = (C058X) ((ArrayList) this.b).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(functionItem, "functionItem");
        String str = functionItem.LIZIZ;
        final boolean z = false;
        if (str != null) {
            holder.a.setText(str);
            holder.a.setVisibility(0);
        } else {
            holder.a.setVisibility(8);
        }
        holder.a.setSelected(true);
        if (functionItem.LJI) {
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(4);
        }
        int i2 = functionItem.LIZLLL;
        if (i2 != 0) {
            holder.b.setImageResource(i2);
            holder.b.setVisibility(0);
        } else {
            holder.b.setVisibility(8);
        }
        if (functionItem.LJ == 3) {
            holder.a.setAlpha(0.4f);
            holder.a.setEnabled(false);
            holder.b.setAlpha(0.4f);
            holder.b.setEnabled(false);
        } else {
            holder.a.setAlpha(1.0f);
            holder.a.setEnabled(true);
            holder.b.setAlpha(1.0f);
            holder.b.setEnabled(true);
        }
        if (this.c != 0) {
            holder.itemView.getLayoutParams().width = this.c;
        }
        if (i == getItemCount() - 1) {
            holder.itemView.getLayoutParams().width = this.f;
            holder.itemView.setPadding(this.d, 0, this.e, 0);
        } else {
            holder.itemView.setPadding((int) DuxUnitExtensionKt.dp2px(4.0f), 0, (int) DuxUnitExtensionKt.dp2px(4.0f), 0);
        }
        final String str2 = functionItem.LIZJ;
        if (str2 == null) {
            str2 = functionItem.LIZIZ;
        }
        final Context context = this.a;
        int i3 = functionItem.LJ;
        if (i3 == 1 || i3 == 2) {
            z = true;
        }
        ViewCompat.setAccessibilityDelegate(holder.itemView, new AccessibilityDelegateCompat(context, str2, z) { // from class: X.059g
            public final Context a;
            public final boolean b;
            public final String c;

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                String str3 = this.c;
                if (str3 != null) {
                    info.setContentDescription(str3);
                }
                if (!this.b) {
                    Context context2 = this.a;
                    if (context2 == null || (string = context2.getString(R.string.__res_0x7f1124a5)) == null) {
                        string = "";
                    }
                    info.setHintText(string);
                }
            }

            {
                this.a = context;
                this.b = z;
                this.c = str2;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS1S0301000_2(i, this, functionItem, holder, 16));
    }
}
