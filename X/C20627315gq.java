package X;

import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CancelCollectFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20627315gq {
    public static void LIZ(FragmentManager manager, C20627515gs requestParam, Function1 itemDeleteCallback) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(itemDeleteCallback, "itemDeleteCallback");
        CancelCollectFragment cancelCollectFragment = new CancelCollectFragment();
        cancelCollectFragment.setParams(requestParam);
        cancelCollectFragment.setItemDeleteCallback(itemDeleteCallback);
        cancelCollectFragment.showNow(manager, "EC_CANCEL_COLLECT_FRAGMENT");
    }
}
