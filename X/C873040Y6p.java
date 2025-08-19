package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873040Y6p extends C873010Y6m {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f2514t = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873040Y6p(View itemView, View parent, C0Y8U c0y8u, InterfaceC872300Y3t mContainerStatusProvider, C0Y11 mPlayVideoObserver, a0 scrollManager, C0B3T lynxCallback) {
        super(itemView, parent, c0y8u, mContainerStatusProvider, mPlayVideoObserver, scrollManager, lynxCallback);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
    }

    @Override // X.C873010Y6m
    public final void p2(SearchHorizontalData data, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2, List<? extends Aweme> awemeList) {
        String desc;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        super.p2(data, map, i, itemMobParam, z, i2, awemeList);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zc5);
        if (textView != null) {
            Aweme aweme = data.getAweme();
            if (aweme != null) {
                desc = aweme.getDesc();
            } else {
                desc = null;
            }
            textView.setText(desc);
        }
    }
}
