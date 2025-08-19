package X;

import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741760SwV {
    public final Function0<Unit> LIZ;
    public final Function1<TagInteractionStickerStruct, C736840SoZ> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<HashMap<String, C2318551FiU>> LIZLLL;

    public C741760SwV(Function0 hideTagStickerPanel, Function0 getCurrentFrameUri, Function0 getProductRespCache, Function1 onAddTag) {
        Intrinsics.checkNotNullParameter(hideTagStickerPanel, "hideTagStickerPanel");
        Intrinsics.checkNotNullParameter(onAddTag, "onAddTag");
        Intrinsics.checkNotNullParameter(getCurrentFrameUri, "getCurrentFrameUri");
        Intrinsics.checkNotNullParameter(getProductRespCache, "getProductRespCache");
        this.LIZ = hideTagStickerPanel;
        this.LIZIZ = onAddTag;
        this.LIZJ = getCurrentFrameUri;
        this.LIZLLL = getProductRespCache;
    }
}
