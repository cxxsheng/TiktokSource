package X;

import com.ss.android.ugc.aweme.enterprise.shop.model.VideoInfo;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kxr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343800kxr {
    public static InterfaceC1662260tFV LIZ;
    public static VideoInfo LIZIZ;

    public static InterfaceC20076613aD LIZ() {
        String vid;
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        VideoInfo videoInfo = LIZIZ;
        ArrayList<String> playAddress = null;
        if (videoInfo != null) {
            vid = videoInfo.getVid();
        } else {
            vid = null;
        }
        simDataBuilder.setSourceID(vid);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        VideoInfo videoInfo2 = LIZIZ;
        if (videoInfo2 != null) {
            playAddress = videoInfo2.getPlayAddress();
        }
        c20121713hUCreatePlayItem.LIZLLL = playAddress;
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setLoop(false);
        playerOptionsBuilderPlayerOptions.setMute(true);
        playerOptionsBuilderPlayerOptions.setMediaType(MediaType.VIDEO);
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = playerOptionsBuilderPlayerOptions.setUpToBuilder().toBuild().buildIPlayRequest();
        Intrinsics.checkNotNullExpressionValue(interfaceC20076613aDBuildIPlayRequest, "buildIPlayRequest(...)");
        return interfaceC20076613aDBuildIPlayRequest;
    }
}
