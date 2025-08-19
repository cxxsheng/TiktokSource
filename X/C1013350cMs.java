package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013350cMs extends C1677040tdL {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1013350cMs(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1677040tdL, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView
    public final void LJIILIIL(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("eventName");
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            LJIIZILJ(strOptString, jSONObject.optJSONObject("data"));
        } else {
            super.LJIILIIL(jSONObject);
        }
    }

    @Override // X.C1677040tdL, com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderContainerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mu.car.vie6.mus89", "com_ss_android_ugc_aweme_feed_plato_business_music_card_viewHolder_MusicCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIZILJ(String eventName, JSONObject jSONObject) {
        HunterContainerView mHunterContainerView;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (jSONObject != null && (mHunterContainerView = getMHunterContainerView()) != null) {
            try {
                Result.m1866constructorimpl(jSONObject.put("sent_time", System.currentTimeMillis()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.vie6.mus89", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            mHunterContainerView.LJIIZILJ(eventName, jSONObject);
        }
    }
}
