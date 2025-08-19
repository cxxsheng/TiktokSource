package X;

import Y.AObjectS288S0100000_18;
import Y.AObjectS352S0200000_18;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.ItemState;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767900TxZ extends AbsUnifyEditorFunctionalItem implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final AObjectS288S0100000_18 h;
    public final AObjectS288S0100000_18 i;
    public final AObjectS288S0100000_18 j;

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJIIIIZZ() {
        return R.string.__res_0x7f11212b;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final AbstractC767830TxS LJII() {
        return new AbstractC767830TxS() { // from class: X.0TxY
        };
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final CharSequence LJ() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f11212b);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }

    public final C0SM6 LJIIL() {
        return (C0SM6) this.g.getValue(this, k[2]);
    }

    public final UnifyEditorApi LJIILIIL() {
        return (UnifyEditorApi) this.f.getValue(this, k[1]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final int LJFF() {
        ItemState itemState = this.c;
        if (itemState != ItemState.STATE_ON && itemState != ItemState.STATE_DISABLE_ON) {
            return R.drawable.__res_0x7f083317;
        }
        return R.drawable.__res_0x7f083318;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final boolean LJIIIZ() {
        if (((C764350Trq) LJIILIIL().yf0().getValue()).LIZ == UnifyEditorApi.Function.TRIM) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C767900TxZ.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C767900TxZ.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C767900TxZ.class, "musicBeatLogicApi", "getMusicBeatLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZLLL() {
        ItemState itemState = this.c;
        if (itemState != ItemState.STATE_DISABLE && itemState != ItemState.STATE_DISABLE_ON) {
            ((InfiniWindowsPreviewApi) this.e.getValue(this, k[0])).mj(C2402151Iu2.LIZIZ);
            LJIILIIL().A11();
            C0SM6 c0sm6LJIIL = LJIIL();
            if (c0sm6LJIIL != null) {
                c0sm6LJIIL.zg("tc_page", null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.unifyeditor.functionalitems.AbsUnifyEditorFunctionalItem
    public final void LIZ() {
        C0SM6 c0sm6LJIIL = LJIIL();
        if (c0sm6LJIIL == null) {
            return;
        }
        LJIILIIL().yf0().observe(this.a, this.h);
        LJIILIIL().Y6().observe(this.a, new AObjectS352S0200000_18(this, c0sm6LJIIL, 11));
        c0sm6LJIIL.KD().observe(this.a, this.i);
        c0sm6LJIIL.uA0().observe(this.a, this.j);
    }

    public final void LJIIJJI(int i) {
        ItemState itemState;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    itemState = ItemState.STATE_DISABLE;
                } else {
                    itemState = ItemState.STATE_ON;
                }
            } else {
                itemState = ItemState.STATE_DISABLE_ON;
            }
        } else {
            itemState = ItemState.STATE_ACTIVE;
        }
        LJIIJ(itemState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C767900TxZ(ObjectContainer diContainer, InterfaceC767910Txa container) {
        super(container);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(container, "container");
        this.d = diContainer;
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0SM6.class);
        this.h = new AObjectS288S0100000_18(this, 176);
        this.i = new AObjectS288S0100000_18(this, 177);
        this.j = new AObjectS288S0100000_18(this, 178);
    }
}
