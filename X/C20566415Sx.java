package X;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20566415Sx extends RecyclerView.ViewHolder {
    public final InterfaceC20565515So a;
    public final View b;
    public final TextView c;
    public final LinearLayout d;
    public final LinearLayout e;
    public long f;
    public C15T5 g;
    public final List<String> h;

    public final void h2(String str) {
        String str2;
        C20565815Sr c20565815Sr;
        HashMap<String, String> map;
        if (!((ArrayList) this.h).contains(str)) {
            C15UM c15um = C15UM.LIZ;
            Context context = this.itemView.getContext();
            C15T5 c15t5 = this.g;
            if (c15t5 == null || (c20565815Sr = c15t5.b) == null || (map = c20565815Sr.d) == null || (str2 = map.get("num")) == null) {
                str2 = "";
            }
            c15um.getClass();
            C15UM.LJJI(context, ProfileManager.VERSION, str2);
            ((ArrayList) this.h).add(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20566415Sx(View itemView, InterfaceC20565515So viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qmx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qmy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e___res_0x7f0a2646);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = new ArrayList();
    }
}
