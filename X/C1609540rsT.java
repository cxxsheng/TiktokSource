package X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Path;
import android.os.Message;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.like.barrage.DiggController;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.ugc.live.barrage.view.BarrageLayout;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609540rsT implements InterfaceC1407480mcZ, WeakHandler.IHandler {
    public final Context a;
    public final ViewGroup b;
    public final TypedArray c;
    public final Bitmap[] d;
    public final Random e = new Random();
    public DiggController f;
    public final WeakHandler g;

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Bitmap[] bitmapArr;
        boolean z;
        DiggController diggController;
        TypedArray typedArray;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i != 12) {
            if (i == 13) {
                try {
                    TypedArray typedArray2 = this.c;
                    if (typedArray2 != null) {
                        typedArray2.length();
                    }
                    TypedArray typedArray3 = this.c;
                    if (typedArray3 == null || typedArray3.length() <= 0) {
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.int.lik.bar.dig11", "isrec7", "java/lang/Throwable", ProfileManager.VERSION);
                }
                DiggController diggController2 = this.f;
                if (diggController2 != null && diggController2.LJIJ() < 24 && (bitmapArr = this.d) != null) {
                    int iNextInt = this.e.nextInt(bitmapArr.length);
                    Bitmap bitmap = bitmapArr[iNextInt];
                    if (bitmap != null && !bitmap.isRecycled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Resources resources = null;
                    if (!z && (typedArray = this.c) != null) {
                        Context context = this.a;
                        if (context != null) {
                            resources = context.getResources();
                        }
                        bitmapArr[iNextInt] = BitmapFactory.decodeResource(resources, typedArray.getResourceId(iNextInt, 0));
                    }
                    Bitmap bitmap2 = bitmapArr[iNextInt];
                    if (bitmap2 != null && (true ^ bitmap2.isRecycled()) && (diggController = this.f) != null) {
                        this.e.nextDouble();
                        diggController.LIZ(new C1607140rob(bitmap2), false);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int iNextInt2 = this.e.nextInt(6) + 5;
        for (int i2 = 0; i2 < iNextInt2; i2++) {
            this.g.sendEmptyMessageDelayed(13, this.e.nextInt(3000));
        }
        this.g.sendEmptyMessageDelayed(12, PageSessionHandleDelay.DEFAULT);
    }

    public C1609540rsT(Context context, ViewGroup viewGroup) throws Resources.NotFoundException {
        TypedArray typedArrayObtainTypedArray;
        this.a = context;
        this.b = viewGroup;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "DiggBarrageLauncher_<init>_mHandler");
        this.g = weakHandler;
        Resources resourcesLJIJI = C1621630sBy.LJIJI();
        if (resourcesLJIJI != null) {
            typedArrayObtainTypedArray = resourcesLJIJI.obtainTypedArray(R.array.__res_0x7f030069);
        } else {
            typedArrayObtainTypedArray = null;
        }
        this.c = typedArrayObtainTypedArray;
        if (typedArrayObtainTypedArray != null) {
            this.d = new Bitmap[typedArrayObtainTypedArray.length()];
        }
        if (context != null && viewGroup != null) {
            BarrageLayout barrageLayout = new BarrageLayout(context, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(barrageLayout, new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView(barrageLayout);
            DiggController diggController = new DiggController(barrageLayout, 1400);
            this.f = diggController;
            barrageLayout.LIZIZ(diggController);
            int i = 0;
            do {
                Path path = new Path();
                path.moveTo(C1621630sBy.LIZJ(50.0f), C1621630sBy.LIZJ(220.0f));
                float f = ((i - 5) * 6) + 50;
                path.quadTo(C1621630sBy.LIZJ(f), C1621630sBy.LIZJ(220.0f), C1621630sBy.LIZJ(f), C1621630sBy.LIZJ(40.0f));
                DiggController diggController2 = this.f;
                if (diggController2 != null) {
                    diggController2.LJIIZILJ(path);
                }
                i++;
            } while (i < 10);
        }
    }
}
