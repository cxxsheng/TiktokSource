package X;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20805916Na {
    @JvmStatic
    public static boolean LIZ(FragmentActivity act, String readAlbumPermission) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(readAlbumPermission, "readAlbumPermission");
        if (ContextCompat.checkSelfPermission(act, readAlbumPermission) == 0) {
            return true;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget34() && ContextCompat.checkSelfPermission(act, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
            return true;
        }
        return false;
    }
}
