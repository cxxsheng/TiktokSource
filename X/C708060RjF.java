package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708060RjF {
    /* JADX WARN: Multi-variable type inference failed */
    public static MvCreateVideoData LIZ(List selectedFilePaths, MvThemeData mvThemeData) {
        Intrinsics.checkNotNullParameter(selectedFilePaths, "selectedFilePaths");
        Intrinsics.checkNotNullParameter(mvThemeData, "mvThemeData");
        MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
        Iterator it = selectedFilePaths.iterator();
        while (it.hasNext()) {
            mvCreateVideoData.srcSelectMediaList.add(it.next());
        }
        String strLIZ = C708550Rk2.LIZ("contact_video");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(File.separator);
        sb.append(C542850LAq.LJII(".mp4"));
        mvCreateVideoData.contactVideoPath = StringBuilderCache.release(sb);
        mvCreateVideoData.musicIds = mvThemeData.LIZLLL();
        mvCreateVideoData.mvResUnzipPath = mvThemeData.LIZ();
        mvCreateVideoData.mvType = mvThemeData.k;
        mvCreateVideoData.mvId = mvThemeData.LIZJ();
        mvCreateVideoData.mvAutoSaveToast = mvThemeData.o;
        Effect effect = mvThemeData.a;
        Intrinsics.checkNotNullExpressionValue(effect, "getEffect(...)");
        boolean zLIZIZ = C708070RjG.LIZIZ(effect);
        mvCreateVideoData.isBeatMv = zLIZIZ;
        if (zLIZIZ) {
            Effect effect2 = mvThemeData.a;
            Intrinsics.checkNotNullExpressionValue(effect2, "getEffect(...)");
            mvCreateVideoData.beatMvInfo = C708070RjG.LIZ(effect2);
        }
        mvCreateVideoData.isRedPacketMv = C699860RQn.LJIJJLI(mvThemeData.a);
        BirthdayBlessMvParam birthdayBlessMvParam = mvThemeData.v;
        if (birthdayBlessMvParam != null) {
            mvCreateVideoData.birthdayBlessMvParam = birthdayBlessMvParam;
        }
        return mvCreateVideoData;
    }
}
