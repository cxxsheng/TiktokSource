package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250951Cwk extends RecyclerView.Adapter<AbstractC2250891Cwe> {
    public final List<C2250971Cwm> a;
    public InvitePanelConfig b;
    public InterfaceC2250921Cwh c;
    public Function0<? extends Object> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C2250971Cwm> list = this.a;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    public C2250951Cwk(List<C2250971Cwm> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.addAll(dataList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C2250971Cwm c2250971Cwm;
        List<C2250971Cwm> list = this.a;
        if (list != null && (c2250971Cwm = (C2250971Cwm) ((ArrayList) list).get(i)) != null) {
            return c2250971Cwm.LIZIZ;
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC2250891Cwe holder = (AbstractC2250891Cwe) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLIL(holder, i, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r5, int r6) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 30
            r2 = 0
            if (r6 == r0) goto Lde
            r0 = 40
            if (r6 == r0) goto Lc3
            r0 = 50
            if (r6 == r0) goto La8
            r0 = 70
            if (r6 == r0) goto L7e
            r0 = 80
            if (r6 == r0) goto L64
            X.1Cwo r1 = new X.1Cwo
            android.widget.Space r2 = new android.widget.Space
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0)
            r1.<init>(r2)
        L28:
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r2 = r4.b
            r1.a = r2
            if (r2 == 0) goto L62
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r2.LJIIIIZZ
        L30:
            r1.e = r0
            if (r2 == 0) goto L5f
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r2.LJIIIIZZ
            if (r0 == 0) goto L5f
            long r2 = r0.getId()
        L3c:
            r1.d = r2
            com.ss.android.ugc.aweme.invite.model.InvitePanelConfig r0 = r1.a
            if (r0 == 0) goto L52
            java.util.HashMap r2 = r0.LIZIZ()
            if (r2 == 0) goto L52
            java.lang.String r0 = "enter_from"
            java.lang.Object r0 = r2.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L54
        L52:
            java.lang.String r0 = ""
        L54:
            r1.c = r0
            X.1Cwh r0 = r4.c
            r1.b = r0
            kotlin.jvm.functions.Function0<? extends java.lang.Object> r0 = r4.d
            r1.f = r0
            return r1
        L5f:
            r2 = -1
            goto L3c
        L62:
            r0 = 0
            goto L30
        L64:
            int r0 = X.C2250961Cwl.h
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131562622(0x7f0d107e, float:1.8750678E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
            X.1Cwl r1 = new X.1Cwl
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            goto L28
        L7e:
            int r0 = X.C19827612b9.g
            com.ss.android.ugc.aweme.service.IRelationService r0 = com.ss.android.ugc.aweme.service.RelationServiceImpl.createIRelationServicebyMonsterPlugin(r2)
            X.1Cwx r2 = r0.getFamiliarInviteService()
            if (r2 == 0) goto L99
            android.content.Context r1 = r5.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.view.View r2 = r2.LJIIL(r1, r5)
            if (r2 != 0) goto La2
        L99:
            android.view.View r2 = new android.view.View
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0)
        La2:
            X.12b9 r1 = new X.12b9
            r1.<init>(r2)
            goto L28
        La8:
            int r0 = X.C2247571CrI.g
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131562611(0x7f0d1073, float:1.8750656E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
            X.1CrI r1 = new X.1CrI
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            goto L28
        Lc3:
            int r0 = X.C2250981Cwn.g
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131562612(0x7f0d1074, float:1.8750658E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
            X.1Cwn r1 = new X.1Cwn
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            goto L28
        Lde:
            int r0 = X.C2250881Cwd.f4673m
            android.content.Context r0 = r5.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131562613(0x7f0d1075, float:1.875066E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r0, r5, r2)
            X.1Cwd r1 = new X.1Cwd
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.<init>(r0)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2250951Cwk.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    public final void LLLLIL(AbstractC2250891Cwe abstractC2250891Cwe, int i, List<Object> list) {
        C2250971Cwm c2250971Cwm = (C2250971Cwm) ((ArrayList) this.a).get(i);
        if (list != null && !list.isEmpty()) {
            abstractC2250891Cwe.i2(c2250971Cwm, list);
        } else {
            abstractC2250891Cwe.h2(c2250971Cwm);
        }
        getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC2250891Cwe holder = (AbstractC2250891Cwe) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LLLLIL(holder, i, payloads);
    }
}
