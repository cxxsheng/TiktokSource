package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.MentionTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUH {
    public final MentionTextView LIZ;
    public final MentionTextView LIZIZ;
    public final MentionTextView LIZJ;
    public final View LIZLLL;

    public final void LIZ(boolean z) {
        int i;
        View view = this.LIZLLL;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public C0YUH(ViewStub viewStub) {
        MentionTextView mentionTextView;
        MentionTextView mentionTextView2;
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(R.layout.__res_0x7f0d0616);
        View viewInflate = viewStub.inflate();
        this.LIZLLL = viewInflate;
        if (viewInflate != null) {
            mentionTextView = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2wh_res_0x7f0abb96);
        } else {
            mentionTextView = null;
        }
        this.LIZ = mentionTextView;
        if (viewInflate != null) {
            mentionTextView2 = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2wl_res_0x7f0abb9a);
        } else {
            mentionTextView2 = null;
        }
        this.LIZIZ = mentionTextView2;
        this.LIZJ = viewInflate != null ? (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2wj_res_0x7f0abb98) : null;
    }
}
