package X;

import X.AbstractC664820Pvh;
import android.os.Bundle;
import com.bytedance.android.live.liveinteract.linkbase.api.SeatItemId;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC664780Pvd<T extends AbstractC664820Pvh> {
    public abstract boolean LIZIZ(T t2, T t3);

    public boolean LIZ(T oldItem, T newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (LIZJ(SeatItemId.USER_INFO, oldItem, newItem) && LIZJ(SeatItemId.GIFT_ICON, oldItem, newItem) && LIZJ(SeatItemId.TAG_LABEL_INFO, oldItem, newItem) && LIZJ(SeatItemId.EMPTY_INFO, oldItem, newItem) && LIZJ(SeatItemId.SEAT_WIDGET, oldItem, newItem) && LIZJ(SeatItemId.RANDOM_EMOJI, oldItem, newItem) && oldItem.LJIIIZ == newItem.LJIIIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(SeatItemId seatItemId, AbstractC664820Pvh abstractC664820Pvh, AbstractC664820Pvh abstractC664820Pvh2) {
        HashMap<String, C665270PwQ> map = abstractC664820Pvh.LJIIIIZZ;
        HashMap<String, C665270PwQ> map2 = abstractC664820Pvh2.LJIIIIZZ;
        C665270PwQ c665270PwQ = map.get(seatItemId.name());
        C665270PwQ c665270PwQ2 = map2.get(seatItemId.name());
        if (c665270PwQ == null && c665270PwQ2 == null) {
            return true;
        }
        if (C0Q6W.LLIIIILZ()) {
            if (c665270PwQ != null && c665270PwQ.LJ(c665270PwQ2)) {
                return true;
            }
            return false;
        }
        return Intrinsics.areEqual(c665270PwQ, c665270PwQ2);
    }

    public Bundle LIZLLL(T oldItem, T newItem, int i, int i2) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        Bundle bundle = new Bundle();
        if (!LIZJ(SeatItemId.USER_INFO, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_user_info", true);
        }
        if (!LIZJ(SeatItemId.GIFT_ICON, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_gift_icon_info", true);
        }
        if (!LIZJ(SeatItemId.TAG_LABEL_INFO, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_tag_label_info", true);
        }
        if (!LIZJ(SeatItemId.EMPTY_INFO, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_empty_info", true);
        }
        if (!LIZJ(SeatItemId.SEAT_WIDGET, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_seat_widget_info", true);
        }
        if (!LIZJ(SeatItemId.RANDOM_EMOJI, oldItem, newItem)) {
            bundle.putBoolean("payload_key_dynamic_data_update_for_seat_random_emoji_info", true);
        }
        boolean z = oldItem.LJIIIZ;
        boolean z2 = newItem.LJIIIZ;
        if (z != z2) {
            bundle.putBoolean("payload_key_is_visible", z2);
        }
        if (oldItem.LIZLLL != newItem.LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show_from update, old=");
            sb.append(oldItem.LIZLLL);
            sb.append(", new=");
            sb.append(newItem.LIZLLL);
            C668270Q3a.LIZ("ItemDiffer", StringBuilderCache.release(sb));
            bundle.putBoolean("payload_key_update_for_show_from", true);
        }
        return bundle;
    }
}
