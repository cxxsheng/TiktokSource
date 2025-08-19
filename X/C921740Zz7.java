package X;

import androidx.collection.RenamedLruCache;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.monitor.LivePreviewTraceData;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921740Zz7 {
    public final String LIZ;
    public final Map<String, String> LIZIZ;
    public final LivePreviewTraceData.MaxSizeConcurrentLinkedQueue<Pair<String, String>> LIZJ;

    public C921740Zz7(Aweme aweme, String str) {
        Object objCreateFailure;
        Map<String, String> mapEmptyMap;
        boolean z;
        String string;
        String string2;
        String nickName;
        String previewIntro;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = str;
        RenamedLruCache<Long, C921740Zz7> renamedLruCache = LivePreviewTraceData.LIZ;
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            try {
                Pair[] pairArr = new Pair[20];
                boolean z2 = false;
                pairArr[0] = TuplesKt.to("enter_from_merge", str == null ? "empty" : str);
                String aid = aweme.getAid();
                String str2 = "";
                pairArr[1] = TuplesKt.to("aweme_id", aid == null ? "" : aid);
                String requestId = aweme.getRequestId();
                pairArr[2] = TuplesKt.to("request_id", requestId == null ? "" : requestId);
                pairArr[3] = TuplesKt.to("room_id", String.valueOf(roomLIZ.getId()));
                String anchorId = roomLIZ.getAnchorId();
                pairArr[4] = TuplesKt.to("anchor_id", anchorId == null ? "" : anchorId);
                PreviewExposeData previewExposeData = roomLIZ.exposeData;
                pairArr[5] = TuplesKt.to(MiPushMessage.KEY_TITLE, (previewExposeData == null || (previewIntro = previewExposeData.getPreviewIntro()) == null) ? "" : previewIntro);
                User owner = roomLIZ.getOwner();
                pairArr[6] = TuplesKt.to("nickname", (owner == null || (nickName = owner.getNickName()) == null) ? "" : nickName);
                PreviewExposeData previewExposeData2 = roomLIZ.exposeData;
                if (previewExposeData2 != null && previewExposeData2.getPreviewExtend() != null) {
                    z = true;
                } else {
                    z = false;
                }
                pairArr[7] = TuplesKt.to("has_extend_data", LivePreviewTraceData.LIZLLL(Boolean.valueOf(z)));
                LabelInfo labelInfo = roomLIZ.dynamicLabel;
                pairArr[8] = TuplesKt.to("first_label", (labelInfo == null || (string2 = Long.valueOf(labelInfo.getLabelType()).toString()) == null) ? "" : string2);
                LabelInfo labelInfo2 = roomLIZ.assistLabel;
                if (labelInfo2 != null && (string = Long.valueOf(labelInfo2.getLabelType()).toString()) != null) {
                    str2 = string;
                }
                pairArr[9] = TuplesKt.to("second_label", str2);
                pairArr[10] = TuplesKt.to("is_audio", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.isLiveTypeAudio())));
                pairArr[11] = TuplesKt.to("is_vr", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.isVrRoom())));
                pairArr[12] = TuplesKt.to("is_merge_vs", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.isMergeVSRoom())));
                pairArr[13] = TuplesKt.to("is_vs_live", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.isVsLive())));
                pairArr[14] = TuplesKt.to("is_first_show", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.isMergeFirstShow())));
                pairArr[15] = TuplesKt.to("is_mic_room", LivePreviewTraceData.LIZLLL(Boolean.valueOf(roomLIZ.hasMicRoomField())));
                PaidLiveData paidLiveData = roomLIZ.paidLiveData;
                if (paidLiveData != null && paidLiveData.paidType == 1) {
                    z2 = true;
                }
                pairArr[16] = TuplesKt.to("is_paid_live", LivePreviewTraceData.LIZLLL(Boolean.valueOf(z2)));
                pairArr[17] = TuplesKt.to("is_pad", LivePreviewTraceData.LIZLLL(Boolean.valueOf(C0ZUU.LIZ())));
                pairArr[18] = TuplesKt.to("is_pad_physical_land", LivePreviewTraceData.LIZLLL(Boolean.valueOf(C0ZUU.LIZIZ())));
                pairArr[19] = TuplesKt.to("is_ui_physical_land", LivePreviewTraceData.LIZLLL(Boolean.valueOf(C0ZUU.LIZJ())));
                objCreateFailure = MapsKt__MapsKt.mapOf(pairArr);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mon.liv193", "ccomma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            mapEmptyMap = (Map) (Result.m1872isFailureimpl(objCreateFailure) ? MapsKt__MapsKt.emptyMap() : objCreateFailure);
        }
        this.LIZIZ = mapEmptyMap;
        this.LIZJ = new LivePreviewTraceData.MaxSizeConcurrentLinkedQueue<>(30);
    }
}
