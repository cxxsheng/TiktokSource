package X;

import android.graphics.drawable.Drawable;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.absettings.SearchDoubleColumnCardCoverPlaceholder;
import com.ss.android.ugc.aweme.discover.absettings.SearchImageSRSharpOptExp;
import com.ss.android.ugc.aweme.exp.SearchCustomImageCacheExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872520Y4p {
    public static LightenImageRequestBuilder LIZ(UrlModel cover, String callerId) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        C1008210cEa.LIZ(lightenImageRequestBuilderLoad, SearchCustomImageCacheExp.LIZ());
        lightenImageRequestBuilderLoad.callerId(callerId);
        if (SearchDoubleColumnCardCoverPlaceholder.INSTANCE.isEnable()) {
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0831ed);
        } else {
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08423b);
        }
        if (((Boolean) SearchImageSRSharpOptExp.LJ.getValue()).booleanValue()) {
            lightenImageRequestBuilderLoad.LJJIII = new C1664810tJc(((Number) SearchImageSRSharpOptExp.LJFF.getValue()).intValue());
        } else if (((Boolean) SearchImageSRSharpOptExp.LIZJ.getValue()).booleanValue()) {
            lightenImageRequestBuilderLoad.LJJJJZ = (C1664500tJ7) SearchImageSRSharpOptExp.LIZLLL.getValue();
            return lightenImageRequestBuilderLoad;
        }
        return lightenImageRequestBuilderLoad;
    }

    public static LightenImageRequestBuilder LIZIZ(UrlModel cover, String callerId, Drawable drawable) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (drawable == null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLIZ = LIZ(cover, callerId);
            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLIZ, "searchCoverLighten(...)");
            return lightenImageRequestBuilderLIZ;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
        C1008210cEa.LIZ(lightenImageRequestBuilderLoad, SearchCustomImageCacheExp.LIZ());
        lightenImageRequestBuilderLoad.callerId(callerId);
        lightenImageRequestBuilderLoad.LJIIZILJ = drawable;
        if (((Boolean) SearchImageSRSharpOptExp.LJ.getValue()).booleanValue()) {
            lightenImageRequestBuilderLoad.LJJIII = new C1664810tJc(((Number) SearchImageSRSharpOptExp.LJFF.getValue()).intValue());
        } else if (((Boolean) SearchImageSRSharpOptExp.LIZJ.getValue()).booleanValue()) {
            lightenImageRequestBuilderLoad.LJJJJZ = (C1664500tJ7) SearchImageSRSharpOptExp.LIZLLL.getValue();
            return lightenImageRequestBuilderLoad;
        }
        return lightenImageRequestBuilderLoad;
    }
}
