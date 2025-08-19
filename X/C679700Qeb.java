package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$1;
import com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$2;
import com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$3;
import com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$4;
import com.ss.android.ugc.aweme.tools.infini.flow.ImCompileFlowControl$saveToLocalUseTask$5;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.0Qeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679700Qeb implements IFlowControlService {
    public final ObjectContainer a;
    public final InterfaceC679710Qec b;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "EditorCompileFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean processFlow(Serializable serializable, IFlowResultCallback callback) {
        List<C733480Sj9> listEmptyList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC756950Tfu interfaceC756950TfuVd0 = this.b.vd0();
        CreationData creationData = this.b.getCreationData();
        List<InterfaceC741680SwN> listLJJIJLIJ = this.b.vd0().LJJIJLIJ();
        InfiniSaveLocalType infiniSaveLocalType = InfiniSaveLocalType.NORMAL;
        Pair pair = TuplesKt.to(Integer.valueOf(this.b.ik().k20().width()), Integer.valueOf(this.b.ik().k20().height()));
        C0SZ4 infoStickerApi = this.b.Bg1().hf0().getInfoStickerApi();
        if (infoStickerApi == null || (listEmptyList = infoStickerApi.b60()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        C679730Qee c679730Qee = new C679730Qee(interfaceC756950TfuVd0, creationData, listLJJIJLIJ, infiniSaveLocalType, pair, listEmptyList);
        if (!TextUtils.isEmpty(c679730Qee.LIZIZ.getEditContextModel().getCreationId())) {
            FlowKt.launchIn(FlowKt.m3542catch(FlowKt.onCompletion(FlowKt.onEach(FlowKt.onCompletion(FlowKt.flow(new ImCompileFlowControl$saveToLocalUseTask$1(this, c679730Qee, null)), new ImCompileFlowControl$saveToLocalUseTask$2(null)), new ImCompileFlowControl$saveToLocalUseTask$3(null)), new ImCompileFlowControl$saveToLocalUseTask$4(callback, c679730Qee, this, null)), new ImCompileFlowControl$saveToLocalUseTask$5(null)), CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()));
            return true;
        }
        return true;
    }

    public C679700Qeb(Context context, ObjectContainer diContainer, InterfaceC679710Qec flowControlApi) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(flowControlApi, "flowControlApi");
        this.a = diContainer;
        this.b = flowControlApi;
    }
}
