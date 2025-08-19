package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEnableCFMsgCardExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ApplyCloseFriendCardContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKW extends C577040MdP<ApplyCloseFriendCardContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKW(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 137 && IMEnableCFMsgCardExp.LIZIZ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MKX(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        UrlModel avatarThumb;
        UrlModel avatarThumb2;
        ArrayList arrayList = new ArrayList();
        IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(C1723450uqC.LIZ().LJII(this.LIZ.getConversationId()), "ApplyCloseFriendData");
        if (iMUserLJIJJLI != null && (avatarThumb2 = iMUserLJIJJLI.getAvatarThumb()) != null) {
            arrayList.add(new C1746200vQt(avatarThumb2, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = iMUserFromUser.getUid();
        c0ff8.LIZ.LIZIZ = iMUserFromUser.getSecUid();
        c0ff8.LIZ.LJ = "ApplyCloseFriendData";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
        if (iMUserLJJIFFI != null && (avatarThumb = iMUserLJJIFFI.getAvatarThumb()) != null) {
            arrayList.add(new C1746200vQt(avatarThumb, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        return arrayList;
    }
}
