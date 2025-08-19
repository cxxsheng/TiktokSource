package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.052Q, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C052Q {
    public static final C052Q LIZ = new C052Q();

    public static CommonItemView LIZ(C052Q c052q, Context context, String str, Function0 getList) {
        c052q.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getList, "getList");
        ACListenerS16S0200000_2 aCListenerS16S0200000_2 = new ACListenerS16S0200000_2(context, getList, 406);
        CommonItemView commonItemView = new CommonItemView(context, null);
        commonItemView.setLeftText(str);
        commonItemView.setRightText(null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, aCListenerS16S0200000_2);
        return commonItemView;
    }

    public static CommonItemView LIZIZ(C052Q c052q, Context context, String str, String str2, ACListenerS40S0100000_2 aCListenerS40S0100000_2, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            aCListenerS40S0100000_2 = null;
        }
        c052q.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        CommonItemView commonItemView = new CommonItemView(context, null);
        commonItemView.setLeftText(str);
        commonItemView.setRightText(str2);
        if (aCListenerS40S0100000_2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, aCListenerS40S0100000_2);
            return commonItemView;
        }
        commonItemView.setRightIconRes(0);
        return commonItemView;
    }
}
