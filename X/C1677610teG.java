package X;

import Y.ARunnableS2S1500000_33;
import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0teG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677610teG {
    public static final /* synthetic */ int LIZ = 0;

    public static HunterContainerView LIZ(Context context, Uri uri, HunterCachePool hunterCachePool, String str, HunterDynamicData hunterDynamicData, Integer num, int i) {
        Integer num2 = num;
        HunterDynamicData hunterDynamicData2 = hunterDynamicData;
        String str2 = str;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            hunterDynamicData2 = null;
        }
        if ((i & 64) != 0) {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        HunterContainerView hunterContainerView = new HunterContainerView(context, null);
        C1802810wuC.LIZIZ(new ARunnableS2S1500000_33(uri, hunterContainerView, hunterCachePool, hunterDynamicData2, num2, str2, 1));
        return hunterContainerView;
    }
}
