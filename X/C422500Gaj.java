package X;

import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import com.ss.android.ugc.aweme.utils.FileUtils;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422500Gaj implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final FragmentActivity b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final void LIZIZ() {
        boolean z;
        KeyEventDispatcher.Component component = this.b;
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LJIIIZ() && (component instanceof C0R65) && ((C0R65) component).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C2268221DjV.LIZ().LJJLJLI().LJII(this.b, SCreationPageTag.EDIT);
            callResult.setValue(Unit.INSTANCE);
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult2 = singleCreativeCallScope.getCallResult();
            this.b.finish();
            callResult2.setValue(Unit.INSTANCE);
        }
        if (singleCreativeCallScope.getCallResult().getValue() != null) {
            return;
        }
        "single_creation , singleCreationRecordEditMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationRecordEditMerge call value is null !!!");
    }

    public final void LIZ(Function0<Unit> beforeActivityFinish) {
        Intrinsics.checkNotNullParameter(beforeActivityFinish, "beforeActivityFinish");
        if (!IExternalService.Companion.isInjected()) {
            LIZIZ();
            return;
        }
        KeyEventDispatcher.Component component = this.b;
        if (component instanceof InterfaceC720580S8f) {
            ((InterfaceC720580S8f) component).LJLLLL(false);
        }
        beforeActivityFinish.invoke();
        LIZIZ();
        if (CreationReviewerExtKt.LLLIL((CreationData) this.a.LJII(null, CreationData.class))) {
            this.b.overridePendingTransition(0, 0);
        }
        BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.a.LJII(null, CreationData.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LJJI);
        String creationId = baseShortVideoContext.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        sb.append(creationId);
        FileUtils.LJIIIZ(StringBuilderCache.release(sb));
    }

    public C422500Gaj(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
    }
}
