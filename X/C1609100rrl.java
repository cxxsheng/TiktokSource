package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import t.TimonTransmit;

/* renamed from: X.0rrl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609100rrl implements InterfaceC1609200rrv, InterfaceC1609160rrr {
    public final Context LIZ;
    public final InterfaceC1609120rrn LIZIZ;
    public View LIZJ;
    public DataCenter LIZLLL;
    public C1609110rrm LJ;
    public final HashSet<Bitmap> LJFF;

    @Override // X.InterfaceC1609200rrv
    public final void unload() {
    }

    @Override // X.InterfaceC1609200rrv
    public final void clear() {
        Iterator<Bitmap> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().recycle();
        }
    }

    @Override // X.InterfaceC1609200rrv
    public final void load() {
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null) {
            boolean z = dataCenterCommonFieldsCommon.getRoom() instanceof Room;
            dataCenterCommonFieldsCommon.isPortrait();
            dataCenterCommonFieldsCommon.isAnchor();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1609200rrv
    public final void LIZIZ(DataCenter dataCenter) {
        InterfaceC1609140rrp interfaceC1609140rrp;
        Resources resources;
        if (dataCenter != null) {
            this.LIZLLL = dataCenter;
        }
        Context context = this.LIZ;
        if (context != null && (resources = context.getResources()) != null) {
            this.LJFF.add(BitmapFactory.decodeResource(resources, R.drawable.__res_0x7f0868f7));
        }
        View viewLIZ = this.LIZIZ.LIZ();
        View view = null;
        if ((viewLIZ instanceof InterfaceC1609140rrp) && (interfaceC1609140rrp = (InterfaceC1609140rrp) viewLIZ) != null) {
            interfaceC1609140rrp.setBitmapSize(this.LIZIZ.LIZLLL());
        }
        this.LIZJ = viewLIZ;
        ViewGroup viewGroupLIZJ = this.LIZIZ.LIZJ();
        Context context2 = viewGroupLIZJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1609110rrm c1609110rrm = new C1609110rrm(context2);
        viewGroupLIZJ.addView(c1609110rrm, new ViewGroup.LayoutParams(-1, -1));
        c1609110rrm.setBitmapSize(this.LIZIZ.LJ());
        c1609110rrm.setShowOffset(this.LIZIZ.LJFF());
        this.LJ = c1609110rrm;
        View view2 = this.LIZJ;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapView");
        } else {
            view = view2;
        }
        viewGroupLIZJ.addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    public C1609100rrl(Context context, InterfaceC1609120rrn initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = context;
        this.LIZIZ = initializer;
        this.LJFF = new HashSet<>();
    }

    @Override // X.InterfaceC1609160rrr
    public final void LIZ(PointF pointF, int i) {
        InterfaceC1608730rrA interfaceC1608730rrA;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        Intrinsics.checkNotNullParameter(pointF, "pointF");
        Bitmap bitmapLIZIZ = this.LIZIZ.LIZIZ();
        if (bitmapLIZIZ != null) {
            KeyEvent.Callback callback = this.LIZJ;
            View view = null;
            if (callback == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tapView");
                callback = null;
            }
            if (callback instanceof InterfaceC1608730rrA) {
                interfaceC1608730rrA = (InterfaceC1608730rrA) callback;
            } else {
                interfaceC1608730rrA = null;
            }
            if (interfaceC1608730rrA != null) {
                PointF pointF2 = new PointF();
                DataCenterExtensionsKt.isAnchor(this.LIZLLL, false);
                interfaceC1608730rrA.LIZ(bitmapLIZIZ, pointF, pointF2, 0, -25.0f, new C1608700rr7(0L, false, false, false, false, 63));
            }
            final C1609110rrm c1609110rrm = this.LJ;
            if (c1609110rrm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("diggTapCountView");
                c1609110rrm = null;
            }
            c1609110rrm.getClass();
            if (i >= 10) {
                if (i % 10 == 0) {
                    int i2 = i + 10;
                    c1609110rrm.h.clear();
                    for (int iNextInt = i; iNextInt < i2; iNextInt += Random.Default.nextInt(2, 4)) {
                        c1609110rrm.h.add(Integer.valueOf(iNextInt));
                    }
                }
                if (c1609110rrm.h.contains(Integer.valueOf(i))) {
                    c1609110rrm.i.LIZ();
                    c1609110rrm.e = new PointF(pointF.x, pointF.y);
                    c1609110rrm.b.setText(String.valueOf(i));
                    if (i < 50) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                    } else if (i < 100) {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEBB6");
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFA9A9");
                    }
                    c1609110rrm.b.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    c1609110rrm.c.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    UtilityKotlinExtentionsKt.LJIJJLI(c1609110rrm.d, false);
                    TimonTransmit.android_view_View_post(c1609110rrm.b, new Runnable() { // from class: X.0rro
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1609110rrm.i.LIZJ();
                        }
                    });
                }
            }
            if (this.LIZIZ.LLLII()) {
                try {
                    View view2 = this.LIZJ;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tapView");
                    } else {
                        view = view2;
                    }
                    view.performHapticFeedback(1, 2);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.tap", "tri", "java/lang/NullPointerException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("performHapticFeedback npe: ");
                    sb.append(e);
                    ALogger.e("DiggWidget", StringBuilderCache.release(sb));
                }
            }
        }
    }
}
