package X;

import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.BubbleInfo;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.GrassTypeForKind;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.p020enum.JumpMallMethodType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuide;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.business.BusinessTabLandGuideEventParamsKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ci2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1026470ci2 extends AbsGrassParams {
    public final C1026620ciH LIZLLL;
    public final String LJ;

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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams
    public Map<String, String> LJFF() {
        JumpTabInfoStruct jumpTabInfoStruct;
        BubbleInfo bubbleInfoLIZJ;
        String strLIZ;
        Map<String, String> mapLJIIIZ;
        C1026650ciK c1026650ciK;
        Map<String, String> mapLIZIZ;
        Pair pairLIZLLL;
        String str;
        List<JumpTabInfoStruct> list;
        Object next;
        Aweme aweme = this.LIZLLL.LIZ;
        String title = null;
        title = null;
        title = null;
        title = null;
        if (aweme != null && (list = aweme.jumpTabInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((JumpTabInfoStruct) next).id, "homepage_mall")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            jumpTabInfoStruct = (JumpTabInfoStruct) next;
        } else {
            jumpTabInfoStruct = null;
        }
        String str2 = this.LJ;
        String str3 = "";
        if (Intrinsics.areEqual(str2, JumpMallMethodType.CLICK_GUIDE_TAB.getJumpType())) {
            if (jumpTabInfoStruct != null && (str = jumpTabInfoStruct.text) != null) {
                title = str;
            } else {
                Aweme aweme2 = this.LIZLLL.LIZ;
                if (aweme2 != null && (pairLIZLLL = C20273814Ej.LIZLLL(aweme2)) != null) {
                    title = pairLIZLLL.getFirst();
                }
            }
        } else if (!Intrinsics.areEqual(str2, JumpMallMethodType.CLICK_BUBBLE.getJumpType())) {
            title = "";
        } else {
            C1026570ciC c1026570ciC = this.LIZLLL.LIZJ;
            if (c1026570ciC != null && (bubbleInfoLIZJ = c1026570ciC.LIZJ()) != null) {
                title = bubbleInfoLIZJ.getTitle();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(super.LJFF());
        String value = BusinessTabLandGuideEventParamsKey.KEY_ACTIVITY_ID.getValue();
        C1026570ciC c1026570ciC2 = this.LIZLLL.LIZJ;
        if (c1026570ciC2 == null || (strLIZ = c1026570ciC2.LIZ()) == null) {
            strLIZ = "";
        }
        linkedHashMap.put(value, strLIZ);
        String value2 = BusinessTabLandGuideEventParamsKey.KEY_PRODUCT_TITLE.getValue();
        if (title != null) {
            str3 = title;
        }
        linkedHashMap.put(value2, str3);
        linkedHashMap.put(BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR_LEVEL.getValue(), LIZ(this.LJ));
        BusinessTabLandGuideEventParamsKey businessTabLandGuideEventParamsKey = BusinessTabLandGuideEventParamsKey.KEY_CONTENT_RECOMMEND_BEHAVIOR;
        linkedHashMap.put(businessTabLandGuideEventParamsKey.getValue(), FormatExtensionKtKt.toJSONString(SetsKt__SetsJVMKt.setOf(this.LIZLLL.LJIIIZ)));
        linkedHashMap.put(businessTabLandGuideEventParamsKey.getValue(), this.LIZLLL.LJIIIZ);
        if (this.LIZLLL.LJIILL == GrassTypeForKind.REQ_ACTION.getKind() && (c1026650ciK = this.LIZLLL.LJIIIIZZ) != null && (mapLIZIZ = c1026650ciK.LIZIZ()) != null) {
            linkedHashMap.putAll(mapLIZIZ);
        }
        C1026570ciC c1026570ciC3 = this.LIZLLL.LIZJ;
        if (c1026570ciC3 != null && (mapLJIIIZ = c1026570ciC3.LJIIIZ()) != null) {
            linkedHashMap.putAll(mapLJIIIZ);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.douyingrassparams.paramsprocess.AbsGrassParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.Map<java.lang.String, java.lang.String> LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1026470ci2.LIZLLL():java.util.Map");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1026470ci2(C1026620ciH params, String clickType) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.LIZLLL = params;
        this.LJ = clickType;
    }
}
