package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;
import com.ss.android.ugc.aweme.interaction.browserecord.BrowseRecordListDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1148, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1148 {
    @JvmStatic
    public static BrowseRecordListDialogFragment LIZ(BrowseRecordListDialogParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BrowseRecordListDialogFragment browseRecordListDialogFragment = new BrowseRecordListDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("params", params);
        browseRecordListDialogFragment.setArguments(bundle);
        return browseRecordListDialogFragment;
    }
}
