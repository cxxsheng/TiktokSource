package X;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.browser.debug.mock.MappingConfigDetailFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06l0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1740706l0 {
    public static void LIZ(FragmentActivity activity, Uri originUri, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Bundle bundle = new Bundle();
        MappingConfigDetailFragment mappingConfigDetailFragment = new MappingConfigDetailFragment();
        bundle.putParcelable("origin_uri", originUri);
        bundle.putParcelable("mapping_uri", uri);
        mappingConfigDetailFragment.setArguments(bundle);
        LiveDialogFragment.Companion.getClass();
        C13472058x.LIZ(activity, mappingConfigDetailFragment);
    }
}
