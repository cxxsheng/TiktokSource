package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.ADVEditorEffectSourceType;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorEffectLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.logiccomponent.ADVEditorLegacyApi;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.effect.INLEEffectEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SRP, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRP implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer a;
    public final LifecycleOwner b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C0SRR f2182m;
    public Pair<Long, Long> n;
    public long o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InfiniWindowsPreviewApi LIZIZ() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, p[0]);
    }

    public final INLEEffectEditorRuntime LIZ() {
        return LIZIZ().r5().getEditor().LJI();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SRP.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SRP.class, "advanceEditorApi", "getAdvanceEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0SRP.class, "legacyLogicComponent", "getLegacyLogicComponent()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/ADVEditorLegacyApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0SRP.class, "trackPanelAPI", "getTrackPanelAPI()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorTrackPanelAPI;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0SRP.class, "consoleApi", "getConsoleApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/uicomponents/ADVEditorConsoleAPI;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C0SRP.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C0SRP.class, "compatEffectLogicApi", "getCompatEffectLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/v2/logiccomponent/CompatADVEditorEffectLogicApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void LIZJ(Effect effect) {
        Pair<Long, Long> pair = this.n;
        if (pair == null) {
            return;
        }
        long jLongValue = pair.getFirst().longValue();
        long jLongValue2 = pair.getSecond().longValue();
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = p;
        C712050Rpg c712050RpgLJFF = C0SRQ.LJFF(effect, jLongValue, jLongValue2, (CreationData) c680150QfK.getValue(this, kPropertyArr[5]));
        this.i = LIZ().b5(c712050RpgLJFF);
        LIZIZ().r5().getData().getAdvanceEditEffectData().getAdvanceEditEffectList().add(C0SQZ.LIZ(c712050RpgLJFF));
        C694510R5y c694510R5yCK0 = ((C0SRW) this.h.getValue(this, kPropertyArr[6])).cK0();
        if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
            C0SRW.I1.getClass();
            c694510R5yCK0.LJI(TuplesKt.to(effect, 1));
        }
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            C712040Rpf c712040RpfLJ = LIZ().LJ(str);
            LIZ().y5(str);
            InterfaceC741680SwN interfaceC741680SwNR5 = LIZIZ().r5();
            if (c712040RpfLJ != null) {
                List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList = interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList();
                ListIterator<EditPageAdvanceEditEffectMobModel> listIterator = advanceEditEffectList.listIterator(advanceEditEffectList.size());
                while (listIterator.hasPrevious()) {
                    EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModelPrevious = listIterator.previous();
                    EditPageAdvanceEditEffectMobModel editPageAdvanceEditEffectMobModel = editPageAdvanceEditEffectMobModelPrevious;
                    if (Intrinsics.areEqual(editPageAdvanceEditEffectMobModel.getEffectId(), c712040RpfLJ.LJI) && Intrinsics.areEqual(editPageAdvanceEditEffectMobModel.getCategoryName(), c712040RpfLJ.LJIIIZ)) {
                        if (editPageAdvanceEditEffectMobModelPrevious != null) {
                            interfaceC741680SwNR5.getData().getAdvanceEditEffectData().getAdvanceEditEffectList().remove(editPageAdvanceEditEffectMobModelPrevious);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    public C0SRP(ADVEditorEffectLogicComponent component, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(component, "component");
        this.a = diContainer;
        this.b = component;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        C680170QfM.LIZ(diContainer, C0SPH.class);
        this.d = C680170QfM.LIZ(diContainer, ADVEditorLegacyApi.class);
        this.e = C680170QfM.LIZ(diContainer, C0SPE.class);
        this.f = C680170QfM.LIZ(diContainer, C0SPD.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = C680170QfM.LIZ(diContainer, C0SRW.class);
        this.f2182m = new C0SRR(LIZIZ(), component);
    }

    public final void LJ(Effect effect, String str) {
        C712050Rpg c712050Rpg;
        String unzipPath;
        String effectId;
        if (effect == null || str == null) {
            return;
        }
        this.i = str;
        C712040Rpf c712040RpfLJ = LIZ().LJ(str);
        String name = null;
        if ((c712040RpfLJ instanceof C712050Rpg) && (c712050Rpg = (C712050Rpg) c712040RpfLJ) != null) {
            LIZLLL(str);
            C712050Rpg c712050RpgLIZ = c712050Rpg.LIZ();
            String name2 = effect.getName();
            Intrinsics.checkNotNullParameter(name2, "<set-?>");
            c712050RpgLIZ.LIZ = name2;
            c712050RpgLIZ.LJ = effect.getUnzipPath();
            String extra = effect.getExtra();
            String str2 = "";
            if (extra == null) {
                extra = "";
            }
            c712050RpgLIZ.LJFF = extra;
            c712050RpgLIZ.LJI = effect.getEffectId();
            ADVEditorEffectSourceType aDVEditorEffectSourceTypeLJII = C0SRQ.LJII(effect);
            if (aDVEditorEffectSourceTypeLJII == ADVEditorEffectSourceType.PREFAB_EFFECT) {
                c712050RpgLIZ.LJIILL = 1;
            } else if (aDVEditorEffectSourceTypeLJII == ADVEditorEffectSourceType.AMAZING_FEATURE) {
                c712050RpgLIZ.LJIILL = 2;
            }
            if (!C0SRQ.LJIIJ(effect)) {
                c712050RpgLIZ.LJIJ = null;
                c712050RpgLIZ.LJIIZILJ = null;
                c712050RpgLIZ.LJIILLIIL = null;
            } else {
                C0SRW.I1.getClass();
                Effect effect2 = C0SRX.LIZIZ;
                if (effect2 != null) {
                    unzipPath = effect2.getUnzipPath();
                } else {
                    unzipPath = null;
                }
                c712050RpgLIZ.LJIJ = unzipPath;
                Effect effect3 = C0SRX.LIZIZ;
                if (effect3 != null) {
                    effectId = effect3.getEffectId();
                } else {
                    effectId = null;
                }
                c712050RpgLIZ.LJIIZILJ = effectId;
                Effect effect4 = C0SRX.LIZIZ;
                if (effect4 != null) {
                    name = effect4.getName();
                }
                c712050RpgLIZ.LJIILLIIL = name;
            }
            String extra2 = effect.getExtra();
            if (extra2 == null) {
                extra2 = "";
            }
            C0SRS c0srsLIZ = C0SRU.LIZ(extra2);
            if (c0srsLIZ != null) {
                c712050RpgLIZ.LJIIIIZZ = c0srsLIZ.LIZIZ();
                c712050RpgLIZ.LJIIJ = c0srsLIZ.LIZJ();
                String strLIZ = c0srsLIZ.LIZ();
                if (strLIZ != null) {
                    str2 = strLIZ;
                }
                c712050RpgLIZ.LJIIIZ = str2;
            }
            this.i = LIZ().b5(c712050RpgLIZ);
            LIZIZ().r5().getData().getAdvanceEditEffectData().getAdvanceEditEffectList().add(C0SQZ.LIZ(c712050RpgLIZ));
            C694510R5y c694510R5yCK0 = ((C0SRW) this.h.getValue(this, p[6])).cK0();
            if ((c694510R5yCK0 instanceof C694510R5y) && c694510R5yCK0 != null) {
                C0SRW.I1.getClass();
                c694510R5yCK0.LJI(TuplesKt.to(effect, 1));
                return;
            }
            return;
        }
        LIZJ(effect);
    }
}
