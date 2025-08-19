package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.buffer.impl.BufferPolicy;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.utils.BsPatch;
import com.bytedance.geckox.utils.CloseableUtils;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.geckox.utils.MD5Utils;
import com.bytedance.iesgurd.exception.BytePatchException;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaPackage;
import com.bytedance.iesgurd.update.ErrorCode;
import com.bytedance.iesgurd.update.UpdateException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560450qbI {
    public final String LIZ;
    public C1560440qbH LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public GeckoUpdateListener LJ;
    public final PrepareMeta LJFF;
    public final C1559740qa9 LJI;

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.LJFF);
        sb.append("]start download");
        GeckoLogger.LIZ(StringBuilderCache.release(sb));
        this.LIZJ = System.currentTimeMillis();
        C1560440qbH statisticModel = this.LJFF.getStatisticModel();
        if (statisticModel == null) {
            Intrinsics.throwNpe();
        }
        this.LIZIZ = statisticModel;
        this.LJ = this.LJI.LIZJ;
        this.LJFF.setDownloadFile(new File(this.LJFF.getUpdatingDir(), this.LIZ));
        LIZIZ();
    }

    /* JADX WARN: Type inference failed for: r7v7, types: [X.0qc6] */
    public final void LIZIZ() {
        int code;
        BsPatch bsPatch;
        File parentFile;
        String name;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List<String> urlList = this.LJFF.getPackage().getUrlList();
        String str = urlList.get(this.LIZLLL);
        C1560440qbH c1560440qbH = this.LIZIZ;
        if (c1560440qbH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("model");
        }
        C1560560qbT c1560560qbTLIZ = c1560440qbH.LIZ(this.LJFF.getUpdateWithPatch());
        c1560560qbTLIZ.LIZLLL = str;
        try {
            LIZJ(str);
            C1560440qbH c1560440qbH2 = this.LIZIZ;
            if (c1560440qbH2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("model");
            }
            c1560440qbH2.LJ = System.currentTimeMillis() - jCurrentTimeMillis;
            C1560440qbH c1560440qbH3 = this.LIZIZ;
            if (c1560440qbH3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("model");
            }
            c1560440qbH3.LIZLLL = System.currentTimeMillis() - this.LIZJ;
            GeckoExecutors.LIZ().execute(new Runnable() { // from class: X.0qbE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1560450qbI c1560450qbI = this.a;
                        GeckoUpdateListener geckoUpdateListener = c1560450qbI.LJ;
                        if (geckoUpdateListener != null) {
                            geckoUpdateListener.onDownloadSuccess(c1560450qbI.LJFF.getPack());
                        }
                        Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
                        while (it.hasNext()) {
                            ((GeckoUpdateListener) it.next()).onDownloadSuccess(this.a.LJFF.getPack());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.iesgurd.upd.Downloader$onSuccess$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GeckoLogger.LJFF(O.C("download onSuccess exception: ", th.getMessage()));
                    }
                }
            });
            PrepareMeta prepareMeta = this.LJFF;
            C1560460qbJ c1560460qbJ = new C1560460qbJ(prepareMeta);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(prepareMeta);
            sb.append("]start active");
            GeckoLogger.LIZ(StringBuilderCache.release(sb));
            boolean updateWithPatch = prepareMeta.getUpdateWithPatch();
            if (prepareMeta.getUseZstd()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append(prepareMeta);
                sb2.append("]start decompress zstd");
                GeckoLogger.LIZ(StringBuilderCache.release(sb2));
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                c1560460qbJ.LIZ.position(0L);
                File file = new File(prepareMeta.getUpdatingDir(), "res.zst.tmp");
                C1560420qbF.LIZJ(file);
                InterfaceC1560510qbO interfaceC1560510qbOCreate = BufferPolicy.LIZ.create(file, file.length());
                try {
                    try {
                        C1561310qcg.LIZIZ(c1560460qbJ.LIZ, interfaceC1560510qbOCreate);
                        c1560460qbJ.LIZ.LIZLLL();
                        interfaceC1560510qbOCreate.position(0L);
                        try {
                            MD5Utils.INSTANCE.check$geckox_noasanRelease(new C1560520qbP(interfaceC1560510qbOCreate), prepareMeta.getPackage().getDecompressMd5());
                            c1560460qbJ.LIZ = interfaceC1560510qbOCreate;
                            prepareMeta.setUpdateBuffer(interfaceC1560510qbOCreate);
                            c1560460qbJ.LIZIZ.LJII = System.currentTimeMillis() - jCurrentTimeMillis3;
                            if (updateWithPatch) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append('[');
                                sb3.append(prepareMeta);
                                sb3.append("]start merge dir");
                                GeckoLogger.LIZ(StringBuilderCache.release(sb3));
                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                File fileLIZJ = c1560460qbJ.LIZ.LIZJ();
                                c1560460qbJ.LIZ.LIZIZ();
                                c1560460qbJ.LIZ.release();
                                File channelFile = c1560460qbJ.LIZJ;
                                Intrinsics.checkExpressionValueIsNotNull(channelFile, "channelFile");
                                String absolutePath = channelFile.getAbsolutePath();
                                Intrinsics.checkExpressionValueIsNotNull(absolutePath, "channelFile.absolutePath");
                                if (C1557400qWN.LIZIZ(absolutePath)) {
                                    try {
                                        try {
                                            new Object() { // from class: X.0qc6
                                                public static final Map<Integer, String> LJII;
                                                public RandomAccessFile LIZIZ;
                                                public File LIZJ;
                                                public File LIZLLL;
                                                public File LJ;
                                                public int LJFF;
                                                public final Set<String> LIZ = new HashSet();
                                                public String LJI = "";

                                                public final String LJI() throws IOException {
                                                    byte[] bArr = new byte[32];
                                                    RandomAccessFile randomAccessFile = this.LIZIZ;
                                                    if (randomAccessFile == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    randomAccessFile.readFully(bArr);
                                                    return new String(bArr, Charsets.UTF_8);
                                                }

                                                static {
                                                    HashMap map = new HashMap();
                                                    LJII = map;
                                                    map.put(1, "modify");
                                                    map.put(2, "delete");
                                                    map.put(3, "add");
                                                    map.put(4, "rename");
                                                    map.put(5, "rewrite");
                                                    map.put(6, "same");
                                                }

                                                public final void LIZJ() throws Throwable {
                                                    boolean z;
                                                    while (true) {
                                                        RandomAccessFile randomAccessFile = this.LIZIZ;
                                                        if (randomAccessFile == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        long filePointer = randomAccessFile.getFilePointer();
                                                        RandomAccessFile randomAccessFile2 = this.LIZIZ;
                                                        if (randomAccessFile2 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        if (filePointer == randomAccessFile2.length()) {
                                                            return;
                                                        }
                                                        RandomAccessFile randomAccessFile3 = this.LIZIZ;
                                                        if (randomAccessFile3 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        String path = randomAccessFile3.readUTF();
                                                        Intrinsics.checkExpressionValueIsNotNull(path, "path");
                                                        if (path.length() == 0) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        if (!z) {
                                                            ((HashSet) this.LIZ).add(path);
                                                            File file2 = new File(this.LIZJ, path);
                                                            if (!StringsKt__StringsJVMKt.startsWith$default(path, "__MACOSX/", false, 2, null) && !Intrinsics.areEqual(path, ".DS_Store")) {
                                                                RandomAccessFile randomAccessFile4 = this.LIZIZ;
                                                                if (randomAccessFile4 == null) {
                                                                    Intrinsics.throwNpe();
                                                                }
                                                                byte b = randomAccessFile4.readByte();
                                                                Map<Integer, String> map = LJII;
                                                                String str2 = String.format("patch failed, type:%s, path:%s, detail:", Arrays.copyOf(new Object[]{((HashMap) map).get(Integer.valueOf(b)), path}, 2));
                                                                Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
                                                                this.LJI = str2;
                                                                switch (b) {
                                                                    case 1:
                                                                        LIZLLL(file2, path);
                                                                        break;
                                                                    case 2:
                                                                        break;
                                                                    case 3:
                                                                        File file3 = new File(this.LIZLLL, path);
                                                                        File parentFile2 = file3.getParentFile();
                                                                        Intrinsics.checkExpressionValueIsNotNull(parentFile2, "newFile.parentFile");
                                                                        LIZIZ(parentFile2);
                                                                        LJIIIIZZ(file3);
                                                                        if (this.LJFF == 0) {
                                                                            String strLJI = LJI();
                                                                            String mD5$geckox_noasanRelease = MD5Utils.INSTANCE.getMD5$geckox_noasanRelease(file3);
                                                                            if (!(true ^ Intrinsics.areEqual(mD5$geckox_noasanRelease, strLJI))) {
                                                                                break;
                                                                            } else {
                                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                                sb4.append(this.LJI);
                                                                                sb4.append("md5 check failed, local md5:");
                                                                                sb4.append(mD5$geckox_noasanRelease);
                                                                                sb4.append(", expect md5:");
                                                                                sb4.append(strLJI);
                                                                                throw new BytePatchException(1011, StringBuilderCache.release(sb4));
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    case 4:
                                                                        RandomAccessFile randomAccessFile5 = this.LIZIZ;
                                                                        if (randomAccessFile5 == null) {
                                                                            Intrinsics.throwNpe();
                                                                        }
                                                                        String newPath = randomAccessFile5.readUTF();
                                                                        Intrinsics.checkExpressionValueIsNotNull(newPath, "newPath");
                                                                        if (newPath.length() == 0) {
                                                                            StringBuilder sb5 = StringBuilderCache.get();
                                                                            sb5.append(this.LJI);
                                                                            sb5.append("read path is nil");
                                                                            throw new BytePatchException(1006, StringBuilderCache.release(sb5));
                                                                        }
                                                                        LJ(file2, newPath);
                                                                        break;
                                                                    case 5:
                                                                        RandomAccessFile randomAccessFile6 = this.LIZIZ;
                                                                        if (randomAccessFile6 == null) {
                                                                            Intrinsics.throwNpe();
                                                                        }
                                                                        String newPath2 = randomAccessFile6.readUTF();
                                                                        Intrinsics.checkExpressionValueIsNotNull(newPath2, "newPath");
                                                                        if (newPath2.length() == 0) {
                                                                            StringBuilder sb6 = StringBuilderCache.get();
                                                                            sb6.append(this.LJI);
                                                                            sb6.append("read path is nil");
                                                                            throw new BytePatchException(1006, StringBuilderCache.release(sb6));
                                                                        }
                                                                        String str3 = String.format("patch failed, type:%s, path:%s, newPath: %s, detail:", Arrays.copyOf(new Object[]{((HashMap) map).get(Integer.valueOf(b)), path, newPath2}, 3));
                                                                        Intrinsics.checkExpressionValueIsNotNull(str3, "java.lang.String.format(format, *args)");
                                                                        this.LJI = str3;
                                                                        LIZLLL(file2, newPath2);
                                                                        break;
                                                                    case 6:
                                                                        LJ(file2, path);
                                                                        break;
                                                                    default:
                                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                                        sb7.append(this.LJI);
                                                                        sb7.append("not support change type");
                                                                        throw new BytePatchException(1006, StringBuilderCache.release(sb7));
                                                                }
                                                            }
                                                        } else {
                                                            throw new BytePatchException(1006, "read path is empty");
                                                        }
                                                    }
                                                }

                                                public final void LIZIZ(File file2) {
                                                    try {
                                                        C1560420qbF.LIZIZ(file2);
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.BytePatch", "createDir", "java/lang/Exception", ProfileManager.VERSION);
                                                        StringBuilder sb4 = StringBuilderCache.get();
                                                        sb4.append(this.LJI);
                                                        sb4.append(e.getMessage());
                                                        throw new BytePatchException(1012, StringBuilderCache.release(sb4));
                                                    }
                                                }

                                                public final void LJII(File file2) throws Throwable {
                                                    if (file2 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    File[] fileArrListFiles = file2.listFiles();
                                                    if (fileArrListFiles != null) {
                                                        for (File file3 : fileArrListFiles) {
                                                            Intrinsics.checkExpressionValueIsNotNull(file3, "file");
                                                            if (file3.isFile()) {
                                                                File file4 = this.LIZJ;
                                                                String absolutePath2 = file3.getAbsolutePath();
                                                                Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "file.absolutePath");
                                                                if (file4 == null) {
                                                                    Intrinsics.throwNpe();
                                                                }
                                                                String strSubstring = absolutePath2.substring(file4.getAbsolutePath().length() + 1);
                                                                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
                                                                if (!((HashSet) this.LIZ).contains(strSubstring) && !StringsKt__StringsJVMKt.endsWith$default(strSubstring, ".gkfsf", false, 2, null)) {
                                                                    LIZ(file3, new File(this.LIZLLL, strSubstring));
                                                                }
                                                            } else {
                                                                LJII(file3);
                                                            }
                                                        }
                                                    }
                                                }

                                                /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
                                                
                                                    r2 = r13.LIZIZ;
                                                 */
                                                /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
                                                
                                                    if (r2 != null) goto L25;
                                                 */
                                                /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
                                                
                                                    kotlin.jvm.internal.Intrinsics.throwNpe();
                                                 */
                                                /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
                                                
                                                    r1 = (int) r4;
                                                    r2.readFully(r9, 0, r1);
                                                    r6.write(r9, 0, r1);
                                                 */
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                    To view partially-correct add '--show-bad-code' argument
                                                */
                                                public final void LJIIIIZZ(java.io.File r14) throws java.lang.Throwable {
                                                    /*
                                                        r13 = this;
                                                        boolean r0 = r14.exists()
                                                        r3 = 1007(0x3ef, float:1.411E-42)
                                                        if (r0 == 0) goto L2d
                                                        boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r14)
                                                        if (r0 != 0) goto L2d
                                                        com.bytedance.iesgurd.exception.BytePatchException r2 = new com.bytedance.iesgurd.exception.BytePatchException
                                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                                        java.lang.String r0 = r13.LJI
                                                        r1.append(r0)
                                                        java.lang.String r0 = "remove old file error: "
                                                        r1.append(r0)
                                                        java.lang.String r0 = r14.getPath()
                                                        r1.append(r0)
                                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                                        r2.<init>(r3, r0)
                                                        throw r2
                                                    L2d:
                                                        r7 = 0
                                                        java.io.RandomAccessFile r0 = r13.LIZIZ     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L9a
                                                        if (r0 != 0) goto L35
                                                        kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L9a
                                                    L35:
                                                        long r11 = r0.readLong()     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L9a
                                                        java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L9a
                                                        r6.<init>(r14)     // Catch: java.lang.Exception -> L74 java.lang.Throwable -> L9a
                                                        r10 = 8192(0x2000, float:1.14794E-41)
                                                        byte[] r9 = new byte[r10]     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        r7 = 0
                                                    L44:
                                                        int r0 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
                                                        if (r0 >= 0) goto L6d
                                                        long r4 = r11 - r7
                                                        long r1 = (long) r10     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                                                        if (r0 < 0) goto L5e
                                                        long r7 = r7 + r1
                                                        java.io.RandomAccessFile r0 = r13.LIZIZ     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        if (r0 != 0) goto L57
                                                        kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                    L57:
                                                        r0.readFully(r9)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        r6.write(r9)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        goto L44
                                                    L5e:
                                                        java.io.RandomAccessFile r2 = r13.LIZIZ     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        if (r2 != 0) goto L65
                                                        kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                    L65:
                                                        int r1 = (int) r4     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        r0 = 0
                                                        r2.readFully(r9, r0, r1)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                        r6.write(r9, r0, r1)     // Catch: java.lang.Exception -> L71 java.lang.Throwable -> L9d
                                                    L6d:
                                                        com.bytedance.geckox.utils.CloseableUtils.close(r6)
                                                        return
                                                    L71:
                                                        r5 = move-exception
                                                        r7 = r6
                                                        goto L75
                                                    L74:
                                                        r5 = move-exception
                                                    L75:
                                                        java.lang.String r4 = "c.b.iesgurd.upd.BytePatch"
                                                        java.lang.String r2 = "writeContentToFile"
                                                        java.lang.String r1 = "java/lang/Exception"
                                                        java.lang.String r0 = "1"
                                                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)     // Catch: java.lang.Throwable -> L9a
                                                        com.bytedance.iesgurd.exception.BytePatchException r2 = new com.bytedance.iesgurd.exception.BytePatchException     // Catch: java.lang.Throwable -> L9a
                                                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L9a
                                                        java.lang.String r0 = r13.LJI     // Catch: java.lang.Throwable -> L9a
                                                        r1.append(r0)     // Catch: java.lang.Throwable -> L9a
                                                        java.lang.String r0 = r5.getMessage()     // Catch: java.lang.Throwable -> L9a
                                                        r1.append(r0)     // Catch: java.lang.Throwable -> L9a
                                                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L9a
                                                        r2.<init>(r3, r0)     // Catch: java.lang.Throwable -> L9a
                                                        throw r2     // Catch: java.lang.Throwable -> L9a
                                                    L9a:
                                                        r0 = move-exception
                                                        r6 = r7
                                                        goto L9e
                                                    L9d:
                                                        r0 = move-exception
                                                    L9e:
                                                        com.bytedance.geckox.utils.CloseableUtils.close(r6)
                                                        throw r0
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: X.C1560950qc6.LJIIIIZZ(java.io.File):void");
                                                }

                                                public final void LIZ(File file2, File file3) throws Throwable {
                                                    FileChannel fileChannel;
                                                    FileChannel channel;
                                                    File parentFile2 = file3.getParentFile();
                                                    Intrinsics.checkExpressionValueIsNotNull(parentFile2, "dest.parentFile");
                                                    LIZIZ(parentFile2);
                                                    FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = null;
                                                    try {
                                                        channel = new FileInputStream(file2).getChannel();
                                                    } catch (Exception e) {
                                                        e = e;
                                                        fileChannel = null;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileChannel = null;
                                                    }
                                                    try {
                                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file3));
                                                        long size = channel.size();
                                                        long j = 0;
                                                        while (size > 0) {
                                                            long jTransferTo = channel.transferTo(j, size, fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                                                            if (jTransferTo > 0) {
                                                                j += jTransferTo;
                                                                size -= jTransferTo;
                                                            }
                                                        }
                                                        CloseableUtils.close(channel);
                                                        CloseableUtils.close(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        fileChannel = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = channel;
                                                        try {
                                                            CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.BytePatch", "cop", "java/lang/Exception", ProfileManager.VERSION);
                                                            StringBuilder sb4 = StringBuilderCache.get();
                                                            sb4.append(this.LJI);
                                                            sb4.append(e.getMessage());
                                                            throw new BytePatchException(1012, StringBuilderCache.release(sb4));
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            CloseableUtils.close(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                                                            CloseableUtils.close(fileChannel);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        fileChannel = fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel;
                                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = channel;
                                                        CloseableUtils.close(fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel);
                                                        CloseableUtils.close(fileChannel);
                                                        throw th;
                                                    }
                                                }

                                                public final void LIZLLL(File file2, String str2) throws Throwable {
                                                    if (file2.exists()) {
                                                        File file3 = new File(this.LIZLLL, str2);
                                                        File parentFile2 = file3.getParentFile();
                                                        Intrinsics.checkExpressionValueIsNotNull(parentFile2, "newFile.parentFile");
                                                        LIZIZ(parentFile2);
                                                        File file4 = this.LJ;
                                                        if (file4 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        File file5 = new File(file4.getParentFile(), "bytepatch_patch_temp_file");
                                                        LJIIIIZZ(file5);
                                                        try {
                                                            BsPatch bsPatch2 = BsPatch.LIZ;
                                                            File file6 = this.LIZLLL;
                                                            if (file6 == null) {
                                                                Intrinsics.throwNpe();
                                                            }
                                                            bsPatch2.LIZ(file2, file5, file6, str2);
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file5);
                                                            String strLJI = LJI();
                                                            MD5Utils mD5Utils = MD5Utils.INSTANCE;
                                                            String mD5$geckox_noasanRelease = mD5Utils.getMD5$geckox_noasanRelease(file3);
                                                            if (!Intrinsics.areEqual(mD5$geckox_noasanRelease, strLJI)) {
                                                                if (Intrinsics.areEqual(mD5Utils.getMD5$geckox_noasanRelease(file2), strLJI)) {
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append(this.LJI);
                                                                    sb4.append("old file is same");
                                                                    throw new BytePatchException(1024, StringBuilderCache.release(sb4));
                                                                }
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append(this.LJI);
                                                                sb5.append("md5 check failed, local md5:");
                                                                sb5.append(mD5$geckox_noasanRelease);
                                                                sb5.append(", expect md5:");
                                                                sb5.append(strLJI);
                                                                throw new BytePatchException(1011, StringBuilderCache.release(sb5));
                                                            }
                                                            return;
                                                        } catch (Exception e) {
                                                            CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.BytePatch", "handleTypeModify", "java/lang/Exception", ProfileManager.VERSION);
                                                            StringBuilder sb6 = StringBuilderCache.get();
                                                            sb6.append(this.LJI);
                                                            sb6.append("bspatch error:");
                                                            sb6.append(e.getMessage());
                                                            throw new BytePatchException(1010, StringBuilderCache.release(sb6));
                                                        }
                                                    }
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append(this.LJI);
                                                    sb7.append("path not exists: ");
                                                    throw new BytePatchException(1006, StringBuilderCache.release(sb7));
                                                }

                                                public final void LJ(File file2, String str2) throws Throwable {
                                                    if (file2.exists()) {
                                                        File file3 = new File(this.LIZLLL, str2);
                                                        LIZ(file2, file3);
                                                        if (this.LJFF == 0) {
                                                            String strLJI = LJI();
                                                            MD5Utils mD5Utils = MD5Utils.INSTANCE;
                                                            String mD5$geckox_noasanRelease = mD5Utils.getMD5$geckox_noasanRelease(file3);
                                                            if (!Intrinsics.areEqual(mD5$geckox_noasanRelease, strLJI)) {
                                                                String mD5$geckox_noasanRelease2 = mD5Utils.getMD5$geckox_noasanRelease(file2);
                                                                if (!Intrinsics.areEqual(mD5$geckox_noasanRelease2, mD5$geckox_noasanRelease)) {
                                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                                    sb4.append(this.LJI);
                                                                    sb4.append("copy error, old file md5:");
                                                                    sb4.append(mD5$geckox_noasanRelease2);
                                                                    sb4.append(", new file md5:");
                                                                    sb4.append(mD5$geckox_noasanRelease);
                                                                    sb4.append(", expect md5:");
                                                                    sb4.append(strLJI);
                                                                    throw new BytePatchException(1013, StringBuilderCache.release(sb4));
                                                                }
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append(this.LJI);
                                                                sb5.append("md5 check failed, local md5:");
                                                                sb5.append(mD5$geckox_noasanRelease);
                                                                sb5.append(", expect md5:");
                                                                sb5.append(strLJI);
                                                                throw new BytePatchException(1011, StringBuilderCache.release(sb5));
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append(this.LJI);
                                                    sb6.append("path not exists: ");
                                                    throw new BytePatchException(1006, StringBuilderCache.release(sb6));
                                                }

                                                public final void LJFF(File file2, File file3, File file4) throws IOException {
                                                    if (file2 != null && file2.exists() && !file2.isFile()) {
                                                        if (file4 != null && file4.exists() && !file4.isDirectory()) {
                                                            if (file3.exists() && file3.isFile()) {
                                                                StringBuilder sb4 = StringBuilderCache.get();
                                                                sb4.append("param dest error,  is a file: ");
                                                                sb4.append(file3.getPath());
                                                                throw new BytePatchException(1000, StringBuilderCache.release(sb4));
                                                            }
                                                            if (file3.exists() && file3.isDirectory() && !C1560420qbF.LIZJ(file3)) {
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("param dest error, remove failed: ");
                                                                sb5.append(file3.getPath());
                                                                throw new BytePatchException(1000, StringBuilderCache.release(sb5));
                                                            }
                                                            this.LIZJ = file2;
                                                            this.LIZLLL = file3;
                                                            this.LJ = file4;
                                                            try {
                                                                try {
                                                                    try {
                                                                        RandomAccessFile randomAccessFile = new RandomAccessFile(this.LJ, "rw");
                                                                        this.LIZIZ = randomAccessFile;
                                                                        byte[] bArr = new byte[8];
                                                                        randomAccessFile.readFully(bArr);
                                                                        Charset charset = Charsets.UTF_8;
                                                                        if (!(!Intrinsics.areEqual("BYTEDIFF", new String(bArr, charset)))) {
                                                                            RandomAccessFile randomAccessFile2 = this.LIZIZ;
                                                                            if (randomAccessFile2 == null) {
                                                                                Intrinsics.throwNpe();
                                                                            }
                                                                            byte b = randomAccessFile2.readByte();
                                                                            if (b <= 1 && b >= 0) {
                                                                                this.LJFF = b;
                                                                                LIZJ();
                                                                                this.LJI = "";
                                                                                if (b == 0) {
                                                                                    LJII(this.LIZJ);
                                                                                }
                                                                                return;
                                                                            }
                                                                            StringBuilder sb6 = StringBuilderCache.get();
                                                                            sb6.append("unsupported version: ");
                                                                            sb6.append((int) b);
                                                                            throw new BytePatchException(1005, StringBuilderCache.release(sb6));
                                                                        }
                                                                        throw new BytePatchException(1005, "not bytediff file: ".concat(new String(bArr, charset)));
                                                                    } catch (Exception e) {
                                                                        CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.BytePatch", "doPatch", "java/lang/Exception", ProfileManager.VERSION);
                                                                        C1560420qbF.LIZJ(this.LIZLLL);
                                                                        StringBuilder sb7 = StringBuilderCache.get();
                                                                        sb7.append(this.LJI);
                                                                        sb7.append(e.getMessage());
                                                                        throw new BytePatchException(1099, StringBuilderCache.release(sb7));
                                                                    }
                                                                } catch (BytePatchException e2) {
                                                                    CatcherTrace.reportThrowable(e2, "c.b.iesgurd.upd.BytePatch", "doPatch", "com/bytedance/iesgurd/exception/BytePatchException", ProfileManager.VERSION);
                                                                    C1560420qbF.LIZJ(this.LIZLLL);
                                                                    throw e2;
                                                                }
                                                            } finally {
                                                                CloseableUtils.close(this.LIZIZ);
                                                            }
                                                        }
                                                        StringBuilder sb8 = StringBuilderCache.get();
                                                        sb8.append("param patch error: ");
                                                        if (file4 == null) {
                                                            Intrinsics.throwNpe();
                                                        }
                                                        sb8.append(file4.getPath());
                                                        throw new BytePatchException(1000, StringBuilderCache.release(sb8));
                                                    }
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("param src error: ");
                                                    if (file2 == null) {
                                                        Intrinsics.throwNpe();
                                                    }
                                                    sb9.append(file2.getPath());
                                                    throw new BytePatchException(1000, StringBuilderCache.release(sb9));
                                                }
                                            }.LJFF(c1560460qbJ.LJ, c1560460qbJ.LIZLLL, fileLIZJ);
                                            File channelFile2 = c1560460qbJ.LIZJ;
                                            Intrinsics.checkExpressionValueIsNotNull(channelFile2, "channelFile");
                                            String absolutePath2 = channelFile2.getAbsolutePath();
                                            Intrinsics.checkExpressionValueIsNotNull(absolutePath2, "channelFile.absolutePath");
                                            C1557400qWN.LIZLLL(absolutePath2);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
                                            c1560460qbJ.LIZIZ.LJIIIIZZ = System.currentTimeMillis() - jCurrentTimeMillis4;
                                        } catch (BytePatchException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Activator", "bytePatch", "com/bytedance/iesgurd/exception/BytePatchException", ProfileManager.VERSION);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append('[');
                                            sb4.append(c1560460qbJ.LJFF);
                                            sb4.append("]merge dir failed: ");
                                            sb4.append(e.getMessage());
                                            GeckoLogger.LJFF(StringBuilderCache.release(sb4));
                                            int code2 = e.getCode();
                                            String message = e.getMessage();
                                            if (message == null) {
                                                message = "";
                                            }
                                            throw new UpdateException(code2, message);
                                        }
                                    } catch (Throwable th) {
                                        File channelFile3 = c1560460qbJ.LIZJ;
                                        Intrinsics.checkExpressionValueIsNotNull(channelFile3, "channelFile");
                                        String absolutePath3 = channelFile3.getAbsolutePath();
                                        Intrinsics.checkExpressionValueIsNotNull(absolutePath3, "channelFile.absolutePath");
                                        C1557400qWN.LIZLLL(absolutePath3);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
                                        throw th;
                                    }
                                } else {
                                    throw new UpdateException(ErrorCode.BYTE_PATCH_LOCK, "read lock failed");
                                }
                            } else {
                                c1560460qbJ.LIZIZ();
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.iesgurd.upd.Activator", "decompressZstd", "java/lang/Throwable", ProfileManager.VERSION);
                            interfaceC1560510qbOCreate.LIZLLL();
                            throw new UpdateException(ErrorCode.DECOMPRESS_ZSTD_CHECK, th2.getMessage());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.iesgurd.upd.Activator", "decompressZstd", "java/lang/Exception", ProfileManager.VERSION);
                        interfaceC1560510qbOCreate.LIZLLL();
                        throw new UpdateException(ErrorCode.DECOMPRESS_ZSTD, e2.getMessage());
                    }
                } catch (Throwable th3) {
                    c1560460qbJ.LIZ.LIZLLL();
                    throw th3;
                }
            } else if (prepareMeta.isSingleFile()) {
                if (updateWithPatch) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('[');
                    sb5.append(prepareMeta);
                    sb5.append("]start merge patch");
                    GeckoLogger.LIZ(StringBuilderCache.release(sb5));
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    File fileLIZJ2 = c1560460qbJ.LIZ.LIZJ();
                    c1560460qbJ.LIZ.LIZIZ();
                    c1560460qbJ.LIZ.release();
                    File[] fileArrListFiles = c1560460qbJ.LJ.listFiles();
                    if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                        File oldFile = fileArrListFiles[0];
                        File fileLIZ = c1560460qbJ.LIZ();
                        File channelFile4 = c1560460qbJ.LIZJ;
                        Intrinsics.checkExpressionValueIsNotNull(channelFile4, "channelFile");
                        String channelPath = channelFile4.getAbsolutePath();
                        Intrinsics.checkExpressionValueIsNotNull(channelPath, "channelPath");
                        try {
                            if (C1557400qWN.LIZIZ(channelPath)) {
                                try {
                                    bsPatch = BsPatch.LIZ;
                                    Intrinsics.checkExpressionValueIsNotNull(oldFile, "oldFile");
                                    parentFile = fileLIZ.getParentFile();
                                    Intrinsics.checkExpressionValueIsNotNull(parentFile, "destFile.parentFile");
                                    name = fileLIZ.getName();
                                } catch (Exception e3) {
                                    e = e3;
                                }
                                try {
                                    Intrinsics.checkExpressionValueIsNotNull(name, "destFile.name");
                                    bsPatch.LIZ(oldFile, fileLIZJ2, parentFile, name);
                                    C1557400qWN.LIZLLL(channelPath);
                                    C1560420qbF.LIZJ(fileLIZJ2);
                                    InterfaceC1560510qbO interfaceC1560510qbOCreate2 = BufferPolicy.LIZ.create(fileLIZ, fileLIZ.length());
                                    interfaceC1560510qbOCreate2.position(0L);
                                    try {
                                        MD5Utils mD5Utils = MD5Utils.INSTANCE;
                                        C1560520qbP c1560520qbP = new C1560520qbP(interfaceC1560510qbOCreate2);
                                        PrepareMetaPackage fullPackage = prepareMeta.getFullPackage();
                                        if (fullPackage == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        mD5Utils.check$geckox_noasanRelease(c1560520qbP, fullPackage.getMd5());
                                        c1560460qbJ.LIZ = interfaceC1560510qbOCreate2;
                                        prepareMeta.setUpdateBuffer(interfaceC1560510qbOCreate2);
                                        c1560460qbJ.LIZIZ.LJIIIZ = System.currentTimeMillis() - jCurrentTimeMillis5;
                                    } catch (Throwable th4) {
                                        CatcherTrace.reportThrowable(th4, "c.b.iesgurd.upd.Activator", "mergePatch", "java/lang/Throwable", ProfileManager.VERSION);
                                        throw new UpdateException(ErrorCode.MERGE_PATCH_CHECK, th4.getMessage());
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    CatcherTrace.reportThrowable(e, "c.b.iesgurd.upd.Activator", "mergePatch", "java/lang/Exception", ProfileManager.VERSION);
                                    throw new UpdateException(ErrorCode.MERGE_PATCH, e.getMessage());
                                }
                            } else {
                                throw new UpdateException(ErrorCode.MERGE_PATCH_LOCK, "read lock failed");
                            }
                        } catch (Throwable th5) {
                            C1557400qWN.LIZLLL(channelPath);
                            C1560420qbF.LIZJ(fileLIZJ2);
                            throw th5;
                        }
                    } else {
                        throw new UpdateException(ErrorCode.MERGE_PATCH_NO_LOCAL, "get old file is null");
                    }
                } else if (c1560460qbJ.LIZLLL.mkdirs()) {
                    if (!prepareMeta.getDownloadFile().renameTo(c1560460qbJ.LIZ())) {
                        throw new UpdateException(ErrorCode.RENAME_SINGLE, "single file channel rename failed");
                    }
                } else {
                    throw new UpdateException(ErrorCode.RENAME_SINGLE, "single file channel make dir failed");
                }
            } else {
                c1560460qbJ.LIZIZ();
            }
            try {
                new C1560360qb9(prepareMeta).LIZIZ();
                c1560460qbJ.LIZIZ.LJFF = System.currentTimeMillis() - jCurrentTimeMillis2;
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.b.iesgurd.upd.Activator", "st", "java/lang/Throwable", ProfileManager.VERSION);
                throw new UpdateException(ErrorCode.RENAME, th6.getMessage());
            }
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.b.iesgurd.upd.dow46", "downloadWithIndex", "java/lang/Throwable", ProfileManager.VERSION);
            if ((this.LJI.LJIILIIL || this.LJFF.getUsePcdn()) && this.LIZLLL < urlList.size() - 1) {
                this.LIZLLL++;
                c1560560qbTLIZ.LJ++;
                LIZIZ();
                return;
            }
            if (th7 instanceof UpdateException) {
                code = th7.getCode();
            } else {
                code = ErrorCode.DOWNLOAD_OTHER.getCode();
            }
            String message2 = th7.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            final UpdateException updateException = new UpdateException(code, message2);
            GeckoExecutors.LIZ().execute(new Runnable() { // from class: X.0qbD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C1560450qbI c1560450qbI = this.a;
                        GeckoUpdateListener geckoUpdateListener = c1560450qbI.LJ;
                        if (geckoUpdateListener != null) {
                            geckoUpdateListener.onDownloadFail(c1560450qbI.LJFF.getPack(), updateException);
                        }
                        Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
                        while (it.hasNext()) {
                            ((GeckoUpdateListener) it.next()).onDownloadFail(this.a.LJFF.getPack(), updateException);
                        }
                    } catch (Throwable th8) {
                        CatcherTrace.reportThrowable(th8, "c.b.iesgurd.upd.Downloader$onFailed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GeckoLogger.LJFF(O.C("download onFailed exception: ", th8.getMessage()));
                    }
                }
            });
            throw updateException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02bc A[Catch: all -> 0x02cb, TryCatch #6 {all -> 0x02cb, blocks: (B:103:0x02af, B:105:0x02bc, B:106:0x02bf, B:107:0x02ca), top: B:123:0x02af }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01f2 A[Catch: all -> 0x02ad, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x02ad, blocks: (B:71:0x01f2, B:78:0x0233), top: B:120:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0233 A[Catch: all -> 0x02ad, PHI: r9 r14
      0x0233: PHI (r9v7 com.bytedance.geckox.buffer.stream.BufferOutputStream) = 
      (r9v9 com.bytedance.geckox.buffer.stream.BufferOutputStream)
      (r9v11 com.bytedance.geckox.buffer.stream.BufferOutputStream)
     binds: [B:70:0x01f0, B:63:0x01e2] A[DONT_GENERATE, DONT_INLINE]
      0x0233: PHI (r14v1 boolean) = (r14v3 boolean), (r14v5 boolean) binds: [B:70:0x01f0, B:63:0x01e2] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x02ad, blocks: (B:71:0x01f2, B:78:0x0233), top: B:120:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0262  */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0qbO] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1560450qbI.LIZJ(java.lang.String):void");
    }

    public C1560450qbI(PrepareMeta prepareMeta, C1559740qa9 c1559740qa9) {
        String str;
        this.LJFF = prepareMeta;
        this.LJI = c1559740qa9;
        if (prepareMeta.getUpdateWithPatch()) {
            str = "DOWNLOAD_PATCH";
        } else {
            str = "DOWNLOAD_FULL";
        }
        this.LIZ = str;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0050: INVOKE (r2 I:X.18pW) = (r6 I:com.bytedance.geckox.buffer.stream.BufferOutputStream) VIRTUAL call: com.bytedance.geckox.buffer.stream.BufferOutputStream.getHttpRequestInfo():X.18pW A[MD:():X.18pW (m)] (LINE:50659408), block:B:12:0x0050 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.bytedance.geckox.buffer.stream.BufferOutputStream] */
    public static void LIZ(String str, PrepareMeta prepareMeta, BufferOutputStream bufferOutputStream) {
        ?? httpRequestInfo;
        try {
            GeckoGlobalManager geckoGlobalManagerInst = GeckoGlobalManager.inst();
            Intrinsics.checkExpressionValueIsNotNull(geckoGlobalManagerInst, "GeckoGlobalManager.inst()");
            GeckoGlobalConfig config = geckoGlobalManagerInst.getGlobalConfig();
            Intrinsics.checkExpressionValueIsNotNull(config, "config");
            INetWork netWork = config.getNetWork();
            Intrinsics.checkExpressionValueIsNotNull(netWork, "config.netWork");
            Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
            if ((netWork instanceof InterfaceC1560550qbS) && mapEmptyMap != null) {
                ((InterfaceC1560550qbS) netWork).LIZ(str, prepareMeta.getPackage().getLength(), bufferOutputStream, mapEmptyMap);
            } else {
                netWork.downloadFile(str, prepareMeta.getPackage().getLength(), bufferOutputStream);
            }
            C21445518pW httpRequestInfo2 = bufferOutputStream.getHttpRequestInfo();
            if (httpRequestInfo2 != null) {
                prepareMeta.originCDNDuration = httpRequestInfo2.LJIILLIIL;
                prepareMeta.originCDNReceivedBytes = httpRequestInfo2.LJIIZILJ;
            }
        } catch (Throwable th) {
            C21445518pW httpRequestInfo3 = httpRequestInfo.getHttpRequestInfo();
            if (httpRequestInfo3 != null) {
                prepareMeta.originCDNDuration = httpRequestInfo3.LJIILLIIL;
                prepareMeta.originCDNReceivedBytes = httpRequestInfo3.LJIIZILJ;
            }
            throw th;
        }
    }
}
