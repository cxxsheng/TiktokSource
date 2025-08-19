package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaPackage;
import com.bytedance.iesgurd.update.ErrorCode;
import com.bytedance.iesgurd.update.UpdateException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560460qbJ {
    public InterfaceC1560510qbO LIZ;
    public final C1560440qbH LIZIZ;
    public final File LIZJ;
    public final File LIZLLL;
    public final File LJ;
    public final PrepareMeta LJFF;

    public final File LIZ() {
        PrepareMetaPackage fullPackage = this.LJFF.getFullPackage();
        if (fullPackage == null) {
            Intrinsics.throwNpe();
        }
        String str = fullPackage.getUrlList().get(0);
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            int i = iLastIndexOf$default + 1;
            if (str != null) {
                String strSubstring = str.substring(i);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                if (strSubstring.length() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("url path illegal, url:");
                    sb.append(str);
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
                return new File(this.LIZLLL, strSubstring);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("url path illegal, url:");
        sb2.append(str);
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LJFF);
        sb.append("]start unzip");
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            LIZJ(0);
            if (C1560420qbF.LIZJ(this.LIZLLL)) {
                if (new File(this.LJFF.getUpdatingDir(), this.LJFF.getChannel()).renameTo(this.LIZLLL)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZ.LIZJ());
                    this.LIZIZ.LJI = System.currentTimeMillis() - jCurrentTimeMillis;
                    return;
                }
                throw new UpdateException(ErrorCode.UNZIP, "rename zip file failed");
            }
            throw new UpdateException(ErrorCode.UNZIP, "delete res dir failed");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Activator", "unz", "java/lang/Exception", ProfileManager.VERSION);
            throw new UpdateException(ErrorCode.UNZIP, e.getMessage());
        }
    }

    public C1560460qbJ(PrepareMeta prepareMeta) {
        this.LJFF = prepareMeta;
        InterfaceC1560510qbO updateBuffer = prepareMeta.getUpdateBuffer();
        if (updateBuffer == null) {
            Intrinsics.throwNpe();
        }
        this.LIZ = updateBuffer;
        C1560440qbH statisticModel = prepareMeta.getStatisticModel();
        if (statisticModel == null) {
            Intrinsics.throwNpe();
        }
        this.LIZIZ = statisticModel;
        File parentFile = prepareMeta.getUpdatingDir().getParentFile();
        this.LIZJ = parentFile;
        this.LIZLLL = new File(prepareMeta.getUpdatingDir(), "res");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(prepareMeta.getLocalVersion());
        sb.append("/res");
        this.LJ = new File(parentFile, StringBuilderCache.release(sb));
    }

    public final void LIZJ(int i) {
        File file = new File(this.LJFF.getUpdatingDir(), this.LJFF.getChannel());
        if (file.exists()) {
            C1560420qbF.LIZJ(file);
        }
        try {
            this.LIZ.position(0L);
            C1560520qbP c1560520qbP = new C1560520qbP(this.LIZ);
            String absolutePath = this.LJFF.getUpdatingDir().getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "meta.updatingDir.absolutePath");
            C1561310qcg.LIZJ(c1560520qbP, absolutePath, this.LJFF.getChannel());
            this.LIZ.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.upd.Activator", "unzipProcess", "java/lang/Throwable", ProfileManager.VERSION);
            int i2 = i + 1;
            if (i2 < 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unzip failed, retry: ");
                sb.append(th.getMessage());
                GeckoLogger.LIZ(StringBuilderCache.release(sb));
                LIZJ(i2);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unzip failed, not retry: ");
            sb2.append(th.getMessage());
            GeckoLogger.LIZ(StringBuilderCache.release(sb2));
            C1560420qbF.LIZJ(this.LJFF.getUpdatingDir());
            throw th;
        }
    }
}
