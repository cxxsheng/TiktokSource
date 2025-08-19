package X;

import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658280Pl9 extends LinearLayout implements InterfaceC1429805bx {
    public final InterfaceC650530PWu a;
    public final Map<TuningVolumeType, View> b;
    public final LifecycleRegistry c;

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.c;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.setCurrentState(Lifecycle.State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final View LIZIZ(TuningVolumeType volumeType) {
        Intrinsics.checkNotNullParameter(volumeType, "volumeType");
        return getChildAt(indexOfChild((View) ((LinkedHashMap) this.b).get(volumeType)));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningvolume.v.TuningVolumeContentArea", "com_bytedance_android_live_ktv_common_tuningpanel_tuningvolume_view_TuningVolumeContentArea_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(TuningVolumeType volumeType, View customView) {
        Intrinsics.checkNotNullParameter(volumeType, "volumeType");
        Intrinsics.checkNotNullParameter(customView, "customView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, customView);
        addView(customView);
        this.b.put(volumeType, customView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C658280Pl9(C652020Pb3 config, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC650530PWu interfaceC650530PWu = config.LJIIJ;
        this.a = interfaceC650530PWu;
        this.b = new LinkedHashMap();
        this.c = new LifecycleRegistry(this);
        this.c.setCurrentState(Lifecycle.State.CREATED);
        InterfaceC658490PlU interfaceC658490PlU = config.LJI;
        if (interfaceC658490PlU != null) {
            interfaceC658490PlU.LIZJ(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setOrientation(1);
        setVisibility(0);
        InterfaceC658490PlU interfaceC658490PlU2 = config.LJI;
        if (interfaceC658490PlU2 != null) {
            interfaceC658490PlU2.LIZIZ(this, new WeakReference<>(context));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            TuningVolumeType tuningVolumeType = TuningVolumeType.EAR_BACK_VOLUME;
            InterfaceC661260Ppx interfaceC661260Ppx = new InterfaceC661260Ppx() { // from class: X.0PlN
                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e34);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    return new C658530PlY();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        return (int) interfaceC650530PWu2.LJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJIIIZ(i);
                    }
                }
            };
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LIZ(tuningVolumeType, new C661240Ppv(interfaceC661260Ppx, context2, config.LJIIL, 12));
            TuningVolumeType tuningVolumeType2 = TuningVolumeType.VOCAL_VOLUME;
            InterfaceC661260Ppx interfaceC661260Ppx2 = new InterfaceC661260Ppx() { // from class: X.0PlE
                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119f36);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    return new C658530PlY();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return C668970Q5s.LJJIJL().getMaxVoiceVolume();
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        return (int) interfaceC650530PWu2.LIZJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJIJIIJIL(i, true, true);
                    }
                }
            };
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            LIZ(tuningVolumeType2, new C661240Ppv(interfaceC661260Ppx2, context3, config.LJIIL, 12));
            TuningVolumeType tuningVolumeType3 = TuningVolumeType.ACCOMPANIMENT_VOLUME;
            InterfaceC661260Ppx interfaceC661260Ppx3 = new InterfaceC661260Ppx() { // from class: X.0PlQ
                @Override // X.InterfaceC661260Ppx
                public final int LIZJ() {
                    return 100;
                }

                @Override // X.InterfaceC661260Ppx
                public final String LIZ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119e78);
                }

                @Override // X.InterfaceC661260Ppx
                public final InterfaceC661230Ppu LIZIZ() {
                    final C658280Pl9 c658280Pl9 = this.LIZ;
                    return new InterfaceC661230Ppu() { // from class: X.0PlV
                        @Override // X.InterfaceC661230Ppu
                        public final boolean LIZ() {
                            boolean z;
                            InterfaceC650530PWu interfaceC650530PWu2 = c658280Pl9.a;
                            if (interfaceC650530PWu2 != null && interfaceC650530PWu2.LJIIIIZZ(TuningVolumeType.ACCOMPANIMENT_VOLUME)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return !z;
                        }
                    };
                }

                @Override // X.InterfaceC661260Ppx
                public final int LIZLLL() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        return (int) interfaceC650530PWu2.LJJJJ();
                    }
                    return 50;
                }

                @Override // X.InterfaceC661260Ppx
                public final void onProgressChanged(int i) {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJJJL(i);
                    }
                }
            };
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            LIZ(tuningVolumeType3, new C661240Ppv(interfaceC661260Ppx3, context4, config.LJIIL, 12));
            TuningVolumeType tuningVolumeType4 = TuningVolumeType.TONE_VOLUME;
            InterfaceC658570Plc interfaceC658570Plc = new InterfaceC658570Plc() { // from class: X.0PlR
                @Override // X.InterfaceC658570Plc
                public final int LIZ() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        return interfaceC650530PWu2.LJJJ();
                    }
                    return 0;
                }

                @Override // X.InterfaceC658570Plc
                public final void LIZIZ() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJIIJ(1.0d);
                    }
                }

                @Override // X.InterfaceC658570Plc
                public final void LIZJ() {
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 != null) {
                        interfaceC650530PWu2.LJJIJ(1.0d);
                    }
                }

                @Override // X.InterfaceC658570Plc
                public final boolean LJIIIIZZ(TuningVolumeType toneVolume) {
                    Intrinsics.checkNotNullParameter(toneVolume, "toneVolume");
                    InterfaceC650530PWu interfaceC650530PWu2 = this.LIZ.a;
                    if (interfaceC650530PWu2 == null || !interfaceC650530PWu2.LJIIIIZZ(toneVolume)) {
                        return false;
                    }
                    return true;
                }
            };
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            LIZ(tuningVolumeType4, new C658560Plb(interfaceC658570Plc, context5, config.LJIIL, 12));
        }
        InterfaceC658490PlU interfaceC658490PlU3 = config.LJI;
        if (interfaceC658490PlU3 != null) {
            interfaceC658490PlU3.LIZ(this);
        } else {
            if (interfaceC650530PWu == null) {
                return;
            }
            MutableLiveData<Boolean> mutableLiveDataLJIILLIIL = interfaceC650530PWu.LJIILLIIL();
            if (mutableLiveDataLJIILLIIL != null) {
                mutableLiveDataLJIILLIIL.observe(this, new AObjectS153S0100000_15(this, 32));
            }
            interfaceC650530PWu.LJJJJZ();
        }
    }
}
