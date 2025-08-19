package X;

import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BK3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BK3 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(View sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (sticker.getTag() instanceof RoomDecoration) {
            Object tag = sticker.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration");
            RoomDecoration roomDecoration = (RoomDecoration) tag;
            if (roomDecoration.getId() != AnchorStickerWrapperWidget.E && roomDecoration.getId() != AnchorStickerWrapperWidget.D) {
                if (C0BK2.LIZJ() && (sticker.getTag(R.id._0_n_res_0x7f0ab13b) instanceof Integer)) {
                    Object tag2 = sticker.getTag(R.id._0_n_res_0x7f0ab13b);
                    Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type kotlin.Int");
                    if (C0BK2.LIZLLL(((Integer) tag2).intValue())) {
                        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11950a));
                        return false;
                    }
                    return true;
                }
                return true;
            }
        }
        return false;
    }
}
