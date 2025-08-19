package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885610Yhw extends C0ZB3 {
    public InterfaceC885660Yi1 e;

    @Override // X.C0ZB3
    public final void LJFF(int i, String actionType, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
    }

    public final void setClickListener(InterfaceC885660Yi1 interfaceC885660Yi1) {
        this.e = interfaceC885660Yi1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885610Yhw(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0ZB3, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.mu.cho1.v.SearchChooseMusicCorrectView", "com_ss_android_ugc_aweme_search_music_choose_view_SearchChooseMusicCorrectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0ZB3
    public final void LJI(QueryCorrectInfo info, String keyword) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC885660Yi1 interfaceC885660Yi1 = this.e;
        if (interfaceC885660Yi1 != null) {
            interfaceC885660Yi1.LIZ(keyword);
        }
    }
}
