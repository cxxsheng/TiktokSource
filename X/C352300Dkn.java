package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C352300Dkn implements InterfaceC363440E6p {
    public final Function0<PageFinder> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C352300Dkn(Function0<? extends PageFinder> btmPageFinderMethod) {
        Intrinsics.checkNotNullParameter(btmPageFinderMethod, "btmPageFinderMethod");
        this.LIZ = btmPageFinderMethod;
    }

    @Override // X.InterfaceC363440E6p
    public void openSchema(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            IAdapterService.DefaultImpls.handleSchemaWithLive$default(iAdapterService, context, uri, true, null, 8, null);
        }
    }

    public String LIZIZ(Context context, String btm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btm, "btm");
        PageFinder pageFinderInvoke = this.LIZ.invoke();
        if (pageFinderInvoke == null) {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BcmParams bcmParams = new BcmParams();
        bcmParams.merge(map);
        return btmSDK.createJumpSourceBtmToken(btm, pageFinderInvoke, bcmParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002f A[Catch: all -> 0x0037, TryCatch #0 {all -> 0x0037, blocks: (B:4:0x0016, B:6:0x001c, B:8:0x0033, B:7:0x002f), top: B:20:0x0016 }] */
    @Override // X.InterfaceC363440E6p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(android.content.Context r12, java.lang.String r13, java.lang.String r14, java.util.Map<java.lang.String, ? extends java.lang.Object> r15) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "schema"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "btm"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r2 = r11.LIZIZ(r5, r14, r15)
            if (r2 == 0) goto L2f
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L2f
            android.net.Uri r0 = android.net.Uri.parse(r13)     // Catch: java.lang.Throwable -> L37
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Throwable -> L37
            java.lang.String r0 = "source_btm_token"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r0, r2)     // Catch: java.lang.Throwable -> L37
            android.net.Uri r6 = r0.build()     // Catch: java.lang.Throwable -> L37
            goto L33
        L2f:
            android.net.Uri r6 = android.net.Uri.parse(r13)     // Catch: java.lang.Throwable -> L37
        L33:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L37
            goto L4a
        L37:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sh.y.abi.yat4"
            java.lang.String r2 = "opscwbtm"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L4a:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 == 0) goto L51
            r6 = 0
        L51:
            android.net.Uri r6 = (android.net.Uri) r6
            if (r6 == 0) goto L69
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.adapter.api.IAdapterService> r0 = com.bytedance.android.ec.adapter.api.IAdapterService.class
            java.lang.Object r4 = r1.getService(r0)
            com.bytedance.android.ec.adapter.api.IAdapterService r4 = (com.bytedance.android.ec.adapter.api.IAdapterService) r4
            if (r4 == 0) goto L69
            r7 = 1
            r8 = 0
            r9 = 8
            r10 = r8
            com.bytedance.android.ec.adapter.api.IAdapterService.DefaultImpls.handleSchemaWithLive$default(r4, r5, r6, r7, r8, r9, r10)
        L69:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C352300Dkn.LIZ(android.content.Context, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
