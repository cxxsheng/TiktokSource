package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardEngine;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.ugc.android.cachalot.api.DetailPageStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893350YuQ extends C893470Yuc {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C893350YuQ(DynamicDocument document) {
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
    }

    public final void LJ(DynamicCardEngine dynamicCardEngine, String str) {
        super.LIZIZ(dynamicCardEngine, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0YuP] */
    @Override // com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager
    public final void LIZIZ(final DynamicCardEngine dynamicCardEngine, final String methodType) {
        String strLJJJI;
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(dynamicCardEngine, "dynamicCardEngine");
        Intrinsics.checkNotNullParameter(methodType, "methodType");
        final InterfaceC892650YtI interfaceC892650YtI = this.a.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doExecuteSendShowToFe: status ");
        String strLJJJI2 = null;
        if (interfaceC892650YtI != 0) {
            strLJJJI = interfaceC892650YtI.LJJJI();
        } else {
            strLJJJI = null;
        }
        sb.append(strLJJJI);
        sb.append(" ,methodType");
        sb.append(methodType);
        StringBuilderCache.release(sb);
        C408000FsR c408000FsR = C408010FsS.LIZ;
        if (!c408000FsR.LIZ() || ((listLIZIZ = c408000FsR.LIZIZ()) != null && listLIZIZ.contains(methodType))) {
            super.LIZIZ(dynamicCardEngine, methodType);
            return;
        }
        if (interfaceC892650YtI != 0) {
            strLJJJI2 = interfaceC892650YtI.LJJJI();
        }
        if (!Intrinsics.areEqual(strLJJJI2, DetailPageStatus.SHOW.getValue())) {
            super.LIZIZ(dynamicCardEngine, methodType);
        } else {
            interfaceC892650YtI.LJJJLL(new InterfaceC893530Yui() { // from class: X.0YuP
                @Override // X.InterfaceC893530Yui
                public final void LIZ(DetailPageStatus status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    if (status != DetailPageStatus.SHOW) {
                        this.LIZ.LJ(dynamicCardEngine, methodType);
                        interfaceC892650YtI.LJJJJLI(this);
                    }
                }
            });
        }
    }
}
