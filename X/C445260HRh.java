package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.util.CommonMonitorUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import com.monitor.cloudmessage.entity.CloudMessageException;
import com.monitor.cloudmessage.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445260HRh {
    public final Map<String, Boolean> LIZ = new HashMap();
    public volatile File LIZIZ;

    public final File LIZ() {
        if (this.LIZIZ == null) {
            if (ApmContext.getContext() != null) {
                this.LIZIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(ApmContext.getContext()), "cloud_uploading");
            } else {
                return null;
            }
        }
        if (this.LIZIZ != null && !this.LIZIZ.exists()) {
            this.LIZIZ.mkdirs();
        }
        return this.LIZIZ;
    }

    public final synchronized void LIZIZ(C445400HRv c445400HRv, File file, String str) {
        boolean z;
        String str2;
        C0HRQ.LIZ(0, c445400HRv.LIZJ, "命令产物已生成，等待上传", null);
        if (this.LIZIZ != null && !this.LIZIZ.exists()) {
            this.LIZIZ.mkdirs();
        }
        String str3 = c445400HRv.LIZJ;
        File fileLIZ = LIZ();
        if (fileLIZ != null) {
            File file2 = new File(fileLIZ, str3);
            if (file2.exists()) {
                C0HRZ.LIZLLL(file2);
            }
            file.renameTo(file2);
            long fileDirSize = CommonMonitorUtil.getFileDirSize(file2);
            boolean z2 = true;
            if (c445400HRv.LIZLLL.optBoolean("wifiOnly") && fileDirSize > 2097152) {
                z = true;
            } else {
                z = false;
            }
            ((HashMap) this.LIZ).put(str3, Boolean.valueOf(z));
            if (z) {
                CloudMessageManager.getInstance().getClass();
                if (!NetworkUtils.LJIIL(CloudMessageManager.LJI)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("产物超过阈值，等待WiFi环境执行. fileTotalSize=");
                    sb.append(fileDirSize);
                    C0HRQ.LIZ(0, c445400HRv.LIZJ, StringBuilderCache.release(sb), null);
                    return;
                }
            }
            for (File file3 : file2.listFiles(new FileFilter() { // from class: X.0HS3
                @Override // java.io.FileFilter
                public final boolean accept(File file4) {
                    return file4.isFile();
                }
            })) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("正在上传:");
                sb2.append(file3.getName());
                boolean zLIZIZ = C0HRQ.LIZIZ(file3, str3, str, StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("文件上传");
                if (!zLIZIZ) {
                    str2 = "失败";
                } else {
                    str2 = "成功";
                }
                sb3.append(str2);
                sb3.append(Constants.COLON_SEPARATOR);
                sb3.append(file3.getName());
                C0HRQ.LIZ(0, c445400HRv.LIZJ, StringBuilderCache.release(sb3), null);
                if (!zLIZIZ) {
                    z2 = false;
                }
            }
            if (z2) {
                C0HRQ.LIZ(2, str3, "上传成功", null);
            }
            C0HRZ.LIZLLL(file2);
            return;
        }
        throw new CloudMessageException("pending目录因拿不到context而未设置");
    }
}
