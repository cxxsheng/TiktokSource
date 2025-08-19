package com.bytedance.ad.common.zaid;

import X.C443940HMf;
import com.GlobalProxyLancet;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ZDataModel {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public JSONArray LJ;
    public int[] LJFF;
    public C443940HMf LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public ZDataModel() {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = new JSONArray();
        this.LJFF = new int[0];
        this.LJI = new C443940HMf("-11128");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 4));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 5));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 3));
    }

    public final void LIZ(C443940HMf value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ((JSONObject) this.LJII.getValue()).put("u_t", value.LIZ());
        ((HashMap) this.LJIIIIZZ.getValue()).put("u_t", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(value.LIZ()));
        ((HashMap) this.LJIIIZ.getValue()).put("u_t", value.LIZ());
        this.LJI = value;
    }

    public ZDataModel(ZDataModel zDataModel) {
        Intrinsics.checkNotNullParameter(zDataModel, "zDataModel");
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = new JSONArray();
        this.LJFF = new int[0];
        this.LJI = new C443940HMf("-11128");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 4));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 5));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 3));
        this.LIZ = zDataModel.LIZ;
        this.LIZIZ = zDataModel.LIZIZ;
        this.LIZJ = zDataModel.LIZJ;
        this.LIZLLL = zDataModel.LIZLLL;
        this.LJ = zDataModel.LJ;
        this.LJFF = zDataModel.LJFF;
        LIZ(this.LJI);
    }
}
