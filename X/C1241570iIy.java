package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.core.EditorCoreInitializer;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241570iIy {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public static C722900SHd LIZ() {
        BufferedReader bufferedReader;
        Context context = EditorCoreInitializer.LIZIZ.getValue().LIZ;
        if (context != null) {
            String str = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("EditorResource/default/textStyle.json")));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.co.ut.ass23", "reafi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AssetUtils#loadJson::jsonFilePath=");
                sb.append("EditorResource/default/textStyle.json");
                sb.append(", Exception = ");
                sb.append(e);
                C721270SAw.LIZJ(StringBuilderCache.release(sb));
            }
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                }
                String string = sb2.toString();
                CloseableKt.closeFinally(bufferedReader, null);
                str = string;
                Object objLIZ = GsonUtil.LIZ(str, C722900SHd.class);
                Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
                return (C722900SHd) objLIZ;
            } finally {
                th = th;
            }
        } else {
            throw new IllegalStateException("appContext is null");
        }
    }
}
