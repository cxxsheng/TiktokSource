package X;

import com.bytedance.android.live.liveinteract.voicechat.dialog.TalkOnlineGuestClickOptionDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1236704lu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TalkOnlineGuestClickOptionDialog.Option.values().length];
        try {
            iArr[TalkOnlineGuestClickOptionDialog.Option.CHANGE_POSITION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.ch.ch.uti.InviteFriendsUtilKt$showInviteFriendsDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TalkOnlineGuestClickOptionDialog.Option.INVITE_FRIENDS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.ch.ch.uti.InviteFriendsUtilKt$showInviteFriendsDialog$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
