package X;

import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVG {
    public final LiveRoomParams LIZ;
    public C0OTI LIZIZ;
    public Long LIZJ;
    public final boolean LIZLLL;

    public C0OVG(LiveRoomParams liveRoomParams) {
        Intrinsics.checkNotNullParameter(liveRoomParams, "liveRoomParams");
        this.LIZ = liveRoomParams;
        this.LIZLLL = EComABUtils.enableExplainCardMonitor();
    }

    public final void LIZ(C0OTI message, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(message, "message");
        C622230OLy c622230OLy = new C622230OLy("livesdk_pop_msg_receive", this.LIZ);
        c622230OLy.LIZJ("ecom_entrance_form", EcomEntranceForm.LivePopupCard.INSTANCE.getValue());
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c622230OLy.LIZJ("ignore", str);
        int i = message.b;
        if (i != 0) {
            if (i == 1) {
                c622230OLy.LIZJ("msg_type", "disappear");
            }
        } else {
            c622230OLy.LIZJ("msg_type", "appear");
        }
        c622230OLy.LIZIZ(message.d, "promotion_id");
        C0OTI c0oti = this.LIZIZ;
        if (c0oti != null) {
            int i2 = c0oti.b;
            if (i2 != 0) {
                if (i2 == 1) {
                    c622230OLy.LIZJ("last_msg_type", "disappear");
                }
            } else {
                c622230OLy.LIZJ("last_msg_type", "appear");
            }
            c622230OLy.LIZIZ(c0oti.d, "last_promotion_id");
            Long l = this.LIZJ;
            if (l != null) {
                c622230OLy.LIZIZ(jCurrentTimeMillis - l.longValue(), "msg_interval_time");
            }
        }
        this.LIZIZ = message;
        this.LIZJ = Long.valueOf(jCurrentTimeMillis);
        if (this.LIZLLL) {
            c622230OLy.LJII(null);
        }
    }

    public final void LIZIZ(String promotionId, boolean z, boolean z2, boolean z3, boolean z4) {
        String str;
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        if (!z) {
            return;
        }
        if (z4) {
            str = "related_card";
        } else if (!z2) {
            str = "enter_room";
        } else if (!z3) {
            str = "message";
        } else {
            str = "auto_host";
        }
        C622230OLy c622230OLy = new C622230OLy("livesdk_popup_card_show", this.LIZ);
        c622230OLy.LIZJ("from_scene", str);
        c622230OLy.LIZJ("promotion_id", promotionId);
        if (this.LIZLLL) {
            c622230OLy.LJII(null);
        }
    }
}
