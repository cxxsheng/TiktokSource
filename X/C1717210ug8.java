package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717210ug8 {

    @SerializedName("recommend_id")
    public Long LIZ;

    @SerializedName("range")
    public Range LIZIZ;

    @SerializedName("suggest_msg")
    public byte[] LIZJ;

    public final Range LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final SuggestMsg LIZJ() {
        byte[] bArr = this.LIZJ;
        if (bArr != null) {
            try {
                return SuggestMsg.ADAPTER.decode(bArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric6", "gsug1ms", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }

    public final void LIZLLL(Range range) {
        this.LIZIZ = range;
    }

    public C1717210ug8(SuggestMsg suggestMsg, Long l) {
        Intrinsics.checkNotNullParameter(suggestMsg, "suggestMsg");
        this.LIZ = l;
        this.LIZJ = SuggestMsg.ADAPTER.encode(suggestMsg);
    }
}
