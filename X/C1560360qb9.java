package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.GeckoManifest;
import com.bytedance.geckox.model.GeckoMd5Check;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.iesgurd.core.EventSubType;
import com.bytedance.iesgurd.meta.ChannelMeta;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qb9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560360qb9 {
    public final PrepareMeta LIZ;

    public final void LIZ() throws Throwable {
        InputStreamReader inputStreamReader;
        File destDir = this.LIZ.getDestDir();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res");
        sb.append(File.separator);
        sb.append("gecko_manifest.json");
        File file = new File(destDir, StringBuilderCache.release(sb));
        if (!file.exists()) {
            return;
        }
        try {
            inputStreamReader = new InputStreamReader(new FileInputStream(file), "utf-8");
        } catch (Throwable th) {
            th = th;
            inputStreamReader = null;
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                int i = inputStreamReader.read();
                if (i == -1) {
                    break;
                } else {
                    stringBuffer.append((char) i);
                }
            }
            String string = stringBuffer.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            CloseableUtils.close(inputStreamReader);
            Map<String, GeckoMd5Check> files = ((GeckoManifest) GsonProtectorUtils.fromJson(C345870DaQ.LIZIZ.LIZ, string, GeckoManifest.class)).getFiles();
            if (files != null && !files.isEmpty()) {
                for (Map.Entry<String, GeckoMd5Check> entry : files.entrySet()) {
                    String key = entry.getKey();
                    String md5 = entry.getValue().getMd5();
                    if (key.length() != 0 && md5.length() != 0) {
                        File destDir2 = this.LIZ.getDestDir();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("res");
                        sb2.append(File.separator);
                        sb2.append(key);
                        File file2 = new File(destDir2, StringBuilderCache.release(sb2));
                        if (file2.exists()) {
                            try {
                                C1560420qbF.LIZ(file2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Renamer", "checkFileBroken", "java/lang/Exception", ProfileManager.VERSION);
                                String mD5$geckox_noasanRelease = MD5Utils.INSTANCE.getMD5$geckox_noasanRelease(file2);
                                if (!Intrinsics.areEqual(mD5$geckox_noasanRelease, md5)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("md5 check failed, ");
                                    sb3.append(mD5$geckox_noasanRelease);
                                    sb3.append('-');
                                    sb3.append(md5);
                                    sb3.append(", length: ");
                                    sb3.append(file2.length());
                                    throw new RuntimeException(StringBuilderCache.release(sb3));
                                }
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("file broken, but md5 is the same, file length: ");
                                sb4.append(file2.length());
                                throw new RuntimeException(StringBuilderCache.release(sb4));
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            CloseableUtils.close(inputStreamReader);
            throw th;
        }
    }

    public final void LIZIZ() throws Throwable {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LIZ);
        sb.append("]start rename channel");
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        if (this.LIZ.getUpdatingDir().renameTo(this.LIZ.getDestDir())) {
            AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
            if (appSettingsManagerInst.isCheckFileBrokenNew()) {
                try {
                    LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Renamer", "st", "java/lang/Exception", ProfileManager.VERSION);
                    C1560420qbF.LIZJ(this.LIZ.getDestDir());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("check file broken failed: ");
                    sb2.append(e.getMessage());
                    throw new RuntimeException(StringBuilderCache.release(sb2));
                }
            }
            final String accessKey = this.LIZ.getAccessKey();
            final String channel = this.LIZ.getChannel();
            ChannelMeta channelMetaLIZJ = C1560340qb7.LIZJ(accessKey, channel);
            if (channelMetaLIZJ == null) {
                channelMetaLIZJ = new ChannelMeta();
            }
            channelMetaLIZJ.setId(Long.valueOf(this.LIZ.getVersion()));
            channelMetaLIZJ.setUpdateTime(Long.valueOf(System.currentTimeMillis()));
            channelMetaLIZJ.setForbidden(false);
            C1560340qb7.LJII(accessKey, channel, channelMetaLIZJ);
            C1560340qb7.LJI(accessKey, channel, channelMetaLIZJ);
            GkFSExecutor.LIZ(new Runnable() { // from class: X.0qbL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Pair pairLIZLLL = GkFSUtils.LIZLLL(accessKey, channel);
                    boolean zBooleanValue = ((Boolean) pairLIZLLL.getFirst()).booleanValue();
                    List list = (List) pairLIZLLL.getSecond();
                    if (zBooleanValue) {
                        String[] strArr = GeckoFileSystem.LIZ;
                        GeckoFileSystem.LIZJ(this.a.LIZ.getDestDir(), list);
                    }
                }
            });
            final String accessKey2 = this.LIZ.getAccessKey();
            final String channel2 = this.LIZ.getChannel();
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            String str = geckoGlobalManagerInst.getAccessKeyDirs().get(accessKey2);
            PrepareMetaManager.LIZJ(Long.valueOf(this.LIZ.getVersion()), accessKey2, channel2);
            if (C1557510qWY.LIZ(accessKey2, channel2)) {
                C1557510qWY.LIZJ(accessKey2, channel2);
            }
            if (str != null && str.length() != 0) {
                String absolutePath = new File(new File(str, accessKey2), channel2).getAbsolutePath();
                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "File(accessKeyDir, channel).absolutePath");
                C1557370qWK.LIZLLL(Long.valueOf(this.LIZ.getVersion()), absolutePath);
            }
            GeckoExecutors.LIZ().execute(new Runnable() { // from class: X.0qbo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1557370qWK.LIZ(accessKey2, channel2);
                }
            });
            if (C1560330qb6.LJI(accessKey2, channel2)) {
                C1559850qaK.LIZ(EventSubType.BLOCK_DOWNLOAD_ERROR, accessKey2, channel2);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("rename failed, exist: ");
        sb3.append(this.LIZ.getDestDir().exists());
        sb3.append(", path: ");
        sb3.append(this.LIZ.getDestDir().getAbsolutePath());
        throw new RuntimeException(StringBuilderCache.release(sb3));
    }

    public C1560360qb9(PrepareMeta prepareMeta) {
        this.LIZ = prepareMeta;
    }
}
