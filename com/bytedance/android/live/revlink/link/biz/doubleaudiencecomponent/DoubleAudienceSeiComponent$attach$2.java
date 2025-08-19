package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C1757930vjo;
import X.C20881316gi;
import X.C20886616hZ;
import X.C20887116he;
import X.C20899316jc;
import X.C20924616nh;
import X.C20977616wF;
import X.C21223317um;
import X.InterfaceC20901816k1;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceSeiComponent$attach$2 extends FunctionReferenceImpl implements Function1<C20977616wF, Unit> {
    public DoubleAudienceSeiComponent$attach$2(Object obj) {
        super(1, obj, DoubleAudienceSeiComponent.class, "onLayoutStatusChange", "onLayoutStatusChange(Lcom/bytedance/android/live/revlink/impl/multianchor/model/LayoutStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977616wF c20977616wF) {
        invoke2(c20977616wF);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20977616wF c20977616wF) {
        String str;
        Pair pair;
        C20899316jc c20899316jcA0;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20924616nh c20924616nhA;
        DoubleAudienceSeiComponent doubleAudienceSeiComponent = (DoubleAudienceSeiComponent) this.receiver;
        if (c20977616wF == null) {
            doubleAudienceSeiComponent.getClass();
            return;
        }
        doubleAudienceSeiComponent.LIZ(c20977616wF);
        C20887116he c20887116he = doubleAudienceSeiComponent.h;
        if (c20887116he != null) {
            RevSeiFrame value = doubleAudienceSeiComponent.a.KJ0().getValue();
            if (value != null) {
                str = value.LIZ;
            } else {
                str = null;
            }
            int i = (int) c20977616wF.LIZIZ.top;
            int iHeight = (int) c20977616wF.LIZIZ.height();
            if (!c20887116he.LIZJ) {
                if (i <= 0) {
                    pair = TuplesKt.to(10001, "marginTop<=0");
                } else {
                    double d = c20887116he.LIZIZ * 0.1d;
                    if (i <= d) {
                        pair = TuplesKt.to(Integer.valueOf(BuildConfig.VERSION_CODE), "marginTop too short");
                    } else if (iHeight <= 0) {
                        pair = TuplesKt.to(20001, "contentHeight<=0");
                    } else if (iHeight < d) {
                        pair = TuplesKt.to(20002, "contentHeight too short");
                    }
                }
                if (System.currentTimeMillis() - c20887116he.LJI < 30000) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal_pk_layout_position, marginTop=");
                    sb.append(i);
                    sb.append(" contentHeight=");
                    sb.append(iHeight);
                    sb.append(" screenHeight=");
                    sb.append(c20887116he.LIZIZ);
                    C21223317um.LIZJ(4, "ttlive_revlink_sei", StringBuilderCache.release(sb), null);
                } else {
                    c20887116he.LJI = System.currentTimeMillis();
                    int iIntValue = ((Number) pair.getFirst()).intValue();
                    String errorMsg = (String) pair.getSecond();
                    C1757930vjo c1757930vjo = C20887116he.LJII;
                    c1757930vjo.getClass();
                    if (C20887116he.LJIIIIZZ.getValue(c1757930vjo, C1757930vjo.LIZ[0]).booleanValue() && (interfaceC20901816k1 = c20887116he.LIZ) != null && (c20924616nhA = interfaceC20901816k1.A()) != null) {
                        int i2 = c20887116he.LIZIZ;
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        JSONObject jSONObject = new JSONObject();
                        C20881316gi.LIZIZ(jSONObject, "marginTop", i);
                        C20881316gi.LIZIZ(jSONObject, "contentHeight", iHeight);
                        C20881316gi.LIZIZ(jSONObject, "screenHeight", i2);
                        C20881316gi.LIZLLL(jSONObject, "sei", str);
                        C20924616nh.LJIJJLI(c20924616nhA, "illegal_pk_layout_position", jSONObject, iIntValue, errorMsg, null, 16);
                    }
                    InterfaceC20901816k1 interfaceC20901816k12 = c20887116he.LIZ;
                    if (interfaceC20901816k12 != null && (c20899316jcA0 = interfaceC20901816k12.a0()) != null) {
                        C20899316jc.LJFF(c20899316jcA0, "illegal_pk_layout_position", iIntValue, errorMsg, 0L, 112);
                    }
                }
            }
        }
        C20886616hZ c20886616hZ = doubleAudienceSeiComponent.g;
        if (c20886616hZ == null) {
            return;
        }
        c20886616hZ.LIZ();
    }
}
