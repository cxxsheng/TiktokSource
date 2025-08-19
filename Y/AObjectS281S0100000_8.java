package Y;

import X.C08VT;
import X.C1390270mAo;
import X.C743850Szs;
import X.HandlerC285110Azi;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.property.ToolFixShootGenericTemplateANR;
import com.ss.android.ugc.aweme.sticker.core.RecordStickerLogicComponent;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicViewModel;
import com.ss.android.ugc.aweme.tools.infini.recommend.InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent$onCreate$5$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes54.dex */
public class AObjectS281S0100000_8 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public AObjectS281S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS281S0100000_8 aObjectS281S0100000_8, Object obj) {
        final Boolean bool = (Boolean) obj;
        HandlerC285110Azi handlerC285110AziC = ((RecordStickerLogicComponent) aObjectS281S0100000_8.l0).C();
        final RecordStickerLogicComponent recordStickerLogicComponent = (RecordStickerLogicComponent) aObjectS281S0100000_8.l0;
        handlerC285110AziC.postDelayed(new Runnable() { // from class: X.0Euf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecordStickerLogicComponent recordStickerLogicComponent2 = recordStickerLogicComponent;
                ((LiveData) ((DiyPropUploadPicViewModel) C0R63.LIZJ(recordStickerLogicComponent2.a, recordStickerLogicComponent2.b).get(DiyPropUploadPicViewModel.class)).a.getValue()).setValue(bool);
            }
        }, 300L);
    }

    public static final void onChanged$1(AObjectS281S0100000_8 aObjectS281S0100000_8, Object obj) {
        C1390270mAo c1390270mAo = (C1390270mAo) aObjectS281S0100000_8.l0;
        c1390270mAo.getClass();
        if (!((Boolean) ToolFixShootGenericTemplateANR.LIZ.getValue()).booleanValue()) {
            c1390270mAo.e.setValue(c1390270mAo.s0());
        } else {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(c1390270mAo), null, null, new InfiniGenericTemplatePreProcessMaterialComponent$startToExtractFeature$1(c1390270mAo, null), 3, null);
        }
    }

    public static final void onChanged$2(AObjectS281S0100000_8 aObjectS281S0100000_8, Object obj) {
        C743850Szs.LIZJ.LJIIJ("previewApi.firstFrameNLERenderEvent.observe");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((InfiniEditStickerAdaptComponent) aObjectS281S0100000_8.l0), Dispatchers.getMain(), null, new InfiniEditStickerAdaptComponent$onCreate$5$1((InfiniEditStickerAdaptComponent) aObjectS281S0100000_8.l0, null), 2, null);
    }
}
