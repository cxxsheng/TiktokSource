package X;

import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;

/* renamed from: X.0tS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670080tS7 {
    public static int LIZ(int i) {
        int i2;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C1670070tS6 c1670070tS6LIZJ = c21620319cc.LIZJ().LIZJ();
        if (c1670070tS6LIZJ != null && (i2 = c1670070tS6LIZJ.LIZLLL) > 0) {
            return i + i2;
        }
        if (FeedMainModuleLargeFontAdaption.LIZ()) {
            return (int) ((c21620319cc.dataService().LIZJ().LIZJ * i) - 2);
        }
        return i;
    }

    public static int LIZIZ(int i) {
        int i2;
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C1670070tS6 c1670070tS6LIZJ = c21620319cc.LIZJ().LIZJ();
        if (c1670070tS6LIZJ != null && (i2 = c1670070tS6LIZJ.LIZLLL) > 0) {
            return i + i2;
        }
        if (FeedMainModuleLargeFontAdaption.LIZ()) {
            return (int) (c21620319cc.dataService().LIZJ().LIZJ * i);
        }
        return i;
    }
}
