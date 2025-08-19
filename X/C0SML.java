package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack.INLEMainTrackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding;
import com.ss.android.ugc.aweme.tools.infini.core.legacy.LegacyWindowPreviewApi;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SML, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SML extends LogicComponent<C0SMM> implements C0SMM, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final List<DataBinding> c;
    public final String d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SML.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/legacy/LegacyWindowPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    public C0SML(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, LegacyWindowPreviewApi.class);
        this.c = new ArrayList();
        this.d = "InfiniDataBindingComponent";
    }

    public final void t0(String str) {
        InterfaceC741680SwN interfaceC741680SwNR5;
        PackEditorRuntime editor;
        INLEMainTrackEditorRuntime iNLEMainTrackEditorRuntimeLJIIJ;
        LegacyWindowPreviewApi legacyWindowPreviewApi = (LegacyWindowPreviewApi) this.b.getValue(this, e[0]);
        if (legacyWindowPreviewApi != null && (interfaceC741680SwNR5 = legacyWindowPreviewApi.r5()) != null && (editor = interfaceC741680SwNR5.getEditor()) != null && (iNLEMainTrackEditorRuntimeLJIIJ = editor.LJIIJ()) != null) {
            iNLEMainTrackEditorRuntimeLJIIJ.LJJLIIIJJIZ(str);
        }
    }

    @Override // X.C0SMM
    public final void yu(DataBinding dataBinding) {
        Intrinsics.checkNotNullParameter(dataBinding, "dataBinding");
        C0SMN c0smn = C0SMN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerBinding | ");
        sb.append(dataBinding.LJLL());
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
        ((ArrayList) this.c).add(dataBinding);
    }

    @Override // X.C0SMM
    public final void GZ(InterfaceC741680SwN pack, String scene, List diffSlotIds) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(diffSlotIds, "diffSlotIds");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C0SMN c0smn = C0SMN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reloadByDiff(pack(");
        sb.append(pack.hashCode());
        sb.append("), diffSlotIds(");
        sb.append(diffSlotIds.size());
        sb.append("),");
        sb.append(scene);
        sb.append(')');
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : diffSlotIds) {
            DataBindingBizType bindingBizType = ((VeDiffInfo) obj).getBindingBizType();
            Object arrayList = linkedHashMap.get(bindingBizType);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(bindingBizType, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Object obj2 : linkedHashMap.keySet()) {
            List<DataBinding> list = this.c;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((DataBinding) next).getBizType() == obj2) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                s0((DataBinding) it2.next(), pack, (List) linkedHashMap.get(obj2), scene);
            }
        }
        t0(scene);
    }

    @Override // X.C0SMM
    public final void vY(InterfaceC741680SwN pack, String scene, DataBindingBizType... type) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        C0SMN c0smn = C0SMN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reload(pack(");
        sb.append(pack.hashCode());
        sb.append("), ");
        sb.append(scene);
        sb.append(", type(");
        sb.append(ArraysKt___ArraysKt.joinToString$default(type, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        sb.append("))");
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
        for (DataBindingBizType dataBindingBizType : type) {
            List<DataBinding> list = this.c;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((DataBinding) next).getBizType() == dataBindingBizType) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                s0((DataBinding) it2.next(), pack, null, scene);
            }
        }
        t0(scene);
    }

    public static void s0(DataBinding dataBinding, InterfaceC741680SwN interfaceC741680SwN, List list, String str) {
        Integer numValueOf;
        C0SMN c0smn = C0SMN.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(dataBinding.LJLL());
        sb.append(").reload | start | pack(");
        sb.append(interfaceC741680SwN.hashCode());
        sb.append("), uuids(");
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("), scene(");
        sb.append(str);
        sb.append(") | uuids(");
        sb.append(list);
        sb.append(')');
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb));
        dataBinding.bs0(interfaceC741680SwN, str, list);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('(');
        sb2.append(dataBinding.LJLL());
        sb2.append(").reload | end | pack(");
        sb2.append(interfaceC741680SwN.hashCode());
        sb2.append("), uuids(");
        if (list != null) {
            numValueOf2 = Integer.valueOf(list.size());
        }
        sb2.append(numValueOf2);
        sb2.append("), scene(");
        sb2.append(str);
        sb2.append(')');
        C1G59.LJIILIIL(c0smn, StringBuilderCache.release(sb2));
    }
}
