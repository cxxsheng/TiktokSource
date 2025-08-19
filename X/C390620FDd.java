package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390620FDd extends RecyclerView.Adapter<C0FX0> {
    public final String a;
    public final int b;
    public final Function0<Unit> c;
    public final int d;
    public final FragmentManager e;
    public final boolean f;
    public final String g;
    public final ArrayList<InterfaceC397290FbA> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.h.get(i) instanceof C397280Fb9) {
            return 1;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IMMember iMMember;
        boolean z;
        C0FX0 holder = (C0FX0) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC397290FbA interfaceC397290FbA = this.h.get(i);
        if (interfaceC397290FbA instanceof IMMember) {
            iMMember = (IMMember) interfaceC397290FbA;
        } else {
            iMMember = null;
        }
        boolean z2 = true;
        if (this.h.size() - 1 == this.b) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.h.size() - 1) {
            z2 = false;
        }
        holder.h2(iMMember, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1908, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C395770FWy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a, this.c);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1908, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C395770FWy(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a, this.c);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1906, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C395780FWz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a);
    }

    public C390620FDd(String conversationId, int i, Function0<Unit> removeCallback, int i2, FragmentManager fragmentManager, boolean z, String str) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(removeCallback, "removeCallback");
        this.a = conversationId;
        this.b = i;
        this.c = removeCallback;
        this.d = i2;
        this.e = fragmentManager;
        this.f = z;
        this.g = str;
        this.h = new ArrayList<>();
    }
}
