package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0We1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832220We1 {
    public static final Map<AwemeRawAd, HashMap<String, String>> LIZ = new LinkedHashMap();

    public static void LIZ(final View view, final AwemeRawAd ad, final String tagString) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tagString, "tagString");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0We0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                HashMap<String, String> map = new HashMap<>();
                map.put("icon_data", tagString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UIUtils.px2dip(view.getContext(), view.getWidth()));
                sb.append(',');
                sb.append(UIUtils.px2dip(view.getContext(), view.getHeight()));
                map.put("icon_size", StringBuilderCache.release(sb));
                C832220We1.LIZ.put(ad, map);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
            }
        });
    }
}
