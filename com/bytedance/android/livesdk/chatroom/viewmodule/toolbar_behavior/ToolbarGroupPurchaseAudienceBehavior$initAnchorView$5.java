package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public /* synthetic */ class ToolbarGroupPurchaseAudienceBehavior$initAnchorView$5 extends FunctionReferenceImpl implements Function4<String, String, String, String, Unit> {
    public ToolbarGroupPurchaseAudienceBehavior$initAnchorView$5(Object obj) {
        super(4, obj, ToolbarGroupPurchaseAudienceBehavior.class, "openGoodsMp", "openGoodsMp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, String str3, String str4) {
        invoke2(str, str2, str3, str4);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str, String str2, String str3, String str4) {
        IHostLiveLocalLife iHostLiveLocalLifeLIZJ;
        String strLIZ;
        ToolbarGroupPurchaseAudienceBehavior toolbarGroupPurchaseAudienceBehavior = (ToolbarGroupPurchaseAudienceBehavior) this.receiver;
        if (toolbarGroupPurchaseAudienceBehavior.e != null && (iHostLiveLocalLifeLIZJ = toolbarGroupPurchaseAudienceBehavior.LIZJ()) != null) {
            DataCenter dataCenter = toolbarGroupPurchaseAudienceBehavior.b;
            if (dataCenter == null || (strLIZ = DataCenterExtensionsKt.LIZ(null, dataCenter)) == null) {
                strLIZ = "";
            }
            iHostLiveLocalLifeLIZJ.openMiniApp(strLIZ, toolbarGroupPurchaseAudienceBehavior.a, str, str2, str3, str4);
        }
    }
}
