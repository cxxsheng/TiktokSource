package com.bytedance.android.live.revlink.impl.multianchor.network;

import X.C173A;
import X.C210077172q;
import X.C210080172t;
import X.InterfaceC1095700eVh;
import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.ILinkerChangeMultiPkTabOrTeamInfoContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class MultiAnchorPkPanelIMWatcher$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public MultiAnchorPkPanelIMWatcher$attach$1(Object obj) {
        super(1, obj, C173A.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        IBattleConfigSetting iBattleConfigSettingLIZ;
        IMultiPKModeInfo multiPKModeInfo;
        InterfaceC1095700eVh interfaceC1095700eVh;
        InterfaceC1095700eVh interfaceC1095700eVh2;
        IMultiPKModeInfo multiPKModeInfo2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C173A c173a = (C173A) this.receiver;
        c173a.getClass();
        if (p0 instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) p0).castTo(ILinkerMessage.class);
            if (((int) iLinkerMessage.getType()) == 42) {
                ILinkerChangeMultiPkTabOrTeamInfoContent linkerChangeMultiPkTeamInfoContent = iLinkerMessage.getLinkerChangeMultiPkTeamInfoContent();
                IBattleConfigSetting iBattleConfigSetting = c173a.LIZ;
                if (linkerChangeMultiPkTeamInfoContent != null && (multiPKModeInfo2 = linkerChangeMultiPkTeamInfoContent.getMultiPKModeInfo()) != null) {
                    iBattleConfigSettingLIZ = C210077172q.LIZ(multiPKModeInfo2);
                } else {
                    iBattleConfigSettingLIZ = null;
                }
                if (C210080172t.LIZ(iBattleConfigSetting, iBattleConfigSettingLIZ) && linkerChangeMultiPkTeamInfoContent != null && (multiPKModeInfo = linkerChangeMultiPkTeamInfoContent.getMultiPKModeInfo()) != null) {
                    if (multiPKModeInfo.getModeTab() == 1 && (interfaceC1095700eVh2 = c173a.LIZJ) != null) {
                        interfaceC1095700eVh2.LIZ(multiPKModeInfo.getVersion());
                    }
                    Map<String, Long> revUserIdToTeamId = multiPKModeInfo.getRevUserIdToTeamId();
                    if (multiPKModeInfo.getModeTab() == 2 && revUserIdToTeamId != null && (interfaceC1095700eVh = c173a.LIZJ) != null) {
                        interfaceC1095700eVh.LIZJ(multiPKModeInfo.getVersion(), revUserIdToTeamId);
                    }
                }
            }
        }
    }
}
