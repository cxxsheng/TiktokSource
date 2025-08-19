package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settingsmanager.display.AdvanceSettingsPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TE7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TE7 extends RecyclerView.ViewHolder {
    public final Context a;
    public final C769230Tzi b;
    public final LinearLayout c;
    public C0TDN d;
    public final /* synthetic */ AdvanceSettingsPanel e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TE7(AdvanceSettingsPanel advanceSettingsPanel, Context context, C769230Tzi rootContainerProxy) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4498, null, false));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootContainerProxy, "rootContainerProxy");
        this.e = advanceSettingsPanel;
        this.a = context;
        this.b = rootContainerProxy;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        this.c = linearLayout;
    }
}
