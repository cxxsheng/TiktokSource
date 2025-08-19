package X;

import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimPlayTokenAuth;
import java.util.List;

/* renamed from: X.13Sl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20055613Sl implements InterfaceC20084013bP {
    public final /* synthetic */ Video LIZ;

    @Override // X.InterfaceC20084013bP
    public final List<JsonElement> LIZ() {
        return this.LIZ.getVideoThumbs();
    }

    @Override // X.InterfaceC20084013bP
    public final SimDashVideoInfo LIZIZ() {
        return C20055313Si.LIZ(this.LIZ.getDashVideoInfo());
    }

    @Override // X.InterfaceC20084013bP
    public final SimPlayTokenAuth LIZJ() {
        return C20055213Sh.LJII(this.LIZ.getDrmTokenAuth());
    }

    public C20055613Sl(Video video) {
        this.LIZ = video;
    }
}
