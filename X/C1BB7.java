package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BB7, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BB7 {

    @SerializedName(LiveAudienceAvatarConfig.DEFAULT)
    public final List<C19921312qG> LIZ;

    @SerializedName("live")
    public final List<C19921312qG> LIZIZ;

    public final List<C19921312qG> LIZ() {
        return this.LIZIZ;
    }

    public final List<C19921312qG> LIZIZ() {
        return this.LIZ;
    }

    public C1BB7() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C1BB7(List<C19921312qG> normalConfig, List<C19921312qG> liveConfig) {
        Intrinsics.checkNotNullParameter(normalConfig, "normalConfig");
        Intrinsics.checkNotNullParameter(liveConfig, "liveConfig");
        this.LIZ = normalConfig;
        this.LIZIZ = liveConfig;
    }
}
