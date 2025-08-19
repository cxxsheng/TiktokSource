package X;

import com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest;
import com.ss.android.ugc.aweme.simkit.model.builder.DashItemBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.PlayerOptionsBuilder;
import com.ss.android.ugc.aweme.simkit.model.builder.SimDataBuilder;
import com.ss.android.ugc.playerkit.model.MediaType;
import com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20121613hT {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC20076613aD LIZ(EPPlayRequest playRequest) {
        MediaType mediaType;
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        SimDataBuilder simDataBuilder = new SimDataBuilder();
        simDataBuilder.setSourceID(playRequest.LIZ);
        C20121713hU c20121713hUCreatePlayItem = simDataBuilder.createPlayItem();
        c20121713hUCreatePlayItem.LIZIZ(playRequest.LIZIZ);
        PlayerOptionsBuilder playerOptionsBuilderPlayerOptions = c20121713hUCreatePlayItem.LIZ().playerOptions();
        playerOptionsBuilderPlayerOptions.setTag(playRequest.LJIIIIZZ);
        playerOptionsBuilderPlayerOptions.setSubTag(playRequest.LJIIIZ);
        playerOptionsBuilderPlayerOptions.setLoop(playRequest.LJ);
        playerOptionsBuilderPlayerOptions.setSpeed(playRequest.LJFF);
        playerOptionsBuilderPlayerOptions.setVideoThumbs(playRequest.LIZJ);
        playerOptionsBuilderPlayerOptions.setMute(false);
        playerOptionsBuilderPlayerOptions.setStartTime(playRequest.LIZLLL);
        if (playRequest.isAudio()) {
            mediaType = MediaType.AUDIO;
        } else {
            mediaType = MediaType.VIDEO;
        }
        playerOptionsBuilderPlayerOptions.setMediaType(mediaType);
        DashItemBuilder dashItemBuilderCreateDashItem = playerOptionsBuilderPlayerOptions.setUpToBuilder().createDashItem();
        dashItemBuilderCreateDashItem.setDashVideoInfo(SimDashVideoInfo.fromStr(playRequest.LIZIZ));
        InterfaceC20076613aD interfaceC20076613aDBuildIPlayRequest = dashItemBuilderCreateDashItem.setUpToBuilder().toBuild().buildIPlayRequest();
        Intrinsics.checkNotNullExpressionValue(interfaceC20076613aDBuildIPlayRequest, "buildIPlayRequest(...)");
        return interfaceC20076613aDBuildIPlayRequest;
    }
}
