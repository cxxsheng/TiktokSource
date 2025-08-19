package X;

import Y.ACListenerS12S0201000_20;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.timon.permission_keeper.activity.TimonPermissionManagerActivity;
import com.bytedance.timon.permission_keeper.fragment.PermissionManagerListFragment;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WDT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WDT extends ArrayAdapter<C824490WFw> {
    public final TimonPermissionManagerActivity a;
    public final int b;
    public final List<C824490WFw> c;
    public final PermissionManagerListFragment d;

    public C0WDT(TimonPermissionManagerActivity timonPermissionManagerActivity, List list, PermissionManagerListFragment permissionManagerListFragment) {
        super(timonPermissionManagerActivity, R.layout.__res_0x7f0d1e80, list);
        this.a = timonPermissionManagerActivity;
        this.b = R.layout.__res_0x7f0d1e80;
        this.c = list;
        this.d = permissionManagerListFragment;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        String str;
        View view2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), this.b, viewGroup, false);
        if (this.c.size() == 1) {
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            view2.setBackground(this.a.getDrawable(R.drawable.__res_0x7f080bcb));
        } else if (i == 0) {
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            view2.setBackground(this.a.getDrawable(R.drawable.__res_0x7f080bce));
        } else if (i == this.c.size() - 1) {
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            view2.setBackground(this.a.getDrawable(R.drawable.__res_0x7f080bcc));
        } else {
            Intrinsics.checkExpressionValueIsNotNull(view2, "view");
            view2.setBackground(this.a.getDrawable(R.drawable.__res_0x7f080bcd));
        }
        TextView title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v2l);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uiz);
        TextView statusText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.y1f);
        C824490WFw c824490WFw = this.c.get(i);
        Intrinsics.checkExpressionValueIsNotNull(title, "title");
        title.setText(c824490WFw.LIZIZ);
        Intrinsics.checkExpressionValueIsNotNull(statusText, "statusText");
        if (c824490WFw.LIZLLL == 0) {
            str = "开启";
        } else {
            str = "关闭";
        }
        statusText.setText(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS12S0201000_20(this, c824490WFw, i, 3));
        return view2;
    }
}
