package X;

import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.effectmanager.effect.model.DownloadEffectExtra;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.task.DownloadEffectTask;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315321FdH extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final List<Effect> LJIIJ;
    public final String LJIIJJI;
    public final DownloadEffectExtra LJIIL;
    public final C212597181o<Effect> LJIILIIL;
    public final C212597181o<Effect> LJIILJJIL;
    public final C212597181o<String> LJIILL;
    public final C212597181o<Effect> LJIILLIIL;
    public final C212597181o<Pair<Effect, ExceptionResult>> LJIIZILJ;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        if (this.LJIILJJIL.isEmpty()) {
            LJIIIIZZ(new ALambdaS575S0200000_50(this, (C2315321FdH) new ArrayList(), (List<? extends Effect>) 88));
        } else {
            LJIIIZ();
        }
    }

    public final void LJIIIZ() {
        ExceptionResult exceptionResult;
        Pair<Effect, ExceptionResult> pair;
        Effect effectRemove;
        if (!this.LJIILJJIL.isEmpty()) {
            if (this.LJIILL.size() < 5) {
                int size = 5 - this.LJIILL.size();
                int i = 0;
                while (i <= size && (!this.LJIILJJIL.isEmpty())) {
                    C2315741Fdx c2315741Fdx = C2316111FeY.LIZ;
                    c2315741Fdx.LIZ();
                    try {
                        C212597181o<Effect> c212597181o = this.LJIILJJIL;
                        if ((!c212597181o.isEmpty()) && (effectRemove = c212597181o.remove(0)) != null) {
                            LJIIJ(effectRemove);
                            i++;
                        }
                    } finally {
                        c2315741Fdx.LIZIZ();
                    }
                }
                return;
            }
            return;
        }
        if (this.LJIILLIIL.size() + this.LJIIZILJ.size() == this.LJIILIIL.size()) {
            if (this.LJIILLIIL.size() == this.LJIILIIL.size()) {
                List<Effect> downloadedEffectList = this.LJIIJ;
                Intrinsics.checkNotNullParameter(downloadedEffectList, "downloadedEffectList");
                LJIIIIZZ(new ALambdaS575S0200000_50(this, (C2315321FdH) downloadedEffectList, (List<? extends Effect>) 88));
                return;
            }
            C212597181o<Pair<Effect, ExceptionResult>> c212597181o2 = this.LJIIZILJ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(c212597181o2, 10));
            Iterator<Pair<Effect, ExceptionResult>> it = c212597181o2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getFirst());
            }
            C212597181o<Pair<Effect, ExceptionResult>> c212597181o3 = this.LJIIZILJ;
            if (!(!c212597181o3.isEmpty()) || (pair = c212597181o3.get(0)) == null || (exceptionResult = pair.getSecond()) == null) {
                exceptionResult = new ExceptionResult(BuildConfig.VERSION_CODE);
            }
            if (!(!arrayList.isEmpty())) {
                return;
            }
            LJIIIIZZ(new ALambdaS575S0200000_50(this, exceptionResult, 87));
        }
    }

    public final void LJIIJ(Effect effect) {
        this.LJIILL.add(effect.getId());
        String strLIZ = C2316971Ffw.LIZ();
        this.LJIIIZ.LJJJ.LIZIZ(strLIZ, new InterfaceC2315761Fdz() { // from class: X.1FdT
            @Override // X.InterfaceC2315761Fdz
            public final void onProgress(Effect effect2, int i, long j) {
            }

            @Override // X.InterfaceC2315761Fdz
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                Effect effect3 = effect2;
                if (effect3 != null) {
                    C2315321FdH c2315321FdH = this.LIZ;
                    c2315321FdH.LJIILL.remove(effect3.getId());
                    c2315321FdH.LJIILLIIL.add(effect3);
                }
                this.LIZ.LJIIIZ();
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(Effect effect2, ExceptionResult exception) {
                Effect effect3 = effect2;
                Intrinsics.checkNotNullParameter(exception, "exception");
                if (effect3 != null) {
                    C2315321FdH c2315321FdH = this.LIZ;
                    c2315321FdH.LJIILL.remove(effect3.getId());
                    c2315321FdH.LJIIZILJ.add(new Pair<>(effect3, exception));
                }
                this.LIZ.LJIIIZ();
            }
        });
        DownloadEffectTask downloadEffectTask = new DownloadEffectTask(effect, this.LJIIIZ, strLIZ, null, this.LJIIL);
        C2316561FfH c2316561FfH = this.LJIIIZ.LJJIIZ;
        if (c2316561FfH != null) {
            c2316561FfH.LIZ(downloadEffectTask);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2315321FdH(EffectConfig effectConfig, List<? extends Effect> effectList, String taskFlag, DownloadEffectExtra downloadEffectExtra) {
        super(taskFlag, effectConfig.LJJJ);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = effectList;
        this.LJIIJJI = taskFlag;
        this.LJIIL = downloadEffectExtra;
        this.LJIILIIL = new C212597181o<>(true);
        this.LJIILJJIL = new C212597181o<>(true);
        this.LJIILL = new C212597181o<>(true);
        this.LJIILLIIL = new C212597181o<>(true);
        this.LJIIZILJ = new C212597181o<>(true);
        HashSet hashSet = new HashSet();
        for (Effect effect : effectList) {
            String strExpectedMd5 = EffectKt.expectedMd5(effect);
            if (!hashSet.contains(strExpectedMd5)) {
                this.LJIILIIL.add(effect);
                hashSet.add(strExpectedMd5);
            }
        }
        this.LJIILJJIL.addAll(this.LJIILIIL);
    }
}
