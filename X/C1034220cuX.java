package X;

import Y.ACListenerS37S0200000_24;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034220cuX extends C1034270cuc {
    public final View f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1034220cuX(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bfd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS37S0200000_24(itemView, this, 66));
    }

    public final void i2(C1034230cuY item) {
        int i;
        Intrinsics.checkNotNullParameter(item, "item");
        UrgeUserStruct struct = item.LIZ;
        Intrinsics.checkNotNullParameter(struct, "struct");
        super.h2(struct);
        this.d.setText(struct.LIZJ());
        TextView textView = this.d;
        String strLIZJ = struct.LIZJ();
        int i2 = 0;
        if (strLIZJ != null && strLIZJ.length() != 0) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        View view = this.f;
        if (!item.LIZIZ) {
            i2 = 8;
        }
        view.setVisibility(i2);
    }
}
