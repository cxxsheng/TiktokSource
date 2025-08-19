package X;

import com.bytedance.android.livesdk.event.ImageRelatedInfo;
import com.bytedance.android.livesdk.event.MentionInfo;
import com.bytedance.android.livesdk.interactivity.api.comment.event.QuickCommentTypeEnum;
import java.util.Map;

/* renamed from: X.0qzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1575350qzK implements InterfaceC1575990r0M {
    public final /* synthetic */ ViewOnClickListenerC1575330qzI LIZ;

    public C1575350qzK(ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI) {
        this.LIZ = viewOnClickListenerC1575330qzI;
    }

    public final void LIZ(String str, boolean z, int i, boolean z2, Map<String, Object> map, ImageRelatedInfo imageRelatedInfo, MentionInfo mentionInfo) {
        C1575680qzr c1575680qzr = new C1575680qzr();
        long jLongValue = -1;
        boolean zBooleanValue = false;
        if (map != null) {
            Object obj = map.get("danmu_money");
            if (obj instanceof Long) {
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = map.get("is_from_comment_operate_copy");
            if (obj2 instanceof Boolean) {
                zBooleanValue = ((Boolean) obj2).booleanValue();
            }
            Object obj3 = map.get("start_send_time");
            if (obj3 instanceof Long) {
                c1575680qzr.LJ = ((Long) obj3).longValue();
            }
            Object obj4 = map.get("user_send_duration");
            if (obj4 instanceof Long) {
                c1575680qzr.LIZ = ((Long) obj4).longValue();
            }
            Object obj5 = map.get("associate_show_send_duration");
            if (obj5 instanceof Long) {
                c1575680qzr.LIZJ = ((Long) obj5).longValue();
            }
            Object obj6 = map.get("is_from_click_event");
            if (obj6 instanceof Boolean) {
                c1575680qzr.LIZLLL = ((Boolean) obj6).booleanValue();
            }
            if ("lottery".equals(this.LIZ.E) && str != null && str.equals(this.LIZ.F)) {
                c1575680qzr.LIZIZ = this.LIZ.E;
            }
            if (!"lottery".equals(this.LIZ.E)) {
                c1575680qzr.LIZIZ = this.LIZ.E;
            }
            ViewOnClickListenerC1575330qzI viewOnClickListenerC1575330qzI = this.LIZ;
            viewOnClickListenerC1575330qzI.E = null;
            viewOnClickListenerC1575330qzI.F = null;
        }
        this.LIZ.Oh(str, z, i, z2, QuickCommentTypeEnum.DEFAULT, jLongValue, imageRelatedInfo, mentionInfo, zBooleanValue, c1575680qzr, map);
    }
}
