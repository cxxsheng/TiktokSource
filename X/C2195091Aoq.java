package X;

import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aoq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195091Aoq {
    public static C2195081Aop LIZ(int i, Music music, String eMsg) {
        Intrinsics.checkNotNullParameter(eMsg, "eMsg");
        Intrinsics.checkNotNullParameter(music, "music");
        C2195081Aop c2195081Aop = new C2195081Aop();
        c2195081Aop.LIZ = music.getMid();
        c2195081Aop.LIZIZ = music.getLrcUrl();
        c2195081Aop.LIZJ = music.getLrcType();
        String strValueOf = String.valueOf(music.getPreviewStartTime());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c2195081Aop.LIZLLL = strValueOf;
        String strValueOf2 = String.valueOf(music.previewEndTime);
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        c2195081Aop.LJ = strValueOf2;
        c2195081Aop.LJFF = i;
        c2195081Aop.LJI = eMsg;
        return c2195081Aop;
    }
}
