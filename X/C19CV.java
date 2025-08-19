package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.19CV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19CV extends C19CX {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    public final int LIZLLL(Context context, double d) {
        return (int) ((d / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int LIZIZ(Context context, Context context2) {
        boolean z;
        if (context == null) {
            context = context2;
        }
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
        int iLIZLLL = LIZLLL(context, screenUtils.getScreenWidth(context));
        int iLIZLLL2 = LIZLLL(context, screenUtils.getScreenHeight(context));
        if (z) {
            return Math.min(iLIZLLL, iLIZLLL2);
        }
        return Math.max(iLIZLLL, iLIZLLL2);
    }

    public final C19CY LIZ(Activity activity, Context context) {
        boolean z;
        if (activity != null) {
            if (activity.getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            int iLIZLLL = LIZLLL(context, context.getResources().getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Rect());
            int iLIZLLL2 = LIZLLL(activity, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getHeight());
            int iLIZLLL3 = LIZLLL(context, r5.top);
            int iLIZLLL4 = LIZLLL(context, r5.bottom);
            if (iLIZLLL2 == 0 && iLIZLLL3 == 0) {
                iLIZLLL4 += iLIZLLL;
            }
            int iMax = Math.max(LIZIZ(activity, context) - iLIZLLL4, 0);
            if (z) {
                C19CY c19cy = (C19CY) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C19CY.class));
                c19cy.setMarginLeft(Integer.valueOf(iLIZLLL));
                c19cy.setMarginRight(Integer.valueOf(iMax));
                c19cy.setMarginTop(0);
                c19cy.setMarginBottom(0);
                return c19cy;
            }
            C19CY c19cy2 = (C19CY) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C19CY.class));
            c19cy2.setMarginTop(Integer.valueOf(iLIZLLL));
            c19cy2.setMarginBottom(Integer.valueOf(iMax));
            c19cy2.setMarginRight(0);
            c19cy2.setMarginLeft(0);
            return c19cy2;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00af  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r21, X.C19CZ r22, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock<X.C19CW> r23) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19CV.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, X.19CZ, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
