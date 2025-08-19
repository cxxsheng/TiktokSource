package X;

import Y.AObserverS256S0100000_26;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.newhubble.ability.AbilityId;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiTTSViewModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190670gys extends C1190620gyn {
    public final C1190550gyg c;

    public final SearchAiStreamControlManageVM LJIIIZ() {
        FragmentActivity fragmentActivity;
        C1190630gyo c1190630gyo = this.a;
        if (c1190630gyo != null && (fragmentActivity = c1190630gyo.LIZIZ) != null) {
            return C888020Ylp.LIZ(fragmentActivity);
        }
        return null;
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onDestroy() {
        C1190630gyo c1190630gyo;
        FragmentActivity fragmentActivity;
        AiTTSViewModel aiTTSViewModelLIZ;
        InterfaceC1204520hLD interfaceC1204520hLD;
        C1190550gyg c1190550gyg = this.c;
        if (c1190550gyg != null && c1190550gyg.LIZIZ && (c1190630gyo = this.a) != null && (fragmentActivity = c1190630gyo.LIZIZ) != null && (aiTTSViewModelLIZ = C1190700gyv.LIZ(fragmentActivity)) != null && (interfaceC1204520hLD = aiTTSViewModelLIZ.a) != null) {
            interfaceC1204520hLD.onDestroy();
        }
    }

    public C1190670gys(C1190550gyg c1190550gyg) {
        this.c = c1190550gyg;
    }

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LJI(C1190630gyo abilityContext) {
        String id;
        InterfaceC1190580gyj interfaceC1190580gyj;
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        C781860Uez c781860Uez = abilityContext.LIZJ;
        C1190550gyg c1190550gyg = this.c;
        if (c1190550gyg == null || (id = c1190550gyg.LIZ) == null) {
            id = AbilityId.SEARCH_ABILITY.getId();
        }
        c781860Uez.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        InterfaceC1190660gyr interfaceC1190660gyr = (InterfaceC1190660gyr) ((LinkedHashMap) c781860Uez.LIZ).get(id);
        if ((interfaceC1190660gyr instanceof InterfaceC1190580gyj) && (interfaceC1190580gyj = (InterfaceC1190580gyj) interfaceC1190660gyr) != null) {
            interfaceC1190580gyj.LIZLLL(abilityContext.LIZIZ, new AObserverS256S0100000_26(this, 104));
        }
    }
}
