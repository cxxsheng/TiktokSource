package com.bytedance.android.ec.yata.view.render.delegate;

import X.C0E77;
import X.C1896880zLv;
import X.C1896890zLw;
import X.C1896930zM0;
import X.C363290E6a;
import X.C363660E7l;
import X.InterfaceC1830010xc4;
import X.InterfaceC1830020xc5;
import X.InterfaceC1896940zM1;
import X.InterfaceC400850Fgu;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class SliceYaTaRenderDelegate implements InterfaceC1830010xc4 {
    public final C1896880zLv LIZ;
    public final ISlcTemplateLoader LIZIZ;
    public final SliceYaTaRenderDelegate$actionHandler$1 LIZJ;
    public final YaTaInstance LIZLLL;

    @Override // X.InterfaceC1830010xc4
    public final void LIZ() {
        this.LIZ.setInFirstScreen(false);
    }

    @Override // X.InterfaceC1830010xc4
    public final void destroy() {
        this.LIZIZ.release();
        this.LIZ.destroy();
    }

    @Override // X.InterfaceC1830010xc4
    public final int LIZJ(C363290E6a c363290E6a) {
        if (c363290E6a == null) {
            Intrinsics.throwNpe();
        }
        List<String> listLJFF = c363290E6a.LJFF();
        if (listLJFF != null) {
            return listLJFF.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate$actionHandler$1] */
    public SliceYaTaRenderDelegate(YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5) {
        this.LIZLLL = yaTaInstance;
        ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(this, yaTaInstance.getBizCode());
        this.LIZIZ = pageLoader;
        ?? r4 = new InterfaceC1896940zM1(this) { // from class: com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate$actionHandler$1
            public final SliceEventPoster LIZ;

            {
                this.LIZ = new SliceEventPoster(this.LIZLLL);
            }

            @Override // X.InterfaceC1896940zM1
            public final void LIZ(C1896930zM0 c1896930zM0) {
                YaTaLog yaTaLog = YaTaLog.INSTANCE;
                ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(c1896930zM0, 6);
                yaTaLog.getClass();
                YaTaLog.LJI("SliceYaTaRenderDelegate", aLambdaS868S0100000_37);
                this.LIZ.onReceiveSliceEvent(c1896930zM0.LIZ, c1896930zM0.LIZJ, c1896930zM0.LIZIZ.getExtra());
            }
        };
        this.LIZJ = r4;
        C1896880zLv c1896880zLv = new C1896880zLv(yaTaInstance.LJI(), new C1896890zLw(this), r4, yaTaInstance.getBizCode());
        c1896880zLv.setInFirstScreen(true);
        this.LIZ = c1896880zLv;
        pageLoader.preCreateTemplateView(c1896880zLv);
        interfaceC1830020xc5.LIZLLL(Reflection.getOrCreateKotlinClass(SlcRenderContext.class), c1896880zLv);
    }

    @Override // X.InterfaceC1830010xc4
    public final void LIZIZ(View view, C0E77 c0e77) {
        boolean z;
        String strLIZ;
        view.setTag(R.id._5e2_res_0x7f0acbc4, c0e77.LJIJJ());
        Map<String, ? extends Object> mapLJIIJ = c0e77.LJIIJ();
        if (mapLJIIJ != null && !mapLJIIJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(5);
            yaTaLog.getClass();
            YaTaLog.LJIIIZ("SliceYaTaRenderDelegate", aFLambdaS323S0000000_25);
            return;
        }
        InterfaceC400850Fgu interfaceC400850Fgu = (InterfaceC400850Fgu) view.getTag(R.id._5e3_res_0x7f0acbc5);
        if (interfaceC400850Fgu == null) {
            YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
            AFLambdaS323S0000000_25 aFLambdaS323S0000000_252 = AFLambdaS323S0000000_25.get$arr$(6);
            yaTaLog2.getClass();
            YaTaLog.LIZJ("SliceYaTaRenderDelegate", aFLambdaS323S0000000_252);
            return;
        }
        interfaceC400850Fgu.setExtra(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("SliceEventPosterKEY", c0e77)));
        try {
            C1896880zLv c1896880zLv = this.LIZ;
            String key = c0e77.getKey();
            c1896880zLv.getClass();
            interfaceC400850Fgu.LIZ(mapLJIIJ, key);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.del.SliceYaTaRenderDelegate", "updateYaTaViewHolder", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LIZLLL.LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(3302, "VIEW_SLICE_BIND_VIEW_ERROR");
            c363660E7l.LIZJ();
            c363660E7l.LIZ("bind_view_error");
            c363660E7l.LJII(c0e77.LJIJ());
            c363660E7l.LJI(c0e77.LJIJJ());
            c363660E7l.LJ(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key:");
            sb.append(c0e77.getKey());
            sb.append(" node:");
            C363290E6a c363290E6aLJIIJJI = c0e77.LJIIJJI();
            if (c363290E6aLJIIJJI != null) {
                strLIZ = c363290E6aLJIIJJI.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            c363660E7l.LJIIIIZZ("error_msg", StringBuilderCache.release(sb));
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "渲染引擎异常 BindViewError";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
        }
        this.LIZLLL.LJ().LIZIZ().LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    @Override // X.InterfaceC1830010xc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZLLL(X.C0E77 r8, X.C1830060xc9 r9) {
        /*
            r7 = this;
            X.0E6a r0 = r8.LJIIJJI()
            r6 = 0
            com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo r4 = new com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = ""
            if (r0 == 0) goto L12
            java.lang.String r2 = r0.LJI()     // Catch: java.lang.Exception -> L3e
            if (r2 == 0) goto L12
            goto L13
        L12:
            r2 = r3
        L13:
            if (r0 == 0) goto L1c
            java.lang.String r1 = r0.LIZ()     // Catch: java.lang.Exception -> L3e
            if (r1 == 0) goto L1c
            goto L1d
        L1c:
            r1 = r3
        L1d:
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.LJII()     // Catch: java.lang.Exception -> L3e
            if (r0 == 0) goto L26
            r3 = r0
        L26:
            r4.<init>(r2, r1, r3)     // Catch: java.lang.Exception -> L3e
            X.0zLv r0 = r7.LIZ     // Catch: java.lang.Exception -> L3e
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r1 = r0.createView(r4, r9)     // Catch: java.lang.Exception -> L3e
            X.0zLy r5 = new X.0zLy     // Catch: java.lang.Exception -> L3e
            com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate$actionHandler$1 r0 = r7.LIZJ     // Catch: java.lang.Exception -> L3e
            r5.<init>(r1, r0)     // Catch: java.lang.Exception -> L3e
            android.view.View r2 = r5.LIZIZ()     // Catch: java.lang.Exception -> L3c
            r4 = r6
            goto L5d
        L3c:
            r4 = move-exception
            goto L40
        L3e:
            r4 = move-exception
            r5 = r6
        L40:
            java.lang.String r3 = "c.b.a.e.y.v.ren.del.SliceYaTaRenderDelegate"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.android.ec.yata.common.log.YaTaLog r2 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 24
            r1.<init>(r8, r0)
            r2.getClass()
            java.lang.String r0 = "SliceYaTaRenderDelegate"
            com.bytedance.android.ec.yata.common.log.YaTaLog.LIZLLL(r0, r1, r4)
            r2 = r6
        L5d:
            if (r5 == 0) goto L72
            if (r2 == 0) goto L72
            r0 = 2131413957(0x7f0acbc5, float:1.844915E38)
            r2.setTag(r0, r5)
            com.bytedance.android.ec.yata.view.render.delegate.OnSliceAttachStateChangeListener r1 = new com.bytedance.android.ec.yata.view.render.delegate.OnSliceAttachStateChangeListener
            com.bytedance.android.ec.yata.YaTaInstance r0 = r7.LIZLLL
            r1.<init>(r0)
            r2.addOnAttachStateChangeListener(r1)
            return r2
        L72:
            com.bytedance.android.ec.yata.YaTaInstance r0 = r7.LIZLLL
            com.bytedance.android.ec.yata.common.error.YataErrorManager r3 = r0.LIZLLL()
            X.0E7l r2 = new X.0E7l
            r1 = 3201(0xc81, float:4.486E-42)
            java.lang.String r0 = "VIEW_SLICE_CREATE_VIEW_NULL"
            r2.<init>(r1, r0)
            r2.LIZJ()
            java.lang.String r0 = "create_view_null"
            r2.LIZ(r0)
            java.lang.String r0 = r8.getKey()
            r2.LJI(r0)
            java.lang.String r0 = r8.LJIJ()
            r2.LJII(r0)
            r2.LJ(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key:"
            r1.append(r0)
            java.lang.String r0 = r8.getKey()
            r1.append(r0)
            java.lang.String r0 = " node:"
            r1.append(r0)
            X.0E6a r0 = r8.LJIIJJI()
            if (r0 == 0) goto Ld0
            java.lang.String r0 = r0.LIZ()
        Lb9:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "error_msg"
            r2.LJIIIIZZ(r0, r1)
            r0 = 1
            r2.LJIIIZ = r0
            java.lang.String r0 = "渲染引擎异常 CreateView为null"
            r2.LJIIJ = r0
            r3.LIZIZ(r2)
            return r6
        Ld0:
            r0 = r6
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate.LIZLLL(X.0E77, X.0xc9):android.view.View");
    }
}
