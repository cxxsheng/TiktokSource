package X;

import android.net.Uri;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0pmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528800pmF {
    public static final C1528800pmF LIZ = new C1528800pmF();
    public static C1528830pmI LIZIZ;

    public static String LIZIZ(C1528800pmF c1528800pmF, String str) {
        c1528800pmF.getClass();
        Uri.Builder builderPath = new Uri.Builder().scheme("local_file").authority("relative").path(str);
        Intrinsics.checkNotNullExpressionValue(builderPath, "Builder()\n        .schem…ty(\"relative\").path(path)");
        String string = builderPath.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "Builder()\n        .schem…ild()\n        .toString()");
        return string;
    }

    @Deprecated(message = "compatible code for only BDLynx, url like:  https://xxxxx?groupId=xxx&cardId=xxxx")
    public static String LIZ(Uri uri, IServiceToken iServiceToken) throws JSONException {
        String bid;
        Uri uri2;
        String queryParameter;
        Map<Class<?>, ? extends Object> allDependency;
        CustomLoaderConfig customLoaderConfig;
        C1528840pmJ c1528840pmJ;
        Throwable th = null;
        if (iServiceToken != null) {
            bid = iServiceToken.getBid();
        } else {
            bid = null;
        }
        if (uri != null) {
            if (uri.isHierarchical()) {
                uri2 = uri;
            } else {
                uri2 = null;
            }
            if (uri2 != null && (queryParameter = uri2.getQueryParameter("groupId")) != null) {
                String queryParameter2 = uri.getQueryParameter("cardId");
                String queryParameter3 = uri.getQueryParameter("gecko_format");
                TaskConfig taskConfig = new TaskConfig("");
                TaskContext.Companion companion = TaskContext.Companion;
                if (iServiceToken != null) {
                    allDependency = iServiceToken.getAllDependency();
                } else {
                    allDependency = null;
                }
                taskConfig.setTaskContext(companion.from(allDependency));
                String queryParameter4 = uri.getQueryParameter("accessKey");
                if (queryParameter4 != null) {
                    taskConfig.setAccessKey(queryParameter4);
                }
                taskConfig.setResTag("sub_resource");
                CustomLoaderConfig.Companion companion2 = CustomLoaderConfig.Companion;
                if (iServiceToken != null) {
                    customLoaderConfig = (CustomLoaderConfig) iServiceToken.getDependency(CustomLoaderConfig.class);
                } else {
                    customLoaderConfig = null;
                }
                CustomLoaderConfig customLoaderConfigFrom = companion2.from(customLoaderConfig);
                if (customLoaderConfigFrom == null) {
                    customLoaderConfigFrom = new CustomLoaderConfig(true);
                }
                customLoaderConfigFrom.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.BUILTIN));
                taskConfig.setLoaderConfig(customLoaderConfigFrom);
                C1528830pmI c1528830pmI = LIZIZ;
                if (c1528830pmI != null && queryParameter2 != null) {
                    Intrinsics.checkNotNull(c1528830pmI);
                    C1528840pmJ c1528840pmJ2 = c1528830pmI.LIZ.get(queryParameter2);
                    if (c1528840pmJ2 != null) {
                        C1528800pmF c1528800pmF = LIZ;
                        String string = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(queryParameter);
                        sb.append("_resource");
                        String strRelease = StringBuilderCache.release(sb);
                        c1528800pmF.getClass();
                        String strLIZJ = LIZJ(c1528840pmJ2, string, strRelease, queryParameter3, taskConfig);
                        if (strLIZJ != null) {
                            return Uri.fromFile(new File(strLIZJ)).toString();
                        }
                    }
                }
                ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(bid, "default_bid");
                String strLIZIZ = LIZIZ(LIZ, queryParameter);
                taskConfig.setChannel(queryParameter);
                taskConfig.setResTag("sub_resource");
                ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(strLIZIZ, taskConfig);
                if (resourceInfoLoadSync != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(resourceInfoLoadSync.getFilePath());
                    sb2.append(File.separator);
                    sb2.append("config.json");
                    File file = new File(StringBuilderCache.release(sb2));
                    if (!file.exists()) {
                        file = null;
                    }
                    if (file != null) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            C1528830pmI c1528830pmILIZ = C1528850pmK.LIZ(fileInputStream);
                            if (c1528830pmILIZ != null) {
                                LIZIZ = c1528830pmILIZ;
                                if (queryParameter2 != null && (c1528840pmJ = c1528830pmILIZ.LIZ.get(queryParameter2)) != null) {
                                    String string2 = uri.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(queryParameter);
                                    sb3.append("_resource");
                                    String strLIZJ2 = LIZJ(c1528840pmJ, string2, StringBuilderCache.release(sb3), queryParameter3, taskConfig);
                                    if (strLIZJ2 != null) {
                                        String string3 = Uri.fromFile(new File(strLIZJ2)).toString();
                                        CloseableKt.closeFinally(fileInputStream, null);
                                        return string3;
                                    }
                                }
                            }
                            CloseableKt.closeFinally(fileInputStream, null);
                        } finally {
                        }
                    }
                }
            }
        }
        return null;
    }

    public static String LIZJ(C1528840pmJ c1528840pmJ, String str, String str2, String str3, TaskConfig taskConfig) throws JSONException {
        Object next;
        List<String> list = c1528840pmJ.LIZ;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringsKt__StringsJVMKt.startsWith$default(str, (String) next, false, 2, null)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str4 = (String) next;
        if (str4 == null) {
            return null;
        }
        String strSubstring = str.substring(str4.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(strSubstring, '?', (String) null, 2, (Object) null);
        if (strSubstringBefore$default == null) {
            return null;
        }
        C1528800pmF c1528800pmF = LIZ;
        c1528800pmF.getClass();
        if (str3 != null && str3.length() != 0) {
            strSubstringBefore$default = StringsKt__StringsKt.replaceAfterLast$default(strSubstringBefore$default, '.', str3, (String) null, 4, (Object) null);
        }
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(taskConfig.getBid(), "default_bid");
        String strLIZIZ = LIZIZ(c1528800pmF, str2);
        taskConfig.setResTag("sub_resource");
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(strLIZIZ, taskConfig);
        if (resourceInfoLoadSync == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(resourceInfoLoadSync.getFilePath());
        sb.append(File.separator);
        sb.append(strSubstringBefore$default);
        File file = new File(StringBuilderCache.release(sb));
        if (!file.exists()) {
            return null;
        }
        return file.getAbsolutePath();
    }
}
