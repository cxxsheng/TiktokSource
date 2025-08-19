package X;

import com.ixigua.videomanage.entity.CreateVideoItem;

/* renamed from: X.1Gwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2352771Gwa implements InterfaceC826330WMy {
    public final /* synthetic */ CreateVideoItem LIZ;
    public final /* synthetic */ C2352751GwY LIZIZ;

    public final void LIZ() {
        C492601pB.onEvent("quit_exclusive_popup_click", "incentive_user", String.valueOf(this.LIZ.mRewardProjectStatus), "button", "confirm");
        C2352821Gwf c2352821Gwf = this.LIZIZ.LIZ;
        c2352821Gwf.n.notifyItemChanged(c2352821Gwf.wV(this.LIZ));
    }

    public C2352771Gwa(C2352751GwY c2352751GwY, CreateVideoItem createVideoItem) {
        this.LIZIZ = c2352751GwY;
        this.LIZ = createVideoItem;
    }
}
