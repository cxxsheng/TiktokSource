package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704720uLz extends C577040MdP<ShareLiveContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704720uLz(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C1703590uKA(injectionAware, this);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        ShareLiveContent shareLiveContent = (ShareLiveContent) baseContent;
        if (shareLiveContent != null) {
            ArrayList arrayList = new ArrayList();
            UrlModel roomCover = shareLiveContent.getRoomCover();
            if (roomCover != null) {
                arrayList.add(new C1746200vQt(roomCover, null, null, null, null, false, false, "tag_cover", null, false, null, null, 8062));
            }
            UrlModel roomOwnerAvatar = shareLiveContent.getRoomOwnerAvatar();
            if (roomOwnerAvatar != null) {
                arrayList.add(new C1746200vQt(roomOwnerAvatar, null, null, null, null, false, false, "tag_avatar", null, false, null, null, 8062));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
