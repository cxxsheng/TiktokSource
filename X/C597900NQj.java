package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0NQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597900NQj {
    public final SlcRenderContext LIZ;

    public C597900NQj(SlcRenderContext slcRenderContext) {
        this.LIZ = slcRenderContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo LIZ(com.bytedance.android.shopping.store.slicecard.SliceItemType r8) {
        /*
            r7 = this;
            java.lang.String r0 = "itemType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r4 = 1
            com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate r6 = com.bytedance.android.shopping.store.slicecard.ShopSlcTemplateManager.LIZ(r8, r4)
            r3 = 0
            if (r6 == 0) goto L6f
            java.lang.String r0 = r6.getContent()
            if (r0 == 0) goto L19
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r5 = r7.LIZLLL(r0, r6)
            if (r5 != 0) goto L6e
        L19:
            java.lang.String r0 = r6.getName()
            if (r0 == 0) goto L6f
            int r0 = r0.length()
            if (r0 <= 0) goto L6f
            java.lang.String r0 = r6.getUrl()
            if (r0 == 0) goto L6f
            int r0 = r0.length()
            if (r0 <= 0) goto L6f
            java.lang.String r2 = r6.getUrl()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r1 = r6.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r6.getVersion()
            if (r0 != 0) goto L47
            java.lang.String r0 = ""
        L47:
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r5 = r7.LIZJ(r2, r1, r0)
            if (r5 != 0) goto L6e
        L4d:
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ShopSlcProductCardFactory"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "createDoubleCard, viewInfo is null, context is null = "
            r1.append(r0)
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r7.LIZ
            if (r0 == 0) goto L63
            r4 = 0
        L63:
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 2
            com.bytedance.android.ec.sdk.log.ILogger.DefaultImpls.e$default(r2, r1, r3, r0, r3)
        L6e:
            return r5
        L6f:
            r5 = r3
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C597900NQj.LIZ(com.bytedance.android.shopping.store.slicecard.SliceItemType):com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo LIZIZ(com.bytedance.android.shopping.store.slicecard.SliceItemType r9) {
        /*
            r8 = this;
            java.lang.String r0 = "itemType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r3 = 2
            com.bytedance.android.shopping.store.slicecard.dto.SliceTemplate r7 = com.bytedance.android.shopping.store.slicecard.ShopSlcTemplateManager.LIZ(r9, r3)
            r4 = 0
            r5 = 1
            if (r7 == 0) goto L6f
            java.lang.String r0 = r7.getContent()
            if (r0 == 0) goto L1a
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r6 = r8.LIZLLL(r0, r7)
            if (r6 != 0) goto L6e
        L1a:
            java.lang.String r0 = r7.getName()
            if (r0 == 0) goto L6f
            int r0 = r0.length()
            if (r0 <= 0) goto L6f
            java.lang.String r0 = r7.getUrl()
            if (r0 == 0) goto L6f
            int r0 = r0.length()
            if (r0 <= 0) goto L6f
            java.lang.String r2 = r7.getUrl()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r1 = r7.getName()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = r7.getVersion()
            if (r0 != 0) goto L48
            java.lang.String r0 = ""
        L48:
            com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo r6 = r8.LIZJ(r2, r1, r0)
            if (r6 != 0) goto L6e
        L4e:
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "ShopSlcProductCardFactory"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "createSingleCard, viewInfo is null, context is null = "
            r1.append(r0)
            com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext r0 = r8.LIZ
            if (r0 == 0) goto L64
            r5 = 0
        L64:
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ec.sdk.log.ILogger.DefaultImpls.e$default(r2, r0, r4, r3, r4)
        L6e:
            return r6
        L6f:
            r6 = r4
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C597900NQj.LIZIZ(com.bytedance.android.shopping.store.slicecard.SliceItemType):com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo");
    }

    public final SlcTemplateViewInfo LIZLLL(String str, SliceTemplate sliceTemplate) {
        Object objCreateFailure;
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext == null) {
            return null;
        }
        try {
            objCreateFailure = (SlcElement) GsonHelper.getDefault().fromJson(str, SlcElement.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.slicecard.ShopSlcCardFactory", "createViewByTemplateInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        SlcElement slcElement = (SlcElement) objCreateFailure;
        sliceTemplate.setSlcElement(slcElement);
        if (slcElement == null) {
            return null;
        }
        SliceRender sliceRender = SliceRender.INSTANCE;
        SlcTemplateInfo slcTemplateInfo = new SlcTemplateInfo(sliceTemplate.getUrl(), sliceTemplate.getName(), String.valueOf(sliceTemplate.getVersion()), null, null, 120);
        sliceRender.getClass();
        return SliceRender.LIZIZ(slcRenderContext, slcElement, slcTemplateInfo);
    }

    public final SlcTemplateViewInfo LIZJ(String str, String str2, String str3) {
        SlcCreateViewInfo slcCreateViewInfo = new SlcCreateViewInfo(str, str2, str3);
        SlcRenderContext slcRenderContext = this.LIZ;
        if (slcRenderContext == null) {
            return null;
        }
        return SlcRenderContext.createView$default(slcRenderContext, slcCreateViewInfo, null, 2, null);
    }
}
