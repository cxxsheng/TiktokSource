package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C522300KTp implements InterfaceC527130Kf6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C522300KTp)) {
            return false;
        }
        C522300KTp c522300KTp = (C522300KTp) obj;
        return Intrinsics.areEqual(this.LIZ, c522300KTp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c522300KTp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c522300KTp.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectCapturedPhotoPathGenerator(videoDir=");
        sb.append(this.LIZ);
        sb.append(", segmentDir=");
        sb.append(this.LIZIZ);
        sb.append(", imageFilePath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C522300KTp() {
        this(null, null, null);
    }

    @Override // X.InterfaceC527130Kf6
    public final String LIZ() {
        String strRelease;
        if (TextUtils.isEmpty(this.LIZ)) {
            return "";
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(File.separator);
            sb.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.LIZ;
        }
        Locale locale = Locale.getDefault();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(System.currentTimeMillis());
        sb2.append("_random");
        String str = String.format(locale, "%s/IMG_%s.png", Arrays.copyOf(new Object[]{strRelease, StringBuilderCache.release(sb2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // X.InterfaceC527130Kf6
    public final String LIZIZ() {
        String strRelease;
        if (TextUtils.isEmpty(this.LIZ)) {
            return "";
        }
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ);
            sb.append(File.separator);
            sb.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.LIZ;
        }
        File file = new File(strRelease);
        if (!file.exists()) {
            file.mkdirs();
        }
        file.exists();
        String str = String.format(Locale.getDefault(), "%s/IMG_%s.png", Arrays.copyOf(new Object[]{strRelease, this.LIZJ}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public C522300KTp(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
