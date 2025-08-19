package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0hsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224970hsC {
    public static void LIZIZ(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Npth.removeAttachUserData(new AttachUserData() { // from class: X.0Lxm
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    map.put("bullet_url", url);
                    return map;
                }
            }, CrashType.ALL);
            Npth.removeTag("bullet_url");
            BulletLogger.INSTANCE.printLog("uninjectBulletUrl", LogLevel.I, "NpthHelper");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.rel5.npt", "uni4bulur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.String] */
    public static void LIZ(String url, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = url;
            if (z) {
                Uri uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
                objectRef.element = new C1224980hsD(uri).LIZIZ();
            }
            Npth.addAttachUserData(new AttachUserData() { // from class: X.0Lxl
                @Override // com.bytedance.crash.AttachUserData
                public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                    HashMap map = new HashMap();
                    map.put("bullet_url", objectRef.element);
                    return map;
                }
            }, CrashType.ALL);
            Npth.addTag("bullet_url", (String) objectRef.element);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("injectBulletUrl ");
            sb.append((String) objectRef.element);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "NpthHelper");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.mon.rel5.npt", "injbulur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
