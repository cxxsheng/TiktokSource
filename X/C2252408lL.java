package X;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08lL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2252408lL extends SearchCardBasePresenter {
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme != null) {
            c0(aweme);
        }
    }

    public static String d0(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.areEqual(desc, "")) {
            return "";
        }
        try {
            return StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(desc, "\n", " ", false, 4, (Object) null)).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.q.pre.sea334", "gfildes1", "java/lang/Exception", ProfileManager.VERSION);
            return desc;
        }
    }

    public void c0(Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.desc);
        if (textView != null) {
            String str = "";
            if (Intrinsics.areEqual(aweme.getDesc(), "")) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
            String desc = aweme.getDesc();
            if (desc != null) {
                str = desc;
            }
            textView.setText(d0(str));
        }
    }
}
