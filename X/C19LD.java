package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExemption;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19LD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LD {
    public final String LIZ;
    public final VideoItemParams LIZIZ;
    public final List<BtnExemption> LIZJ;
    public final String LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19LD(String btnName, VideoItemParams videoItemParams, List<? extends BtnExemption> list, String str, String str2) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        this.LIZ = btnName;
        this.LIZIZ = videoItemParams;
        this.LIZJ = list;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
