package X;

import android.app.DialogFragment;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityInfo;
import com.bytedance.android.xrtc.api.proxy.VoiceTraitListener;
import com.bytedance.android.xrtc.host.XrFeedShareServiceImpl;
import com.bytedance.apm.util.LogUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ISG, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ISG implements AnonymousClass1478 {
    public final /* synthetic */ IXrtcHostFeedShareComponent LIZ;
    public final /* synthetic */ XrFeedShareServiceImpl LIZIZ;

    @Override // X.AnonymousClass1478
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.AnonymousClass1478
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.AnonymousClass1478
    public final int LJII() {
        this.LIZ.LJJIJ();
        return 3;
    }

    @Override // X.AnonymousClass1478
    public final ArrayList<Integer> LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // X.AnonymousClass1478
    public final long LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // X.AnonymousClass1478
    public final List<String> LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJIIZILJ() {
        this.LIZ.LJIIZILJ();
        return true;
    }

    @Override // X.AnonymousClass1478
    public final void LJIJ() {
        this.LIZ.LJIJ();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJIJJ() {
        return this.LIZ.LJIJJ();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // X.AnonymousClass1478
    public final String LJJI() {
        return this.LIZ.LJJI();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // X.AnonymousClass1478
    public final String LJJII() {
        return this.LIZ.LJJII();
    }

    @Override // X.AnonymousClass1478
    public final long LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // X.AnonymousClass1478
    public final boolean LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // X.AnonymousClass1478
    public final View getMicrophoneViewExternal() {
        return this.LIZ.getMicrophoneViewExternal();
    }

    @Override // X.AnonymousClass1478
    public final String getRoomId() {
        return this.LIZ.getRoomId();
    }

    @Override // X.AnonymousClass1478
    public final void onRequestLandscape() {
        this.LIZ.onRequestLandscape();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1ISE] */
    @Override // X.AnonymousClass1478
    public final C1ISE LIZJ() {
        final Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this.LIZ, 24));
        final XrFeedShareServiceImpl xrFeedShareServiceImpl = this.LIZIZ;
        return new VoiceTraitListener() { // from class: X.1ISE
            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final void audioFlush() {
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    xrVoiceTraitListenerLJIIIZ.audioFlush();
                }
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final void audioPause() {
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    xrVoiceTraitListenerLJIIIZ.audioPause();
                }
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final void audioResume() {
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    xrVoiceTraitListenerLJIIIZ.audioResume();
                }
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final int getLatency() {
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    return xrVoiceTraitListenerLJIIIZ.getLatency();
                }
                return 0;
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final void audioClose() {
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ;
                if (!xrFeedShareServiceImpl.LJFF && (xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy)) != null) {
                    xrVoiceTraitListenerLJIIIZ.audioClose();
                }
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final int audioOpen(C1ISF info) {
                Intrinsics.checkNotNullParameter(info, "info");
                LogUtils.e("FeedSharePlayer", "audioOpen");
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    xrFeedShareServiceImpl.getClass();
                    return xrVoiceTraitListenerLJIIIZ.audioOpen(new C2301071EvO(info.LIZ, info.LIZIZ, info.LIZJ, info.LIZLLL, info.LJ, info.LJFF, info.LJI));
                }
                return 0;
            }

            @Override // com.bytedance.android.xrtc.api.proxy.VoiceTraitListener
            public final int audioWrite(C1ISD frame) {
                Intrinsics.checkNotNullParameter(frame, "frame");
                IXrtcHostFeedShareComponent.XrVoiceTraitListener xrVoiceTraitListenerLJIIIZ = C1ISG.LJIIIZ(lazy);
                if (xrVoiceTraitListenerLJIIIZ != null) {
                    xrFeedShareServiceImpl.getClass();
                    return xrVoiceTraitListenerLJIIIZ.audioWrite(new C1I5J(frame.LIZ, frame.LIZIZ));
                }
                return 0;
            }
        };
    }

    public static final IXrtcHostFeedShareComponent.XrVoiceTraitListener LJIIIZ(Lazy<? extends IXrtcHostFeedShareComponent.XrVoiceTraitListener> lazy) {
        return lazy.getValue();
    }

    @Override // X.AnonymousClass1478
    public void onEnterCleanModeEvent(boolean z) {
        this.LIZ.onEnterCleanModeEvent(z);
    }

    @Override // X.AnonymousClass1478
    public final void updatePinchMode(boolean z) {
        this.LIZ.updatePinchMode(z);
    }

    @Override // X.AnonymousClass1478
    public final void updateTextureViewVisible(boolean z) {
        this.LIZ.updateTextureViewVisible(z);
    }

    @Override // X.AnonymousClass1478
    public final void LJIJJLI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.LJIJJLI(fragment);
    }

    public C1ISG(C1815160xE7 c1815160xE7, XrFeedShareServiceImpl xrFeedShareServiceImpl) {
        this.LIZ = c1815160xE7;
        this.LIZIZ = xrFeedShareServiceImpl;
    }

    @Override // X.AnonymousClass1478
    public final void LJIILLIIL(int i, int i2) {
        this.LIZ.LJIILLIIL(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.1ISH] */
    @Override // X.AnonymousClass1478
    public final void LJI(TogetherFeedActivityInfo togetherFeedActivityInfo, final AnonymousClass1488 anonymousClass1488) {
        IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo;
        C1ISH c1ish = 0;
        if (togetherFeedActivityInfo != null) {
            xrTogetherFeedActivityInfo = new IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo(togetherFeedActivityInfo.getAweme_id(), togetherFeedActivityInfo.getText(), togetherFeedActivityInfo.getTag());
        } else {
            xrTogetherFeedActivityInfo = null;
        }
        if (anonymousClass1488 != null) {
            c1ish = new IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback() { // from class: X.1ISH
                @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback
                public final void onConsumed() {
                    anonymousClass1488.onConsumed();
                }
            };
        }
        this.LIZ.LJJIIZ(xrTogetherFeedActivityInfo, c1ish);
    }

    @Override // X.AnonymousClass1478
    public final void LJJ(boolean z, int i, Observer<Long> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJJ(z, i, observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1ISI] */
    @Override // X.AnonymousClass1478
    public final void LJFF(String aid, String ownerUid, final TogetherFeedActivityCallback togetherFeedActivityCallback) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
        this.LIZ.LJJIIZI(aid, ownerUid, new IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback() { // from class: X.1ISI
            @Override // com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback
            public final void onConsumed() {
                togetherFeedActivityCallback.onConsumed();
            }
        });
    }

    @Override // X.AnonymousClass1478
    public final void LJIIIIZZ(ViewGroup root, FragmentActivity lifecycleOwner, String str) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ.LJJIIJZLJL();
        C2240108jM.LIZ.LIZ(root, lifecycleOwner, str);
    }

    @Override // X.AnonymousClass1478
    public final DialogFragment LIZ(Long l, String str, String str2, Boolean bool) {
        this.LIZ.LJIIJJI(l, str, bool);
        return null;
    }

    @Override // X.AnonymousClass1478
    public final void LJIIL(String str, Integer num, Boolean bool, HashMap<String, String> map) {
        this.LIZ.LJIIL(str, num, bool, map);
    }
}
