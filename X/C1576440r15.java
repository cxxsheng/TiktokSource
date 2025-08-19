package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.IChatResult;
import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.ImageSendInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.event.MentionSendInfo;
import com.bytedance.android.livesdk.event.SendInfoToJsonList;
import com.bytedance.android.livesdk.interactivity.api.comment.CommentApi;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0r15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576440r15 {
    public final long LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public Integer LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public C1576450r16 LJIIJJI;
    public final Map<String, String> LJIIL;

    public final HashMap<String, String> LIZIZ(List<ImageSendInfo> list, List<MentionSendInfo> list2) throws JSONException {
        String string;
        String string2;
        Pair[] pairArr = new Pair[13];
        pairArr[0] = TuplesKt.to(MiPushMessage.KEY_CONTENT, this.LIZIZ);
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(this.LIZ));
        pairArr[2] = TuplesKt.to("request_id", this.LIZLLL);
        pairArr[3] = TuplesKt.to("common_label_list", this.LJ);
        pairArr[4] = TuplesKt.to("enter_source", this.LJFF);
        pairArr[5] = TuplesKt.to("type", String.valueOf(this.LIZJ));
        Integer num = this.LJII;
        String strLIZ = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        pairArr[6] = TuplesKt.to("agree_msg_id", string);
        Long l = this.LJIIIIZZ;
        if (l != null) {
            string2 = l.toString();
        } else {
            string2 = null;
        }
        pairArr[7] = TuplesKt.to("flow_time", string2);
        pairArr[8] = TuplesKt.to("color_value", this.LJIIIZ);
        pairArr[9] = TuplesKt.to("camera_id", this.LJIIJ);
        C1576450r16 c1576450r16 = this.LJIIJJI;
        if (c1576450r16 != null) {
            strLIZ = c1576450r16.LIZ();
        }
        pairArr[10] = TuplesKt.to("episode_info_str", strLIZ);
        pairArr[11] = TuplesKt.to("rtf_content", new SendInfoToJsonList(list, list2).toJsonArray());
        pairArr[12] = TuplesKt.to("intent_recognition", this.LJI);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapMapOf.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        HashMap<String, String> map = new HashMap<>(linkedHashMap);
        if (!this.LJIIL.isEmpty()) {
            map.putAll(this.LJIIL);
        }
        return map;
    }

    public final Observable<C941030aUE<IChatResult>> LIZ(ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo, boolean z) {
        List<ImageSendInfo> infoList;
        List<ImageSendInfo> infoList2;
        List<MentionSendInfo> infoList3 = null;
        if (z && new SettingKey<Boolean>() { // from class: X.081c
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            CommentApi commentApi = (CommentApi) LiveClient.get().getService(CommentApi.class);
            long j = this.LIZ;
            if (imageRelatedInfo != null) {
                infoList2 = imageRelatedInfo.getInfoList();
            } else {
                infoList2 = null;
            }
            if (mentionInfo != null) {
                infoList3 = mentionInfo.getInfoList();
            }
            Observable<C941030aUE<IChatResult>> observableSendSpecialTextMessage = commentApi.sendSpecialTextMessage(j, LIZIZ(infoList2, infoList3));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableSendSpecialTextMessage.compose(new C945080aal());
            Intrinsics.checkNotNull(observableCompose);
            return observableCompose;
        }
        CommentApi commentApi2 = (CommentApi) LiveClient.get().getService(CommentApi.class);
        if (imageRelatedInfo != null) {
            infoList = imageRelatedInfo.getInfoList();
        } else {
            infoList = null;
        }
        if (mentionInfo != null) {
            infoList3 = mentionInfo.getInfoList();
        }
        Observable<C941030aUE<IChatResult>> observableSendTextMessage = commentApi2.sendTextMessage(LIZIZ(infoList, infoList3));
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Observable observableCompose2 = observableSendTextMessage.compose(new C945080aal());
        Intrinsics.checkNotNull(observableCompose2);
        return observableCompose2;
    }

    public C1576440r15(long j, String content, int i, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = j;
        this.LIZIZ = content;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJIIL = new LinkedHashMap();
    }
}
