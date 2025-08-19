package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729720v0J {
    public static final String LIZ(ShareLiveContent shareLiveContent, String str) {
        Intrinsics.checkNotNullParameter(shareLiveContent, "<this>");
        return C579200Mgt.LIZJ("message_card.author.live", shareLiveContent.getRoomOwnerId(), shareLiveContent.getRoomSecOwnerId(), shareLiveContent.getRoomOwnerName(), str, null, 32);
    }

    @Deprecated(message = "use RefMsgHint.normalNameForScene instead")
    public static final String LIZIZ(RefMsgHint refMsgHint, String str, InterfaceC1712690uYq interfaceC1712690uYq) {
        Intrinsics.checkNotNullParameter(refMsgHint, "<this>");
        return C579200Mgt.LIZJ("message.ref_name", refMsgHint.getRefMsgUid(), null, refMsgHint.getNickname(), str, interfaceC1712690uYq, 4);
    }
}
