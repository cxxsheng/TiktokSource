package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.IncentiveContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MM5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MM5 extends C0MM6 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MM5(Message msg) {
        super(null, msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100028)) {
            return new C1705140uMf(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, IncentiveContent.class, true);
        if (eachMsg.getMsgType() == 138 && baseContent != null && baseContent.getType() == 13802) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        UrlModel avatarThumb;
        UrlModel avatarThumb2;
        IncentiveContent incentiveContent = (IncentiveContent) baseContent;
        if (incentiveContent != null && !incentiveContent.isInviteCard()) {
            ArrayList arrayList = new ArrayList();
            IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(C1723450uqC.LIZ().LJII(this.LIZ.getConversationId()), "IncentiveChatInviteData");
            if (iMUserLJIJJLI != null && (avatarThumb2 = iMUserLJIJJLI.getAvatarThumb()) != null) {
                arrayList.add(new C1746200vQt(avatarThumb2, null, null, null, null, false, false, null, null, false, null, null, 8190));
            }
            IMUser iMUserFromUser = IMUser.Companion.fromUser(C0FQE.LIZIZ());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = iMUserFromUser.getUid();
            c0ff8.LIZ.LIZIZ = iMUserFromUser.getSecUid();
            c0ff8.LIZ.LJ = "IncentiveChatInviteData";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(c0ff8.LIZ);
            if (iMUserLJJIFFI != null && (avatarThumb = iMUserLJJIFFI.getAvatarThumb()) != null) {
                arrayList.add(new C1746200vQt(avatarThumb, null, null, null, null, false, false, null, null, false, null, null, 8190));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
