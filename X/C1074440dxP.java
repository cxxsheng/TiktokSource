package X;

import Y.ARunnableS360S0100000_24;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import t.TimonTransmit;

/* renamed from: X.0dxP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1074440dxP extends AbstractC1321470kNq<String> {
    public final /* synthetic */ C1077430e2E a;

    public C1074440dxP(C1077430e2E c1077430e2E) {
        this.a = c1077430e2E;
    }

    @Override // X.AbstractC1321470kNq
    public final void LIZ(String str) {
        String str2 = str;
        Aweme aweme = this.a.h;
        if (aweme != null && TextUtils.equals(aweme.getAid(), str2)) {
            TimonTransmit.android_view_View_post(this.a.c, new ARunnableS360S0100000_24(this, 3));
        }
    }
}
