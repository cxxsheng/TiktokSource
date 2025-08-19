package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassTypeForKind;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.JumpMallMethodType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ci0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026450ci0 extends AbsGrassParams {
    public final C1026620ciH LIZLLL;

    public final String LJIJ() {
        Lazy lazy = BusinessTabLandGuide.LIZ;
        Aweme aweme = this.LIZLLL.LIZIZ;
        Map<String, String> mapLJFF = LJFF();
        String str = this.LIZLLL.LJFF;
        if (str == null) {
            str = "";
        }
        return FormatExtensionKtKt.toJSONString(BusinessTabLandGuide.LIZJ(str, aweme, mapLJFF).toMap());
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams
    public final Map<String, String> LJFF() {
        Map<String, String> mapLJIIIZ;
        C1026650ciK c1026650ciK;
        Map<String, String> mapLIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.LJFF());
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR.getValue(), this.LIZLLL.LJIIIZ);
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR_LEVEL.getValue(), LIZ(JumpMallMethodType.CLICK_GUIDE_TAB.getJumpType()));
        if (this.LIZLLL.LJIILL == GrassTypeForKind.REQ_ACTION.getKind() && (c1026650ciK = this.LIZLLL.LJIIIIZZ) != null && (mapLIZIZ = c1026650ciK.LIZIZ()) != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        C1026570ciC c1026570ciC = this.LIZLLL.LIZJ;
        if (c1026570ciC != null && (mapLJIIIZ = c1026570ciC.LJIIIZ()) != null) {
            linkedHashMap.putAll(mapLJIIIZ);
        }
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1026450ci0(C1026620ciH params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }
}
