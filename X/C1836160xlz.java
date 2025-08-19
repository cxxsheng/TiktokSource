package X;

import com.bytedance.im.core.client.IMEnum;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0xlz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836160xlz {

    @SerializedName("group_id")
    public String LIZ = "";

    @SerializedName("group_name")
    public String LIZIZ = "";

    @SerializedName("group_icon")
    public String LIZJ = "";

    @SerializedName("group_member_count")
    public int LIZLLL;

    @SerializedName("item_auto_sync")
    public boolean LJ;

    public final IMConversation LIZ() {
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(this.LIZ);
        iMConversation.setConversationType(IMEnum.ConversationType.GROUP_CHAT);
        iMConversation.setConversationMemberCount(this.LIZLLL);
        iMConversation.setConversationName(this.LIZIZ);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(this.LIZJ));
        iMConversation.setConversationAvatar(urlModel);
        iMConversation.setFansGroup(true);
        iMConversation.setGroupType(2);
        iMConversation.setOpenItemAutoSync(this.LJ);
        iMConversation.setDefaultSelected(true);
        iMConversation.setType(1);
        return iMConversation;
    }
}
