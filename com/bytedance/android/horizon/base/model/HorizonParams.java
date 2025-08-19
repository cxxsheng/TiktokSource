package com.bytedance.android.horizon.base.model;

import X.C0B9O;
import X.C1657430t7i;
import X.InterfaceC1659940tBl;
import X.InterfaceC1660220tCD;
import X.InterfaceC1660710tD0;
import X.InterfaceC1660950tDO;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.horizon.api.IHorizonView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class HorizonParams {
    public static final HorizonConfig LJIIZILJ = new HorizonConfig();
    public LifecycleOwner LIZ;
    public FragmentActivity LIZIZ;
    public Fragment LIZJ;
    public Context LIZLLL;
    public ViewGroup LJ;
    public View LJFF;
    public IHorizonView LJIIIZ;
    public InterfaceC1660950tDO LJIIJ;
    public View.OnClickListener LJIIJJI;
    public View.OnLongClickListener LJIIL;
    public InterfaceC1660710tD0 LJIILIIL;
    public C0B9O LJIILJJIL;
    public C1657430t7i LJIILL;
    public HorizonConfig LJI = LJIIZILJ;
    public final Map<String, InterfaceC1659940tBl> LJII = new LinkedHashMap();
    public List<HorizonStruct> LJIIIIZZ = new ArrayList();
    public final Lazy LJIILLIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS864S0100000_33(this, 9));

    public final InterfaceC1660220tCD LIZLLL() {
        return (InterfaceC1660220tCD) this.LJIILLIIL.getValue();
    }

    public HorizonConfig LIZIZ() {
        return this.LJI;
    }

    public List<HorizonStruct> LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Fragment getFragment() {
        return this.LIZJ;
    }

    public final View getRootView() {
        return this.LJFF;
    }

    public final void setFragment(Fragment fragment) {
        this.LIZJ = fragment;
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        this.LIZ = lifecycleOwner;
    }

    public void LJFF(List<HorizonStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LJIIIIZZ = list;
    }

    public final void setConfig(HorizonConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJI = config;
    }

    public final InterfaceC1659940tBl LIZ(String str) {
        if (str != null) {
            return (InterfaceC1659940tBl) ((LinkedHashMap) this.LJII).get(str);
        }
        return null;
    }

    public final void LJ(String key, InterfaceC1659940tBl data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJII.put(key, data);
    }
}
