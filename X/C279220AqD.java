package X;

import com.bytedance.android.livesdk.chatroom.widget.touchtrans.IMotionEventViewGroupParent;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: X.0AqD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279220AqD {
    public static C279220AqD LIZIZ;
    public final HashMap<String, WeakReference<IMotionEventViewGroupParent>> LIZ = new HashMap<>();

    public static C279220AqD LIZ() {
        if (LIZIZ == null) {
            synchronized (C279220AqD.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C279220AqD();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ(LiveVerticalViewPager liveVerticalViewPager) {
        if (liveVerticalViewPager != null) {
            this.LIZ.put("key_live_room_vp_container", new WeakReference<>(liveVerticalViewPager));
        } else {
            this.LIZ.remove("key_live_room_vp_container");
        }
    }
}
