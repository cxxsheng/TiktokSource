package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0zHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1894000zHH implements InterfaceC1893970zHE {
    public final String LIZ;
    public final FileBinaryResource LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    @Override // X.InterfaceC1893970zHE
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1893970zHE
    public final long getSize() {
        if (this.LIZJ < 0) {
            this.LIZJ = this.LIZIZ.size();
        }
        return this.LIZJ;
    }

    @Override // X.InterfaceC1893970zHE
    public final long getTimestamp() {
        if (this.LIZLLL < 0) {
            this.LIZLLL = this.LIZIZ.getFile().lastModified();
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1893970zHE
    public final int LIZ() {
        String str = this.LIZ;
        try {
            if (C1893960zHD.LIZIZ && !TextUtils.isEmpty(str)) {
                HashMap<String, Integer> map = C1893960zHD.LIZJ;
                if (map.containsKey(str)) {
                    return map.get(str).intValue();
                }
                return 0;
            }
            return 0;
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getVisitCount: Throwable = ");
            sb.append(th);
            FLog.d("DiskCacheUtil", StringBuilderCache.release(sb));
            return 0;
        }
    }

    public C1894000zHH(String str, File file) {
        Preconditions.checkNotNull(file);
        Preconditions.checkNotNull(str);
        this.LIZ = str;
        this.LIZIZ = FileBinaryResource.createOrNull(file);
        this.LIZJ = -1L;
        this.LIZLLL = -1L;
    }
}
