package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.cardlist.framework.model.InflowListItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344230DUs extends FrameLayout {
    public C344260DUv a;
    public InterfaceC344250DUu b;
    public final Lazy c;

    private final InterfaceC344280DUx getLynxClient() {
        return (InterfaceC344280DUx) this.c.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344230DUs(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(context, 551));
        setBackgroundColor(-1);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.cardlist.an.v.lyn88", "com_bytedance_android_shopping_feed_cardlist_anchor_view_LynxCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Integer numLIZIZ;
        C344270DUw c344270DUwLIZ;
        C344270DUw c344270DUwLIZ2;
        int size = View.MeasureSpec.getSize(i);
        C344260DUv c344260DUv = this.a;
        Integer numLIZ = null;
        if (c344260DUv != null && (c344270DUwLIZ2 = c344260DUv.LIZ()) != null) {
            numLIZIZ = c344270DUwLIZ2.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        C344260DUv c344260DUv2 = this.a;
        if (c344260DUv2 != null && (c344270DUwLIZ = c344260DUv2.LIZ()) != null) {
            numLIZ = c344270DUwLIZ.LIZ();
        }
        if (numLIZIZ != null && numLIZIZ.intValue() > 0 && numLIZ != null && numLIZ.intValue() > 0) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) Math.ceil((numLIZ.intValue() / numLIZIZ.intValue()) * size), 1073741824));
        } else {
            super.onMeasure(i, i2);
        }
    }

    public final void LIZ(InflowListItem data, Map<String, ? extends Object> map) {
        String strLIZJ;
        IECAnnieXHostService eCAnnieXHostService;
        InterfaceC344250DUu interfaceC344250DUu;
        Intrinsics.checkNotNullParameter(data, "data");
        C344260DUv c344260DUvLIZJ = data.LIZJ();
        if (c344260DUvLIZJ == null) {
            return;
        }
        String strLIZJ2 = c344260DUvLIZJ.LIZJ();
        if (strLIZJ2 != null) {
            C344260DUv c344260DUv = this.a;
            C595600NHn c595600NHnLJII = null;
            if (c344260DUv != null) {
                strLIZJ = c344260DUv.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ2, strLIZJ) && this.b != null) {
                String strLIZIZ = c344260DUvLIZJ.LIZIZ();
                if (strLIZIZ != null && (interfaceC344250DUu = this.b) != null) {
                    interfaceC344250DUu.updateData(MapsKt__MapsKt.mapOf(TuplesKt.to("server_data", strLIZIZ), TuplesKt.to("extra_data", ECHybridGsonUtilKt.toJSONString(data.LJ))));
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                InterfaceC344250DUu interfaceC344250DUu2 = this.b;
                if (interfaceC344250DUu2 != null) {
                    interfaceC344250DUu2.release();
                }
                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    c595600NHnLJII = eCAnnieXHostService.LJII(context, strLIZJ2, MapsKt__MapsKt.mapOf(TuplesKt.to("server_data", c344260DUvLIZJ.LIZIZ()), TuplesKt.to("extra_data", ECHybridGsonUtilKt.toJSONString(data.LJ))), this, map);
                    if (c595600NHnLJII != null) {
                        c595600NHnLJII.LIZ(getLynxClient());
                    }
                }
                this.b = c595600NHnLJII;
            }
        }
        this.a = c344260DUvLIZJ;
    }
}
