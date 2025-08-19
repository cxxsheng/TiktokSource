package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.WatchHistoryUrlSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115C extends C852090XOa {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C115C(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // X.C852090XOa
    public final void LJJJLL(InterfaceC828980WXd<C0XF7> interfaceC828980WXd, C0XF7 c0xf7) {
        String strRelease;
        if (C797102xC.LIZ == 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) WatchHistoryUrlSetting.LIZ.getValue());
            sb.append("&enter_from=navigation_panel&landing=visited");
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) WatchHistoryUrlSetting.LIZ.getValue());
            sb2.append("&enter_from=navigation_panel&landing=video");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (interfaceC828980WXd != null) {
            interfaceC828980WXd.LJJLIIIJJIZ(null, strRelease);
        }
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            ((C202392141b) ViewModelProviders.of(activity).get(C202392141b.class)).d.LIZIZ("enter_history");
        }
    }
}
