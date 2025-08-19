package X;

import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.download.ai.GameUnionType;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AEF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AEF {
    public static final C0AED LIZIZ(ToolbarGameInfo info) {
        String str = "";
        Intrinsics.checkNotNullParameter(info, "info");
        C0AED c0aed = new C0AED();
        c0aed.a = "net";
        c0aed.b = "";
        String str2 = info.gameId;
        if (str2 != null) {
            str = str2;
        }
        c0aed.c = str;
        c0aed.LIZIZ(info.gameName);
        c0aed.f1343m = info.androidPackageSize;
        c0aed.n = info.tags;
        c0aed.p = info.androidPackageName;
        c0aed.LIZJ(info.stage);
        c0aed.q = info.gameUnionType;
        c0aed.r = info.gameCategoryId;
        c0aed.s = info.gameTagId;
        return c0aed;
    }

    public static final C0AED LIZ(C19545211Sd downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        C0AED c0aed = new C0AED();
        c0aed.a = "local";
        String strLJI = GamePromoteTrack.LJI(downloadInfo.LJJZZIII);
        Intrinsics.checkNotNullParameter(strLJI, "<set-?>");
        c0aed.b = strLJI;
        c0aed.c = downloadInfo.LJIIJ;
        c0aed.LIZIZ(downloadInfo.LJJJJZI);
        c0aed.f1343m = String.valueOf(downloadInfo.LJJLIIIJ);
        c0aed.n = downloadInfo.LJIIJJI;
        String str = downloadInfo.LJJLIIIJJIZ;
        if (str == null) {
            str = "";
        }
        c0aed.p = str;
        c0aed.LIZJ(GameStageType.DOWNLOAD.getType());
        c0aed.q = GameUnionType.UNION_GAME.getType();
        c0aed.r = 0L;
        c0aed.s = 0L;
        return c0aed;
    }
}
