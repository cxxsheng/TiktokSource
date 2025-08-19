package com.bytedance.android.annie.business.container.view;

import X.AbstractC1432180nGP;
import X.C1538880q2V;
import X.C1539170q2y;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.container.fragment.flavor.fail.FailSubFragmentProxy;
import com.bytedance.android.anniex.base.container.IContainer;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CustomViewUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZIZ(Context context, String bizKey, Function1 function1, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AbstractC1432180nGP abstractC1432180nGPLIZIZ = C1538880q2V.LIZIZ(new C1539170q2y(0), parent, context, bizKey);
        if (function1 != null) {
            function1.invoke(abstractC1432180nGPLIZIZ);
        }
        View viewLIZIZ = abstractC1432180nGPLIZIZ.LIZIZ();
        abstractC1432180nGPLIZIZ.LIZLLL();
        return viewLIZIZ;
    }

    public static View LIZ(ViewGroup parent, Context context, IContainer iContainer, Map params, String bizKey) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        FailSubFragmentProxy failSubFragmentProxyLIZ = C1538880q2V.LIZ(parent, context, params, bizKey);
        View viewLIZIZ = failSubFragmentProxyLIZ.LIZIZ();
        failSubFragmentProxyLIZ.LJFF(viewLIZIZ, new ALambdaS862S0100000_31(iContainer, 10));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._4_d_res_0x7f0aca69);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(iContainer, 35));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.h6f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS16S0200000_2(iContainer, failSubFragmentProxyLIZ, 7));
        }
        return viewLIZIZ;
    }
}
