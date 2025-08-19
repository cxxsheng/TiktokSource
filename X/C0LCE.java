package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.social.log.ComposerLogUtils;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCE, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCE {
    public static final void LIZ(ComposerLogUtils.LogText logText, ComposerLogUtils.ComposerStage stage, String str, String str2) {
        Intrinsics.checkNotNullParameter(logText, "<this>");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Gson gson = C2317371Fga.LIZIZ;
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
        if (str == null) {
            str = "none";
        }
        if (str2 == null) {
            str2 = "none";
        }
        String strName = stage.name();
        String json = GsonProtectorUtils.toJson(gson, logText);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        creationXBizServiceImpl.LIZIZ(new C0T8M(str, str2, strName, json));
    }
}
