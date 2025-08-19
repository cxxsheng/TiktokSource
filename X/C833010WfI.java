package X;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.timon.permission_keeper.activity.RequestPermissionActivity;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0WfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833010WfI extends PopupWindow {
    public final TextView LIZ;
    public final TextView LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public final Activity LJ;

    public C833010WfI(RequestPermissionActivity requestPermissionActivity) {
        int i;
        super(requestPermissionActivity);
        this.LJ = requestPermissionActivity;
        this.LIZLLL = "";
        PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: X.0WfM
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() throws JSONException {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C833010WfI c833010WfI = this.a;
                long j = jCurrentTimeMillis - c833010WfI.LIZJ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("hint_show_time", j);
                jSONObject.put("hint_type", c833010WfI.LIZLLL);
                Lazy lazy = TMThreadUtils.LIZ;
                TMThreadUtils.LIZ(new ALambdaS851S0100000_20(jSONObject, 219));
            }
        };
        Object systemService = requestPermissionActivity.getSystemService("layout_inflater");
        if (systemService != null) {
            View contentView = ((LayoutInflater) systemService).inflate(R.layout.__res_0x7f0d2093, (ViewGroup) null);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.title);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "contentView.findViewById(R.id.title)");
            this.LIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.content);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "contentView.findViewById(R.id.content)");
            this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            setBackgroundDrawable(new ColorDrawable(0));
            Intrinsics.checkExpressionValueIsNotNull(contentView, "contentView");
            setContentView(contentView);
            Resources resources = requestPermissionActivity.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (displayMetrics != null) {
                i = displayMetrics.widthPixels;
            } else {
                i = 0;
            }
            setWidth(i);
            setHeight(-2);
            setAnimationStyle(R.style.__res_0x7f12058d);
            setOutsideTouchable(false);
            setOnDismissListener(onDismissListener);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.LayoutInflater");
    }
}
