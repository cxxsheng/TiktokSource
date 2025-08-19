package X;

import com.tt.miniapp.reader.model.custom_view.page.ChapterRepeatPageElement;
import com.tt.miniapp.reader.model.custom_view.page.GlobalRepeatPageElement;
import com.tt.miniapp.reader.model.custom_view.page.Position;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222901Bsb {
    public static final boolean LIZ(ChapterRepeatPageElement chapterRepeatPageElement, C2222501Brx composedChapter, C2222511Bry composedPage) {
        Position.AtPageEnd atPageEnd;
        Intrinsics.checkNotNullParameter(chapterRepeatPageElement, "<this>");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        if (chapterRepeatPageElement.getRepeatPeriod() > 0 && (composedChapter.LIZ.LIZLLL.LJII - chapterRepeatPageElement.getStartContentIndex()) % chapterRepeatPageElement.getRepeatPeriod() == 0) {
            Position position = chapterRepeatPageElement.getPosition();
            if (position instanceof Position.AtEnd) {
                if (composedPage.LIZIZ()) {
                    return true;
                }
            } else if (position instanceof Position.AtPageEnd) {
                Position position2 = chapterRepeatPageElement.getPosition();
                if ((position2 instanceof Position.AtPageEnd) && (atPageEnd = (Position.AtPageEnd) position2) != null && composedPage.LJ == atPageEnd.getPageIndex()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZIZ(GlobalRepeatPageElement globalRepeatPageElement, int i, C2222501Brx composedChapter, C2222511Bry composedPage) {
        Intrinsics.checkNotNullParameter(globalRepeatPageElement, "<this>");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        if (globalRepeatPageElement.getRepeatPeriod() <= 0 || i % globalRepeatPageElement.getRepeatPeriod() != 0) {
            return false;
        }
        return true;
    }
}
