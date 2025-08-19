package com.bytedance.android.live.revlink.link.biz.component;

import X.C20523015Cf;
import X.C20900316jm;
import X.C20921616nD;
import X.C20926216nx;
import X.C21198317qk;
import X.C21223317um;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.AlertBizType;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleRejectMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiPKLauncherComponent$attach$2 extends FunctionReferenceImpl implements Function1<C20921616nD, Unit> {
    public MultiPKLauncherComponent$attach$2(Object obj) {
        super(1, obj, MultiPKLauncherComponent.class, "onBattleRejectMsg", "onBattleRejectMsg(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/launcher/IPkAnchorLauncher$BattleReplyEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20921616nD c20921616nD) {
        invoke2(c20921616nD);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20921616nD c20921616nD) {
        String prompt;
        ILinkMicBattleRejectMessage iLinkMicBattleRejectMessage;
        ILinkMicBattleRejectMessage iLinkMicBattleRejectMessage2;
        MultiPKLauncherComponent multiPKLauncherComponent = (MultiPKLauncherComponent) this.receiver;
        multiPKLauncherComponent.getClass();
        String strLIZ = C20523015Cf.LIZ(multiPKLauncherComponent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBattleRejectMsg, promote: ");
        if (c20921616nD != null && (iLinkMicBattleRejectMessage2 = c20921616nD.LIZ) != null) {
            prompt = iLinkMicBattleRejectMessage2.getPrompt();
        } else {
            prompt = null;
        }
        sb.append(prompt);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        if (c20921616nD != null && (iLinkMicBattleRejectMessage = c20921616nD.LIZ) != null) {
            if (!StringsKt__StringsKt.isBlank(iLinkMicBattleRejectMessage.getPrompt())) {
                String strLIZ2 = C20523015Cf.LIZ(multiPKLauncherComponent);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onBattleRejectMsg, toast with promote ");
                sb2.append(iLinkMicBattleRejectMessage.getPrompt());
                C21223317um.LIZJ(4, strLIZ2, StringBuilderCache.release(sb2), null);
                C21198317qk.LIZIZ(iLinkMicBattleRejectMessage.getPrompt(), 0);
            } else {
                C21223317um.LIZJ(4, C20523015Cf.LIZ(multiPKLauncherComponent), "onBattleRejectMsg, toast with promote fix ttlive_live_interact_battle_invite_reject", null);
                C21198317qk.LIZ(R.string.__res_0x7f11a1d8, 0);
            }
            C20926216nx c20926216nxLJJ = C20900316jm.LJJ(multiPKLauncherComponent);
            c20926216nxLJJ.getClass();
            c20926216nxLJJ.LIZLLL = "";
            multiPKLauncherComponent.a.mj0().LIZLLL(AlertBizType.BattleInvite);
        }
    }
}
