package X;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

/* renamed from: X.1CMZ, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMZ implements InterfaceC2233271CMg {
    public final /* synthetic */ View LIZ;

    public C1CMZ(View view) {
        this.LIZ = view;
    }

    public final boolean LIZ(C2233231CMc c2233231CMc, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                c2233231CMc.LIZ.requestPermission();
                InputContentInfo inputContentInfo = (InputContentInfo) c2233231CMc.LIZ.LIZIZ();
                if (bundle == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(bundle);
                }
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception unused) {
                return false;
            }
        }
        ContentInfoCompat.Builder builder = new ContentInfoCompat.Builder(new ClipData(c2233231CMc.LIZ.getDescription(), new ClipData.Item(c2233231CMc.LIZ.LIZJ())), 2);
        builder.LIZ.LIZ(c2233231CMc.LIZ.LIZ());
        builder.LIZ.setExtras(bundle);
        if (ViewCompat.performReceiveContent(this.LIZ, builder.build()) != null) {
            return false;
        }
        return true;
    }
}
