package X;

import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155910g4o {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService == null) {
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "checkEnableV8Engine, schema is null");
            return str;
        }
        String strCheckEnableV8Engine = iLuckyDogService.checkEnableV8Engine(str);
        Intrinsics.checkExpressionValueIsNotNull(strCheckEnableV8Engine, "dogService.checkEnableV8Engine(schema)");
        return strCheckEnableV8Engine;
    }
}
