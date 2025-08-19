package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui;

import X.C0C62;
import X.C0PRG;
import X.C0PWZ;
import X.C309360Bxj;
import android.view.View;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvComponentUIWidget$initView$6 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public KtvComponentUIWidget$initView$6(Object obj) {
        super(1, obj, KtvComponentUIWidget.class, "onFloatBallIconClick", "onFloatBallIconClick(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) throws JSONException {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) throws JSONException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        KtvComponentUIWidget ktvComponentUIWidget = (KtvComponentUIWidget) this.receiver;
        ktvComponentUIWidget.getClass();
        C0PRG.LIZIZ.getClass();
        JSONObject jSONObjectPut = new JSONObject().put("source", "ktv_component");
        LinkMonitorData linkMonitorData = LinkMonitorData.BusinessFloatBallButtonClick;
        Intrinsics.checkNotNull(jSONObjectPut);
        C0PRG.LJJIIZI(linkMonitorData, jSONObjectPut);
        C0C62 c0c62LJI = C309360Bxj.LJI(ktvComponentUIWidget);
        if (c0c62LJI != null) {
            c0c62LJI.LJIILJJIL();
        }
        ktvComponentUIWidget.Wh(null, "sing_song", null);
        C0PWZ c0pwz = ktvComponentUIWidget.u;
        if (c0pwz != null) {
            c0pwz.LIZ();
        }
    }
}
