package X;

import Y.AObjectS153S0100000_15;
import Y.AObserverS245S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649180PRp extends C0PSA {
    @Override // X.C0PSA, androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public static InterfaceC649360PSh LJIIL() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().ol1().getValue();
    }

    public final InterfaceC649050PRc LJIILIIL() {
        KtvContext.L1.getClass();
        return C0PWP.LJI().tl1().getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIJJI() {
        boolean z;
        C0PVZ curState;
        C645140PCb c645140PCbLJIIJJI;
        C269730Aau c269730Aau;
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LJ) {
            z = true;
        } else {
            z = false;
        }
        C0PVZ curState2 = null;
        if (z) {
            C648350POk.f.getClass();
            C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
            if (c0pczLIZIZ != null && (c645140PCbLJIIJJI = c0pczLIZIZ.LJIIJJI()) != null && c645140PCbLJIIJJI.LIZ == 3) {
                HSImageView musicOperateIv = getMusicOperateIv();
                if (musicOperateIv != null) {
                    musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f086dcf);
                    return;
                }
                return;
            }
            HSImageView musicOperateIv2 = getMusicOperateIv();
            if (musicOperateIv2 == null) {
                return;
            }
            musicOperateIv2.setBackgroundResource(R.drawable.__res_0x7f086dce);
            return;
        }
        InterfaceC649360PSh interfaceC649360PShLJIIL = LJIIL();
        if (interfaceC649360PShLJIIL != null) {
            curState = interfaceC649360PShLJIIL.getCurState();
        } else {
            curState = null;
        }
        boolean z2 = curState instanceof C0PWA;
        InterfaceC649360PSh interfaceC649360PShLJIIL2 = LJIIL();
        if (interfaceC649360PShLJIIL2 != null) {
            curState2 = interfaceC649360PShLJIIL2.getCurState();
        }
        boolean z3 = curState2 instanceof C0PWB;
        if (!z2 && !z3) {
            HSImageView musicOperateIv3 = getMusicOperateIv();
            if (musicOperateIv3 != null) {
                musicOperateIv3.setAlpha(0.5f);
            }
            HSImageView musicOperateIv4 = getMusicOperateIv();
            if (musicOperateIv4 != null) {
                musicOperateIv4.setEnabled(false);
            }
            HSImageView musicOperateIv5 = getMusicOperateIv();
            if (musicOperateIv5 != null) {
                musicOperateIv5.setTag(Boolean.FALSE);
                return;
            }
            return;
        }
        HSImageView musicOperateIv6 = getMusicOperateIv();
        if (musicOperateIv6 != null) {
            musicOperateIv6.setAlpha(1.0f);
        }
        HSImageView musicOperateIv7 = getMusicOperateIv();
        if (musicOperateIv7 != null) {
            musicOperateIv7.setEnabled(true);
        }
        HSImageView musicOperateIv8 = getMusicOperateIv();
        if (musicOperateIv8 != null) {
            musicOperateIv8.setTag(Boolean.TRUE);
        }
        if (z3) {
            HSImageView musicOperateIv9 = getMusicOperateIv();
            if (musicOperateIv9 == null) {
                return;
            }
            musicOperateIv9.setBackgroundResource(R.drawable.__res_0x7f086dcf);
            return;
        }
        HSImageView musicOperateIv10 = getMusicOperateIv();
        if (musicOperateIv10 == null) {
            return;
        }
        musicOperateIv10.setBackgroundResource(R.drawable.__res_0x7f086dce);
    }

    @Override // X.C0PSA
    public final void LJII(MusicOperateType musicOperateType) {
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        UtilityKotlinExtentionsKt.LJI(this);
        LJIIJJI();
        InterfaceC649360PSh interfaceC649360PShLJIIL = LJIIL();
        if (interfaceC649360PShLJIIL != null) {
            interfaceC649360PShLJIIL.Yg0(this, new AObjectS153S0100000_15(this, 144), false);
        }
        C648350POk.f.getClass();
        C0PCZ c0pczLIZIZ = C648300POf.LIZIZ();
        if (c0pczLIZIZ != null) {
            c0pczLIZIZ.LJIIIIZZ(this, new AObserverS245S0100000_15(this, 11));
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv5.di.com.topcontrolbar.v.PauseAndRestartItemView", "com_bytedance_android_livesdk_ktvimpl_ktvcomponent_dialog_common_topcontrolbar_view_PauseAndRestartItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @Override // X.C0PSB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType r23) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C649180PRp.LIZLLL(com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.model.MusicOperateType):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C649180PRp(MusicOperateType musicOperateType, Context context) {
        super(musicOperateType, context);
        Intrinsics.checkNotNullParameter(musicOperateType, "musicOperateType");
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
