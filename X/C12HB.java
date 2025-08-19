package X;

import android.app.Activity;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12HB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12HB implements InterfaceC1244304n8 {
    public final /* synthetic */ Activity LIZ;

    @Override // X.InterfaceC1244304n8
    public final void onCancelClick() {
        C19769412Gj.LIZIZ("sdk_v3_guide_popup", "click", "cancel", null, null, 24);
        this.LIZ.finish();
    }

    @Override // X.InterfaceC1244304n8
    public final void onConfirmClick() {
        String str;
        InterfaceC19768712Gc interfaceC19768712GcLIZ = C19769512Gk.LIZ();
        if (interfaceC19768712GcLIZ != null && interfaceC19768712GcLIZ.getAppInfo() != null) {
            str = "snssdk1128";
        } else {
            str = "sslocal";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("://outertest_web?web_url=https%3A%2F%2Flf1-cdn-tos.bytescm.com%2Fobj%2Fstatic%2Fies%2Fpreact_cdn%2Fpages%2Fpublic_test_task_center%2Findex.html%23%2Ftask_center&hide_nav_bar=1");
        C19770412Gt.LIZ.LIZJ(this.LIZ, Uri.parse(StringBuilderCache.release(sb)));
        C19769412Gj.LIZIZ("sdk_v3_guide_popup", "click", "agree", null, null, 24);
        this.LIZ.finish();
    }

    public C12HB(Activity activity) {
        this.LIZ = activity;
    }
}
