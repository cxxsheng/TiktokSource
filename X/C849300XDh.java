package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849300XDh extends EzListAdapter<Integer, LandscapeFeedItem> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C849300XDh(EzListConfig config, Fragment parent) {
        super(config, parent);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
