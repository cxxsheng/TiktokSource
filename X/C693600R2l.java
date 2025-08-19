package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.ToolsRecordPageComponentsLazyLoadFix;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingLogicComponent;
import com.ss.android.ugc.gamora.recorder.toolbar.root.RecordToolbarRootComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693600R2l implements InterfaceC692730Qzc {
    public final ObjectContainer LIZ;
    public final LifecycleOwner LIZIZ;
    public final C692300Qyv<Boolean> LIZJ;
    public final C692300Qyv<UIEvent<Boolean>> LIZLLL;

    @Override // X.InterfaceC692730Qzc
    public final C692300Qyv nd() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC692730Qzc
    public final C692300Qyv ug() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC692730Qzc
    public final int LIZIZ() {
        Integer num;
        List<Pair<RecordSettingPanelOption, Object>> listMr0;
        Object next;
        Object next2;
        Object second = null;
        if (ToolsRecordPageComponentsLazyLoadFix.LIZ()) {
            Object objLJII = this.LIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
            if (recordSettingLogicComponent != null) {
                Iterator it = ((ArrayList) recordSettingLogicComponent.Mr0()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        if (((Pair) next2).getFirst() == RecordSettingPanelOption.MaxRecordDuration) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                Pair pair = (Pair) next2;
                if (pair != null) {
                    second = pair.getSecond();
                }
            }
            if (second instanceof Integer) {
                num = (Integer) second;
            } else {
                return 15;
            }
        } else {
            InterfaceC693610R2m interfaceC693610R2m = (InterfaceC693610R2m) this.LIZ.LJIILIIL(null, InterfaceC693610R2m.class);
            if (interfaceC693610R2m != null && (listMr0 = interfaceC693610R2m.Mr0()) != null) {
                Iterator<T> it2 = listMr0.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((Pair) next).getFirst() == RecordSettingPanelOption.MaxRecordDuration) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Pair pair2 = (Pair) next;
                if (pair2 != null) {
                    second = pair2.getSecond();
                }
            }
            if (second instanceof Integer) {
                num = (Integer) second;
            } else {
                return 15;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return 15;
    }

    @Override // X.InterfaceC692730Qzc
    public final void LIZ(Function1<? super C694830R7e, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ToolsRecordPageComponentsLazyLoadFix.LIZ()) {
            Object objLJII = this.LIZ.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            RecordSettingLogicComponent recordSettingLogicComponent = (RecordSettingLogicComponent) ((InterfaceC419010GOi) objLJII).B41(RecordSettingLogicComponent.class);
            if (recordSettingLogicComponent != null) {
                recordSettingLogicComponent.A0(block);
                return;
            }
            return;
        }
        RecordSettingLogicComponent recordSettingLogicComponent2 = (RecordSettingLogicComponent) this.LIZ.LJIILIIL(null, RecordSettingLogicComponent.class);
        if (recordSettingLogicComponent2 == null) {
            return;
        }
        recordSettingLogicComponent2.A0(block);
    }

    public C693600R2l(RecordToolbarRootComponent lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = diContainer;
        this.LIZIZ = lifecycleOwner;
        Boolean bool = Boolean.FALSE;
        this.LIZJ = new C692300Qyv<>(bool);
        this.LIZLLL = new C692300Qyv<>(new UIEvent(bool));
        Object objLJII = diContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC693610R2m.class, new ALambdaS900S0100000_16(this, 1372));
    }
}
