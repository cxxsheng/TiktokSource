package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0B73, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0B73 implements C0B75 {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ C300540BjV LIZIZ;

    public C0B73(C300540BjV c300540BjV, long j) {
        this.LIZIZ = c300540BjV;
        this.LIZ = j;
    }

    public final void LIZ(long j, long j2, String str) {
        String str2;
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", "live_challenge");
        bundle.putString("enter_method", "live_cell");
        bundle.putString("anchor_id", str);
        bundle.putString("challenge_page", "live_detail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("");
        bundle.putString("tag_id", StringBuilderCache.release(sb));
        if (j2 == 1) {
            str2 = "autoCover";
        } else {
            str2 = "other";
        }
        bundle.putString("cover_type", str2);
        C285720B1r c285720B1r = new C285720B1r(j, bundle);
        C0B74 c0b74 = C0B74.LIZ;
        if (c0b74.getValue().intValue() == 1) {
            c285720B1r.LIZJ = "jump_source_live_challenge";
        }
        c285720B1r.LJIIIIZZ = "sourceJumpToOtherLiveHashTagW";
        RxBus.LIZJ().LIZ(c285720B1r);
        if (c0b74.getValue().intValue() == 1) {
            bundle.putString("source", "live_challenge");
            bundle.putInt("back_source", 8);
            C1295704vQ.LIZ(this.LIZIZ.context);
        }
    }
}
