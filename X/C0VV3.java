package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VV3, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VV3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bundle bundle) {
        if (bundle == null || bundle.getInt("chapter_share_index", 999) == 999) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(FragmentActivity fragmentActivity) {
        int intExtra;
        boolean z = false;
        if (fragmentActivity == null) {
            return false;
        }
        Intent intent = fragmentActivity.getIntent();
        if (intent != null && ((intExtra = intent.getIntExtra("chapter_share_status", -1)) == 1 || intExtra == 2)) {
            z = true;
            Intent intent2 = fragmentActivity.getIntent();
            if (intent2 != null) {
                intent2.putExtra("chapter_share_status", -1);
            }
        }
        return z;
    }

    public static void LIZJ(Activity activity) {
        int intExtra;
        if (activity == null) {
            return;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            intExtra = intent.getIntExtra("chapter_share_status", -1);
        } else {
            intExtra = -1;
        }
        if (intExtra != 0) {
            if (intExtra == 3) {
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                String string = activity.getString(R.string.__res_0x7f1111a9);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            } else {
                return;
            }
        } else {
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            String string2 = activity.getString(R.string.__res_0x7f1111a8);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            duxToastV22.LJFF(activity, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        Intent intent2 = activity.getIntent();
        if (intent2 != null) {
            intent2.putExtra("chapter_share_status", -1);
        }
    }
}
