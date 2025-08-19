package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.search.vision.share.SharePanelFragmentImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199790hDa {
    @JvmStatic
    public static SharePanelFragmentImpl LIZ(FragmentActivity activity, String filePath, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (supportFragmentManager == null) {
            return null;
        }
        SharePanelFragmentImpl sharePanelFragmentImpl = new SharePanelFragmentImpl();
        Bundle bundle = new Bundle();
        bundle.putString("file_path", filePath);
        if (str != null) {
            bundle.putString("photo_search_share_mob_extra", str);
        }
        sharePanelFragmentImpl.setArguments(bundle);
        sharePanelFragmentImpl.show(supportFragmentManager, "photo_search_share_dialog");
        return sharePanelFragmentImpl;
    }
}
