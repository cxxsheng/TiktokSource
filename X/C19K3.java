package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.19K3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19K3 implements IECPlayerHostService {
    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean playerViewPlaying() {
        return C1323370kQu.LIZ.LIZ();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean isPlaying() {
        return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean playerPlaying() {
        return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void recoverAudio() {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJLJLJ();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void recoverVideo() {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void tryPlayCurrentAweme() {
        EventBusWrapper.post(new Object() { // from class: X.0LNr
        });
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void pauseVideoPlaying() {
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJFF();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final boolean poolPlayerPlaying() {
        int i = C0YVD.LIZJ;
        Iterator<IPlayerManager> it = C0LOC.LIZ.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().isPlaying()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void pauseVideoPlaying(View view) {
        if (view != null) {
            TimonTransmit.android_view_View_post(view, C0LOF.a);
        }
        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJFF();
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void interruptResumePlayerOnResume(boolean z, Context context) {
        EventBusWrapper.post(new C545880LMh(!z, context));
    }

    @Override // com.bytedance.android.shopping.api.host.IECPlayerHostService
    public final void interceptVideoPlay(boolean z, String eventType, String owner, FragmentActivity fragmentActivity, boolean z2, boolean z3, String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(owner, "owner");
        InterceptVideoPlayImpl.LIZJ().LIZIZ(z, eventType, owner, fragmentActivity, z2, z3, str);
    }
}
