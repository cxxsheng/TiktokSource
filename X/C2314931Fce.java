package X;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.model.net.PreloadResourceList;
import com.ss.ugc.effectplatform.task.BaseTask;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314931Fce extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final PreloadResourceList LJIIJ;
    public final String LJIIJJI;
    public final long LJIIL;
    public final C2314651FcC LJIILIIL;
    public C2315801Fe3 LJIILJJIL;
    public final C2317631Fh0<String> LJIILL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask, X.InterfaceC2316841Ffj
    public final void pause() {
        String str;
        C2315801Fe3 c2315801Fe3;
        InterfaceC2315931FeG interfaceC2315931FeG;
        super.pause();
        if (this.LJI && (str = this.LJIILL.LIZ) != null && (c2315801Fe3 = this.LJIILJJIL) != null) {
            INetworkClient iNetworkClient = c2315801Fe3.LIZ;
            if ((iNetworkClient instanceof InterfaceC2315931FeG) && (interfaceC2315931FeG = (InterfaceC2315931FeG) iNetworkClient) != null) {
                interfaceC2315931FeG.pause(str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024b  */
    /* JADX WARN: Type inference failed for: r11v3, types: [V, java.lang.String] */
    @Override // com.ss.ugc.effectplatform.task.BaseTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 659
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314931Fce.LIZLLL():void");
    }

    public final void LJIIIZ(String str, String resourceKey, String uri, boolean z) {
        InterfaceC965670b7y interfaceC965670b7y = this.LJIIIZ.LJJ.LIZ;
        if (interfaceC965670b7y != null) {
            Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("key", resourceKey);
            pairArr[1] = TuplesKt.to("uri", uri);
            pairArr[2] = TuplesKt.to("block_uri", "");
            if (str == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("err_msg", str);
            interfaceC965670b7y.monitorStatusRate("preload_resource_success_rate", !z ? 1 : 0, MapsKt__MapsKt.mutableMapOf(pairArr));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2314931Fce(EffectConfig effectConfig, PreloadResourceList resBean, String businessKey, long j, String taskFlag, C2314651FcC listener) {
        super(taskFlag, null);
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(resBean, "resBean");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        Intrinsics.checkNotNullParameter(taskFlag, "taskFlag");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJIIIZ = effectConfig;
        this.LJIIJ = resBean;
        this.LJIIJJI = businessKey;
        this.LJIIL = j;
        this.LJIILIIL = listener;
        this.LJIILL = new C2317631Fh0<>(null);
    }
}
