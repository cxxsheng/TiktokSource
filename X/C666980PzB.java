package X;

import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666980PzB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(HSImageView icon) {
        String strLIZ;
        String strLIZ2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        C0Q62 c0q62 = (C0Q62) C669040Q5z.LIZIZ.getValue(null, C669040Q5z.LIZ[0]);
        if (c0q62 != null && (strLIZ2 = c0q62.LIZ()) != null && strLIZ2.length() > 0) {
            strLIZ = C1812906we.LIZ(strLIZ2);
        } else {
            strLIZ = "";
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            LiveImageUtils.LJIILL(icon, IImageModel.CC.genBy(strLIZ), ImageView.ScaleType.FIT_CENTER);
        } else {
            icon.setImageResource(R.drawable.__res_0x7f086e66);
        }
    }
}
