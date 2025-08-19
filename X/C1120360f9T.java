package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0f9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120360f9T {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final JSONObject LJFF;
    public final String LJI;
    public final String LJII;

    public C1120360f9T(String sceneName, String enterFrom, String guideStyleType, JSONObject jSONObject, String passControlLevel, String needLoading, String clickTarget, String eventType, String installName, int i) {
        sceneName = (i & 1) != 0 ? "" : sceneName;
        enterFrom = (i & 2) != 0 ? "" : enterFrom;
        guideStyleType = (i & 4) != 0 ? "" : guideStyleType;
        passControlLevel = (i & 8) != 0 ? "" : passControlLevel;
        needLoading = (i & 16) != 0 ? "0" : needLoading;
        jSONObject = (i & 32) != 0 ? null : jSONObject;
        clickTarget = (i & 64) != 0 ? "" : clickTarget;
        eventType = (i & 128) != 0 ? "" : eventType;
        installName = (i & 256) != 0 ? "" : installName;
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideStyleType, "guideStyleType");
        Intrinsics.checkNotNullParameter(passControlLevel, "passControlLevel");
        Intrinsics.checkNotNullParameter(needLoading, "needLoading");
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(installName, "installName");
        this.LIZ = sceneName;
        this.LIZIZ = enterFrom;
        this.LIZJ = guideStyleType;
        this.LIZLLL = passControlLevel;
        this.LJ = needLoading;
        this.LJFF = jSONObject;
        this.LJI = clickTarget;
        this.LJII = eventType;
    }
}
