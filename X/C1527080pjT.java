package X;

import android.net.Uri;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0pjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527080pjT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    public static JSONObject LIZJ(String pageUrl, String channel, String configName) {
        String filePath;
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        JSONObject jSONObject = null;
        try {
            ResourceInfo resourceInfoLIZ = LIZ(pageUrl, channel, configName);
            if (resourceInfoLIZ == null || (filePath = resourceInfoLIZ.getFilePath()) == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(filePath);
            try {
                Reader inputStreamReader = new InputStreamReader(fileInputStream, Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
                JSONObject jSONObject2 = new JSONObject(TextStreamsKt.readText(bufferedReader));
                try {
                    CloseableKt.closeFinally(fileInputStream, null);
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    jSONObject = jSONObject2;
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.rea7", "reaconj", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return jSONObject;
                }
            } finally {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable] */
    public static JSONObject LIZLLL(String pageUrl, String channel, String configName) {
        String filePath;
        BufferedReader bufferedReader;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        JSONObject jSONObject = null;
        try {
            ResourceInfo resourceInfoLIZIZ = LIZIZ(pageUrl, channel, configName);
            if (resourceInfoLIZIZ == null || (filePath = resourceInfoLIZIZ.getFilePath()) == null) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(filePath);
            try {
                Reader inputStreamReader = new InputStreamReader(fileInputStream, Charsets.UTF_8);
                if (inputStreamReader instanceof BufferedReader) {
                    bufferedReader = (BufferedReader) inputStreamReader;
                } else {
                    bufferedReader = new BufferedReader(inputStreamReader, 8192);
                }
                JSONObject jSONObject2 = new JSONObject(TextStreamsKt.readText(bufferedReader));
                try {
                    CloseableKt.closeFinally(fileInputStream, null);
                    return jSONObject2;
                } catch (Throwable th) {
                    th = th;
                    jSONObject = jSONObject2;
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.rea7", "reagecconfcha2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return jSONObject;
                }
            } finally {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static ResourceInfo LIZ(String str, String str2, String str3) {
        try {
            TaskConfig taskConfig = new TaskConfig("");
            CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
            customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO));
            taskConfig.setLoaderConfig(customLoaderConfig);
            taskConfig.setChannel(str2);
            taskConfig.setBundle(str3);
            String strReplace$default = "";
            Uri uri = Uri.parse(str);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments != null) {
                int size = pathSegments.size();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(pathSegments.get(size - 2));
                sb.append('/');
                sb.append(pathSegments.get(size - 1));
                String strRelease = StringBuilderCache.release(sb);
                String string = uri.buildUpon().clearQuery().build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strReplace$default = StringsKt__StringsJVMKt.replace$default(string, strRelease, str3, false, 4, (Object) null);
            }
            return OfflineResourceClient.INSTANCE.loadSync(strReplace$default, taskConfig);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.rea7", "gconres2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static ResourceInfo LIZIZ(String str, String str2, String str3) {
        try {
            TaskConfig taskConfig = new TaskConfig("");
            CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
            customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO));
            taskConfig.setLoaderConfig(customLoaderConfig);
            taskConfig.setOnlyLocal(true);
            taskConfig.setChannel(str2);
            taskConfig.setBundle(str3);
            String strReplace$default = "";
            Uri uri = Uri.parse(str);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments != null) {
                ArrayList arrayList = new ArrayList();
                for (int size = pathSegments.size() - 1; -1 < size && !Intrinsics.areEqual(pathSegments.get(size), str2); size--) {
                    String str4 = pathSegments.get(size);
                    Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                    arrayList.add(str4);
                }
                CollectionsKt___CollectionsJvmKt.reverse(arrayList);
                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, "/", null, null, 0, null, null, 62, null);
                String string = uri.buildUpon().clearQuery().build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                strReplace$default = StringsKt__StringsJVMKt.replace$default(string, strJoinToString$default, str3, false, 4, (Object) null);
            }
            return OfflineResourceClient.INSTANCE.loadSync(strReplace$default, taskConfig);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.rea7", "gres2stcha2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
