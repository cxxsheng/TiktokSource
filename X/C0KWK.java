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

/* renamed from: X.0KWK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWK implements InterfaceC523110KWs {
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502180Jfx LIZIZ;

    public C0KWK(WeakReference activity, C0KWS onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = activity;
        this.LIZIZ = onFileSelected;
    }

    @Override // X.InterfaceC523110KWs
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == 700) {
            if (i2 == 0) {
                this.LIZIZ.onFailed(-7, "User cancelled");
                return;
            }
            Activity activity = this.LIZ.get();
            if (activity == null) {
                this.LIZIZ.onFailed(0, "Activity not found");
                return;
            }
            if (intent != null && (data = intent.getData()) != null && !StringUtils.isEmpty(data.toString())) {
                String string = data.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(string, BdMediaFileSystem.getLength(activity, data), UGCMonitor.TYPE_VIDEO, null));
                InterfaceC502180Jfx interfaceC502180Jfx = this.LIZIZ;
                C502210Jg0 c502210Jg0 = new C502210Jg0();
                c502210Jg0.LIZ = listListOf;
                interfaceC502180Jfx.LIZ(c502210Jg0);
                return;
            }
            this.LIZIZ.onFailed(0, "Video doesn't exist");
        }
    }
}
