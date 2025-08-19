package X;

import Y.ACListenerS40S0100000_2;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.component.ui.settings.SearchAiDeepThinkConfigSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186140grZ extends PopupWindow {
    public final Function0<Unit> LIZ;
    public final ViewGroup LIZIZ;

    public final void LIZ(int i, int i2, View anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchor, iArr);
        this.LIZIZ.measure(0, 0);
        int i3 = iArr[0] + i;
        int measuredHeight = ((iArr[1] - this.LIZIZ.getMeasuredHeight()) - anchor.getHeight()) + i2;
        this.LIZIZ.setX(i3);
        this.LIZIZ.setY(measuredHeight);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchor, 0, i3, measuredHeight);
        Function0<Unit> function0 = this.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public C1186140grZ(FragmentActivity context, Integer num, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = function0;
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2f13, (ViewGroup) null));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.c3e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        setHeight(-1);
        setWidth(-1);
        setOutsideTouchable(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getContentView(), new ACListenerS40S0100000_2(this, 3689));
        setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.transparent)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.vp8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C08RK c08rk = new C08RK(function1);
        SearchAiDeepThinkConfigSettings.LIZ.getClass();
        C1201900hGz c1201900hGzLIZ = SearchAiDeepThinkConfigSettings.LIZ();
        List<C1201910hH0> networkModes = (c1201900hGzLIZ == null || (networkModes = c1201900hGzLIZ.LJFF()) == null) ? CollectionsKt__CollectionsKt.emptyList() : networkModes;
        Intrinsics.checkNotNullParameter(networkModes, "networkModes");
        c08rk.c = num;
        ((ArrayList) c08rk.b).clear();
        ((ArrayList) c08rk.b).addAll(networkModes);
        c08rk.notifyDataSetChanged();
        recyclerView.setAdapter(c08rk);
    }
}
