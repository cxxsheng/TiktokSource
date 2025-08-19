package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.Range;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ug9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717220ug9 {

    @SerializedName("range")
    public Range LIZ;

    @SerializedName("quick_reply")
    public byte[] LIZIZ;

    public final Range LIZIZ() {
        return this.LIZ;
    }

    public final RecommendQuickReply LIZ() {
        byte[] bArr = this.LIZIZ;
        if (bArr != null) {
            try {
                return RecommendQuickReply.ADAPTER.decode(bArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.v.ric5", "gquirep2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
                return null;
            }
        }
        return null;
    }

    public final void LIZJ(Range range) {
        this.LIZ = range;
    }

    public C1717220ug9(RecommendQuickReply quickReply) {
        Intrinsics.checkNotNullParameter(quickReply, "quickReply");
        this.LIZIZ = RecommendQuickReply.ADAPTER.encode(quickReply);
    }
}
