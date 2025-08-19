package X;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324130CgS extends FrameLayout {
    public static final String d = C324130CgS.class.getSimpleName();
    public final C337460D4r a;
    public ECLynxCard b;
    public final C0D6K c;

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.LJ(canvas);
        super.draw(canvas);
        this.a.LIZLLL(canvas);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0D6K] */
    public C324130CgS(Context context) {
        super(context);
        if (context != null) {
            C337460D4r c337460D4r = new C337460D4r(this);
            this.a = c337460D4r;
            c337460D4r.LJFF(new Radius(8, 8, 8, 8));
            this.c = new IECLynxCardLifeCycle.Base() { // from class: X.0D6K
                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onRuntimeReady() throws JSONException {
                    ECLynxCard eCLynxCard = this.a.b;
                    if (eCLynxCard != null) {
                        eCLynxCard.onShow();
                    }
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    String str = C324130CgS.d;
                    Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
                    eCLogService.tag(str).i("IECLynxCardLifeCycle onRuntimeReady");
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTimingSetup(Map<String, ? extends Object> map) {
                    super.onTimingSetup(map);
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LynxTiming");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("AnchorV4LynxAirNodeView onTimingSetup timingInfo:");
                    sb.append(map);
                    eCLoggerTag.i(StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    ECLogService eCLogService = ECLogService.INSTANCE;
                    String str2 = C324130CgS.d;
                    Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$cp(...)");
                    ECLogService.ECLogger eCLoggerTag = eCLogService.tag(str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IECLynxCardLifeCycle onLoadFailed: type:");
                    sb.append(type.name());
                    sb.append(", errorCode: ");
                    sb.append(num);
                    sb.append(", errorMsg: ");
                    sb.append(str);
                    ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                }
            };
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ly.air.AnchorV4LynxAirNodeView", "com_bytedance_android_shopping_anchorv4_voavhs_lynx_air_AnchorV4LynxAirNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LIZJ(i, i2);
    }
}
