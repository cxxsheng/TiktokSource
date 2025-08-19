package X;

import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.AdjustItemView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.SilenceOperateView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649200PRr {
    public static final C0PSA LIZ(final MusicOperateType musicOperateType, final Context context) {
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C0PS4.LIZ[musicOperateType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return new C0PSA(musicOperateType, context) { // from class: X.0PRq
                            @Override // X.C0PSB
                            public final void LIZLLL(MusicOperateType musicOperateType2) {
                                Intrinsics.checkNotNullParameter(musicOperateType2, "musicOperateType");
                            }

                            @Override // X.C0PSA
                            public final void LJII(MusicOperateType musicOperateType2) {
                                Intrinsics.checkNotNullParameter(musicOperateType2, "musicOperateType");
                            }

                            @Override // X.C0PSA, androidx.lifecycle.LifecycleOwner
                            public Lifecycle getLifecycle() {
                                return getLifecycleCompat();
                            }

                            @Override // X.C0PSA, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.DummyItemView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_DummyItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(musicOperateType, context);
                                Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
                                Intrinsics.checkNotNullParameter(context, "context");
                            }
                        };
                    }
                    return new SilenceOperateView(musicOperateType, context);
                }
                return new C0PS9(musicOperateType, context);
            }
            return new C649180PRp(musicOperateType, context);
        }
        return new AdjustItemView(musicOperateType, context);
    }
}
