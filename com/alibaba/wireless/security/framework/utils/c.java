package com.alibaba.wireless.security.framework.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* loaded from: classes3.dex */
public class c {
    public FileChannel a;
    public FileLock b;
    public RandomAccessFile c;
    public File d;
    public boolean e;
    public String f;

    public c(Context context, String str) {
        this.e = true;
        this.f = str;
        this.e = c();
    }

    private boolean c() throws IOException {
        try {
            File file = new File(this.f);
            this.d = file;
            if (!file.exists()) {
                this.d.createNewFile();
            }
        } catch (Exception unused) {
            if (!this.d.exists()) {
                try {
                    this.d.createNewFile();
                } catch (Exception unused2) {
                }
            }
        }
        File file2 = this.d;
        return file2 != null && file2.exists();
    }

    public boolean a() throws IOException {
        if (!this.e) {
            boolean zC = c();
            this.e = zC;
            if (!zC) {
                return true;
            }
        }
        try {
            if (this.d == null) {
                return false;
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.d, "rw");
            this.c = randomAccessFile;
            FileChannel channel = randomAccessFile.getChannel();
            this.a = channel;
            this.b = channel.lock();
            return true;
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public boolean b() throws IOException {
        boolean z = true;
        if (!this.e) {
            return true;
        }
        try {
            FileLock fileLock = this.b;
            if (fileLock != null) {
                fileLock.release();
                this.b = null;
            }
        } catch (IOException unused) {
            z = false;
        }
        try {
            FileChannel fileChannel = this.a;
            if (fileChannel != null) {
                fileChannel.close();
                this.a = null;
            }
        } catch (IOException unused2) {
            z = false;
        }
        try {
            RandomAccessFile randomAccessFile = this.c;
            if (randomAccessFile != null) {
                randomAccessFile.close();
                this.c = null;
            }
            return z;
        } catch (IOException unused3) {
            return false;
        }
    }
}
