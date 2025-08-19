package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.LiveFlashNewFragment;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.FlashController;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15YC, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15YC {
    public static LiveFlashNewFragment LIZ(String str, String str2, String str3, String str4, String str5, String str6, long j, String str7, Map map, String str8, boolean z, int i, FlashController flashController) {
        Intrinsics.checkNotNullParameter(flashController, "flashController");
        Bundle bundle = new Bundle();
        bundle.putString("args_broadcast_id", str);
        bundle.putString("args_broadcast_sec_id", str2);
        bundle.putString("args_room_id", str3);
        bundle.putString("args_target_id", str6);
        bundle.putString("args_category_id", str5);
        bundle.putString("args_category_name", str4);
        bundle.putLong("click_time", j);
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        bundle.putSerializable("args_properties", map2);
        bundle.putString("args_shop_id", str7);
        bundle.putString("args_target_name", str8);
        bundle.putBoolean("args_need_barcode", z);
        bundle.putInt("args_barcode_state", i);
        LiveFlashNewFragment liveFlashNewFragment = new LiveFlashNewFragment();
        liveFlashNewFragment.setArguments(bundle);
        liveFlashNewFragment.flashController = flashController;
        return liveFlashNewFragment;
    }
}
