package Y;

import X.C08VT;
import X.C0QR4;
import X.C0TMD;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordZoomValueTextView;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.mediaexifprocess.MediaExifProcessComponent$onCreate$1$1;
import com.ss.android.ugc.aweme.shortvideo.zoom.RecordZoomScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VECameraSettings;
import java.text.DecimalFormat;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class AObjectS280S0100000_4 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public AObjectS280S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MediaExifProcessComponent$onCreate$1$1((C0TMD) aObjectS280S0100000_4.l0, null), 2, null);
    }

    public static final void onChanged$2(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        Float f = (Float) obj;
        DuxTextView duxTextView = ((RecordZoomScene) aObjectS280S0100000_4.l0).g;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
            duxTextView = null;
        }
        Intrinsics.checkNotNull(f);
        duxTextView.setTranslationY(f.floatValue());
    }

    public static final void onChanged$4(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        final Pair pair = (Pair) obj;
        RecordZoomValueTextView recordZoomValueTextView = ((C0QR4) aObjectS280S0100000_4.l0).b;
        if (recordZoomValueTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("zoomValueTextView");
            recordZoomValueTextView = null;
        }
        final C0QR4 c0qr4 = (C0QR4) aObjectS280S0100000_4.l0;
        TimonTransmit.android_view_View_post(recordZoomValueTextView, new Runnable() { // from class: X.08VR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecordZoomValueTextView recordZoomValueTextView2 = c0qr4.b;
                if (recordZoomValueTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("zoomValueTextView");
                    recordZoomValueTextView2 = null;
                }
                int iIntValue = pair.getFirst().intValue();
                float fFloatValue = pair.getSecond().floatValue();
                TimonTransmit.android_view_View_removeCallbacks(recordZoomValueTextView2, recordZoomValueTextView2.c);
                TimonTransmit.android_view_View_postDelayed(recordZoomValueTextView2, recordZoomValueTextView2.c, recordZoomValueTextView2.e * 1000);
                if (iIntValue != VECameraSettings.CAMERA_FACING_ID.FACING_FRONT.ordinal() && iIntValue != VECameraSettings.CAMERA_FACING_ID.FACING_BACK.ordinal()) {
                    if (iIntValue != VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE.ordinal() && iIntValue == VECameraSettings.CAMERA_FACING_ID.FACING_TELEPHOTO.ordinal()) {
                        recordZoomValueTextView2.b.setText(recordZoomValueTextView2.getContext().getResources().getString(R.string.__res_0x7f1174b1));
                    }
                } else {
                    recordZoomValueTextView2.b.setText(recordZoomValueTextView2.getContext().getResources().getString(R.string.__res_0x7f1174b2));
                }
                boolean z = true;
                if (fFloatValue != recordZoomValueTextView2.d) {
                    recordZoomValueTextView2.d = fFloatValue;
                    if (recordZoomValueTextView2.getAlpha() != 0.0f) {
                        z = false;
                    }
                    if (z) {
                        recordZoomValueTextView2.animate().alpha(1.0f).setDuration(300L).start();
                    }
                    if (recordZoomValueTextView2.f == 5) {
                        if (fFloatValue > 1.0f) {
                            DecimalFormat decimalFormat = new DecimalFormat("0.0");
                            TextView textView = recordZoomValueTextView2.a;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(decimalFormat.format(fFloatValue));
                            sb.append('x');
                            textView.setText(StringBuilderCache.release(sb));
                            return;
                        }
                        if (iIntValue == VECameraSettings.CAMERA_FACING_ID.FACING_WIDE_ANGLE.ordinal()) {
                            recordZoomValueTextView2.a.setText("");
                            recordZoomValueTextView2.b.setText("");
                        } else {
                            recordZoomValueTextView2.a.setText("1x");
                            recordZoomValueTextView2.b.setText(recordZoomValueTextView2.getContext().getResources().getString(R.string.__res_0x7f1174b2));
                        }
                    }
                }
            }
        });
    }

    public static final void onChanged$5(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        Integer num = (Integer) obj;
        ViewGroup viewGroup = (ViewGroup) aObjectS280S0100000_4.l0;
        Intrinsics.checkNotNull(num);
        viewGroup.setVisibility(num.intValue());
    }

    public static final void onChanged$1(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        String strRelease;
        String strRelease2;
        Float f = (Float) obj;
        DuxTextView duxTextView = ((RecordZoomScene) aObjectS280S0100000_4.l0).g;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
            duxTextView = null;
        }
        if (f.floatValue() < 1.0f) {
            strRelease2 = "0.5×";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            RecordZoomScene recordZoomScene = (RecordZoomScene) aObjectS280S0100000_4.l0;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            recordZoomScene.getClass();
            int i = (int) fFloatValue;
            float f2 = fFloatValue - i;
            if (f2 < 0.1d) {
                strRelease = String.valueOf(i);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append('.');
                sb2.append(String.valueOf(f2).charAt(2));
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            sb.append((char) 215);
            strRelease2 = StringBuilderCache.release(sb);
        }
        duxTextView.setText(strRelease2);
    }

    public static final void onChanged$3(AObjectS280S0100000_4 aObjectS280S0100000_4, Object obj) {
        int i;
        Pair pair = (Pair) obj;
        RecordZoomScene recordZoomScene = (RecordZoomScene) aObjectS280S0100000_4.l0;
        int i2 = recordZoomScene.i;
        int i3 = 0;
        if (((Boolean) pair.getFirst()).booleanValue()) {
            i = recordZoomScene.h;
        } else {
            i = 0;
        }
        int i4 = i2 + i;
        if (((Boolean) pair.getSecond()).booleanValue()) {
            i3 = recordZoomScene.j;
        }
        recordZoomScene.l = i4 + i3;
        DuxTextView duxTextView = ((RecordZoomScene) aObjectS280S0100000_4.l0).g;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordZoomButton");
            duxTextView = null;
        }
        RecordZoomScene recordZoomScene2 = (RecordZoomScene) aObjectS280S0100000_4.l0;
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = recordZoomScene2.LLJJIJIIJIL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
