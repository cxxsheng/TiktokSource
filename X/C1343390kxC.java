package X;

import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bridge.IMusicDownloaderService;
import com.ss.android.ugc.aweme.music.tools.download.EffectDownloaderImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0kxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1343390kxC implements InterfaceC1343690kxg {
    public final /* synthetic */ C1343360kx9 LIZ;

    public C1343390kxC(C1343360kx9 c1343360kx9) {
        this.LIZ = c1343360kx9;
    }

    @Override // X.InterfaceC1343690kxg
    public final void onStart(Effect effect) {
        this.LIZ.LJJLIIIJJI.onStart(effect);
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZIZ(C1343680kxf c1343680kxf) {
        IMusicDownloaderService iMusicDownloaderServiceLIZJ;
        int iIntValue = c1343680kxf.LIZJ.intValue();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDownloaderService.class, false);
        if (serviceFromMap != null) {
            iMusicDownloaderServiceLIZJ = (IMusicDownloaderService) serviceFromMap;
        } else {
            iMusicDownloaderServiceLIZJ = EffectDownloaderImpl.LIZJ();
        }
        iMusicDownloaderServiceLIZJ.LIZIZ();
        if (iIntValue == -103) {
            this.LIZ.LJIIIIZZ = null;
        }
        this.LIZ.LJJLIIIJJI.onFail(c1343680kxf.LJ, c1343680kxf.LJI);
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZJ(final C1343680kxf c1343680kxf) {
        this.LIZ.LJJIJIIJIL = c1343680kxf.LIZ;
        Effect effect = c1343680kxf.LJ;
        if (effect != null && (TextUtils.equals(C1340530ksa.LIZ(effect), "lora_ai") || TextUtils.equals(C1340530ksa.LIZ(c1343680kxf.LJ), "lora_ai_ugc"))) {
            C1343360kx9 c1343360kx9 = this.LIZ;
            if (c1343360kx9.LJJJJLI == null) {
                c1343360kx9.LJJJJLL = true;
                c1343360kx9.LJJIIZ(new Runnable() { // from class: X.0kxQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LIZ.LJJLIIIJJI.onSuccess(c1343680kxf.LJ);
                    }
                });
                return;
            }
        }
        this.LIZ.LJJLIIIJJI.onSuccess(c1343680kxf.LJ);
    }

    @Override // X.InterfaceC1343690kxg
    public final void LIZ(int i, Effect effect, Long l) {
        if (l == null) {
            l = 0L;
        }
        this.LIZ.LJJLIIIJJI.onProgress(effect, i, l.longValue());
    }
}
