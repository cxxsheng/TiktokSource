package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.setting.KtvChallengeSettingDialog;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSE {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isMultiLinkScene();
    }

    @JvmStatic
    public static final boolean LIZ() {
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        C651420Pa5 c651420Pa5Yc0;
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null && (c651420Pa5Yc0 = c0pscLIZIZ.Yc0()) != null && c651420Pa5Yc0.LJFF == KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        C0PR0.d.getClass();
        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
        if (c0pscLIZIZ != null && c0pscLIZIZ.Di0()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJFF(KtvMusic ktvMusic) {
        String strLJIJJLI;
        if (!LIZIZ()) {
            return true;
        }
        if (ktvMusic != null) {
            strLJIJJLI = ktvMusic.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        return !TextUtils.isEmpty(strLJIJJLI);
    }

    public static void LJ(Context context, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        KtvChallengeSettingDialog.Companion.getClass();
        new KtvChallengeSettingDialog().show(context, source);
    }
}
