package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.08mF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2258008mF {
    public static DmtDefaultStatus LIZ(Context context, View.OnClickListener onClickListener) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f1150e1);
        builder.desc(R.string.__res_0x7f115412);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, onClickListener);
        return builder.build();
    }

    public static DmtDefaultStatus LIZIZ(Context context, View.OnClickListener onClickListener) {
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, onClickListener);
        return builder.build();
    }
}
