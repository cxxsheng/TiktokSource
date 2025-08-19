package com.bytedance.android.live.revlink.link.biz.component;

import X.C1639270seQ;
import X.C20900316jm;
import X.C20970316v4;
import X.C21223317um;
import X.InterfaceC20971716vI;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class AudioPunishComponent$attach$2 extends FunctionReferenceImpl implements Function1<IAnchorLinkUserList, Unit> {
    public AudioPunishComponent$attach$2(Object obj) {
        super(1, obj, AudioPunishComponent.class, "onMetaDataChange", "onMetaDataChange(Lcom/bytedance/android/livesdk/link/model/IAnchorLinkUserList;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IAnchorLinkUserList iAnchorLinkUserList) {
        invoke2(iAnchorLinkUserList);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IAnchorLinkUserList iAnchorLinkUserList) {
        IAudioPunishInfo audioPunishInfo;
        C20970316v4 c20970316v4;
        String strLIZ;
        InterfaceC20971716vI interfaceC20971716vILJJLIIIJ;
        IBaseUser owner;
        AudioPunishComponent audioPunishComponent = (AudioPunishComponent) this.receiver;
        audioPunishComponent.getClass();
        if (iAnchorLinkUserList != null && (audioPunishInfo = iAnchorLinkUserList.getAudioPunishInfo()) != null && (c20970316v4 = audioPunishComponent.g) != null) {
            c20970316v4.LIZ(audioPunishInfo);
            if (audioPunishInfo.getRemainSeconds() > 0) {
                String userId = audioPunishInfo.getUserId();
                IRoom iRoom = c20970316v4.c;
                if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                    strLIZ = C1639270seQ.LIZ(owner);
                } else {
                    strLIZ = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(String.valueOf(userId), String.valueOf(strLIZ));
                if (!zAreEqual && (interfaceC20971716vILJJLIIIJ = C20900316jm.LJJLIIIJ(c20970316v4)) != null) {
                    interfaceC20971716vILJJLIIIJ.LIZ("double_mute_status", "2");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleLinkmicListPunish isSelfPunish = ");
                sb.append(zAreEqual);
                sb.append(", remainSeconds = ");
                sb.append(audioPunishInfo.getRemainSeconds());
                C21223317um.LIZLLL("audio_punish", StringBuilderCache.release(sb));
            }
        }
    }
}
