package X;

import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13LD, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13LD implements C13OU {
    public final IAwemeService LIZ = AwemeService.LJIJI();

    public final MetaInfo LIZ(String str) {
        Aweme awemeById;
        Video video;
        IAwemeService iAwemeService = this.LIZ;
        String meta = null;
        if (iAwemeService != null && (awemeById = iAwemeService.getAwemeById(str)) != null && (video = awemeById.getVideo()) != null) {
            meta = video.getMeta();
        }
        MetaInfo metaInfoFrom = MetaInfo.from(meta);
        Intrinsics.checkNotNullExpressionValue(metaInfoFrom, "from(...)");
        return metaInfoFrom;
    }
}
