package X;

import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vw8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817970Vw8 {
    public final String LIZ;
    public final boolean LIZIZ;

    public final LightenImageRequestBuilder LIZ() {
        String str;
        String str2 = this.LIZ;
        if (TiktokSkinHelper.isNightMode() && LoaderUtils.INSTANCE.isNotNullOrEmpty(null)) {
            str2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/img");
        sb.append('/');
        if (this.LIZIZ) {
            str = "android";
        } else {
            str = "common";
        }
        sb.append(str);
        sb.append('/');
        sb.append(str2);
        sb.append("?biz_tag=local_life_native_resource");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        return lightenImageRequestBuilderLoad;
    }

    public C817970Vw8(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
