package X;

import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceResumeSearchDialog;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.MultiDeviceSearchView;
import java.util.List;

/* renamed from: X.07GR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GR {
    public static void LIZ(int i, List list) {
        MultiDeviceSearchView multiDeviceSearchView = MultiDeviceResumeSearchDialog.searchView;
        if (multiDeviceSearchView != null) {
            multiDeviceSearchView.LJFF(i, list, MultiDeviceResumeSearchDialog.isLive);
        }
    }
}
