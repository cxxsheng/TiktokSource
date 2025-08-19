package X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860730yPc extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public RecyclerView b;
    public String c;
    public List<? extends Object> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return 51;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends Object> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1860730yPc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        BaseSessionViewHolder baseSessionViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if ((holder instanceof BaseSessionViewHolder) && (baseSessionViewHolder = (BaseSessionViewHolder) holder) != null) {
            baseSessionViewHolder.u2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Object obj;
        BaseSessionViewHolder baseSessionViewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends Object> list = this.d;
        if (list != null && (obj = list.get(i)) != null && (holder instanceof BaseSessionViewHolder) && (baseSessionViewHolder = (BaseSessionViewHolder) holder) != null) {
            baseSessionViewHolder.h2((InterfaceC1857730yKm) obj, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r7, int r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.content.Context r1 = r6.a
            boolean r0 = r1 instanceof android.app.Activity
            r5 = 0
            if (r0 == 0) goto L76
            android.app.Activity r1 = (android.app.Activity) r1
        Le:
            r4 = 2131565127(0x7f0d1a47, float:1.8755759E38)
            r3 = 2131381666(0x7f0a4da2, float:1.8383656E38)
            if (r1 == 0) goto L5c
            X.0yLD r0 = new X.AbstractC1864240yVH() { // from class: X.0yLD
                static {
                    /*
                        X.0yLD r0 = new X.0yLD
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0yLD) X.0yLD.LJ X.0yLD
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1858000yLD.<clinit>():void");
                }

                {
                    /*
                        r1 = this;
                        r0 = 0
                        r1.<init>(r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1858000yLD.<init>():void");
                }

                @Override // X.AbstractC1864240yVH
                public final void LIZLLL(android.content.Context r4) {
                    /*
                        r3 = this;
                        X.0yXu r1 = X.C1865870yXu.LIZ
                        java.lang.String r0 = "activity"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.lang.String r0 = "preloader"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        r2 = 3
                        java.lang.String r1 = "global_plane_session_tag"
                        r0 = 2131565127(0x7f0d1a47, float:1.8755759E38)
                        X.C1865870yXu.LIZIZ(r0, r4, r2, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1858000yLD.LIZLLL(android.content.Context):void");
                }
            }
            r0.getClass()
            java.lang.String r0 = "global_plane_session_tag"
            android.view.View r2 = X.C1865870yXu.LIZ(r1, r4, r0)
            if (r2 == 0) goto L5c
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setTag(r3, r0)
        L2b:
            com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder r3 = new com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.NewRipsSessionViewHolder
            java.lang.String r1 = r6.c
            if (r1 != 0) goto L37
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r1 = r5
        L37:
            java.lang.String r0 = "top_window"
            r3.<init>(r2, r0, r1)
            com.bytedance.android.btm.api.BtmSDK r2 = com.bytedance.android.btm.api.BtmSDK.INSTANCE
            androidx.recyclerview.widget.RecyclerView r0 = r6.b
            if (r0 != 0) goto L5a
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L47:
            com.bytedance.android.btm.api.model.PageFinder r1 = com.bytedance.android.btm.api.model.PageFinder.via(r5)
            java.lang.String r0 = "via(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = ""
            java.util.Map r0 = r2.createReportParams(r0, r1)
            r3.z2(r0)
            return r3
        L5a:
            r5 = r0
            goto L47
        L5c:
            android.content.Context r0 = r6.a
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r4, r7, r0)
            if (r2 == 0) goto L70
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.setTag(r3, r0)
        L70:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            goto L2b
        L76:
            r1 = r5
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1860730yPc.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }
}
