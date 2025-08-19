package X;

import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteRemindManager;
import com.ss.android.ugc.aweme.mute.mutecommon.MuteModeUtils;
import com.ss.android.ugc.aweme.mute.mutecommon.VoiceSceneUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250061CvJ {
    public static boolean LIZ;

    public static void LIZ() {
        if (LIZ) {
            return;
        }
        LIZ = true;
        MuteModeUtils muteModeUtils = MuteModeUtils.LIZ;
        int i = 0;
        IMuteModeChangeListener[] iMuteModeChangeListenerArr = {new IMuteModeChangeListener() { // from class: X.14Nj
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                C20297314Nk c20297314Nk = C20297314Nk.LIZ;
                Iterator<IMuteModeChangeListener> it = C20297314Nk.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().onMuteModeHearVoiceStatusChanged(z);
                }
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i2) {
                if (i2 == 1) {
                    C20297314Nk c20297314Nk = C20297314Nk.LIZ;
                    Iterator<IMuteModeChangeListener> it = C20297314Nk.LIZIZ.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().onMuteModeStatusChanged(1);
                    }
                    return;
                }
                C20297314Nk c20297314Nk2 = C20297314Nk.LIZ;
                Iterator<IMuteModeChangeListener> it2 = C20297314Nk.LIZIZ.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    it2.next().onMuteModeStatusChanged(0);
                }
            }
        }, MuteRemindManager.a};
        do {
            IMuteModeChangeListener iMuteModeChangeListener = iMuteModeChangeListenerArr[i];
            MuteModeUtils muteModeUtils2 = MuteModeUtils.LIZ;
            ((CopyOnWriteArrayList) MuteModeUtils.LIZLLL.getValue()).addIfAbsent(iMuteModeChangeListener);
            i++;
        } while (i < 2);
        VoiceSceneUtils voiceSceneUtils = VoiceSceneUtils.LIZ;
        ((CopyOnWriteArrayList) VoiceSceneUtils.LIZJ.getValue()).addIfAbsent(MuteModeUtils.LIZ);
    }
}
