package com.bytedance.android.ad.adtracker;

import X.AbstractC2335681GOd;
import X.AbstractC2335701GOf;
import X.AbstractC2335801GOp;
import X.C20317814Vh;
import X.C2335721GOh;
import X.InterfaceC21297318Ga;
import X.InterfaceC2335861GOv;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ad.adtracker.tracker.IC2SMethod;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public abstract class AdTrackerSDK implements IC2SMethod {
    public abstract void LIZ(Context context, C20317814Vh c20317814Vh);

    public abstract boolean LIZIZ();

    public abstract boolean LIZJ();

    public abstract void LIZLLL();

    public abstract void LJ(AbstractC2335801GOp abstractC2335801GOp);

    public abstract void LJFF(AbstractC2335701GOf abstractC2335701GOf);

    public abstract void LJI(InterfaceC21297318Ga interfaceC21297318Ga);

    public abstract void LJII(InterfaceC2335861GOv interfaceC2335861GOv);

    public abstract void LJIIIIZZ();

    public abstract void LJIIIZ();

    @Override // com.bytedance.android.ad.adtracker.tracker.IC2SMethod
    public abstract /* synthetic */ void onC2SEvent(View view, String str, long j, List<String> list, boolean z, long j2, String str2, JSONObject jSONObject);

    public abstract void onCustomEvent(View view, AbstractC2335681GOd abstractC2335681GOd);

    public static AdTrackerSDK getInstance() {
        return C2335721GOh.LJIIJJI();
    }
}
