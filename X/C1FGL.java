package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1S1000200_16;

/* renamed from: X.1FGL, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FGL implements IFetchFavoriteList {
    public final /* synthetic */ ReadTextEffectScene LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ C1FGM LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult r3) {
        /*
            r2 = this;
            X.1FGM r1 = r2.LIZJ
            if (r3 == 0) goto Ld
            r3.getErrorCode()
            java.lang.String r0 = r3.getMsg()
            if (r0 != 0) goto Lf
        Ld:
            java.lang.String r0 = ""
        Lf:
            r1.onFail(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FGL.onFailed(com.ss.android.ugc.effectmanager.common.task.ExceptionResult):void");
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(FetchFavoriteListResponse fetchFavoriteListResponse) {
        List<Effect> effects;
        FetchFavoriteListResponse fetchFavoriteListResponse2 = fetchFavoriteListResponse;
        if (fetchFavoriteListResponse2 != null) {
            effects = fetchFavoriteListResponse2.getEffects();
        } else {
            effects = null;
        }
        ArrayList arrayList = new ArrayList();
        if (effects != null) {
            for (Effect effect : effects) {
                if (effect != null) {
                    C1FGG.LIZIZ(effect, arrayList, -1);
                }
            }
        }
        ReadTextEffectScene readTextEffectScene = this.LIZ;
        long j = this.LIZIZ;
        readTextEffectScene.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_read_text_panel_load", new ALambdaS1S1000200_16(SystemClock.elapsedRealtime(), j, "fav", 1));
        this.LIZJ.onSuccess(arrayList);
    }

    public C1FGL(ReadTextEffectScene readTextEffectScene, long j, C1FGM c1fgm) {
        this.LIZ = readTextEffectScene;
        this.LIZIZ = j;
        this.LIZJ = c1fgm;
    }
}
