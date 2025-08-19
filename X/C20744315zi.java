package X;

import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.15zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20744315zi extends FrameLayout {
    public final List<C0WZ5> a;
    public final PoiBundle b;
    public final String c;
    public final InterfaceC20744215zh d;

    public final float getPopHeight() {
        return this.a.size() * 47.0f;
    }

    public final String getMobValueOptionList() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C0WZ5> it = this.a.iterator();
        while (it.hasNext()) {
            String strLIZIZ = it.next().LIZIZ();
            if (strLIZIZ != null) {
                jSONArray.put(strLIZIZ);
            }
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
        return string;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.ui.PoiDetailMorePopView", "com_bytedance_locallife_poi_dito_poi_ui_PoiDetailMorePopView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20744315zi(android.content.Context r13, java.util.List r14, com.ss.android.ugc.aweme.poi.model.PoiBundle r15, java.lang.String r16, X.InterfaceC20744215zh r17) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20744315zi.<init>(android.content.Context, java.util.List, com.ss.android.ugc.aweme.poi.model.PoiBundle, java.lang.String, X.15zh):void");
    }
}
