package X;

import android.net.Uri;
import com.bytedance.ies.argus.api.ArgusResourceType;
import com.bytedance.ies.argus.api.params.ArgusResourceFrom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524890pfw {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Long LJI;
    public final ArgusResourceFrom LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Uri LJIIJJI;
    public final Long LJIIL;
    public final String LJIILIIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxSignResourceInfo(verifyUrl=");
        sb.append(this.LJIILIIL);
        sb.append(", sourceUrl=");
        sb.append(this.LIZ);
        sb.append(", cdnUrl=");
        sb.append(this.LIZIZ);
        sb.append(", channel=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(", schemaUrl=");
        sb.append(this.LJ);
        sb.append(", loaderName=");
        sb.append(this.LJFF);
        sb.append(", resourceVersion=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524890pfw(String sourceUrl, String str, String str2, String str3, String loaderName, Long l, ArgusResourceType resourceType, ArgusResourceFrom argusResourceFrom, String str4, String str5, String accessKey, Uri srcUri, Long l2) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(loaderName, "loaderName");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(srcUri, "srcUri");
        this.LIZ = sourceUrl;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = null;
        this.LJFF = loaderName;
        this.LJI = l;
        this.LJII = argusResourceFrom;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = accessKey;
        this.LJIIJJI = srcUri;
        this.LJIIL = l2;
        if (str == null || (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) {
            if (str2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("gecko://");
                sb.append(str2);
                sb.append('/');
                sb.append(str3 != null ? StringsKt__StringsKt.trimStart(str3, '/') : null);
                str = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unknown://biz/");
                sb2.append(sourceUrl);
                str = StringBuilderCache.release(sb2);
            }
        }
        this.LJIILIIL = str;
    }
}
