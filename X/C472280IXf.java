package X;

import android.content.Context;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472280IXf {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(C472300IXh engineInfo, String appId, String versionType) {
        String str;
        Intrinsics.checkNotNullParameter(engineInfo, "engineInfo");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(versionType, "versionType");
        if (engineInfo.LIZIZ == GameEngine.None) {
            return null;
        }
        Context context = C473470Iak.LIZ();
        int i = C472270IXe.LIZ[engineInfo.LIZIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    str = "";
                } else {
                    str = "WebGL";
                }
            } else {
                str = "InstantGame";
            }
        } else {
            str = "Unity";
        }
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return C480980Imr.LIZIZ(C480980Imr.LJI(context), str, appId, versionType);
    }
}
