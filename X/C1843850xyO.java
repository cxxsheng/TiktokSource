package X;

import Y.ACListenerS48S0200000_36;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDialog;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843850xyO extends RecyclerView.ViewHolder {
    public final View a;
    public final Map<String, String> b;
    public final LifecycleOwner c;
    public C1844660xzh d;
    public String e;

    public final void h2(C1844660xzh c1844660xzh) {
        boolean z;
        if (c1844660xzh != null) {
            z = c1844660xzh.LIZIZ;
        } else {
            z = false;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.x1q);
        textView.setEnabled(z);
        if (!z) {
            textView.setText(textView.getResources().getText(R.string.__res_0x7f11491d, "分享"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.ConstTextInverse));
            textView.setEnabled(true);
        } else {
            textView.setText(textView.getResources().getText(R.string.__res_0x7f11491a, "已分享"));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
            textView.setEnabled(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1843850xyO(View view, Map map, IMShareProfileDialog lifecycleOwner) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = view;
        this.b = map;
        this.c = lifecycleOwner;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS48S0200000_36(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 5));
    }
}
