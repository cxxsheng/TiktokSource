package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0QR9, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR9 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final Bundle LIZ(Activity activity, ObjectContainer objectContainer) {
        Intent intent;
        Intent intent2;
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZLLL()) {
            if (activity == 0 || (intent2 = activity.getIntent()) == null) {
                return null;
            }
            return intent2.getExtras();
        }
        if ((activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            if (objectContainer == null) {
                return null;
            }
            return (Bundle) objectContainer.LJII(null, Bundle.class);
        }
        if (activity == 0 || (intent = activity.getIntent()) == null) {
            return null;
        }
        return intent.getExtras();
    }
}
