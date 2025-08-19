package com.benchmark.presenter;

import X.C07NK;
import X.C1784050wPw;
import android.os.StatFs;
import com.GlobalProxyLancet;
import com.benchmark.settings.BXIOSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;
import java.util.Random;

/* loaded from: classes3.dex */
public class IOBridge {
    public static Random randomGenerator = new Random();
    public boolean internal;
    public BXIOSettings settings;
    public String testFile;

    public void afterRun() {
        C07NK.LIZIZ(this.testFile);
    }

    public boolean isExternalStorageWritable() {
        return "mounted".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState());
    }

    public HashMap<String, Float> runIOTest() throws IOException {
        HashMap<String, Float> map = new HashMap<>();
        BXIOSettings bXIOSettings = this.settings;
        float fWrite = write(bXIOSettings.blockSize, bXIOSettings.blockNum, true, this.testFile);
        C07NK.LIZIZ(this.testFile);
        BXIOSettings bXIOSettings2 = this.settings;
        float fWrite2 = write(bXIOSettings2.blockSize, bXIOSettings2.blockNum, false, this.testFile);
        BXIOSettings bXIOSettings3 = this.settings;
        float f = read(bXIOSettings3.blockSize, bXIOSettings3.blockNum, true, this.testFile);
        BXIOSettings bXIOSettings4 = this.settings;
        float f2 = read(bXIOSettings4.blockSize, bXIOSettings4.blockNum, false, this.testFile);
        float fFloor = ((float) Math.floor(fWrite * 100.0f)) / 100.0f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runIOTest: random_write: ");
        sb.append(fFloor);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("IOBridge");
        map.put("random_write", Float.valueOf(fFloor));
        float fFloor2 = ((float) Math.floor(f * 100.0f)) / 100.0f;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("runIOTest: random_read: ");
        sb2.append(fFloor2);
        StringBuilderCache.release(sb2);
        C1784050wPw.LIZ("IOBridge");
        map.put("random_read", Float.valueOf(fFloor2));
        float fFloor3 = ((float) Math.floor(fWrite2 * 100.0f)) / 100.0f;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("runIOTest: sequential_write: ");
        sb3.append(fFloor3);
        StringBuilderCache.release(sb3);
        C1784050wPw.LIZ("IOBridge");
        map.put("sequential_write", Float.valueOf(fFloor3));
        float fFloor4 = ((float) Math.floor(f2 * 100.0f)) / 100.0f;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("runIOTest: sequential_read: ");
        sb4.append(fFloor4);
        StringBuilderCache.release(sb4);
        C1784050wPw.LIZ("IOBridge");
        map.put("sequential_read", Float.valueOf(fFloor4));
        return map;
    }

    public int prepare(BXIOSettings bXIOSettings) {
        long blockSizeLong;
        long jLIZ;
        if (!this.internal && !isExternalStorageWritable()) {
            return -10003;
        }
        if (bXIOSettings.mode.equalsIgnoreCase("internal")) {
            this.internal = true;
        }
        long j = -1;
        try {
            if (this.internal) {
                StatFs statFs = new StatFs(bXIOSettings.cachePathDir);
                blockSizeLong = statFs.getBlockSizeLong();
                jLIZ = C07NK.LIZ(statFs);
            } else {
                StatFs statFs2 = new StatFs(bXIOSettings.externalCacheDir);
                blockSizeLong = statFs2.getBlockSizeLong();
                jLIZ = C07NK.LIZ(statFs2);
            }
            j = jLIZ * blockSizeLong;
        } catch (IllegalArgumentException unused) {
        }
        if (j >= bXIOSettings.blockNum * 10 * bXIOSettings.blockSize) {
            this.settings = bXIOSettings;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(bXIOSettings.cachePathDir);
            String str = File.separator;
            sb.append(str);
            sb.append("test.file");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(bXIOSettings.externalCacheDir);
            sb2.append(str);
            sb2.append("test.file");
            String strRelease2 = StringBuilderCache.release(sb2);
            if (!this.internal) {
                strRelease = strRelease2;
            }
            this.testFile = strRelease;
            return 0;
        }
        return -10002;
    }

    public static float read(int i, int i2, boolean z, String str) throws IOException {
        long jNanoTime;
        int i3;
        File file = new File(str);
        byte[] bArr = new byte[i];
        if (z) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            jNanoTime = System.nanoTime();
            i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                try {
                    try {
                        randomAccessFile.seek(randomGenerator.nextInt(i2 - 1) * i);
                        randomAccessFile.readFully(bArr, 0, i);
                        i3 += i;
                    } finally {
                        randomAccessFile.close();
                    }
                } catch (IOException e) {
                    throw e;
                }
            }
        } else {
            FileInputStream fileInputStream = new FileInputStream(file);
            jNanoTime = System.nanoTime();
            i3 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                try {
                    try {
                        fileInputStream.read(bArr, 0, i);
                        i3 += i;
                    } catch (IOException e2) {
                        throw e2;
                    }
                } finally {
                    fileInputStream.close();
                }
            }
        }
        return (i3 / (System.nanoTime() - jNanoTime)) * 1000.0f;
    }

    public static float write(int i, int i2, boolean z, String str) throws IOException {
        long jNanoTime;
        int i3;
        byte[] bArr = new byte[i];
        for (int i4 = 0; i4 < i; i4++) {
            bArr[i4] = -16;
        }
        File file = new File(str);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            file.createNewFile();
            C1784050wPw.LIZIZ("IOBenchmarkTest");
        }
        if (z) {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            jNanoTime = System.nanoTime();
            i3 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                try {
                    try {
                        randomAccessFile.seek(randomGenerator.nextInt(i2 - 1) * i);
                        randomAccessFile.write(bArr, 0, i);
                        i3 += i;
                    } catch (IOException e) {
                        throw e;
                    }
                } finally {
                    randomAccessFile.close();
                }
            }
        } else {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            jNanoTime = System.nanoTime();
            i3 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                try {
                    try {
                        fileOutputStream.write(bArr, 0, i);
                        i3 += i;
                    } finally {
                        fileOutputStream.close();
                    }
                } catch (IOException e2) {
                    throw e2;
                }
            }
        }
        return (i3 / (System.nanoTime() - jNanoTime)) * 1000.0f;
    }
}
