package X;

import Y.AObjectS288S0100000_18;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorMobHelper;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.ItemState;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767780TxN extends AbsUnifyEditorFunctionalItem implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer d;
    public boolean e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final AObjectS288S0100000_18 i;
    public final AObjectS288S0100000_18 j;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final CharSequence LJ() {
        return "剪裁";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJIIIIZZ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final AbstractC767830TxS LJII() {
        return C767790TxO.LIZIZ;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJFF() {
        if (this.c == ItemState.STATE_ON) {
            return R.drawable.__res_0x7f0831bb;
        }
        return R.drawable.__res_0x7f0831ba;
    }

    public final CreationData LJIIJJI() {
        return (CreationData) this.h.getValue(this, k[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C767780TxN.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C767780TxN.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C767780TxN.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZ() {
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = k;
        ((UnifyEditorApi) c680150QfK.getValue(this, kPropertyArr[1])).yf0().observe(this.a, this.i);
        ((InfiniWindowsPreviewApi) this.f.getValue(this, kPropertyArr[0])).Ec().observe(this.a, this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZIZ() {
        UnifyEditorApi.Function function = ((C764350Trq) ((UnifyEditorApi) this.g.getValue(this, k[1])).yf0().getValue()).LIZ;
        UnifyEditorApi.Function function2 = UnifyEditorApi.Function.TRIM;
        if (function != function2) {
            UnifyEditorMobHelper.LJII("edit_clip_page", function2, LJIIJJI());
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZLLL() {
        LIZIZ();
        if (this.c == ItemState.STATE_DISABLE) {
            return;
        }
        ((UnifyEditorApi) this.g.getValue(this, k[1])).Gf1(new C764350Trq(UnifyEditorApi.Function.TRIM, "click"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C767780TxN(ObjectContainer diContainer, InterfaceC767910Txa container, boolean z) {
        super(container);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = diContainer;
        this.e = z;
        this.f = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        this.i = new AObjectS288S0100000_18(this, 180);
        this.j = new AObjectS288S0100000_18(this, 181);
    }
}
