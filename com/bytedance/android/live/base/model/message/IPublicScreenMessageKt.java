package com.bytedance.android.live.base.model.message;

import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class IPublicScreenMessageKt {
    public static final IPublicAreaCommon getPublicAreaCommon(IMessage iMessage) {
        IPublicScreenMessage iPublicScreenMessage;
        Intrinsics.checkNotNullParameter(iMessage, "<this>");
        if (!(iMessage instanceof IPublicScreenMessage) || (iPublicScreenMessage = (IPublicScreenMessage) iMessage) == null) {
            return null;
        }
        return iPublicScreenMessage.getOrInitPublicAreaCommon();
    }
}
