package X;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchDulRecommendCardConfigExpTest;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Yjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886740Yjl {
    public final InterfaceC886530YjQ LIZ;
    public final C886620YjZ LIZIZ;
    public final List<C886790Yjq> LIZJ;
    public final List<C886790Yjq> LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;

    public final int LIZIZ() {
        float fIntValue;
        FeedStructModel feedStructModel;
        Map<String, String> layoutInfo;
        String str;
        Integer intOrNull;
        FeedStructModel feedStructModelLJJJJI = this.LIZ.LJJJJI();
        C0Z1I parent = null;
        if (feedStructModelLJJJJI != null) {
            parent = feedStructModelLJJJJI.getParent();
        }
        if ((parent instanceof FeedStructModel) && (feedStructModel = (FeedStructModel) parent) != null && (layoutInfo = feedStructModel.getLayoutInfo()) != null && (str = layoutInfo.get("item_gap")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            fIntValue = intOrNull.intValue();
        } else {
            fIntValue = 4.0f;
        }
        return (int) C886800Yjr.LIZ((int) fIntValue);
    }

    public C886740Yjl(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LIZIZ = new C886620YjZ(cardContext);
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = -1;
        this.LJFF = UserPublishActiveness.INVALID_VALUE;
    }

    public final void LIZJ(String str) {
        if (SearchTool.LJIIJJI() && SearchDulRecommendCardConfigExpTest.LIZ().LIZ()) {
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = this.LIZ.LJJJLZIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wsy_logger --> msg: ");
            sb.append(str);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb));
        }
    }

    public final void LJ(Rect rect) {
        int i = this.LJFF;
        int i2 = rect.left;
        if (i == i2) {
            this.LJII = rect.bottom;
        } else if (this.LJI == i2) {
            this.LJIIIIZZ = rect.bottom;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OverlapRectHelper updateCardBottom - leftCardBottom = ");
        sb.append(this.LJII);
        sb.append(", rightCardBottom = ");
        sb.append(this.LJIIIIZZ);
        sb.append(", leftCardPos = ");
        sb.append(this.LJFF);
        sb.append(", rightCardPos = ");
        sb.append(this.LJI);
        sb.append(", leftCardBottom = ");
        sb.append(this.LJII);
        sb.append(", rightCardBottom = ");
        sb.append(this.LJIIIIZZ);
        sb.append(", rect = ");
        sb.append(rect);
        LIZJ(StringBuilderCache.release(sb));
    }

    public final void LIZLLL(String str, List<C886790Yjq> list) {
        if (!SearchTool.LJIIJJI()) {
            return;
        }
        int i = 0;
        for (C886790Yjq c886790Yjq : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C886790Yjq c886790Yjq2 = c886790Yjq;
            Rect rect = c886790Yjq2.LIZ;
            int i3 = c886790Yjq2.LIZIZ;
            boolean z = true;
            if (!C886980Yk9.LIZ(i3) && i3 != 554751) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OverlapRectHelper - logRectList ");
            sb.append(str);
            sb.append(" index:");
            sb.append(i);
            sb.append(" left:");
            sb.append(rect.left);
            sb.append(" top:");
            sb.append(rect.top);
            sb.append(" right:");
            sb.append(rect.right);
            sb.append(" bottom:");
            sb.append(rect.bottom);
            sb.append(", width:");
            sb.append(rect.width());
            sb.append(" height:");
            sb.append(rect.height());
            sb.append(", isRsOrRecommendCard = ");
            sb.append(z);
            LIZJ(StringBuilderCache.release(sb));
            i = i2;
        }
    }

    public final C886790Yjq LIZ(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = this.LJII;
        int i8 = this.LJIIIIZZ;
        if (i7 <= i8) {
            i5 = this.LJFF;
            i6 = i7 + i3;
        } else {
            i5 = this.LJI;
            i6 = i3 + i8;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OverlapRectHelper buildInsertItemData - leftCardBottom = ");
        sb.append(this.LJII);
        sb.append(", rightCardBottom = ");
        sb.append(this.LJIIIIZZ);
        sb.append(", left = ");
        sb.append(i5);
        sb.append(", top = ");
        sb.append(i6);
        sb.append(", leftCardPos = ");
        sb.append(this.LJFF);
        sb.append(", rightCardPos = ");
        sb.append(this.LJI);
        sb.append(", leftCardBottom = ");
        sb.append(this.LJII);
        sb.append(", rightCardBottom = ");
        sb.append(this.LJIIIIZZ);
        LIZJ(StringBuilderCache.release(sb));
        return new C886790Yjq(i4, new Rect(i5, i6, i + i5, i2 + i6));
    }
}
