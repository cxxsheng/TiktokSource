package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener;
import java.util.Locale;
import t.TimonTransmit;

/* renamed from: X.0SWR, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0SWR implements VEFileDownloadListener {
    public final /* synthetic */ C0SWH LIZ;

    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
    public final void onConnected(String str) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
    public final void onError(String str, int i, int i2, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
    public final void onOpenResult(String str, boolean z) {
    }

    public C0SWR(C0SWH c0swh) {
        this.LIZ = c0swh;
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
    public final void onFinished(String str) {
        this.LIZ.getClass();
    }

    @Override // com.ss.android.ugc.aweme.services.external.ui.VEFileDownloadListener
    public final void onProgress(String str, float f) {
        final int i = (int) (f * 100.0f);
        FragmentActivity fragmentActivity = this.LIZ.b;
        if (fragmentActivity != null) {
            final String string = fragmentActivity.getString(R.string.__res_0x7f1186b5);
            TimonTransmit.android_view_View_post(this.LIZ.p, new Runnable() { // from class: X.0SWS
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ.p.setText(String.format(Locale.CHINA, "%s%d%%", string, Integer.valueOf(i)));
                }
            });
        }
    }
}
