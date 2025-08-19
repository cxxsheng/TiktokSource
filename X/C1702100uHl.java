package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702100uHl {
    public final View LIZ;
    public final C1705530uNI LIZIZ;
    public View LIZJ;
    public ImageView LIZLLL;
    public ImageView LJ;
    public Message LJFF;

    public final void LIZIZ() {
        long sender;
        Message message = this.LJFF;
        if (message != null) {
            sender = message.getSender();
        } else {
            sender = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(sender, "to_user_id");
        C1866710yZG.LJFF("im_feedback_show", c1849320y7D.builder());
    }

    public final void LIZ(String str) {
        long sender;
        Message message = this.LJFF;
        if (message != null) {
            sender = message.getSender();
        } else {
            sender = 0;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("click_type", str);
        c1849320y7D.LJIJJLI(sender, "to_user_id");
        C1866710yZG.LJFF("im_feedback_click", c1849320y7D.builder());
    }

    public final void LIZJ(ImageView imageView) {
        imageView.setSelected(false);
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        imageView.setImageTintList(colorStateListValueOf);
        imageView.setBackgroundTintList(null);
    }

    public C1702100uHl(View itemView, C1705530uNI aiChatViewModel) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(aiChatViewModel, "aiChatViewModel");
        this.LIZ = itemView;
        this.LIZIZ = aiChatViewModel;
    }
}
