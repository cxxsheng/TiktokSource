package X;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0q9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543480q9v {
    public PopupWindow LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public List<Integer> LJ;
    public final Activity LJFF;

    public final PopupWindow LIZ(View.OnClickListener onClickListener) {
        if (this.LIZ == null) {
            View viewLIZ = C1542350q86.LIZ(this.LJFF, R.layout.__res_0x7f0d3505, null, false);
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ybk);
            this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ybj);
            this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ybh);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ, onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, onClickListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZLLL, onClickListener);
            PopupWindow popupWindow = new PopupWindow(viewLIZ, -2, -2, true);
            this.LIZ = popupWindow;
            popupWindow.setTouchable(true);
            this.LIZ.setBackgroundDrawable(new ColorDrawable(0));
        }
        return this.LIZ;
    }

    public C1543480q9v(Activity activity, View.OnClickListener onClickListener) {
        this.LJFF = activity;
        LIZ(onClickListener);
    }
}
