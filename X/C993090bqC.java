package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993090bqC extends AbstractC1002860c5x<C996690bw0> {
    public boolean LJIIZILJ;
    public boolean LJIJ;

    @Override // X.AbstractC1002860c5x, com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final void LJIJI() {
        super.LJIJI();
    }

    public final String LJJIJ() {
        return (String) LJ("initData");
    }

    public final String LJJIJIIJI() {
        String str = (String) LJ("schema");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void LJJIJIIJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx 元素[");
        sb.append(LJI());
        sb.append("] firstScreen");
        StringBuilderCache.release(sb);
        InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) this.LJIIJ.getValue();
        if (!(interfaceC989000bjb instanceof LynxElementAdapter)) {
            interfaceC989000bjb = null;
        }
        LynxElementAdapter lynxElementAdapter = (LynxElementAdapter) interfaceC989000bjb;
        if (lynxElementAdapter != null) {
            lynxElementAdapter.LIZ = true;
            lynxElementAdapter.LJI(this, LJJIIZI());
        } else {
            this.LJIIZILJ = true;
            LJJIIZ();
        }
    }

    @Deprecated(message = "")
    public final void LJJIIZ() {
        AbstractC992620bpR abstractC992620bpR;
        C993440bql c993440bql;
        final JSONObject jSONObject;
        AbstractC992620bpR abstractC992620bpR2;
        C993440bql c993440bql2;
        C992610bpQ c992610bpQ;
        InterfaceC993180bqL interfaceC993180bqL;
        if (this.LJIJ && this.LJIIZILJ && (abstractC992620bpR = this.LJIIIZ) != null && (c993440bql = abstractC992620bpR.LJIIIIZZ) != null && c993440bql.LIZ("onSkylightShowChanged", LJIILIIL())) {
            AbstractC992620bpR abstractC992620bpR3 = this.LJIIIZ;
            if (abstractC992620bpR3 == null || (c992610bpQ = abstractC992620bpR3.LJII) == null || (interfaceC993180bqL = c992610bpQ.LIZLLL) == null || (jSONObject = interfaceC993180bqL.LIZIZ(this)) == null) {
                jSONObject = new JSONObject();
            }
            C996690bw0 c996690bw0LJJIIZI = LJJIIZI();
            if (c996690bw0LJJIIZI != null) {
                c996690bw0LJJIIZI.onEvent(new IEvent(jSONObject) { // from class: X.0bqW
                    public final JSONObject LIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "onSkylightShowChanged";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = jSONObject;
                    }
                });
            }
            Map<String, String> mapLJIILIIL = LJIILIIL();
            if (mapLJIILIIL != null && (abstractC992620bpR2 = this.LJIIIZ) != null && (c993440bql2 = abstractC992620bpR2.LJIIIIZZ) != null) {
                c993440bql2.LIZIZ("onSkylightShowChanged", mapLJIILIIL);
            }
            this.LJIJ = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C996690bw0 LJJIIZI() {
        /*
            r5 = this;
            X.0bpR r0 = r5.LJIIIZ
            r4 = 0
            if (r0 == 0) goto L74
            X.0bpQ r0 = r0.LJII
            if (r0 == 0) goto L74
            android.util.SparseArray<com.bytedance.ies.bullet.ui.common.BulletContainerView> r2 = r0.LIZIZ
        Lb:
            if (r2 == 0) goto L72
            int r0 = r5.LJI()
            java.lang.Object r1 = r2.get(r0)
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = (com.bytedance.ies.bullet.ui.common.BulletContainerView) r1
            if (r1 == 0) goto L72
            android.view.View r0 = r5.LJIILLIIL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            boolean r0 = r1 instanceof X.C996690bw0
            if (r0 == 0) goto L72
            X.0bw0 r1 = (X.C996690bw0) r1
        L27:
            if (r2 == 0) goto L2f
            int r0 = r2.size()
            if (r0 > 0) goto L76
        L2f:
            X.0bpR r0 = r5.LJIIIZ
            if (r0 == 0) goto L61
            X.0bpQ r3 = r0.LJII
            if (r3 == 0) goto L61
            java.lang.String r2 = X.C992610bpQ.LIZ(r5)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "读取缓存 id="
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.Map<java.lang.String, java.lang.ref.WeakReference<android.view.View>> r0 = r3.LIZJ
            java.lang.Object r0 = r0.get(r2)
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L70
            java.lang.Object r1 = r0.get()
            android.view.View r1 = (android.view.View) r1
        L5a:
            boolean r0 = r1 instanceof X.C996690bw0
            if (r0 == 0) goto L5f
            r4 = r1
        L5f:
            X.0bw0 r4 = (X.C996690bw0) r4
        L61:
            android.view.View r0 = r5.LJIILLIIL()
            if (r0 == 0) goto L6f
            android.view.View r0 = r5.LJIILLIIL()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
        L6f:
            return r4
        L70:
            r1 = r4
            goto L5a
        L72:
            r1 = r4
            goto L27
        L74:
            r2 = r4
            goto Lb
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993090bqC.LJJIIZI():X.0bw0");
    }

    @Override // com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    public final View LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C996690bw0 c996690bw0LJJIIZI = LJJIIZI();
        if (c996690bw0LJJIIZI != null) {
            ViewExtensionsKt.LJIIIZ(c996690bw0LJJIIZI);
            this.LJIIZILJ = true;
            return c996690bw0LJJIIZI;
        }
        return new C996690bw0(context, null, 0);
    }

    @Override // X.AbstractC1002860c5x
    public final void LJJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJI(view);
        ((CopyOnWriteArrayList) this.LIZIZ).add(new InterfaceC993400bqh() { // from class: X.0bqD
            @Override // X.InterfaceC993400bqh
            public final void LIZ(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx 元素[");
                sb.append(this.LIZ.LJI());
                sb.append("] 可见性变化 visible=");
                sb.append(z);
                StringBuilderCache.release(sb);
                if (z) {
                    InterfaceC989000bjb interfaceC989000bjb = (InterfaceC989000bjb) this.LIZ.LJIIJ.getValue();
                    if (!(interfaceC989000bjb instanceof LynxElementAdapter)) {
                        interfaceC989000bjb = null;
                    }
                    LynxElementAdapter lynxElementAdapter = (LynxElementAdapter) interfaceC989000bjb;
                    if (lynxElementAdapter != null) {
                        C993090bqC c993090bqC = this.LIZ;
                        lynxElementAdapter.LIZIZ = true;
                        lynxElementAdapter.LJI(c993090bqC, c993090bqC.LJJIIZI());
                    } else {
                        C993090bqC c993090bqC2 = this.LIZ;
                        c993090bqC2.LJIJ = true;
                        c993090bqC2.LJJIIZ();
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006e  */
    @Override // X.AbstractC1002860c5x, com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJ(android.view.View r6) {
        /*
            r5 = this;
            X.0bw0 r6 = (X.C996690bw0) r6
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0bpR r0 = r5.LJIIIZ
            if (r0 == 0) goto L6e
            boolean r1 = r0.LIZJ
            r0 = 1
            if (r1 != r0) goto L6e
        L10:
            r4 = 0
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 != 0) goto L21
            boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyUtils.LIZIZ()
            if (r0 == 0) goto L44
        L21:
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r3 = r0.widthPixels
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r2 = r0.heightPixels
            com.bytedance.ies.bullet.service.base.IKitViewService r1 = r6.getKitView()
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService
            if (r0 == 0) goto L44
            com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService r1 = (com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService) r1
            if (r1 == 0) goto L44
            r1.updateScreenMetrics(r3, r2)
        L44:
            super.LJIJJ(r6)
            X.0bpR r0 = r5.LJIIIZ
            if (r0 == 0) goto L57
            X.0bpQ r0 = r0.LJII
            if (r0 == 0) goto L57
            X.0bqL r0 = r0.LIZLLL
            if (r0 == 0) goto L57
            r0.LIZ(r5, r6)
        L56:
            return
        L57:
            kotlin.Lazy r0 = r5.LJIIJ
            java.lang.Object r1 = r0.getValue()
            X.0bjb r1 = (X.InterfaceC989000bjb) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter
            if (r0 == 0) goto L64
            r4 = r1
        L64:
            com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter r4 = (com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter) r4
            if (r4 == 0) goto L56
            X.0bpR r0 = r5.LJIIIZ
            r4.LJII(r0, r5, r6)
            return
        L6e:
            r0 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C993090bqC.LJIJJ(android.view.View):void");
    }
}
