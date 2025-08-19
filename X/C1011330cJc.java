package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardLinkType;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.ss.ugc.aweme.PoiDcardStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011330cJc extends C1011340cJd {
    public final Aweme LIZ;
    public final Function1<C1011290cJY, Unit> LIZIZ;
    public Function1<? super C1010520cIJ, Boolean> LIZJ;
    public LifeServiceCardLinkType LIZLLL;

    @Override // X.C1011340cJd
    public final String LIZ() {
        PoiDcardControlStruct poiDcardControlStruct;
        String str;
        PoiDcardStruct poiDcardStruct = this.LIZ.poiDcardStruct;
        if (poiDcardStruct == null || (poiDcardControlStruct = poiDcardStruct.controlStruct) == null || (str = poiDcardControlStruct.pageId) == null) {
            return "";
        }
        return str;
    }

    public /* synthetic */ C1011330cJc(Aweme aweme) {
        this(aweme, AFLambdaS381S0000000_23.get$arr$(250));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1011330cJc(Aweme dcardAweme, Function1<? super C1011290cJY, Unit> resultCallback) {
        Intrinsics.checkNotNullParameter(dcardAweme, "dcardAweme");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        this.LIZ = dcardAweme;
        this.LIZIZ = resultCallback;
        this.LIZLLL = LifeServiceCardLinkType.FROM_FEED;
    }
}
