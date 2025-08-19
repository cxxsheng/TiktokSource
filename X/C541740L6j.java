package X;

import com.ss.android.ugc.aweme.memories.cloudalbum.settings.CloudAlbumConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541740L6j {
    public final CloudAlbumConfig LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public long LJFF;

    public C541740L6j(CloudAlbumConfig uploadConfig) {
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        this.LIZ = uploadConfig;
        this.LIZIZ = uploadConfig.getMaxUploadCount();
        long j = 1024;
        this.LIZJ = uploadConfig.getMaxStorage() * j * j;
        this.LIZLLL = uploadConfig.getMaxMediaSize() * j * j;
        this.LJ = uploadConfig.getVideoMaxDuration() * 1000;
    }
}
