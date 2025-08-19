package com.bytedance.android.livedress.impl;

import X.C07WH;
import X.C21099517ao;
import X.InterfaceC21099417an;
import X.InterfaceC21099617ap;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ProfileAssetMetaSerialImpl extends SerializableObjectBase<InterfaceC21099417an> implements InterfaceC21099417an, C07WH {
    public InterfaceC21099617ap borderEnterWebp;
    public CachedModelProperty<InterfaceC21099617ap> borderEnterWebpDelegate;
    public InterfaceC21099617ap borderLoopWebp;
    public CachedModelProperty<InterfaceC21099617ap> borderLoopWebpDelegate;
    public InterfaceC21099617ap panelExitWebp;
    public CachedModelProperty<InterfaceC21099617ap> panelExitWebpDelegate;

    @Override // X.InterfaceC21099417an
    public InterfaceC21099617ap getBorderEnterWebp() {
        return this.borderEnterWebpDelegate.getValue();
    }

    @Override // X.InterfaceC21099417an
    public InterfaceC21099617ap getBorderLoopWebp() {
        return this.borderLoopWebpDelegate.getValue();
    }

    @Override // X.InterfaceC21099417an
    public InterfaceC21099617ap getPanelExitWebp() {
        return this.panelExitWebpDelegate.getValue();
    }

    @Override // X.InterfaceC21099417an
    public void setBorderEnterWebp(InterfaceC21099617ap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.borderEnterWebpDelegate.setValue(value);
    }

    @Override // X.InterfaceC21099417an
    public void setBorderLoopWebp(InterfaceC21099617ap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.borderLoopWebpDelegate.setValue(value);
    }

    @Override // X.InterfaceC21099417an
    public void setPanelExitWebp(InterfaceC21099617ap value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.panelExitWebpDelegate.setValue(value);
    }

    public ProfileAssetMetaSerialImpl() {
        InterfaceC21099417an.LLILZLL.getClass();
        this.borderEnterWebpDelegate = new CachedModelProperty<>(getDataNode(), C21099517ao.LIZIZ, null);
        this.borderLoopWebpDelegate = new CachedModelProperty<>(getDataNode(), C21099517ao.LIZJ, null);
        this.panelExitWebpDelegate = new CachedModelProperty<>(getDataNode(), C21099517ao.LIZLLL, null);
    }
}
