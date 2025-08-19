package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils;

import O.O;
import X.AnonymousClass0701;
import X.C07SS;
import X.C07SV;
import X.C1640906Nw;
import X.C1704406f9;
import X.InterfaceC1702406ep;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS14S0010000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayDanmakuUtilsKt {
    public static final int LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(O.C("#", str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.ut.rep97", "gtcolint3", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static final boolean LIZLLL(C07SS c07ss) {
        List<String> listLIZJ;
        Intrinsics.checkNotNullParameter(c07ss, "<this>");
        ILandscapeAreaCommon landscapeAreaCommon = c07ss.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null && landscapeAreaCommon.getShowFontColor() && (listLIZJ = c07ss.LIZJ()) != null && listLIZJ.size() > 1) {
            return true;
        }
        return false;
    }

    public static final int LIZ(C07SS c07ss, C07SV danmakuSettingConfig) {
        String str;
        Intrinsics.checkNotNullParameter(c07ss, "<this>");
        Intrinsics.checkNotNullParameter(danmakuSettingConfig, "danmakuSettingConfig");
        List<String> listLIZJ = c07ss.LIZJ();
        if (listLIZJ != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
            return LIZJ(str);
        }
        return -1;
    }

    public static final CharSequence LIZIZ(C07SS c07ss, C07SV danmakuSettingConfig) {
        Intrinsics.checkNotNullParameter(c07ss, "<this>");
        Intrinsics.checkNotNullParameter(danmakuSettingConfig, "danmakuSettingConfig");
        return AnonymousClass0701.LJ().LIZIZ(c07ss.getChatContent(), danmakuSettingConfig.LIZ.LIZIZ);
    }

    public static final void LJ(DataCenter dataCenter, boolean z) {
        InterfaceC1702406ep<C1640906Nw> interfaceC1702406epRl1;
        if (dataCenter == null) {
            return;
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1702406epRl1 = replayDataContextLIZIZ.rl1()) != null) {
            interfaceC1702406epRl1.LIZ(new ALambdaS14S0010000_3(z, 2));
        }
    }
}
