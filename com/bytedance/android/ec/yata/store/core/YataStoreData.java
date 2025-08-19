package com.bytedance.android.ec.yata.store.core;

import X.C0E3F;
import X.C0E6A;
import X.C0E6D;
import X.C0E6E;
import X.C0E6O;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataStoreData {
    public final IYaTaInstance LIZ;
    public final C0E3F LIZIZ;
    public final Strategy LIZJ;
    public final StoreType LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final AbsPerfMonitor LJI;
    public final C0E6A LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;

    public enum StoreType {
        MERGE,
        OVERWRITE
    }

    public final void LIZ() {
        C0E3F c0e3f;
        Map<String, NodeData> data;
        Set<String> setKeySet;
        if ((Intrinsics.areEqual(this.LIZJ, C0E6D.LIZIZ) || Intrinsics.areEqual(this.LIZJ, C0E6E.LIZIZ)) && (c0e3f = this.LIZIZ) != null && (data = c0e3f.getData()) != null && (setKeySet = data.keySet()) != null) {
            C0E6O<String> c0e6o = this.LIZ.LJIILL.LIZLLL;
            c0e6o.LIZIZ.lock();
            c0e6o.LIZJ.removeAll(setKeySet);
            c0e6o.LIZIZ.unlock();
        }
        Function0<Unit> function0 = this.LJIIIIZZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public YataStoreData(IYaTaInstance iYaTaInstance, C0E3F c0e3f, Strategy strategy, StoreType storeType, String str, String str2, AbsPerfMonitor absPerfMonitor, C0E6A c0e6a, Function0 function0, Function0 function02, int i) {
        str = (i & 16) != 0 ? null : str;
        str2 = (i & 32) != 0 ? null : str2;
        absPerfMonitor = (i & 64) != 0 ? null : absPerfMonitor;
        function0 = (i & 256) != 0 ? null : function0;
        function02 = (i & 512) != 0 ? null : function02;
        this.LIZ = iYaTaInstance;
        this.LIZIZ = c0e3f;
        this.LIZJ = strategy;
        this.LIZLLL = storeType;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = absPerfMonitor;
        this.LJII = c0e6a;
        this.LJIIIIZZ = function0;
        this.LJIIIZ = function02;
    }
}
