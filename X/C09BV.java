package X;

import com.GlobalProxyLancet;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.pad_impl.channel.common.card.controller.PadChannelCardControllerKt$displayOpt$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.09BV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09BV {
    public static final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, SmartImageView imageView, Object obj) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        C09BW.LIZIZ(lightenImageRequestBuilder, imageView);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PadChannelCardControllerKt$displayOpt$1(lightenImageRequestBuilder, imageView, obj, null), 2, null);
    }
}
