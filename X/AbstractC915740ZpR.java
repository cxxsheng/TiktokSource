package X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.IPreviewPromotion;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewPromotion;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZpR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC915740ZpR extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public Aweme a;
    public Room b;
    public PreviewPromotion c;
    public VHPreviewContext d;

    public abstract void LIZIZ();

    public final Aweme getMAweme() {
        return this.a;
    }

    public final PreviewPromotion getMPreviewPromotion() {
        return this.c;
    }

    public final Room getMRoom() {
        return this.b;
    }

    public final VHPreviewContext getMVhPreviewContext() {
        return this.d;
    }

    public final void setMAweme(Aweme aweme) {
        this.a = aweme;
    }

    public final void setMPreviewPromotion(PreviewPromotion previewPromotion) {
        this.c = previewPromotion;
    }

    public final void setMRoom(Room room) {
        this.b = room;
    }

    public final void setMVhPreviewContext(VHPreviewContext vHPreviewContext) {
        this.d = vHPreviewContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC915740ZpR(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.bottomguide.v.AbsBottomGuideView", "com_ss_android_ugc_aweme_feed_widget_bottomguide_view_AbsBottomGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZ(VHPreviewContext vHPreviewContext, Aweme aweme) {
        Room room;
        IRoom liveRoom;
        IPreviewExposeData exposeData;
        IPreviewPromotion previewPromotion;
        IRoom liveRoom2;
        this.a = aweme;
        PreviewPromotion previewPromotion2 = null;
        if (aweme != null && (liveRoom2 = aweme.getLiveRoom()) != null) {
            room = AwemeUtilsKt.toRoom(liveRoom2);
        } else {
            room = null;
        }
        this.b = room;
        this.d = vHPreviewContext;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (exposeData = liveRoom.getExposeData()) != null && (previewPromotion = exposeData.getPreviewPromotion()) != null) {
            FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(previewPromotion);
            if (flexOriginInstance instanceof PreviewPromotion) {
                previewPromotion2 = (PreviewPromotion) flexOriginInstance;
            }
        }
        this.c = previewPromotion2;
    }

    public final void LIZJ(final Bundle extra, final String clickMethod) {
        EnterRoomManager enterRoomManager;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        VHPreviewContext vHPreviewContext = this.d;
        if (vHPreviewContext != null && (enterRoomManager = vHPreviewContext.q) != null) {
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0ZpS
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "bottom_guide_enter";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.putAll(extra);
                    if (clickMethod.length() != 0) {
                        List<String> list = C909400ZfD.LIZ;
                        Bundle bundle = new Bundle();
                        bundle.putString("click_method", clickMethod);
                        C909400ZfD.LIZ(params, bundle);
                    }
                }
            });
            executeManager.LIZ(null);
        }
    }
}
