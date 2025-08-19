package X;

import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.notes.NotesInfo;
import com.ss.android.ugc.aweme.closefriends.notes.presenter.MomentNotesReadPresenter;
import com.ss.android.ugc.aweme.closefriends.notes.view.MomentNotesBubbleView;

/* renamed from: X.0mbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406910mbe {
    public static DuxBasicPanel LIZ;
    public static NotesInfo LIZIZ;
    public static boolean LIZJ;
    public static MomentNotesBubbleView LIZLLL;

    public static long LIZ() {
        long jLongValue;
        Long createTime;
        NotesInfo notesInfo = LIZIZ;
        if (notesInfo != null && (createTime = notesInfo.getCreateTime()) != null) {
            jLongValue = createTime.longValue();
        } else {
            jLongValue = 0;
        }
        if (String.valueOf(jLongValue).length() <= 10) {
            return jLongValue * 1000;
        }
        return jLongValue;
    }

    public static void LIZIZ() {
        String itemId;
        long jLongValue;
        Long createTime;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSelfRead aid = ");
        NotesInfo notesInfo = LIZIZ;
        String itemId2 = null;
        if (notesInfo != null) {
            itemId = notesInfo.getItemId();
        } else {
            itemId = null;
        }
        sb.append(itemId);
        StringBuilderCache.release(sb);
        NotesInfo notesInfo2 = LIZIZ;
        if (notesInfo2 != null) {
            itemId2 = notesInfo2.getItemId();
        }
        NotesInfo notesInfo3 = LIZIZ;
        if (notesInfo3 != null && (createTime = notesInfo3.getCreateTime()) != null) {
            jLongValue = createTime.longValue();
        } else {
            jLongValue = 0;
        }
        MomentNotesReadPresenter.LIZ(new C20693215rT(itemId2, jLongValue, AccountProxyService.userService().getCurUserId(), 0, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ() {
        /*
            com.ss.android.ugc.aweme.closefriends.notes.NotesInfo r0 = X.C1406910mbe.LIZIZ
            r1 = 1
            r6 = 0
            if (r0 == 0) goto Lc9
            int r0 = r0.getScope()
            if (r0 != r1) goto Lc9
            java.lang.String r4 = "moment"
        Le:
            com.ss.android.ugc.aweme.closefriends.notes.NotesInfo r0 = X.C1406910mbe.LIZIZ
            if (r0 == 0) goto Lc5
            java.lang.Integer r2 = r0.getNotesType()
            com.ss.android.ugc.aweme.usercenter.model.NotesType r0 = com.ss.android.ugc.aweme.usercenter.model.NotesType.TYPE_AUDIO
            int r1 = r0.getValue()
            if (r2 == 0) goto Lc5
            int r0 = r2.intValue()
            if (r0 != r1) goto Lc5
            java.lang.String r5 = "voice"
        L26:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl.LIZ()
            long r7 = r0.getServerTime()
            long r0 = LIZ()
            long r7 = r7 - r0
            r1 = 86400000(0x5265c00, double:4.2687272E-316)
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r0 <= 0) goto Lc1
            java.lang.String r3 = "0"
        L3c:
            java.lang.String r7 = "confirm_delete_video"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "my_notes_cell"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "to_mode"
            r2.appendParam(r0, r6)
            java.lang.String r1 = "aweme_type"
            r0 = 122(0x7a, float:1.71E-43)
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.closefriends.notes.NotesInfo r0 = X.C1406910mbe.LIZIZ
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r0.getItemId()
        L5d:
            java.lang.String r0 = "group_id"
            r2.appendParam(r0, r1)
            java.lang.String r1 = "pic_frame"
            java.lang.String r0 = "square"
            r2.appendParam(r1, r0)
            java.lang.String r0 = "moment_type"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "moment_privacy_status"
            r2.appendParam(r0, r4)
            java.lang.String r0 = "publish_today"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "delete_method"
            java.lang.String r0 = "delete"
            r2.appendParam(r1, r0)
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            com.ss.android.ugc.aweme.im.service.service.IExternalConversationService r1 = r0.getConversationService()
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r0 = r0.getCurUserId()
            java.lang.String r1 = r1.LJIJJ(r0)
            java.lang.String r0 = "conversation_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            java.util.Map r8 = r2.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.closefriends.notes.panel.NotesQuickActionPanel"
            java.lang.String r10 = "com.ss.android.ugc.aweme.closefriends.notes.panel.NotesQuickActionPanel"
            java.lang.String r11 = "sendDeleteMob"
            java.lang.String r12 = "()V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            return
        Lbf:
            r1 = 0
            goto L5d
        Lc1:
            java.lang.String r3 = "1"
            goto L3c
        Lc5:
            java.lang.String r5 = "notes"
            goto L26
        Lc9:
            java.lang.String r4 = "friend_moment"
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1406910mbe.LIZJ():void");
    }
}
