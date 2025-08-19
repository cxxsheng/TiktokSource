package com.aweme.im.platform.host.business.crossplatform.jsruntime;

import X.C1735880vAF;
import X.InterfaceC1738630vEg;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS32S1110000_34;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class IMJsRuntimeAbilityImpl implements InterfaceC1738630vEg {
    public static final IMJsRuntimeAbilityImpl LIZ = new IMJsRuntimeAbilityImpl();

    public final Class<? extends RipsServiceLogic> LIZIZ() {
        if (IMJsRuntimeSettings.LIZ().LIZIZ() == 1) {
            return ChatRoomJsRuntimeLogic.class;
        }
        return null;
    }

    public final void LIZJ() {
        C1735880vAF.LIZ(null, "im_enter_message_page", true, null, 8);
    }

    public final void LIZLLL(BaseNotice baseNotice) {
        List<Integer> listLIZJ = IMJsRuntimeSettings.LIZ().LIZJ();
        if (listLIZJ != null && listLIZJ.contains(Integer.valueOf(baseNotice.getType()))) {
            IMJsRuntimeManagerKt.LIZ(new ALambdaS32S1110000_34((Function0) new ALambdaS865S0100000_34(baseNotice, 1), (Function0<? extends JSONObject>) "im_notice_message_cell_appear", (String) false, false));
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMJsRuntime notice type = ");
        sb.append(baseNotice.getType());
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1738630vEg
    public final void LIZ(String event, Function0 function0, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        IMJsRuntimeManagerKt.LIZ(new ALambdaS32S1110000_34((Function0) new ALambdaS835S0100000_4(function0, (Function0<? extends JSONObject>) 1), (Function0<? extends JSONObject>) event, (String) z, false));
    }
}
