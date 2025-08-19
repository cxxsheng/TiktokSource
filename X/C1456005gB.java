package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1456005gB {
    public final Context LIZ;
    public InterfaceC1376305Kc LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public TextView LJ;

    public final void LIZIZ() {
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow());
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content);
        View view = this.LIZJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            this.LIZJ = null;
        }
    }

    public C1456005gB(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        UIUtils.dip2Px(context, 80.0f);
    }

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("app", "xigua");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.xigua.XiguaDownloadProgressView", "com.ss.android.ugc.aweme.ml.video.xigua.XiguaDownloadProgressView", "mobProgressEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZJ(Integer num) {
        if (num == null) {
            return;
        }
        TextView textView = this.LJ;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(num);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        UIUtils.updateLayout(this.LIZLLL, (int) ((UIUtils.dip2Px(this.LIZ, 80.0f) * num.intValue()) / 100), -3);
    }
}
