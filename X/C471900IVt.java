package X;

import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileDao;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.manager.InnerDomainPreConnect;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0IVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471900IVt extends PkgReader {
    public final PluginFileDao LJJIIZ;

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final File LIZLLL() {
        return this.LJJIIZ.LIZ();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final File getPkgFile() {
        return this.LJJIIZ.LIZJ();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String pkgRoot() {
        return this.LJJIIZ.LIZLLL();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String pkgMd5() {
        return this.LJJIIZ.metaInfo.LIZ();
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final List<String> LJIIIIZZ() {
        PluginFileDao pluginFileDao = this.LJJIIZ;
        synchronized (pluginFileDao) {
            List<String> list = pluginFileDao.LIZLLL;
            if (list != null) {
                return list;
            }
            InnerDomainPreConnect innerDomainPreConnect = InnerDomainPreConnect.INSTANCE;
            Object value = pluginFileDao.metaInfo.LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-paths>(...)");
            List<String> listSortUrls = innerDomainPreConnect.sortUrls((List<String>) value);
            pluginFileDao.LIZLLL = listSortUrls;
            return listSortUrls;
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIJJI() {
        PluginFileDao fileDao = this.LJJIIZ;
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_download_start", null, null, null);
        builder.kv("request_type", fileDao.metaInfo.LIZIZ.getMainType());
        builder.kv("pkg_name", fileDao.LIZLLL());
        builder.kv("subpkg_trigger", fileDao.metaInfo.LIZIZ);
        builder.kv("plugin_id", fileDao.metaInfo.LIZIZ());
        builder.kv("plugin_version", Long.valueOf(fileDao.metaInfo.LIZJ()));
        builder.flush();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C471900IVt(PluginFileDao fileDao) {
        super(fileDao.LIZ, false);
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        this.LJJIIZ = fileDao;
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.LJJIIZ.LJFF(runnable);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final String LJIILL(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        PluginFileDao pluginFileDao = this.LJJIIZ;
        pluginFileDao.getClass();
        if (pluginFileDao.metaInfo.LIZJ != null && StringsKt__StringsJVMKt.endsWith$default(fileName, "-frame.js", false, 2, null)) {
            String strSubstring = fileName.substring(0, fileName.length() - 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strLJ = pluginFileDao.metaInfo.LIZJ.LJ(strSubstring);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJ);
            sb.append("-frame.js");
            return StringBuilderCache.release(sb);
        }
        String strLIZLLL = pluginFileDao.LIZLLL();
        if (StringsKt__StringsJVMKt.startsWith$default(fileName, strLIZLLL, false, 2, null)) {
            return fileName;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZLLL);
        sb2.append(fileName);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.bdp.app.miniapp.pkg.base.PkgReader
    public final void LJIIJ(Exception exc) {
        boolean z;
        String str;
        PluginFileDao fileDao = this.LJJIIZ;
        String urlIfNetSource = getUrlIfNetSource();
        if (exc == null) {
            z = true;
        } else {
            z = false;
        }
        long endCpuTime = getEndCpuTime() - getStartCpuTime();
        String stackTraceString = Log.getStackTraceString(exc);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(error)");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_plugin_download_result", null, null, null);
        builder.kv("request_type", fileDao.metaInfo.LIZIZ.getMainType());
        builder.kv("pkg_name", fileDao.LIZLLL());
        builder.kv("subpkg_type", "main");
        builder.kv("subpkg_trigger", fileDao.metaInfo.LIZIZ);
        builder.kv("pkg_compress_type", 1);
        builder.kv("url", urlIfNetSource);
        builder.kv("duration", Long.valueOf(endCpuTime));
        if (z) {
            str = "success";
        } else {
            str = "fail";
        }
        builder.kv("result_type", str);
        if (stackTraceString.length() > 0) {
            builder.kv("error_msg", stackTraceString);
        }
        builder.kv("http_status", 0);
        builder.kv("content_length", 0);
        builder.kv("plugin_id", fileDao.metaInfo.LIZIZ());
        builder.kv("plugin_version", Long.valueOf(fileDao.metaInfo.LIZJ()));
        builder.flush();
    }
}
