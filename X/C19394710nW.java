package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileSlideUserViewPreloadExp;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;

/* renamed from: X.10nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19394710nW implements InterfaceC19396510no {
    public static final C19394710nW LIZ = new C19394710nW();

    @Override // X.InterfaceC19396510no
    public final synchronized void LIZ() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZIZ(FragmentActivity fragmentActivity) {
        PandaLog.LIZLLL("ProfilePreload", "profile preload execute......................");
        Lazy lazy = PandaViewUtils.LIZ;
        if (!ProfileSlideUserViewPreloadExp.LIZ() && (fragmentActivity instanceof C0QLV)) {
            InterfaceC1017790cU2 inflater = ((C0QLV) fragmentActivity).getInflater();
            if (inflater instanceof AbstractC673860QOn) {
                C673850QOm c673850QOmLJ = ((AbstractC673860QOn) inflater).LJ();
                for (Map.Entry<Integer, Integer> entry : PandaViewUtils.LIZJ.entrySet()) {
                    c673850QOmLJ.LIZ(entry.getKey().intValue(), entry.getValue().intValue());
                }
                c673850QOmLJ.LIZIZ.LIZLLL(c673850QOmLJ, 0L);
                PandaLog.LIZLLL("AsyncInflate", "doAsyncInflateProfileLayoutsUser");
            }
        }
        C1AVY.b.LIZ();
    }
}
