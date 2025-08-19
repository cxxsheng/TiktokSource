package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.voicechat.stage.AudioChatStageEventType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q35, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q35 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJII() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", Integer.valueOf(AudioChatStageEventType.STAGE_UPDATE_POSITION.ordinal()));
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("audiochat_stage", jsonObject, "audiochat_stage", false);
        }
    }

    public static boolean LIZJ(IRoom iRoom) {
        if (iRoom == null) {
            return false;
        }
        return Intrinsics.areEqual(iRoom.getAnchorAbValue("audio_1v8_stage_enlarge"), ProfileManager.VERSION);
    }

    public static boolean LIZLLL(IRoom iRoom) {
        if (iRoom == null) {
            return false;
        }
        return Intrinsics.areEqual(iRoom.getAnchorAbValue("audio_double_enlarge_enable"), ProfileManager.VERSION);
    }

    public static boolean LIZ(Integer num, boolean z) {
        if (num != null) {
            if ((num.intValue() == 27 || num.intValue() == 26 || num.intValue() == 30) && !z) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJI(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        sb.append(content);
        ALogger.i("AudioChatStage", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean LJFF(List<C0Q36> oldSeatLocationList, List<C0Q36> newSeatLocationList) {
        Intrinsics.checkNotNullParameter(oldSeatLocationList, "oldSeatLocationList");
        Intrinsics.checkNotNullParameter(newSeatLocationList, "newSeatLocationList");
        if (oldSeatLocationList.size() != newSeatLocationList.size()) {
            return false;
        }
        boolean z = false;
        for (C0Q36 c0q36 : newSeatLocationList) {
            if (c0q36.LIZIZ() >= 0 && c0q36.LIZIZ() < oldSeatLocationList.size()) {
                C0Q36 c0q362 = oldSeatLocationList.get(c0q36.LIZIZ());
                if (c0q362.LIZLLL() != c0q36.LIZLLL()) {
                    z = true;
                }
                if (c0q362.LJ() != c0q36.LJ()) {
                    z = true;
                }
                if (c0q362.LIZJ() != c0q36.LIZJ()) {
                    z = true;
                }
                if (c0q362.LIZ() == c0q36.LIZ()) {
                }
            }
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba A[SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Boolean, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig> LIZIZ(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r14, java.util.List<X.C0Q36> r15, java.util.Map<java.lang.Integer, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig> r16) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q35.LIZIZ(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig, java.util.List, java.util.Map):kotlin.Pair");
    }
}
