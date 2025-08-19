package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.helper.FeedAdaptionAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;

/* renamed from: X.14Gt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20280014Gt extends C20279914Gs {
    @Override // X.C20279914Gs
    public final void LIZIZ(Context context, Aweme aweme, View view, int i, int i2, int i3, int i4, String str) {
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 1 && rotation != 3) {
            if (C20279914Gs.LIZLLL > C20279914Gs.LJ) {
                C20279914Gs.LJII(context);
            }
            super.LIZIZ(context, aweme, view, i, i2, i3, i4, str);
            return;
        }
        if (C20279914Gs.LIZLLL < C20279914Gs.LJ) {
            C20279914Gs.LJII(context);
        }
        int i5 = C20279914Gs.LIZLLL;
        int i6 = C20279914Gs.LJI;
        if (PadBusinessFeedServiceImpl.LJIIZILJ().LJII()) {
            C20279914Gs.LJIIJJI(view, i, i2, i5, i6, null);
            return;
        }
        double d = i5 / i6;
        if (d <= 0.5d) {
            LJ(view, aweme, i, i2, i6, i5, i4, null, str);
        } else if (d >= 0.6666666666666666d) {
            C20279914Gs.LJIIJJI(view, i, i2, i5, i6, null);
        } else {
            LJIIJ(view, aweme, i, i2, i6, i5, i4, null, str);
        }
    }

    @Override // X.C20279914Gs
    public final void LIZJ(Context context, View view, Aweme aweme, Video video, int i, int i2, C1665370tKW c1665370tKW, OcrLocation ocrLocation, int i3, int i4, int i5, String str) {
        int rotation = ((Activity) context).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 1 && rotation != 3) {
            if (C20279914Gs.LIZLLL > C20279914Gs.LJ) {
                C20279914Gs.LJII(context);
            }
            super.LIZJ(context, view, aweme, video, i, i2, c1665370tKW, ocrLocation, i3, i4, i5, str);
            return;
        }
        if (C20279914Gs.LIZLLL < C20279914Gs.LJ) {
            C20279914Gs.LJII(context);
        }
        int i6 = C20279914Gs.LIZLLL;
        int i7 = C20279914Gs.LJI;
        if (PadBusinessFeedServiceImpl.LJIIZILJ().LJII()) {
            C20279914Gs.LJIIJJI(view, i, i2, i6, i7, c1665370tKW);
            return;
        }
        double d = i6 / i7;
        if (d <= 0.5d) {
            if (FeedAdaptionAB.LIZ() && ocrLocation != null) {
                LJFF(view, aweme, i, i2, i7, i6, i5, c1665370tKW, ocrLocation, str);
                return;
            } else {
                LJ(view, aweme, i, i2, i7, i6, i5, c1665370tKW, str);
                return;
            }
        }
        if (d >= 0.6666666666666666d) {
            C20279914Gs.LJIIJJI(view, i, i2, i6, i7, c1665370tKW);
        } else {
            LJIIJ(view, aweme, i, i2, i7, i6, i5, c1665370tKW, str);
        }
    }
}
