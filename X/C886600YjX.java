package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886600YjX {
    public final InterfaceC886530YjQ LIZ;

    public final C886650Yjc LIZ() {
        Object orNull;
        FeedStructModel feedStructModel;
        List<FeedStructModel> listLJJLIIIIJ = this.LIZ.LJJLIIIIJ();
        if (listLJJLIIIIJ != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIIJ, this.LIZ.getPosition() + 2);
        } else {
            orNull = null;
        }
        if (orNull == null) {
            LIZIZ("InsertOffScreenHelper isNeedInsert - isLastTwoCard = true");
            return new C886650Yjc(false, 19);
        }
        int position = this.LIZ.getPosition() - 1;
        if (position < 0) {
            position = 0;
        }
        int position2 = this.LIZ.getPosition() + 3;
        while (position < position2) {
            List<FeedStructModel> listLJJLIIIIJ2 = this.LIZ.LJJLIIIIJ();
            if (listLJJLIIIIJ2 != null) {
                feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIIJ2, position);
            } else {
                feedStructModel = null;
            }
            int iLIZ = C886690Yjg.LIZ(feedStructModel);
            if (!C886980Yk9.LIZ(iLIZ) && iLIZ != 554751) {
                position++;
            } else {
                LIZIZ("InsertOffScreenHelper isNeedInsert - checkAroundCardTypeValid = false");
                return new C886650Yjc(false, 20);
            }
        }
        LIZIZ("InsertOffScreenHelper isNeedInsert - result = true");
        return new C886650Yjc(true, 0);
    }

    public C886600YjX(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
    }

    public final void LIZIZ(String str) {
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wsy_logger --> msg: ");
            sb.append(str);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
        }
    }
}
