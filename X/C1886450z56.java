package X;

import com.bytedance.android.ec.core.imagex.common.ImageUrlParser;
import com.bytedance.android.ec.core.imagex.opt.HostReplaceConfig;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886450z56 extends AbstractC1886330z4u {
    public static final C1758060vk1 LIZ = new C1758060vk1();
    public static final C1886460z57 LIZIZ = new C1886460z57();
    public static final boolean LIZJ;

    @Override // X.AbstractC1886330z4u
    public final String LIZIZ() {
        return "host_dynamic_opt_middleware";
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    static {
        /*
            X.0vk1 r0 = new X.0vk1
            r0.<init>()
            X.C1886450z56.LIZ = r0
            X.0z57 r0 = new X.0z57
            r0.<init>()
            X.C1886450z56.LIZIZ = r0
            com.bytedance.android.ec.sdk.ECSdk r1 = com.bytedance.android.ec.sdk.ECSdk.INSTANCE
            java.lang.Class<com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService> r0 = com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService.class
            java.lang.Object r0 = r1.getService(r0)
            com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService r0 = (com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService) r0
            if (r0 == 0) goto L46
            X.0z1C r0 = r0.getEcHostDynamicOptConfig()
            if (r0 == 0) goto L46
            boolean r0 = r0.getEnable()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r1 = 0
            if (r0 == 0) goto L37
            boolean r0 = r2.booleanValue()
            if (r0 != 0) goto L42
        L37:
            X.02Yf r0 = com.bytedance.android.ec.core.imagex.opt.HostReplaceConfig.LIZIZ
            r0.getClass()
            boolean r0 = X.C648602Yf.LIZ()
            if (r0 == 0) goto L43
        L42:
            r1 = 1
        L43:
            X.C1886450z56.LIZJ = r1
            return
        L46:
            r2 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886450z56.<clinit>():void");
    }

    @Override // X.AbstractC1886330z4u
    public final void LIZ(C1886380z4z c1886380z4z, ImageUrlParser imageUrlParser) {
        InterfaceC1884030z1C ecHostDynamicOptConfig;
        String str;
        String str2;
        HostReplaceConfig hostReplaceConfig;
        String strLIZ;
        Intrinsics.checkNotNullParameter(imageUrlParser, "imageUrlParser");
        if (LIZJ && imageUrlParser.LJIL) {
            C648602Yf c648602Yf = HostReplaceConfig.LIZIZ;
            c648602Yf.getClass();
            if (C648602Yf.LIZ() && (hostReplaceConfig = (HostReplaceConfig) HostReplaceConfig.LIZJ.getValue(c648602Yf, C648602Yf.LIZ[0])) != null && (strLIZ = hostReplaceConfig.LIZ(c1886380z4z, imageUrlParser)) != null && imageUrlParser.LIZ(strLIZ, imageUrlParser.LJI)) {
                imageUrlParser.LJI = strLIZ;
            }
            C1758060vk1 c1758060vk1 = LIZ;
            c1758060vk1.getClass();
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) LIZIZ.getValue(c1758060vk1, C1758060vk1.LIZ[0]);
            if (iShoppingPerfOptService != null && (ecHostDynamicOptConfig = iShoppingPerfOptService.getEcHostDynamicOptConfig()) != null && ecHostDynamicOptConfig.getEnable() && (str = imageUrlParser.LJI) != null && (str2 = ecHostDynamicOptConfig.LIZIZ().get(ecHostDynamicOptConfig.LIZ(str))) != null && imageUrlParser.LIZ(str2, imageUrlParser.LJI)) {
                imageUrlParser.LJI = str2;
            }
        }
    }
}
