package com.bytedance.android.gamecp.business.gamedetail.component.comment;

import X.C19664911q0;
import X.C968470bCU;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class GameCommentComponent extends GameDetailComponent<C968470bCU> {
    public GameCommentComponent() {
        super(UGCMonitor.EVENT_COMMENT);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r11, int r12, org.json.JSONObject r13) {
        /*
            r10 = this;
            java.lang.String r5 = "data"
            r7 = 0
            if (r13 == 0) goto L99
            org.json.JSONObject r0 = r13.optJSONObject(r5)
            if (r0 == 0) goto L96
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        Lf:
            java.lang.Class<X.08Ek> r0 = X.C2125908Ek.class
            java.lang.Object r3 = X.C637502Ty.LJII(r0, r1)
            X.08Ek r3 = (X.C2125908Ek) r3
        L17:
            X.11iX r2 = r10.LJII
            boolean r0 = r2 instanceof X.C19626811jr
            if (r0 == 0) goto L94
            X.11jr r2 = (X.C19626811jr) r2
        L1f:
            r4 = 0
            if (r3 == 0) goto L92
            java.util.List r0 = r3.LIZ()
            if (r0 == 0) goto L8d
            int r0 = r0.size()
            r1 = 3
            if (r0 <= r1) goto L8b
            if (r3 == 0) goto L92
            java.util.List r0 = r3.LIZ()
            if (r0 == 0) goto L92
            java.util.List r8 = r0.subList(r4, r1)
        L3b:
            if (r13 == 0) goto L89
            java.util.List r0 = X.C19643411mX.LIZ(r13)
            if (r0 == 0) goto L89
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r4)
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            if (r0 == 0) goto L89
            org.json.JSONObject r0 = r0.optJSONObject(r5)
            if (r0 == 0) goto L87
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L55:
            java.lang.Class<X.09sp> r0 = X.C2553609sp.class
            java.lang.Object r9 = X.C637502Ty.LJII(r0, r1)
            X.09sp r9 = (X.C2553609sp) r9
        L5d:
            X.0bCU r4 = new X.0bCU
            if (r13 == 0) goto L84
            java.lang.String r5 = X.C19643411mX.LIZIZ(r13)
        L65:
            if (r3 == 0) goto L82
            java.lang.Long r6 = r3.LIZIZ()
        L6b:
            if (r2 == 0) goto L77
            X.11sg r0 = r2.LJ()
            if (r0 == 0) goto L77
            java.lang.String r7 = r0.LJIJJLI()
        L77:
            if (r8 != 0) goto L7e
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L7e:
            r4.<init>(r5, r6, r7, r8, r9)
            return r4
        L82:
            r6 = r7
            goto L6b
        L84:
            java.lang.String r5 = ""
            goto L65
        L87:
            r1 = r7
            goto L55
        L89:
            r9 = r7
            goto L5d
        L8b:
            if (r3 == 0) goto L92
        L8d:
            java.util.List r8 = r3.LIZ()
            goto L3b
        L92:
            r8 = r7
            goto L3b
        L94:
            r2 = r7
            goto L1f
        L96:
            r1 = r7
            goto Lf
        L99:
            r3 = r7
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.comment.GameCommentComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C968470bCU> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C968470bCU>, Unit> function1) {
        return new GameDetailCommentWidget(AFLambdaS397S0000000_39.get$arr$(105));
    }
}
