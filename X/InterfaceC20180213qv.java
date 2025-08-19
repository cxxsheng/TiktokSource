package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;

/* renamed from: X.13qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20180213qv {
    void LJFF();

    Bitmap LJIIJ(float f);

    long getCurrentPosition();

    IResolution getCurrentResolution();

    long getDuration();

    IPlayer.VideoInfo getVideoInfo();

    int getWatchedDuration();
}
