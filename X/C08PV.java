package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08PV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08PV extends RecyclerView.ViewHolder {
    public final View a;
    public final View b;
    public final TextView c;
    public C1369290lcy d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08PV(C08PW c08pw, View item) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id._3c__res_0x7f0abedc);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.nfo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(item, new ACListenerS18S0200000_4(c08pw, this, 344));
    }
}
