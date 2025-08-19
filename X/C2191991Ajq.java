package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.custom.LunaCustomFragment;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.player.player.PageContext;

/* renamed from: X.1Ajq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191991Ajq {
    public static LunaCustomFragment LIZ(DspParam dspParam, PageContext pageContext, MiniLunaSceneName miniLunaSceneName, int i) {
        if ((i & 4) != 0) {
            miniLunaSceneName = null;
        }
        LunaCustomFragment lunaCustomFragment = new LunaCustomFragment(miniLunaSceneName, null);
        Bundle bundle = new Bundle();
        bundle.putParcelable("EXTRA_KEY_DSP_PARAM", dspParam);
        bundle.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        lunaCustomFragment.setArguments(bundle);
        return lunaCustomFragment;
    }
}
