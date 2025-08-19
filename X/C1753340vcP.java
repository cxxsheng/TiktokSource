package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.NoticeRequest;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import kotlin.Deprecated;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* renamed from: X.0vcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753340vcP extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public String a = "";
    public NoticeRequest b = new NoticeRequest();
    public final MutableLiveData<AnnouncementInfo> c = new MutableLiveData<>();

    public final void Yk1() {
        GroupAnnouncementExtra groupAnnouncementExtraLIZIZ;
        long updateTime;
        ConversationCoreInfo coreInfo;
        String notice;
        String notice2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (!GroupConfigsManager.LJJLIIJ(conversationLJII)) {
            return;
        }
        CommonLinkCardContent commonLinkCardContentLJJIZ = null;
        if (conversationLJII != null) {
            groupAnnouncementExtraLIZIZ = C553540Lgb.LIZIZ(conversationLJII);
            commonLinkCardContentLJJIZ = ConversationExtKt.LJJIZ(conversationLJII);
        } else {
            groupAnnouncementExtraLIZIZ = null;
        }
        if (groupAnnouncementExtraLIZIZ != null) {
            updateTime = groupAnnouncementExtraLIZIZ.getUpdateTime();
        } else {
            updateTime = 0;
        }
        long noticeUpdateTime = this.b.getNoticeUpdateTime();
        if (updateTime != 0 && updateTime != noticeUpdateTime && conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (notice = coreInfo.getNotice()) != null && C1748690vUu.LIZ(notice)) {
            MutableLiveData<AnnouncementInfo> mutableLiveData = this.c;
            AnnouncementInfo announcementInfo = new AnnouncementInfo();
            ConversationCoreInfo coreInfo2 = conversationLJII.getCoreInfo();
            if (coreInfo2 == null || (notice2 = coreInfo2.getNotice()) == null) {
                notice2 = "";
            }
            announcementInfo.setContent(notice2);
            announcementInfo.setUpdateTime(updateTime);
            announcementInfo.setType(0);
            announcementInfo.setLinkContent(commonLinkCardContentLJJIZ);
            mutableLiveData.setValue(announcementInfo);
        }
    }
}
