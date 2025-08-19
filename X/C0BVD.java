package X;

import android.content.Context;
import com.bytedance.android.livesdk.widget.LiveDialog;

/* renamed from: X.0BVD, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BVD {
    public static volatile C0BVD LIZ;

    public static C0BVD LIZ() {
        if (LIZ == null) {
            synchronized (C0BVD.class) {
                if (LIZ == null) {
                    LIZ = new C0BVD();
                }
            }
        }
        return LIZ;
    }

    public static LiveDialog.Builder LIZIZ(Context context) {
        return new LiveDialog.Builder(context, 0);
    }
}
