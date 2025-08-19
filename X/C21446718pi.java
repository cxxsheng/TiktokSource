package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21446718pi {
    public final String LIZ;
    public final String LIZIZ;
    public C1744930vOq LIZJ;
    public Boolean LIZLLL;
    public String LJ;
    public EncryptedVideoContent LJFF;
    public EncryptUrlModel LJI;
    public boolean LJII;
    public Boolean LJIIIIZZ;
    public String LJIIIZ;
    public UrlModel LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21446718pi) {
            return CheckNpe.checkEqual(((C21446718pi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompileUploadManager$UploadResult:%s,%s", LIZ());
    }

    public C21446718pi(String rawVideoPath, String outputContainerPath) {
        Intrinsics.checkNotNullParameter(rawVideoPath, "rawVideoPath");
        Intrinsics.checkNotNullParameter(outputContainerPath, "outputContainerPath");
        this.LIZ = rawVideoPath;
        this.LIZIZ = outputContainerPath;
    }
}
