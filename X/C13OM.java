package X;

import android.util.Pair;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.List;

/* renamed from: X.13OM, reason: invalid class name */
/* loaded from: classes36.dex */
public interface C13OM {
    String LIZ(SimBitRate simBitRate);

    Pair<IResolution, String> LIZIZ(SimBitRate simBitRate);

    C13OG LIZJ(IResolution iResolution);

    List<C13ON> LIZLLL(SimVideoUrlModel simVideoUrlModel);

    C13ON LJ(String str, String str2);

    int getDuration();

    VideoModel getTag();

    String getVideoId();
}
