package cn.ever.cloud.android.runtime;

import android.content.Context;
import cn.ever.cloud.utils.DigestUtils;
import cn.ever.cloud.utils.HexUtils;
import cn.ever.cloud.utils.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.zip.CRC32;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DigestHasher {
    public final Context context;

    public DigestHasher(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final Result<DigestUtils.HashResult> hashMd5AndCrc(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Result.Companion companion = Result.Companion;
            DigestUtils.HashResult hashResultCalcHashResult = DigestUtils.calcHashResult(this.context, path);
            Intrinsics.checkNotNullExpressionValue(hashResultCalcHashResult, "DigestUtils.calcHashResult(context, path)");
            return companion.success(hashResultCalcHashResult);
        } catch (Throwable th) {
            return Result.Companion.failure(th);
        }
    }

    public final Result<DigestUtils.HashResult> hashMd5AndCrc(String path, long j, long j2) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Result.Companion companion = Result.Companion;
            RandomAccessFile randomAccessFile = new RandomAccessFile(new File(path), "r");
            if (randomAccessFile.length() >= j + j2) {
                try {
                    randomAccessFile.seek(j);
                    byte[] bArr = new byte[4096];
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    CRC32 crc32 = new CRC32();
                    while (true) {
                        int i = randomAccessFile.read(bArr, 0, Math.min((int) j2, 4096));
                        if (i > 0) {
                            messageDigest.update(bArr, 0, i);
                            crc32.update(bArr, 0, i);
                            j2 -= i;
                        } else {
                            String strFromBytes = HexUtils.fromBytes(messageDigest.digest());
                            Intrinsics.checkNotNullExpressionValue(strFromBytes, "HexUtils.fromBytes(md.digest())");
                            DigestUtils.HashResult hashResult = new DigestUtils.HashResult(strFromBytes, Long.valueOf(crc32.getValue()));
                            CloseableKt.closeFinally(randomAccessFile, null);
                            return companion.success(hashResult);
                        }
                    }
                } finally {
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file size ");
                sb.append(randomAccessFile.length());
                sb.append(" less than offset: ");
                sb.append(j);
                sb.append(" + len: ");
                sb.append(j2);
                throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            return Result.Companion.failure(th);
        }
    }
}
