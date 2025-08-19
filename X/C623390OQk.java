package X;

import android.app.Dialog;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import java.lang.ref.WeakReference;

/* renamed from: X.0OQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623390OQk {
    public WeakReference<Dialog> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public C625210OXk LJ;
    public final C0OV6 LJFF;
    public final LiveRoomParams LJI;
    public IPromotionJumpDispatcher LJII;

    public C623390OQk(String str, String str2, long j, C0OV6 c0ov6, LiveRoomParams liveRoomParams) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = j;
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            this.LJFF = C2344151Gig.LIZJ(this.LJFF, str);
        } else if (c0ov6.LJIL()) {
            this.LJFF = c0ov6;
        } else {
            this.LJFF = C0OV6.LJJLI(str, null);
        }
        this.LJI = liveRoomParams;
    }
}
