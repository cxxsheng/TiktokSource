package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406280mad {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC1400690mRc interfaceC1400690mRc, boolean z, String playType) {
        String authorUid;
        String str;
        String strLJIIJJI;
        int awemeType;
        String str2;
        Aweme awemeLJII;
        Aweme awemeLJII2;
        Aweme awemeLJII3;
        Aweme awemeLJII4;
        Intrinsics.checkNotNullParameter(playType, "playType");
        Integer num = null;
        if (interfaceC1400690mRc != null && (awemeLJII4 = interfaceC1400690mRc.LJII()) != null) {
            authorUid = awemeLJII4.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (zAreEqual) {
            str = "my_notes_cell";
        } else {
            str = "notes_cell";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strLJIIJJI);
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid);
        if (interfaceC1400690mRc != null && (awemeLJII3 = interfaceC1400690mRc.LJII()) != null) {
            awemeType = awemeLJII3.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_host", str2);
        if (interfaceC1400690mRc != null) {
            awemeLJII = interfaceC1400690mRc.LJII();
        } else {
            awemeLJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(awemeLJII));
        if (interfaceC1400690mRc != null && (awemeLJII2 = interfaceC1400690mRc.LJII()) != null) {
            num = awemeLJII2.duration;
        }
        eventMapBuilderNewBuilder.appendParam("voice_duration", num);
        if (!z) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_autoplay", str3);
        eventMapBuilderNewBuilder.appendParam("play_type", playType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "mobVoiceMomentPlay", "(Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;ZLjava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r10, java.lang.String r11, com.ss.android.ugc.aweme.closefriends.notes.NotesInfo r12) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1406280mad.LIZ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.closefriends.notes.NotesInfo):void");
    }

    public static void LIZJ(InterfaceC1400690mRc interfaceC1400690mRc, long j, boolean z, String playType, int i) {
        String authorUid;
        String str;
        String strLJIIJJI;
        int awemeType;
        String str2;
        Aweme awemeLJII;
        Aweme awemeLJII2;
        Aweme awemeLJII3;
        Aweme awemeLJII4;
        Intrinsics.checkNotNullParameter(playType, "playType");
        Integer num = null;
        if (interfaceC1400690mRc != null && (awemeLJII4 = interfaceC1400690mRc.LJII()) != null) {
            authorUid = awemeLJII4.getAuthorUid();
        } else {
            authorUid = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(authorUid, AccountProxyService.userService().getCurUserId());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (zAreEqual) {
            str = "my_notes_cell";
        } else {
            str = "notes_cell";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (interfaceC1400690mRc != null) {
            strLJIIJJI = interfaceC1400690mRc.LJIIJJI();
        } else {
            strLJIIJJI = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", strLJIIJJI);
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid);
        if (interfaceC1400690mRc != null && (awemeLJII3 = interfaceC1400690mRc.LJII()) != null) {
            awemeType = awemeLJII3.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("is_host", str2);
        if (interfaceC1400690mRc != null) {
            awemeLJII = interfaceC1400690mRc.LJII();
        } else {
            awemeLJII = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", C1402410mUO.LIZLLL(awemeLJII));
        if (interfaceC1400690mRc != null && (awemeLJII2 = interfaceC1400690mRc.LJII()) != null) {
            num = awemeLJII2.duration;
        }
        eventMapBuilderNewBuilder.appendParam("voice_duration", num);
        if (!z) {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_autoplay", str3);
        eventMapBuilderNewBuilder.appendParam("play_type", playType);
        eventMapBuilderNewBuilder.appendParam("current_percent", i);
        eventMapBuilderNewBuilder.appendParam("play_time", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("voice_moment_play_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "com.ss.android.ugc.aweme.closefriends.notes.MomentNotesMob", "mobVoiceMomentPlayTime", "(Lcom/ss/android/ugc/aweme/closefriends/moment3/feed/model/aweme/MomentAweme;JZLjava/lang/String;I)V", "0");
    }
}
