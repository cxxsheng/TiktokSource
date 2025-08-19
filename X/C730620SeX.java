package X;

import android.util.Log;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.EditMode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeChain;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeNode;
import com.ss.android.ugc.aweme.tools.infini.core.mode.ModeChangeScene;
import com.ss.android.ugc.aweme.tools.infini.core.mode.RefreshEditModeComponentNode;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SeX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730620SeX extends LogicComponent<InterfaceC730580SeT> implements InterfaceC730580SeT, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C762070ToA<List<EditMode>> b;
    public final C762070ToA<C730570SeS> c;
    public final Map<ModeChangeScene, CopyOnWriteArraySet<InterfaceC730640SeZ>> d;
    public InterfaceC730610SeW e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC730580SeT
    public final LiveData Kg() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.ADV_EDITOR_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C730620SeX.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C730620SeX.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC730580SeT
    public final void Sh0(C730600SeV config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.e = config;
        El0(null, "init_config");
    }

    public C730620SeX(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C762070ToA<>(CollectionsKt__CollectionsKt.emptyList());
        this.c = new C762070ToA<>(null);
        this.d = Collections.synchronizedMap(new HashMap());
        this.f = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.g = C680170QfM.LIZ(diContainer, CreationData.class);
        this.h = "ModeChangeComponent";
    }

    @Override // X.InterfaceC730580SeT
    public final void rG(ModeChangeChain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        CopyOnWriteArraySet<InterfaceC730640SeZ> copyOnWriteArraySet = this.d.get(chain.LIZ);
        if (copyOnWriteArraySet != null) {
            Iterator<InterfaceC730640SeZ> it = copyOnWriteArraySet.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC730640SeZ next = it.next();
                Intrinsics.checkNotNull(next);
                chain.LIZLLL(next);
            }
        }
        CopyOnWriteArraySet<InterfaceC730640SeZ> copyOnWriteArraySet2 = this.d.get(ModeChangeScene.Any.LIZIZ);
        if (copyOnWriteArraySet2 != null) {
            Iterator<InterfaceC730640SeZ> it2 = copyOnWriteArraySet2.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                InterfaceC730640SeZ next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                chain.LIZLLL(next2);
            }
        }
        ModeChangeChain.LIZ(chain, new RefreshEditModeComponentNode(chain));
        C730630SeY c730630SeY = C730630SeY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(chain);
        sb.append(".build");
        C1G59.LJIILIIL(c730630SeY, StringBuilderCache.release(sb));
        chain.LJ = true;
        Iterator<ModeChangeNode> it3 = chain.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        ModeChangeNode modeChangeNode = null;
        while (it3.hasNext()) {
            ModeChangeNode next3 = it3.next();
            if (modeChangeNode != null) {
                modeChangeNode.LIZJ = next3;
            }
            modeChangeNode = next3;
        }
        if (modeChangeNode != null) {
            modeChangeNode.LIZJ = null;
        }
        ModeChangeNode modeChangeNode2 = (ModeChangeNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ);
        if (modeChangeNode2 != null && modeChangeNode2.LIZJ != null) {
            ModeChangeNode modeChangeNode3 = modeChangeNode2.LIZJ;
            while (!Intrinsics.areEqual(modeChangeNode2, modeChangeNode3)) {
                if (modeChangeNode3 != null && modeChangeNode3.LIZJ != null) {
                    if (modeChangeNode2 != null) {
                        modeChangeNode2 = modeChangeNode2.LIZJ;
                    } else {
                        modeChangeNode2 = null;
                    }
                    ModeChangeNode modeChangeNode4 = modeChangeNode3.LIZJ;
                    if (modeChangeNode4 != null) {
                        modeChangeNode3 = modeChangeNode4.LIZJ;
                    } else {
                        modeChangeNode3 = null;
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(chain);
            sb2.append(".checkChainCycle | 链表成环");
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(chain);
        sb4.append(" 链内容:");
        sb3.append(StringBuilderCache.release(sb4));
        sb3.append('\n');
        for (ModeChangeNode modeChangeNode5 = (ModeChangeNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ); modeChangeNode5 != null; modeChangeNode5 = modeChangeNode5.LIZJ) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(" ---> ");
            sb5.append(modeChangeNode5);
            sb3.append(StringBuilderCache.release(sb5));
            sb3.append('\n');
        }
        C1G59.LJIILIIL(C730630SeY.LIZIZ, sb3.toString());
        Iterator<InterfaceC730640SeZ> it4 = chain.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
        while (it4.hasNext()) {
            try {
                it4.next().LIZIZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.co.mode.ModeChangeChain", "fireOnBuildCallback", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C730630SeY.LIZIZ, Log.getStackTraceString(e));
            }
        }
        ModeChangeNode modeChangeNode6 = (ModeChangeNode) CollectionsKt___CollectionsKt.firstOrNull((List) chain.LIZJ);
        if (modeChangeNode6 != null) {
            modeChangeNode6.LIZIZ();
        }
    }

    @Override // X.InterfaceC730580SeT
    public final void El0(InterfaceC741680SwN interfaceC741680SwN, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C730630SeY c730630SeY = C730630SeY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append(".refreshEditMode(");
        sb.append(reason);
        sb.append(')');
        C1G59.LJIILIIL(c730630SeY, StringBuilderCache.release(sb));
        List<InterfaceC741680SwN> listLJJIJLIJ = ((InterfaceC756950Tfu) this.f.getValue(this, i[0])).LJJIJLIJ();
        if (interfaceC741680SwN == null) {
            Iterator<InterfaceC741680SwN> it = listLJJIJLIJ.iterator();
            while (it.hasNext()) {
                UR(it.next(), reason);
            }
        } else {
            UR(interfaceC741680SwN, reason);
        }
        C762070ToA<List<EditMode>> c762070ToA = this.b;
        InterfaceC730610SeW interfaceC730610SeW = this.e;
        if (interfaceC730610SeW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            interfaceC730610SeW = null;
        }
        c762070ToA.setValue(interfaceC730610SeW.LIZIZ((CreationData) this.g.getValue(this, i[1]), reason));
    }

    public final void UR(InterfaceC741680SwN interfaceC741680SwN, String str) {
        C730630SeY c730630SeY = C730630SeY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.h);
        sb.append(".refreshPackMode(");
        sb.append(interfaceC741680SwN.getData().getUuid());
        sb.append(", ");
        sb.append(str);
        sb.append(')');
        C1G59.LJIILIIL(c730630SeY, StringBuilderCache.release(sb));
        InterfaceC730610SeW interfaceC730610SeW = this.e;
        if (interfaceC730610SeW == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            interfaceC730610SeW = null;
        }
        InfiniPackMode infiniPackModeLIZ = interfaceC730610SeW.LIZ(interfaceC741680SwN, (CreationData) this.g.getValue(this, i[1]), str);
        if (infiniPackModeLIZ != interfaceC741680SwN.getMode()) {
            InfiniPackMode mode = interfaceC741680SwN.getMode();
            interfaceC741680SwN.LJIJJLI(infiniPackModeLIZ);
            this.c.setValue(new C730570SeS(interfaceC741680SwN, mode, infiniPackModeLIZ));
        }
    }
}
