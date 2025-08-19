package com.bytedance.android.ec.yata.view.render.delegate;

import X.C0E77;
import X.C363290E6a;
import X.C363660E7l;
import X.InterfaceC1830010xc4;
import X.InterfaceC1830020xc5;
import android.view.View;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.template.JsonTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes53.dex */
public final class SliceYaTaRenderDelegateV2 implements InterfaceC1830010xc4 {
    public final YataSliceRenderInfo LIZ;
    public final SliceEventPoster LIZIZ;
    public final YaTaInstance LIZJ;

    @Override // X.InterfaceC1830010xc4
    public final void LIZ() {
        this.LIZ.getSlcRenderContext().setInFirstScreen(false);
    }

    @Override // X.InterfaceC1830010xc4
    public final void destroy() {
        YataSliceRenderInfo yataSliceRenderInfo = this.LIZ;
        if (yataSliceRenderInfo.LIZ) {
            yataSliceRenderInfo.release();
        }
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

    /* loaded from: classes32.dex */
    public final class YataSliceActionHandler implements ISlcActionHandler {
        public final SlcTemplateViewInfo a;

        public YataSliceActionHandler(SlcTemplateViewInfo slcTemplateViewInfo) {
            this.a = slcTemplateViewInfo;
        }

        @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
        public final void handleAction(IAction iAction, View view) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(iAction, 7);
            yaTaLog.getClass();
            YaTaLog.LJIIIZ("SliceYaTaRenderDelegateV2", aLambdaS868S0100000_37);
            SliceYaTaRenderDelegateV2.this.LIZIZ.onReceiveSliceEvent(iAction, view, this.a.getExtra());
        }
    }

    public SliceYaTaRenderDelegateV2(YaTaInstance yaTaInstance, InterfaceC1830020xc5 interfaceC1830020xc5) {
        this.LIZJ = yaTaInstance;
        this.LIZIZ = new SliceEventPoster(yaTaInstance);
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        AFLambdaS304S0000000_8 aFLambdaS304S0000000_8 = AFLambdaS304S0000000_8.get$arr$(82);
        yaTaLog.getClass();
        YaTaLog.LJI("SliceYaTaRenderDelegateV2", aFLambdaS304S0000000_8);
        YataSliceRenderInfo yataSliceRenderInfoCreate = yaTaInstance.LJJ;
        yataSliceRenderInfoCreate = yataSliceRenderInfoCreate == null ? YataSliceRenderInfo.Companion.create(yaTaInstance.LJI(), yaTaInstance.getBizCode()) : yataSliceRenderInfoCreate;
        this.LIZ = yataSliceRenderInfoCreate;
        yataSliceRenderInfoCreate.getSlcRenderContext().setInFirstScreen(true);
        if (yataSliceRenderInfoCreate.LIZIZ) {
            yataSliceRenderInfoCreate.getSlicePreloader().preCreateTemplateView(yataSliceRenderInfoCreate.getSlcRenderContext());
        }
        interfaceC1830020xc5.LIZLLL(Reflection.getOrCreateKotlinClass(SlcRenderContext.class), yataSliceRenderInfoCreate.getSlcRenderContext());
        YaTaLog.LJI("SliceYaTaRenderDelegateV2", AFLambdaS304S0000000_8.get$arr$(83));
    }

    @Override // X.InterfaceC1830010xc4
    public final void LIZIZ(View view, C0E77 c0e77) {
        boolean z;
        view.setTag(R.id._5e2_res_0x7f0acbc4, c0e77.LJIJJ());
        Map<String, ? extends Object> mapLJIIJ = c0e77.LJIIJ();
        if (mapLJIIJ != null && !mapLJIIJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS323S0000000_25 aFLambdaS323S0000000_25 = AFLambdaS323S0000000_25.get$arr$(7);
            yaTaLog.getClass();
            YaTaLog.LJIIIZ("SliceYaTaRenderDelegateV2", aFLambdaS323S0000000_25);
            return;
        }
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        ALambdaS867S0100000_36 aLambdaS867S0100000_36 = new ALambdaS867S0100000_36(c0e77, 26);
        yaTaLog2.getClass();
        YaTaLog.LJI("SliceYaTaRenderDelegateV2", aLambdaS867S0100000_36);
        Object tag = view.getTag(R.id._5e3_res_0x7f0acbc5);
        String strLIZ = null;
        if (!(tag instanceof SlcTemplateViewInfo)) {
            tag = null;
        }
        SlcTemplateViewInfo slcTemplateViewInfo = (SlcTemplateViewInfo) tag;
        if (slcTemplateViewInfo == null) {
            YaTaLog.LIZJ("SliceYaTaRenderDelegateV2", AFLambdaS323S0000000_25.get$arr$(8));
            return;
        }
        slcTemplateViewInfo.setExtra(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("SliceEventPosterKEY", c0e77)));
        try {
            slcTemplateViewInfo.bindData(JsonTemplate.Companion.buildDataCtx(mapLJIIJ, "data"), c0e77.getKey());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.del.SliceYaTaRenderDelegateV2", "updateYaTaViewHolder", "java/lang/Exception", ProfileManager.VERSION);
            YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.LIZLLL();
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
            }
            sb.append(strLIZ);
            c363660E7l.LJIIIIZZ("error_msg", StringBuilderCache.release(sb));
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = "渲染引擎异常 BindViewError";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7l);
        }
        this.LIZJ.LJ().LIZIZ().LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d2  */
    @Override // X.InterfaceC1830010xc4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZLLL(X.C0E77 r9, X.C1830060xc9 r10) {
        /*
            r8 = this;
            X.0E6a r6 = r9.LJIIJJI()
            r7 = 0
            com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo r4 = new com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo     // Catch: java.lang.Exception -> L43
            java.lang.String r3 = ""
            if (r6 == 0) goto L12
            java.lang.String r2 = r6.LJI()     // Catch: java.lang.Exception -> L43
            if (r2 == 0) goto L12
            goto L13
        L12:
            r2 = r3
        L13:
            if (r6 == 0) goto L1c
            java.lang.String r1 = r6.LIZ()     // Catch: java.lang.Exception -> L43
            if (r1 == 0) goto L1c
            goto L1d
        L1c:
            r1 = r3
        L1d:
            if (r6 == 0) goto L26
            java.lang.String r0 = r6.LJII()     // Catch: java.lang.Exception -> L43
            if (r0 == 0) goto L26
            r3 = r0
        L26:
            r4.<init>(r2, r1, r3)     // Catch: java.lang.Exception -> L43
            com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo r0 = r8.LIZ     // Catch: java.lang.Exception -> L43
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r0.getSlcRenderContext()     // Catch: java.lang.Exception -> L43
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r5 = r0.createView(r4, r10)     // Catch: java.lang.Exception -> L43
            com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegateV2$YataSliceActionHandler r0 = new com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegateV2$YataSliceActionHandler     // Catch: java.lang.Exception -> L41
            r0.<init>(r5)     // Catch: java.lang.Exception -> L41
            r5.setActionHandler(r0)     // Catch: java.lang.Exception -> L41
            android.view.View r3 = r5.getView()     // Catch: java.lang.Exception -> L41
            r4 = r7
            goto L51
        L41:
            r4 = move-exception
            goto L45
        L43:
            r4 = move-exception
            r5 = r7
        L45:
            java.lang.String r3 = "c.b.a.e.y.v.ren.del.SliceYaTaRenderDelegateV2"
            java.lang.String r2 = "c"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r3 = r7
        L51:
            com.bytedance.android.ec.yata.common.log.YaTaLog r2 = com.bytedance.android.ec.yata.common.log.YaTaLog.INSTANCE
            kotlin.jvm.internal.ALambdaS867S0100000_36 r1 = new kotlin.jvm.internal.ALambdaS867S0100000_36
            r0 = 25
            r1.<init>(r6, r0)
            java.lang.String r0 = "SliceYaTaRenderDelegateV2"
            r2.d(r0, r1)
            if (r5 == 0) goto L74
            if (r3 == 0) goto L74
            r0 = 2131413957(0x7f0acbc5, float:1.844915E38)
            r3.setTag(r0, r5)
            com.bytedance.android.ec.yata.view.render.delegate.OnSliceAttachStateChangeListenerV2 r1 = new com.bytedance.android.ec.yata.view.render.delegate.OnSliceAttachStateChangeListenerV2
            com.bytedance.android.ec.yata.YaTaInstance r0 = r8.LIZJ
            r1.<init>(r0)
            r3.addOnAttachStateChangeListener(r1)
            return r3
        L74:
            com.bytedance.android.ec.yata.YaTaInstance r0 = r8.LIZJ
            com.bytedance.android.ec.yata.common.error.YataErrorManager r3 = r0.LIZLLL()
            X.0E7l r2 = new X.0E7l
            r1 = 3201(0xc81, float:4.486E-42)
            java.lang.String r0 = "VIEW_SLICE_CREATE_VIEW_NULL"
            r2.<init>(r1, r0)
            r2.LIZJ()
            java.lang.String r0 = "create_view_null"
            r2.LIZ(r0)
            java.lang.String r0 = r9.getKey()
            r2.LJI(r0)
            java.lang.String r0 = r9.LJIJ()
            r2.LJII(r0)
            r2.LJ(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "key:"
            r1.append(r0)
            java.lang.String r0 = r9.getKey()
            r1.append(r0)
            java.lang.String r0 = " node:"
            r1.append(r0)
            X.0E6a r0 = r9.LJIIJJI()
            if (r0 == 0) goto Ld2
            java.lang.String r0 = r0.LIZ()
        Lbb:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "error_msg"
            r2.LJIIIIZZ(r0, r1)
            r0 = 1
            r2.LJIIIZ = r0
            java.lang.String r0 = "渲染引擎异常 CreateView为null"
            r2.LJIIJ = r0
            r3.LIZIZ(r2)
            return r7
        Ld2:
            r0 = r7
            goto Lbb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegateV2.LIZLLL(X.0E77, X.0xc9):android.view.View");
    }
}
