package com.bytedance.android.live.liveinteract.digitavatar.videoavatar;

import X.C1634230sWI;
import X.C310650Bzo;
import X.C311320C2d;
import X.InterfaceC1616790s4A;
import X.InterfaceC918970Zue;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DigitAvatarEmojiController {
    public final DigitAvatarMsgController LIZ;

    public DigitAvatarEmojiController(DigitAvatarMsgController avatarMsgController, LifecycleOwner lifecycleOwner) {
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue;
        Intrinsics.checkNotNullParameter(avatarMsgController, "avatarMsgController");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = avatarMsgController;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AFl1.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent.as(C1634230sWI.LJFF(lifecycleOwner))) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 98), 47), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(42), 47));
        }
    }
}
