package X;

import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115270f1G implements InterfaceC1115220f1B {
    public final EffectManager LIZ;

    public C1115270f1G(EffectManager original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    @Override // X.InterfaceC1115220f1B
    public final boolean LIZ(InterfaceC1115240f1D effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return this.LIZ.isEffectReady(((C1115210f1A) effect).LIZ);
    }

    @Override // X.InterfaceC1115220f1B
    public final void LIZIZ(String id, final InterfaceC1115280f1H interfaceC1115280f1H) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.fetchEffectWithDownload(id, null, new IFetchEffectListener() { // from class: X.0f1F
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                InterfaceC1115280f1H interfaceC1115280f1H2 = interfaceC1115280f1H;
                if (interfaceC1115280f1H2 != null) {
                    interfaceC1115280f1H2.LIZJ(new C1115210f1A(effect));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                Effect response = effect;
                Intrinsics.checkNotNullParameter(response, "response");
                InterfaceC1115280f1H interfaceC1115280f1H2 = interfaceC1115280f1H;
                if (interfaceC1115280f1H2 != null) {
                    interfaceC1115280f1H2.LIZIZ(new C1115210f1A(response));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                InterfaceC1115280f1H interfaceC1115280f1H2;
                Intrinsics.checkNotNullParameter(e, "e");
                if (effect != null && (interfaceC1115280f1H2 = interfaceC1115280f1H) != null) {
                    interfaceC1115280f1H2.LIZ(new C1115210f1A(effect), new C1115290f1I(e));
                }
            }
        });
    }

    public final void LIZJ(List ids, final InterfaceC1115230f1C interfaceC1115230f1C) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.LIZ.fetchEffectList((List<String>) ids, false, new IFetchEffectListListener() { // from class: X.0f1E
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1115230f1C interfaceC1115230f1C2 = interfaceC1115230f1C;
                if (interfaceC1115230f1C2 != null) {
                    interfaceC1115230f1C2.LIZ(new C1115290f1I(e));
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                ArrayList arrayList = new ArrayList();
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C1115210f1A((Effect) it.next()));
                    }
                }
                InterfaceC1115230f1C interfaceC1115230f1C2 = interfaceC1115230f1C;
                if (interfaceC1115230f1C2 != null) {
                    interfaceC1115230f1C2.onSuccess(arrayList);
                }
            }
        });
    }
}
