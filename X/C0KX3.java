package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KX3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KX3 implements C0KXI {
    public final C0KWE LIZ;
    public final WeakReference<Activity> LIZIZ;

    public C0KX3(WeakReference activity, C0KXD onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = onFileSelected;
        this.LIZIZ = activity;
    }

    @Override // X.C0KXI
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == 800) {
            if (i2 == 0) {
                this.LIZ.onFailed(-7, "Sif Failed to capture video");
                return;
            }
            Activity activity = this.LIZIZ.get();
            if (activity == null) {
                this.LIZ.onFailed(0, "Sif Activity obtained a null");
                return;
            }
            if (intent != null && (data = intent.getData()) != null && !StringUtils.isEmpty(data.toString())) {
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(string, BdMediaFileSystem.getLength(activity, data), UGCMonitor.TYPE_VIDEO, null));
                C0KWE c0kwe = this.LIZ;
                C502210Jg0 c502210Jg0 = new C502210Jg0();
                c502210Jg0.LIZ = listListOf;
                c0kwe.LIZ(c502210Jg0);
                return;
            }
            this.LIZ.onFailed(0, "Sif Video doesn't exist");
        }
    }
}
