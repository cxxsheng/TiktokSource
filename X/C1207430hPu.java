package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207430hPu {
    public final FeedStructModel LIZ;
    public AiChatCardState LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Map<String, Boolean> LIZLLL;
    public final List<InterfaceC1207420hPt> LJ;

    public C1207430hPu() {
        this(null);
    }

    public C1207430hPu(FeedStructModel feedStructModel) {
        this.LIZ = feedStructModel;
        this.LIZIZ = AiChatCardState.INVALID;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new ArrayList();
    }

    public final void LIZ(AiChatCardState value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AiChatCardState aiChatCardState = this.LIZIZ;
        this.LIZIZ = value;
        Iterator<InterfaceC1207420hPt> it = this.LJ.iterator();
        while (it.hasNext()) {
            it.next().LLLLZ(aiChatCardState, value, this);
        }
    }
}
