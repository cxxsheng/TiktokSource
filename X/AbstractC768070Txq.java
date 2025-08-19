package X;

import X.InterfaceC383470Ety;
import Y.AObjectS288S0100000_18;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.UnifyEditorApi;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.panel.UnifyEditorPanelRootScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Txq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC768070Txq<T extends InterfaceC383470Ety, STATE, ACTION> extends UIStateComponent<T, STATE, ACTION> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C680150QfK d;

    public abstract UnifyEditorApi.Function s0();

    public abstract Scene t0();

    public abstract void u0(C764350Trq c764350Trq, boolean z);

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC768070Txq.class, "unifyEditorApi", "getUnifyEditorApi()Lcom/ss/android/ugc/aweme/tools/infini/unifyeditor/UnifyEditorApi;", 0);
        Reflection.property1(propertyReference1Impl);
        e = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        ((UnifyEditorApi) this.d.getValue(this, e[0])).yf0().observe(this, new AObjectS288S0100000_18(this, 223));
    }

    public AbstractC768070Txq(ObjectContainer diContainer, UnifyEditorPanelRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id._3sy_res_0x7f0ac159;
        this.c = diContainer;
        this.d = C680170QfM.LIZ(diContainer, UnifyEditorApi.class);
    }
}
