package X;

import O.O;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.group.fansgroup.viewmodel.AnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.SubscribeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommonLinkCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.NoticeRequest;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.WebcastAnnouncementRequest;
import com.ss.android.ugc.aweme.im.sdk.group.model.GroupAnnouncementExtra;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753330vcO extends ViewModel implements Observer<InfoOtherResponse> {
    public static final /* synthetic */ int j = 0;
    public LifecycleOwner b;
    public boolean f;
    public String a = "";
    public WebcastAnnouncementInfo c = new WebcastAnnouncementInfo();
    public final MutableLiveData<AnnouncementInfo> d = new MutableLiveData<>();
    public final MutableLiveData<AnnouncementInfo> e = new MutableLiveData<>();
    public NoticeRequest g = new NoticeRequest();
    public WebcastAnnouncementRequest h = new WebcastAnnouncementRequest();
    public boolean i = true;

    public final void Zk1() {
        GroupAnnouncementExtra groupAnnouncementExtraLIZIZ;
        CommonLinkCardContent commonLinkCardContentLJJIZ;
        long updateTime;
        long cancelTopTime;
        ConversationCoreInfo coreInfo;
        String notice;
        String notice2;
        String updateUserId;
        ConversationCoreInfo coreInfo2;
        if (!this.f) {
            return;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        if (!GroupConfigsManager.LJJLIIJ(conversationLJII)) {
            this.e.setValue(null);
            return;
        }
        if (conversationLJII != null) {
            groupAnnouncementExtraLIZIZ = C553540Lgb.LIZIZ(conversationLJII);
            commonLinkCardContentLJJIZ = ConversationExtKt.LJJIZ(conversationLJII);
        } else {
            groupAnnouncementExtraLIZIZ = null;
            commonLinkCardContentLJJIZ = null;
        }
        if (groupAnnouncementExtraLIZIZ != null) {
            updateTime = groupAnnouncementExtraLIZIZ.getUpdateTime();
        } else {
            updateTime = 0;
        }
        long noticeUpdateTime = this.g.getNoticeUpdateTime();
        if (groupAnnouncementExtraLIZIZ != null) {
            cancelTopTime = groupAnnouncementExtraLIZIZ.getCancelTopTime();
        } else {
            cancelTopTime = 0;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GroupAnnouncementServiceLogic;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTime:");
        sb.append(updateTime);
        sb.append(", lastUpdateTime(lastSeeTime):");
        sb.append(noticeUpdateTime);
        sb.append(", cancelTopTime:");
        sb.append(cancelTopTime);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        if (cancelTopTime > updateTime) {
            IMLog2.LJIIL(iMModuleTag, "check out cancelTopTime > updateTime, so cancelTop");
            this.e.setValue(null);
            return;
        }
        if (updateTime != 0 && updateTime != noticeUpdateTime && conversationLJII != null && (coreInfo = conversationLJII.getCoreInfo()) != null && (notice = coreInfo.getNotice()) != null && C1748690vUu.LIZ(notice)) {
            AnnouncementInfo announcementInfo = new AnnouncementInfo();
            String str = "";
            if (conversationLJII == null || (coreInfo2 = conversationLJII.getCoreInfo()) == null || (notice2 = coreInfo2.getNotice()) == null) {
                notice2 = "";
            }
            announcementInfo.setContent(notice2);
            announcementInfo.setUpdateTime(updateTime);
            if (groupAnnouncementExtraLIZIZ != null && (updateUserId = groupAnnouncementExtraLIZIZ.getUpdateUserId()) != null) {
                str = updateUserId;
            }
            announcementInfo.setUpdateUserId(str);
            announcementInfo.setType(0);
            announcementInfo.setLinkContent(commonLinkCardContentLJJIZ);
            this.d.setValue(announcementInfo);
            this.e.setValue(announcementInfo);
            return;
        }
        this.e.setValue(null);
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: al1, reason: merged with bridge method [inline-methods] */
    public final void onChanged(InfoOtherResponse rsp) {
        WebcastAnnouncementInfo webcastAnnouncementInfoLIZ;
        Long announcementId;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        if (!this.i) {
            return;
        }
        this.i = false;
        this.f = true;
        C1753350vcQ c1753350vcQLJJZZIII = rsp.LJJZZIII();
        if (c1753350vcQLJJZZIII != null && (webcastAnnouncementInfoLIZ = c1753350vcQLJJZZIII.LIZ()) != null && this.f && (announcementId = webcastAnnouncementInfoLIZ.getAnnouncementId()) != null) {
            announcementId.longValue();
            long announcementId2 = this.h.getAnnouncementId();
            Long announcementId3 = webcastAnnouncementInfoLIZ.getAnnouncementId();
            if (announcementId3 == null || announcementId2 != announcementId3.longValue() || !TextUtils.equals(webcastAnnouncementInfoLIZ.getContent(), this.h.getContent())) {
                WebcastAnnouncementRequest webcastAnnouncementRequest = new WebcastAnnouncementRequest();
                Long announcementId4 = webcastAnnouncementInfoLIZ.getAnnouncementId();
                long jLongValue3 = 0;
                if (announcementId4 != null) {
                    jLongValue = announcementId4.longValue();
                } else {
                    jLongValue = 0;
                }
                webcastAnnouncementRequest.setAnnouncementId(jLongValue);
                webcastAnnouncementRequest.setContent(webcastAnnouncementInfoLIZ.getContent());
                this.h = webcastAnnouncementRequest;
                MutableLiveData<AnnouncementInfo> mutableLiveData = this.d;
                AnnouncementInfo announcementInfo = new AnnouncementInfo();
                Long announcementId5 = webcastAnnouncementInfoLIZ.getAnnouncementId();
                if (announcementId5 != null) {
                    jLongValue2 = announcementId5.longValue();
                } else {
                    jLongValue2 = 0;
                }
                announcementInfo.setAnnouncementId(jLongValue2);
                Long scheduleTime = webcastAnnouncementInfoLIZ.getScheduleTime();
                if (scheduleTime != null) {
                    jLongValue3 = scheduleTime.longValue();
                }
                announcementInfo.setLiveTime(jLongValue3);
                String content = webcastAnnouncementInfoLIZ.getContent();
                if (content == null) {
                    content = "";
                }
                announcementInfo.setContent(content);
                announcementInfo.setType(1);
                mutableLiveData.setValue(announcementInfo);
                SubscribeInfo subscribeInfo = webcastAnnouncementInfoLIZ.getSubscribeInfo();
                if (subscribeInfo != null) {
                    subscribeInfo.setLocalAvatarUrl(C20847116bC.LIZ(subscribeInfo.getSubscribeList()));
                }
                this.c = webcastAnnouncementInfoLIZ;
                return;
            }
        }
        Zk1();
    }

    public final void Yk1(LifecycleOwner lifecycleOwner, String conversationId, String groupOwnerId) {
        WebcastAnnouncementRequest webcastAnnouncementRequest;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(groupOwnerId, "groupOwnerId");
        this.b = lifecycleOwner;
        this.a = conversationId;
        NoticeRequest noticeRequestLJJIJIIJI = C1754050vdY.LJ().LJJIJIIJI(conversationId);
        if (noticeRequestLJJIJIIJI == null) {
            noticeRequestLJJIJIIJI = new NoticeRequest();
        }
        this.g = noticeRequestLJJIJIIJI;
        try {
            webcastAnnouncementRequest = (WebcastAnnouncementRequest) GsonUtil.LJ(WebcastAnnouncementRequest.class, C1754050vdY.LJ().LIZ.getString(O.C("key_last_live_announcement_info", conversationId), ""));
            if (webcastAnnouncementRequest == null) {
                webcastAnnouncementRequest = new WebcastAnnouncementRequest();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "glaslivann2i", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("getLastGroupAnnouncementInfo", e.getMessage()));
            webcastAnnouncementRequest = new WebcastAnnouncementRequest();
        }
        this.h = webcastAnnouncementRequest;
    }
}
