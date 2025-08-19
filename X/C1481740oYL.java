package X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.android.live.schema.convert.HybridType;
import com.bytedance.android.live.schema.convert.HybridUiType;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0oYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481740oYL {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final PopupHybridParamVo LIZIZ(String str, Uri uri, Bundle bundle) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, bundle, null), new C1481750oYM(HybridType.COMMON, HybridUiType.POPUP), false);
        if (!(parcelableLIZ instanceof PopupHybridParamVo)) {
            return null;
        }
        return (PopupHybridParamVo) parcelableLIZ;
    }

    @JvmStatic
    public static final LynxHybridParamVo LIZJ(String str, Uri uri, boolean z) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, null, null), new C1481750oYM(HybridType.Lynx, HybridUiType.FULLSCREEN, PopupGraType.OTHER), z);
        if (!(parcelableLIZ instanceof LynxHybridParamVo)) {
            return null;
        }
        return (LynxHybridParamVo) parcelableLIZ;
    }

    @JvmStatic
    public static final PopupHybridParamVo LIZLLL(String str, Uri uri, Bundle bundle) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, bundle, null), new C1481750oYM(HybridType.Lynx, HybridUiType.POPUP, PopupGraType.OTHER), false);
        if (!(parcelableLIZ instanceof PopupHybridParamVo)) {
            return null;
        }
        return (PopupHybridParamVo) parcelableLIZ;
    }

    @JvmStatic
    public static final PopupHybridParamVo LJ(String str, Uri uri, Bundle bundle) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, bundle, null), new C1481750oYM(HybridType.H5, HybridUiType.POPUP, PopupGraType.BOTTOM), false);
        if (!(parcelableLIZ instanceof PopupHybridParamVo)) {
            return null;
        }
        return (PopupHybridParamVo) parcelableLIZ;
    }

    @JvmStatic
    public static final WebHybridParamVo LJFF(Uri uri, Bundle bundle, String str) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, bundle, null), new C1481750oYM(HybridType.H5, HybridUiType.FULLSCREEN, PopupGraType.OTHER), false);
        if (!(parcelableLIZ instanceof WebHybridParamVo)) {
            return null;
        }
        return (WebHybridParamVo) parcelableLIZ;
    }

    @JvmStatic
    public static final BaseHybridParamVo LIZ(String str, Uri uri, Bundle bundle, C18D2 c18d2) {
        Parcelable parcelableLIZ = C1482010oYm.LIZ(new C1482040oYp(str, uri, bundle, c18d2), new C1481750oYM(HybridType.COMMON, HybridUiType.FULLSCREEN), false);
        if (parcelableLIZ instanceof BaseHybridParamVo) {
            return (BaseHybridParamVo) parcelableLIZ;
        }
        return null;
    }
}
