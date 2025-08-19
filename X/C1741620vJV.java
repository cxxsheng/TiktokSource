package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.emoji.elfemoji.ElfEmojiResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741620vJV {
    public final ReentrantReadWriteLock LIZ = new ReentrantReadWriteLock();

    public static String LIZIZ(Long l) {
        if (l == null) {
            String strLIZJ = C1737230vCQ.LIZJ("ELF_EMOJI");
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResourcesFatherDir(...)");
            return strLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZJ("ELF_EMOJI"));
        sb.append(l);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(Long l) {
        File file = new File(LIZIZ(l));
        if (file.exists() && file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                while (it.hasNext()) {
                    File file2 = (File) it.next();
                    try {
                        FileUtils.clearDir(file2.getAbsolutePath());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(file2.getAbsolutePath()));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.elfemoji.ElfEmojiFileFetcher", "deleteElfEmojiResponse", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("delete directory error ");
                        sb.append(e.getMessage());
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    }
                }
                return;
            }
            IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "Failed to delete, subFiles is null or empty");
            return;
        }
        IMLog2.LIZJ(IMModuleTag.IM_ELF_EMOJI, "Failed to delete, fatherDir is null or empty");
    }

    public final ElfEmojiResponse LIZJ(long j) {
        try {
            try {
                this.LIZ.readLock().lock();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(LIZIZ(Long.valueOf(j)));
                sb.append('/');
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("elf_emoji.json");
                return (ElfEmojiResponse) new Gson().fromJson(C2177331A3c.LIZ(new File(StringBuilderCache.release(sb2))), ElfEmojiResponse.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.elfemoji.ElfEmojiFileFetcher", "readTargetCovElfEmojiFromFile", "java/lang/Exception", ProfileManager.VERSION);
                IMModuleTag iMModuleTag = IMModuleTag.IM_ELF_EMOJI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("readTargetCovElfEmojiFromFile error ");
                sb3.append(e.getMessage());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
                this.LIZ.readLock().unlock();
                return null;
            }
        } finally {
            this.LIZ.readLock().unlock();
        }
    }
}
