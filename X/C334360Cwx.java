package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.VisibleLogManager;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C334360Cwx extends JediSimpleViewHolder<C332620Cu9> implements InterfaceC327120ClH {
    public final VisibleLogManager a;
    public final RecyclerView b;
    public final AnchorV4VM c;
    public C332620Cu9 d;
    public final C332610Cu8 e;
    public C332620Cu9 f;

    @Override // X.InterfaceC327120ClH
    public final void onScan() {
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC327120ClH
    public final void onVisible() {
    }

    @Override // X.InterfaceC327120ClH
    public View LJJIIZ() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC327120ClH
    public final int c0() {
        return C357840Dtj.LIZIZ(60);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        super.attachToWindow();
        CommonMeta commonMetaBl1 = this.c.bl1();
        if (commonMetaBl1 != null) {
            commonMetaBl1.setGulVHCount(commonMetaBl1.getGulVHCount() + 1);
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void detachFromWindow() {
        super.detachFromWindow();
        CommonMeta commonMetaBl1 = this.c.bl1();
        if (commonMetaBl1 != null) {
            commonMetaBl1.setGulVHCount(commonMetaBl1.getGulVHCount() - 1);
            if (commonMetaBl1.getGulVHCount() == 0) {
                commonMetaBl1.setHeadViewScrollToGUL(false);
            }
        }
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: i2, reason: merged with bridge method [inline-methods] */
    public void onBind(C332620Cu9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f = item;
        VisibleLogManager.LIZ(this.a, this, item);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public void onBind(C332620Cu9 item, int i, List<Object> list) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!Intrinsics.areEqual(this.d, item)) {
            this.d = item;
            onBind(item);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void h2(com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct r6, java.lang.Integer r7, java.util.Map r8) {
        /*
            java.lang.String r4 = "log_extra"
            java.lang.String r5 = "creative_id"
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 0
            if (r6 == 0) goto L19
            java.lang.String r0 = r6.getRawData()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L19
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L6b
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r0 = 1
            goto L1c
        L1b:
            r0 = 0
        L1c:
            java.lang.String r2 = "is_other_channel"
            if (r0 == 0) goto L21
            goto L61
        L21:
            if (r6 == 0) goto L24
            goto L26
        L24:
            r0 = r3
            goto L2a
        L26:
            java.lang.String r0 = r6.getRawData()     // Catch: java.lang.Throwable -> L6b
        L2a:
            org.json.JSONObject r1 = X.C337620D5h.LJIJI(r0)     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L5f
            java.lang.String r0 = "raw_ad_data"
            org.json.JSONObject r1 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L5f
            java.lang.String r0 = r1.optString(r5)     // Catch: java.lang.Throwable -> L6b
            r8.put(r5, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "effective_ad"
            r8.put(r2, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = r1.optString(r4)     // Catch: java.lang.Throwable -> L6b
            r8.put(r4, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r0 = "outflow_order"
            r8.put(r0, r7)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "page_name"
            java.lang.String r0 = "product_detail"
            r8.put(r1, r0)     // Catch: java.lang.Throwable -> L6b
            java.lang.String r1 = "module_label"
            java.lang.String r0 = "guess_you_like_product"
            r8.put(r1, r0)     // Catch: java.lang.Throwable -> L6b
            goto L67
        L5f:
            r8 = r3
            goto L67
        L61:
            java.lang.String r0 = ""
            java.lang.Object r8 = r8.put(r2, r0)     // Catch: java.lang.Throwable -> L6b
        L67:
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L6b
            goto L7e
        L6b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.anc1.vo.gue23.anc96"
            java.lang.String r2 = "apadlp"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r8)
        L7e:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r8)
            if (r0 == 0) goto L87
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C334360Cwx.h2(com.bytedance.android.ec.model.response.anchorv3.AdInfoStruct, java.lang.Integer, java.util.Map):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C334360Cwx(View theView, VisibleLogManager logManager, RecyclerView recyclerView, AnchorV4VM anchorV4VM) {
        super(theView);
        Intrinsics.checkNotNullParameter(theView, "theView");
        Intrinsics.checkNotNullParameter(logManager, "logManager");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = logManager;
        this.b = recyclerView;
        this.c = anchorV4VM;
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
        this.e = new C332610Cu8(this);
    }
}
