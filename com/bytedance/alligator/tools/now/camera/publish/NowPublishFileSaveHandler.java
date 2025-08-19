package com.bytedance.alligator.tools.now.camera.publish;

import X.AbstractC1772140w6j;
import X.C1771850w6G;
import X.C1772090w6e;
import X.C1772130w6i;
import X.C1772150w6k;
import X.C1772160w6l;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes30.dex */
public final class NowPublishFileSaveHandler {
    public static final /* synthetic */ int LJ = 0;
    public final CoroutineScope LIZ;
    public final MutableStateFlow<AbstractC1772140w6j> LIZIZ;
    public final MutableStateFlow<AbstractC1772140w6j> LIZJ;
    public Job LIZLLL;

    public NowPublishFileSaveHandler(CoroutineScope externalScope) {
        Intrinsics.checkNotNullParameter(externalScope, "externalScope");
        this.LIZ = externalScope;
        C1772150w6k c1772150w6k = C1772150w6k.LIZ;
        this.LIZIZ = StateFlowKt.MutableStateFlow(c1772150w6k);
        this.LIZJ = StateFlowKt.MutableStateFlow(c1772150w6k);
    }

    public static void LIZIZ(MutableStateFlow mutableStateFlow) {
        AbstractC1772140w6j abstractC1772140w6j = (AbstractC1772140w6j) mutableStateFlow.getValue();
        if (abstractC1772140w6j instanceof C1772130w6i) {
            String str = ((C1772130w6i) abstractC1772140w6j).LIZ;
            if (FileUtils.LIZJ(str)) {
                FileUtils.LJIJI(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("NowPublishFileSaveHandler, cancel and delete file path: ");
                sb.append(str);
                C1771850w6G.LJII(StringBuilderCache.release(sb));
            }
        }
    }

    public final void LIZ(boolean z) {
        Job job = this.LIZLLL;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (z) {
            LIZIZ(this.LIZIZ);
            LIZIZ(this.LIZJ);
        }
        this.LIZLLL = null;
        MutableStateFlow<AbstractC1772140w6j> mutableStateFlow = this.LIZIZ;
        C1772150w6k c1772150w6k = C1772150w6k.LIZ;
        mutableStateFlow.setValue(c1772150w6k);
        this.LIZJ.setValue(c1772150w6k);
    }

    public final void LIZJ(C1772090w6e c1772090w6e) {
        NowSourceType nowSourceType;
        MutableStateFlow<AbstractC1772140w6j> mutableStateFlow = this.LIZIZ;
        C1772160w6l c1772160w6l = new AbstractC1772140w6j() { // from class: X.0w6l
        };
        mutableStateFlow.setValue(c1772160w6l);
        this.LIZJ.setValue(c1772160w6l);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NowPublishFileSaveHandler, preSaveFile sourceType=");
        if (c1772090w6e != null) {
            nowSourceType = c1772090w6e.LIZJ;
        } else {
            nowSourceType = null;
        }
        sb.append(nowSourceType);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        this.LIZLLL = BuildersKt__Builders_commonKt.launch$default(this.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new NowPublishFileSaveHandler$saveFile$1(c1772090w6e, this, null), 2, null);
    }
}
