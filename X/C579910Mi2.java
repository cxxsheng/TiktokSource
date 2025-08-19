package X;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Mi2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579910Mi2 {
    public static boolean LIZLLL() {
        return DspMusicStateManager.LJ.getValue().booleanValue();
    }

    public static String LIZ(Message message) {
        DspMusicContent dspMusicContent;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (!(baseContentLIZ instanceof DspMusicContent) || (dspMusicContent = (DspMusicContent) baseContentLIZ) == null) {
            return null;
        }
        if ((LIZLLL() && dspMusicContent.getType() != 0) || (!LIZLLL() && dspMusicContent.getType() == 0)) {
            return dspMusicContent.getMusicId();
        }
        return C1729600v07.LJIILIIL(message);
    }

    public static String LIZIZ(DspMusicContent dspMusicContent) {
        Integer numValueOf;
        if (dspMusicContent == null || (numValueOf = Integer.valueOf(dspMusicContent.getType())) == null) {
            return null;
        }
        if (numValueOf.intValue() == 0) {
            return "dsp";
        }
        if (numValueOf.intValue() == 8700) {
            return "track";
        }
        if (numValueOf.intValue() != 8701) {
            return null;
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static boolean LJFF(Activity activity) {
        String localClassName;
        boolean z;
        if (activity != null) {
            localClassName = activity.getLocalClassName();
        } else {
            localClassName = null;
        }
        if (localClassName == null || (!StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "custom.MDCustomActivity", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) localClassName, (CharSequence) "MusicPlaylistVideoDownloadActivity", false, 2, (Object) null))) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (localClassName != null && (StringsKt__StringsJVMKt.startsWith$default(localClassName, "dsp.", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(localClassName, "miniluna.", false, 2, null))) {
                    z = true;
                } else {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static void LJI(Message message) {
        DspMusicContent dspMusicContent;
        String musicId;
        String musicName;
        String str;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        String musicAuthorName = null;
        if (baseContentLIZ instanceof DspMusicContent) {
            dspMusicContent = (DspMusicContent) baseContentLIZ;
        } else {
            dspMusicContent = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", "im_chat");
        eventMapBuilderNewBuilder.appendParam("mini_entrance", ProfileManager.VERSION);
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        eventMapBuilderNewBuilder.appendParam("media_type", LIZIZ(dspMusicContent));
        if (dspMusicContent != null) {
            musicId = dspMusicContent.getMusicId();
        } else {
            musicId = null;
        }
        eventMapBuilderNewBuilder.appendParam("media_id", musicId);
        if (dspMusicContent != null) {
            musicName = dspMusicContent.getMusicName();
        } else {
            musicName = null;
        }
        eventMapBuilderNewBuilder.appendParam("title_name", musicName);
        if (dspMusicContent != null) {
            musicAuthorName = dspMusicContent.getMusicAuthorName();
        }
        eventMapBuilderNewBuilder.appendParam("author_name", musicAuthorName);
        if (message != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_im_message_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager", "com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager$Companion", "logMusicMessageClick", "(Lcom/bytedance/im/core/model/Message;)V", "0");
    }

    public static void LJII(Message message) {
        DspMusicContent dspMusicContent;
        String musicId;
        String musicName;
        String str;
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        String musicAuthorName = null;
        if (baseContentLIZ instanceof DspMusicContent) {
            dspMusicContent = (DspMusicContent) baseContentLIZ;
        } else {
            dspMusicContent = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page", "im_chat");
        eventMapBuilderNewBuilder.appendParam("mini_entrance", ProfileManager.VERSION);
        Lazy<Boolean> lazy = DspMusicStateManager.LJ;
        eventMapBuilderNewBuilder.appendParam("media_type", LIZIZ(dspMusicContent));
        if (dspMusicContent != null) {
            musicId = dspMusicContent.getMusicId();
        } else {
            musicId = null;
        }
        eventMapBuilderNewBuilder.appendParam("media_id", musicId);
        if (dspMusicContent != null) {
            musicName = dspMusicContent.getMusicName();
        } else {
            musicName = null;
        }
        eventMapBuilderNewBuilder.appendParam("title_name", musicName);
        if (dspMusicContent != null) {
            musicAuthorName = dspMusicContent.getMusicAuthorName();
        }
        eventMapBuilderNewBuilder.appendParam("author_name", musicAuthorName);
        if (message != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("music_im_message_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager", "com.ss.android.ugc.aweme.im.sdk.chat.DspMusicStateManager$Companion", "logMusicMessageShow", "(Lcom/bytedance/im/core/model/Message;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.bytedance.im.core.model.Message r1, com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent r2) {
        /*
            boolean r0 = LIZLLL()
            if (r0 == 0) goto L17
            if (r2 == 0) goto L14
            int r0 = r2.getType()
            if (r0 == 0) goto L17
            java.lang.String r0 = r2.getMusicId()
        L12:
            if (r0 != 0) goto L16
        L14:
            java.lang.String r0 = ""
        L16:
            return r0
        L17:
            boolean r0 = LIZLLL()
            if (r0 != 0) goto L2a
            if (r2 == 0) goto L2a
            int r0 = r2.getType()
            if (r0 != 0) goto L2a
            java.lang.String r0 = r2.getMusicId()
            goto L12
        L2a:
            if (r1 == 0) goto L14
            java.lang.String r0 = X.C1729600v07.LJIILIIL(r1)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C579910Mi2.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.DspMusicContent):java.lang.String");
    }

    public static boolean LJ(Message message, DspMusicContent dspMusicContent) {
        if (message == null || dspMusicContent == null) {
            return false;
        }
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).useMiniLuna()) {
            if (dspMusicContent.getType() == 0 && C1729600v07.LJIILIIL(message) == null) {
                return false;
            }
        } else if (dspMusicContent.getType() != 0 && C1729600v07.LJIILIIL(message) == null) {
            return false;
        }
        String str = message.getLocalExt().get("dsp_play_status");
        if (str == null) {
            str = ProfileManager.VERSION;
        }
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }
}
