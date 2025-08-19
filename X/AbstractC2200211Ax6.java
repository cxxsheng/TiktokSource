package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.LyricsParseError;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.Sentence;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Ax6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2200211Ax6 {
    public abstract void LIZIZ(ArrayList<Sentence> arrayList, C2200221Ax7 c2200221Ax7, Function1<? super LyricsParseError, Unit> function1);

    public static LyricsParseError LIZJ(C2200221Ax7 c2200221Ax7, int i) {
        Intrinsics.checkNotNullParameter(c2200221Ax7, "<this>");
        return new LyricsParseError(c2200221Ax7.LIZ, c2200221Ax7.LIZIZ, c2200221Ax7.LIZJ, c2200221Ax7.LIZLLL, i, null, null);
    }

    public void LIZ(NetLyricType lyricType, ArrayList<Sentence> sentences, String content, NetLyricsLanguage netLyricsLanguage, int i, Function1<? super LyricsParseError, Unit> function1) throws IOException {
        Intrinsics.checkNotNullParameter(lyricType, "lyricType");
        Intrinsics.checkNotNullParameter(sentences, "sentences");
        Intrinsics.checkNotNullParameter(content, "content");
        BufferedReader bufferedReader = new BufferedReader(new StringReader(content));
        try {
            String line = bufferedReader.readLine();
            int i2 = 0;
            while (line != null) {
                String string = StringsKt__StringsKt.trim((CharSequence) line).toString();
                C2200221Ax7 c2200221Ax7 = new C2200221Ax7(lyricType, string, i2, netLyricsLanguage);
                if (string.length() > 0) {
                    LIZIZ(sentences, c2200221Ax7, function1);
                } else {
                    function1.invoke(LIZJ(c2200221Ax7, 2101100));
                }
                line = bufferedReader.readLine();
                i2++;
            }
            bufferedReader.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.bas203", "palyr", "java/io/IOException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }
}
