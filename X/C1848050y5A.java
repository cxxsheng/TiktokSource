package X;

import Y.ACallableS21S1100000_36;
import Y.ACallableS26S1200000_24;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS212S1100000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0y5A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1848050y5A extends BasicFastReplyAdapter {
    public final IMContact LJIIIIZZ;
    public final IImShareCallback LJIIIZ;
    public final C1848030y58 LJIIJ;
    public SharePackage LJIIJJI;

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final IMContact LJIILIIL() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final Bundle getBundle() {
        return this.LJIIJ.LJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final String getEnterFrom() {
        return this.LJIIJ.LJIILJJIL;
    }

    @Override // X.InterfaceC1848130y5I
    public String LJII() {
        Aweme aweme = this.LJIIJ.LIZ;
        if (aweme != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final boolean LJIIL() {
        return this.LJIIJ.LIZIZ.getCanShowClear();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIIZILJ() {
        IImShareCallback iImShareCallback;
        SharePackage sharePackage = this.LJIIJJI;
        if (sharePackage != null && (iImShareCallback = this.LJIIIZ) != null) {
            iImShareCallback.onShareCancel(sharePackage);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void onCreate() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getFamiliarFeed().LIZLLL(true);
        platformAbility.getFamiliar().LJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void onPause() {
        Bundle bundle = this.LJIIJ.LJ;
        if (bundle != null && bundle.getBoolean("close_relation_activity")) {
            EventBusWrapper.post(new C1839320xr5());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final boolean LJIILL() {
        if (!CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_familiar", "others_homepage"}), this.LJIIJ.LJIILJJIL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replyFriendsOpenPush not in right eventType, eventType is ");
            sb.append(this.LJIIJ.LJIILJJIL);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return false;
        }
        return this.LJIIJ.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIILLIIL() throws JSONException {
        String string;
        C1848030y58 c1848030y58 = this.LJIIJ;
        IMContact receiver = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        if (c1848030y58 != null) {
            Bundle bundle = c1848030y58.LJ;
            String conversationId = null;
            if (bundle != null && (string = bundle.getString("track_data")) != null && string.length() > 0) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (receiver instanceof IMUser) {
                        conversationId = ((IMUser) receiver).getUid();
                    } else if (receiver instanceof IMConversation) {
                        conversationId = ((IMConversation) receiver).getConversationId();
                    }
                    jSONObject.put("target_id", conversationId);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("message_edit_page_show", jSONObject, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "logShowEvent", "(Lcom/ss/android/ugc/aweme/im/service/model/FastReplyParams;Lcom/ss/android/ugc/aweme/im/service/model/IMContact;)V", "0");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.inp3.aw.imf2", "lse", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJI(e, false, false, 14);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LIZJ(String str) {
        Function1<? super String, Unit> function1 = this.LJIIJ.LJIIL;
        if (function1 != null) {
            function1.invoke(str);
        }
    }

    @Override // X.InterfaceC1848130y5I
    public final void LJI(View rootView) {
        IImShareCallback iImShareCallback;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1848060y5B.LIZ(this.LJIIJ.LJ, this.LJIIIIZZ, "cancel");
        SharePackage sharePackage = this.LJIIJJI;
        if (sharePackage != null && (iImShareCallback = this.LJIIIZ) != null) {
            iImShareCallback.onShareCancel(sharePackage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    @Override // X.InterfaceC1848130y5I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r9) {
        /*
            r8 = this;
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8.LJIJJLI(r9)
            android.view.View r1 = r8.LIZIZ
            if (r1 == 0) goto L32
            X.0y58 r0 = r8.LJIIJ
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.LIZ
            if (r4 == 0) goto L2a
            com.ss.android.ugc.aweme.share.ShareService r2 = com.ss.android.ugc.aweme.share.ShareServiceImpl.LIZIZ()
            android.content.Context r3 = r1.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r5 = 1
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = r2.parseAweme(r3, r4, r5, r6, r7)
            if (r0 != 0) goto L30
        L2a:
            java.lang.String r0 = "text"
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r0 = X.C0MPM.LIZ(r0)
        L30:
            r8.LJIIJJI = r0
        L32:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848050y5A.LIZ(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public void LJIIJJI(FragmentActivity fragmentActivity) {
        String string;
        Bundle bundle = this.LJIIJ.LJ;
        if (bundle != null && bundle.getBoolean("key_enable_share_panel_push_guide")) {
            PlatformAbility.LIZIZ.getLive().showDefaultNotificationSettingDialog(fragmentActivity, PermissionScene.SCENE_AFTER_LIVE_RESERVATION.getScene());
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getCommonFeed().LJJIJIIJI();
        Bundle bundle2 = this.LJIIJ.LJ;
        if (bundle2 != null && bundle2.getBoolean("notify_share_after_reply_dismiss")) {
            InterfaceC1844110xyo nearby = platformAbility.getNearby();
            Bundle bundle3 = this.LJIIJ.LJ;
            if (bundle3 != null) {
                string = bundle3.getString("enter_from");
            } else {
                string = null;
            }
            Aweme aweme = this.LJIIJ.LIZ;
            platformAbility.getNearby().LJ();
            nearby.LIZJ(string, aweme, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.BasicFastReplyAdapter, X.InterfaceC1848130y5I
    public final void LJIILJJIL(C1848160y5L fastData) {
        IMContact iMContact;
        IImShareCallback iImShareCallback;
        IMUser iMUser;
        Intrinsics.checkNotNullParameter(fastData, "fastData");
        if (fastData.LIZ() != null) {
            IMContact iMContact2 = this.LJIIIIZZ;
            String str = null;
            if ((iMContact2 instanceof IMUser) && (iMUser = (IMUser) iMContact2) != null) {
                String strLIZLLL = C1748520vUd.LIZLLL(iMUser);
                String strLIZ = fastData.LIZ();
                Intrinsics.checkNotNull(strLIZ);
                C16ET c16etLIZ = C1849460y7R.LIZ(strLIZ);
                C1849460y7R.LIZIZ(c16etLIZ, "online_board");
                Map map = (Map) this.LJII.getValue();
                if (map != null) {
                    str = (String) map.get("enter_from");
                }
                c16etLIZ.LIZJ.putExtra("enter_from", str);
                C1849460y7R.LIZLLL(c16etLIZ, iMUser.getUid(), iMUser.getSecUid());
                c16etLIZ.LJ("conversation_key", strLIZLLL);
                c16etLIZ.LIZJ.putExtra("transparent", true);
                c16etLIZ.LIZIZ();
            }
        }
        SharePackage sharePackage = this.LJIIJJI;
        if (sharePackage != null && (iMContact = this.LJIIIIZZ) != null && (iImShareCallback = this.LJIIIZ) != null) {
            iImShareCallback.onShareSuccessWithUser(sharePackage, CollectionsKt__CollectionsJVMKt.listOf(iMContact));
        }
    }

    @Override // X.InterfaceC1848130y5I
    public final Task<Boolean> LJIJI(String messageText) {
        Aweme aweme;
        String str;
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        C1848030y58 c1848030y58 = this.LJIIJ;
        if (c1848030y58 != null && (aweme = c1848030y58.LIZ) != null) {
            HashMap map = new HashMap();
            Map<String, String> map2 = c1848030y58.LJFF;
            String str2 = "";
            if (map2 == null || (str = map2.get("enter_method")) == null) {
                str = "";
            }
            map.put("enter_from", str);
            String authorUid = aweme.getAuthorUid();
            if (authorUid == null) {
                authorUid = "";
            }
            map.put("author_id", authorUid);
            String aid = aweme.getAid();
            if (aid != null) {
                str2 = aid;
            }
            map.put("group_id", str2);
            map.put("section_type", "message");
            map.put("event_type", "click_more_emoji");
            PlatformAbility.LIZIZ.getFamiliar().LJIILL();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("friend_interaction_section_click", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.aweme.ImFastReplyLogManager", "logEmojiClick", "(Lcom/ss/android/ugc/aweme/im/service/model/FastReplyParams;)V", "0");
        }
        C1848060y5B.LIZIZ(this.LJIIJ, "fast_emoji");
        return LJIL(messageText, null);
    }

    @Override // X.InterfaceC1848130y5I
    public final void LJIIIZ(InputEditPanel inputEditPanel, Function0<Unit> function0) {
        if (inputEditPanel != null) {
            KeyboardUtils.dismissKeyboard(inputEditPanel.getIInputPanelView().LIZLLL());
        }
        if (function0 != null) {
            function0.invoke();
        }
        PlatformAbility.LIZIZ.getFamiliarFeed().LIZLLL(false);
    }

    @Override // X.InterfaceC1848130y5I
    public final Task<Boolean> LJIIJ(String messageText, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        C1848060y5B.LIZIZ(this.LJIIJ, "text");
        return LJIL(messageText, map);
    }

    public final Task<Boolean> LJIL(String str, Map<String, String> map) {
        IImShareCallback iImShareCallback;
        String aid;
        boolean z;
        Map<String, String> linkedHashMap = this.LJIIJ.LJFF;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        C1848060y5B.LIZ(this.LJIIJ.LJ, this.LJIIIIZZ, "send");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.put("fast_reply_type", "text");
        IMContact iMContact = this.LJIIIIZZ;
        if (iMContact != null) {
            ImTask.callInBackground("ImFastReplyLogManager_logMobSendEmoji", new ACallableS26S1200000_24(iMContact, linkedHashMap, str, 4));
        }
        Bundle bundle = this.LJIIJ.LJ;
        boolean z2 = true;
        if (bundle != null && bundle.getBoolean("authorized_sharing")) {
            PlatformAbility.LIZIZ.getPrivacy().LJIIIZ(this.LJIIJ.LIZ, CollectionsKt__CollectionsKt.mutableListOf(this.LJIIIIZZ), new ALambdaS212S1100000_36(this, str, 29));
        } else {
            Intrinsics.checkNotNullExpressionValue(Task.call(new ACallableS21S1100000_36(this, str, 4)), "call(...)");
        }
        this.LJIIJ.LJFF = linkedHashMap;
        if (Intrinsics.areEqual(linkedHashMap.get("enter_method"), "mention_fast_reply")) {
            TrackerAttributionWrapper.LIZLLL("mention_send_msg_from_panel", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.FastChatReplyAdapter", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.fastreply.FastChatReplyAdapter", "sendMsg", "(Ljava/lang/String;Ljava/util/Map;)Lbolts/Task;", "0");
            StringBuilder sb = new StringBuilder("aweme ");
            Aweme aweme = this.LJIIJ.LIZ;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(" send unread mention reply msg");
            CrashlyticsWrapper.log(6, "UnreadMentionUtils", sb.toString());
            if (this.LJIIJJI == null || this.LJIIIZ == null) {
                StringBuilder sb2 = new StringBuilder("sharePackage is null: ");
                if (this.LJIIJJI == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                sb2.append(", imShareCallback is null: ");
                if (this.LJIIIZ != null) {
                    z2 = false;
                }
                sb2.append(z2);
                sb2.append(", this is ");
                sb2.append(hashCode());
                CrashlyticsWrapper.log(6, "FastChatReplyAdapter", sb2.toString());
            }
        }
        SharePackage sharePackage = this.LJIIJJI;
        if (sharePackage != null && (iImShareCallback = this.LJIIIZ) != null) {
            iImShareCallback.onPreShare(sharePackage);
        }
        Task<Boolean> taskForResult = Task.forResult(Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
        return taskForResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1848050y5A(C1848030y58 replyParams, IMContact receiver, IImShareCallback iImShareCallback) {
        super(replyParams);
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        this.LJIIIIZZ = receiver;
        this.LJIIIZ = iImShareCallback;
        this.LJIIJ = replyParams;
        IMContact iMContact = this.LJIIIIZZ;
        C1744080vNT.LIZ(iMContact, C1748520vUd.LIZLLL(iMContact), LinkScene.FAST_CHAT);
    }
}
