package X;

import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834360WhT extends AbstractC834380WhV {
    public final VoiceChatState LIZIZ;
    public final long LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C834360WhT(JSONObject data) {
        VoiceChatState voiceChatState;
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        C834370WhU c834370WhU = VoiceChatState.Companion;
        String strOptString = data.optString("cur_state", "unknown");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c834370WhU.getClass();
        VoiceChatState[] voiceChatStateArrValues = VoiceChatState.values();
        int length = voiceChatStateArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                voiceChatState = voiceChatStateArrValues[i];
                if (Intrinsics.areEqual(voiceChatState.getState(), strOptString)) {
                    break;
                } else {
                    i++;
                }
            } else {
                voiceChatState = VoiceChatState.UNKNOWN;
                break;
            }
        }
        this.LIZIZ = voiceChatState;
        this.LIZJ = data.optLong("event_time", 0L);
    }
}
