package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.model.AnchorApmMonitorConfig;
import com.bytedance.android.livesdk.padutils.PadOrientationHelperKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454470nqM extends FrameLayout {
    public final C1454450nqK a;
    public final C0BVO b;
    public final ImageView c;
    public int d;
    public final AnchorApmMonitorConfig e;
    public C1454500nqP f;
    public final Map<Integer, Bitmap> g;
    public boolean h;
    public final C1454480nqN i;

    public final C0BVO getRtcManager() {
        return this.b;
    }

    public final C1454450nqK getViewModel() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.c.b.a.l.bro.v.vol4", "com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_view_VolumeStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(C1454500nqP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.d;
        int i2 = event.LIZIZ;
        if (i == i2) {
            return;
        }
        switch (i2) {
            case 0:
                ImageView imageView = this.c;
                if (imageView != null) {
                    LIZ(imageView, R.drawable.__res_0x7f086a64);
                    break;
                }
                break;
            case 1:
                ImageView imageView2 = this.c;
                if (imageView2 != null) {
                    LIZ(imageView2, R.drawable.__res_0x7f086a65);
                    break;
                }
                break;
            case 2:
                ImageView imageView3 = this.c;
                if (imageView3 != null) {
                    LIZ(imageView3, R.drawable.__res_0x7f086a66);
                    break;
                }
                break;
            case 3:
                ImageView imageView4 = this.c;
                if (imageView4 != null) {
                    LIZ(imageView4, R.drawable.__res_0x7f086a67);
                    break;
                }
                break;
            case 4:
                ImageView imageView5 = this.c;
                if (imageView5 != null) {
                    LIZ(imageView5, R.drawable.__res_0x7f086a68);
                    break;
                }
                break;
            case 5:
                ImageView imageView6 = this.c;
                if (imageView6 != null) {
                    LIZ(imageView6, R.drawable.__res_0x7f086a6e);
                }
                PadOrientationHelperKt.centerToast("已关闭声音");
                break;
            case 6:
                ImageView imageView7 = this.c;
                if (imageView7 != null) {
                    LIZ(imageView7, R.drawable.__res_0x7f086a69);
                    break;
                }
                break;
            case 7:
                ImageView imageView8 = this.c;
                if (imageView8 != null) {
                    LIZ(imageView8, R.drawable.__res_0x7f086a6a);
                }
                PadOrientationHelperKt.centerToast("无声音输出");
                break;
            case 8:
                ImageView imageView9 = this.c;
                if (imageView9 != null) {
                    LIZ(imageView9, R.drawable.__res_0x7f086a64);
                }
                PadOrientationHelperKt.centerToast("已开启声音");
                break;
        }
        this.d = event.LIZIZ;
    }

    public final void LIZ(ImageView imageView, int i) {
        try {
            if (!this.g.containsKey(Integer.valueOf(i))) {
                this.g.put(Integer.valueOf(i), BitmapFactory.decodeResource(imageView.getResources(), i));
            }
            imageView.setImageBitmap((Bitmap) ((LinkedHashMap) this.g).get(Integer.valueOf(i)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.c.b.a.l.bro.v.vol4", "lodra1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!this.h) {
                SafetyGuard.ensureNotReachHere(th, "anchor apm load image error");
                this.h = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nqN] */
    public C1454470nqM(Context context, C1454450nqK c1454450nqK, C0BVO c0bvo) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1454450nqK;
        this.b = c0bvo;
        this.e = C1454490nqO.LIZ.getValue();
        this.g = new LinkedHashMap();
        this.i = new InterfaceC303280Bnv() { // from class: X.0nqN
            @Override // X.InterfaceC303280Bnv
            public final void onError(int i) {
            }

            @Override // X.InterfaceC303280Bnv
            public final void onInfo(int i, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC303280Bnv
            public final void LIZ(String[] strArr, int[] iArr) {
                String strLIZ;
                int i;
                int i2;
                if (iArr != null && iArr.length != 0 && strArr != null && strArr.length != 0) {
                    C0BVO rtcManager = this.LIZ.getRtcManager();
                    if (rtcManager != null) {
                        strLIZ = rtcManager.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    int iIndexOf = ArraysKt___ArraysKt.indexOf(strArr, strLIZ);
                    if (iIndexOf < 0) {
                        return;
                    }
                    if (iArr.length != 0 && iArr.length >= iIndexOf) {
                        i = iArr[iIndexOf];
                    } else {
                        i = 0;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audio_db:");
                    sb.append(i);
                    sb.append(", config.micLevel4:");
                    sb.append(this.LIZ.e.getMicLevel4());
                    ALogger.i("VolumeStatusView", StringBuilderCache.release(sb));
                    if (i <= this.LIZ.e.getMicLevel4() && i <= this.LIZ.e.getMicLevel3()) {
                        if (i > this.LIZ.e.getMicLevel2()) {
                            i2 = 3;
                        } else if (i > this.LIZ.e.getMicLevel1()) {
                            i2 = 2;
                        } else if (i > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                    } else {
                        i2 = 4;
                    }
                    C1454500nqP c1454500nqP = this.LIZ.f;
                    if (c1454500nqP != null) {
                        c1454500nqP.LIZJ = String.valueOf(i);
                    }
                    C1454470nqM c1454470nqM = this.LIZ;
                    C1454500nqP c1454500nqP2 = c1454470nqM.f;
                    if (c1454500nqP2 != null && c1454500nqP2.LIZIZ == i2) {
                        return;
                    }
                    C0BVO rtcManager2 = c1454470nqM.getRtcManager();
                    if (rtcManager2 != null && rtcManager2.LJIILIIL()) {
                        i2 = 5;
                    }
                    C1454470nqM c1454470nqM2 = this.LIZ;
                    C1454500nqP c1454500nqP3 = c1454470nqM2.f;
                    if (c1454500nqP3 != null) {
                        c1454500nqP3.LIZ = 0;
                        c1454500nqP3.LIZIZ = i2;
                        c1454470nqM2.LIZIZ(c1454500nqP3);
                    }
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d38b8, this, true);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._40__res_0x7f0ac8f4);
    }
}
