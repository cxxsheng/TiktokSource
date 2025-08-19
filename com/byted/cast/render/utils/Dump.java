package com.byted.cast.render.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* loaded from: classes30.dex */
public class Dump {
    public File dumpFile;
    public boolean isReady;

    public boolean isReady() {
        return this.isReady;
    }

    public void writeData(byte[] bArr) throws IOException {
        if (!this.isReady) {
            return;
        }
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.dumpFile, true));
            bufferedOutputStream.write(bArr);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
        }
    }

    public boolean setFilePath(String str, String str2) {
        File file = new File(str);
        if (!file.exists() && !file.mkdir()) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(File.separator);
        sb.append(str2);
        this.dumpFile = new File(StringBuilderCache.release(sb));
        this.isReady = true;
        return true;
    }
}
