package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.RemoteCityFilterCardStruct;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188190gus {
    public final ViewGroup LIZ;
    public final RemoteCityFilterCardStruct LIZIZ;
    public final View LIZJ;
    public TextView LIZLLL;
    public FilterCornerBg LJ;

    public final void LIZ() {
        TextView textView = this.LIZLLL;
        if (textView != null) {
            textView.setText(this.LIZIZ.getCityName());
        }
        if (this.LIZIZ.isSelected()) {
            try {
                TextView textView2 = this.LIZLLL;
                if (textView2 != null) {
                    textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.TextPrimary));
                }
                TextView textView3 = this.LIZLLL;
                if (textView3 != null) {
                    textView3.setTypeface(Typeface.DEFAULT_BOLD);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.p.sea86", "ute", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        try {
            TextView textView4 = this.LIZLLL;
            if (textView4 != null) {
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ.getContext(), R.color.__res_0x7f060198));
            }
            TextView textView5 = this.LIZLLL;
            if (textView5 != null) {
                textView5.setTypeface(Typeface.DEFAULT);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.ui.fee1.p.sea86", "ute", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public C1188190gus(ViewGroup parent, RemoteCityFilterCardStruct data) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = parent;
        this.LIZIZ = data;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fe6, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
