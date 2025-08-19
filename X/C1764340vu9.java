package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.creativex.camerakit.camera.session.recorder.impl.VERecorderCallbackRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.model.BefTextLayout;
import com.ss.android.vesdk.model.BefTextLayoutResult;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1764340vu9 implements InterfaceC1763150vsE {
    public final /* synthetic */ VERecorderCallbackRegistry LIZ;

    public C1764340vu9(VERecorderCallbackRegistry vERecorderCallbackRegistry) {
        this.LIZ = vERecorderCallbackRegistry;
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZIZ(boolean z) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: onHardEncoderInit success=");
        sb.append(z);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        VERecorderCallbackRegistry vERecorderCallbackRegistry = this.LIZ;
        if (!vERecorderCallbackRegistry.LIZJ.invoke().booleanValue()) {
            Iterator<InterfaceC1764440vuJ> it = vERecorderCallbackRegistry.LJIIJJI().iterator();
            while (it.hasNext()) {
                InterfaceC1764440vuJ next = it.next();
                if (vERecorderCallbackRegistry.LIZIZ.LJIIL().invoke().booleanValue()) {
                    next.LIZ(!z ? 1 : 0);
                } else {
                    next.LIZ(z ? 1 : 0);
                }
            }
        }
    }

    public final void LIZ(int i, String msg) {
        Function1<? super Integer, Unit> function1;
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: onError, ret=");
        sb.append(i);
        sb.append(", msg=");
        sb.append(msg);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        VERecorderCallbackRegistry vERecorderCallbackRegistry = this.LIZ;
        if (!vERecorderCallbackRegistry.LIZJ.invoke().booleanValue() && (function1 = vERecorderCallbackRegistry.LJII) != null) {
            function1.invoke(Integer.valueOf(i));
        }
    }

    @Override // X.InterfaceC1763140vsD
    public final void LIZJ(int i, String str) {
        this.LIZ.getClass();
        if (SCreationConfig.LIZLLL()) {
            this.LIZ.LJIIJJI = new C1764400vuF(i, str);
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: onNativeInit ret=");
        sb.append(i);
        sb.append(", msg=");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        VERecorderCallbackRegistry vERecorderCallbackRegistry = this.LIZ;
        if (!vERecorderCallbackRegistry.LIZJ.invoke().booleanValue()) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CameraKit veOnNativeInit, nativeInitListeners.isEmpty(): ");
            sb2.append(vERecorderCallbackRegistry.LJIIJJI().isEmpty());
            c705580RfF.LIZ(StringBuilderCache.release(sb2));
            Iterator<InterfaceC1764440vuJ> it = vERecorderCallbackRegistry.LJIIJJI().iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(i);
            }
            if (i == 0) {
                VERecorder vERecorder = vERecorderCallbackRegistry.LIZ;
                vERecorder.LIZIZ.slamGetTextBitmap(new InterfaceC1756340vhF() { // from class: X.0vtV
                    @Override // X.InterfaceC1756340vhF
                    public final BefTextLayoutResult onBefTextLayoutResult(String str2, BefTextLayout befTextLayout) {
                        StaticLayout staticLayout;
                        BefTextLayoutResult befTextLayoutResult = new BefTextLayoutResult();
                        C1763930vtU c1763930vtU = new C1763930vtU(befTextLayout);
                        if (c1763930vtU.LIZLLL != 2) {
                            staticLayout = new StaticLayout(str2, c1763930vtU.LIZ, c1763930vtU.LIZIZ, Layout.Alignment.ALIGN_NORMAL, c1763930vtU.LJI, 0.0f, false);
                        } else {
                            staticLayout = new StaticLayout(str2, 0, str2.length(), c1763930vtU.LIZ, c1763930vtU.LIZIZ, Layout.Alignment.ALIGN_NORMAL, c1763930vtU.LJI, 0.0f, false, TextUtils.TruncateAt.END, c1763930vtU.LIZIZ * c1763930vtU.LIZJ);
                        }
                        int i2 = c1763930vtU.LIZJ;
                        if (i2 == 0) {
                            i2 = UserPublishActiveness.INVALID_VALUE;
                        }
                        c1763930vtU.LJII = Math.min(i2, staticLayout.getLineCount());
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(staticLayout.getWidth(), staticLayout.getHeight(), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        int i3 = (int) c1763930vtU.LJ;
                        canvas.drawColor(((i3 << 24) & ViewCompat.MEASURED_STATE_MASK) | ((i3 >> 8) & ViewCompat.MEASURED_SIZE_MASK));
                        staticLayout.draw(canvas);
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, c1763930vtU.LIZIZ, Math.min(Math.round((c1763930vtU.LJII * c1763930vtU.LJI * c1763930vtU.LJFF) + c1763930vtU.LIZ.getFontMetrics().descent), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                        befTextLayoutResult.setBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        befTextLayoutResult.setLineCount(c1763930vtU.LJII);
                        befTextLayoutResult.setHeight(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight());
                        befTextLayoutResult.setWidth(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getWidth());
                        return befTextLayoutResult;
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC1763150vsE
    public final void onInfo(int i, int i2, String str) {
        this.LIZ.getClass();
        if (SCreationConfig.LIZLLL() && i == 1001) {
            this.LIZ.LJIIJJI = null;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEListener: onInfo infoType=");
        sb.append(i);
        sb.append(", msg=");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        VERecorderCallbackRegistry vERecorderCallbackRegistry = this.LIZ;
        vERecorderCallbackRegistry.getClass();
        if (i == VEInfo.TE_INFO_PREVIEW_FIRST_FRAME_SCREEN) {
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VERecorderCallbackRegistry infoType=");
            sb2.append(i);
            sb2.append(", ext=");
            sb2.append(i2);
            sb2.append(", msg=");
            sb2.append(str);
            sb2.append(", veControllerCallback=");
            sb2.append(vERecorderCallbackRegistry.LJI);
            c705580RfF.LIZ(StringBuilderCache.release(sb2));
            InterfaceC1767010vyS interfaceC1767010vyS = vERecorderCallbackRegistry.LJI;
            if (interfaceC1767010vyS != null) {
                interfaceC1767010vyS.LJI();
            }
        }
        boolean zBooleanValue = vERecorderCallbackRegistry.LIZJ.invoke().booleanValue();
        if (i != 1000) {
            if (i == 1001) {
                vERecorderCallbackRegistry.LJ.invoke().LJIIIZ();
            }
        } else if (zBooleanValue && vERecorderCallbackRegistry.LIZIZ.LJIIJ()) {
            return;
        } else {
            vERecorderCallbackRegistry.LJ.invoke().LIZ();
        }
        if (!zBooleanValue) {
            if (i != 1040) {
                if (i == 1041) {
                    C0RJ3.LIZIZ = Integer.valueOf(i2);
                }
            } else {
                C0RJ3.LIZ = Integer.valueOf(i2);
            }
            vERecorderCallbackRegistry.LJIIJ.invoke(Integer.valueOf(i), Integer.valueOf(i2), str);
        }
    }
}
