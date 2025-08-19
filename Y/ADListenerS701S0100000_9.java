package Y;

import X.C0GUM;
import X.C0GUN;
import X.C1386110m46;
import X.C1386130m48;
import X.C2268221DjV;
import X.C423290Gc0;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import io.reactivex.SingleEmitter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes2.dex */
public class ADListenerS701S0100000_9 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public ADListenerS701S0100000_9(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS701S0100000_9 aDListenerS701S0100000_9, DialogInterface dialogInterface) {
        ((SingleEmitter) aDListenerS701S0100000_9.l0).onSuccess(C423290Gc0.LIZIZ(-500, false));
    }

    public static final void onDismiss$0(ADListenerS701S0100000_9 aDListenerS701S0100000_9, DialogInterface dialogInterface) {
        float f;
        int iRoundToInt;
        float fApplyDimension;
        final C0GUM c0gum = (C0GUM) aDListenerS701S0100000_9.l0;
        c0gum.getClass();
        Keva keva = C0GUN.LIZ;
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva2 = C0GUN.LIZ;
        if (keva2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first_show_tip_");
            sb.append(currentUserID);
            if (!keva2.getBoolean(StringBuilderCache.release(sb), true)) {
                return;
            }
        }
        if (c0gum.g) {
            return;
        }
        c0gum.g = true;
        Context context = c0gum.a.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LJJIJ = true;
        c1386110m46.LJJIIJZLJL = true;
        c1386110m46.LJJIIZ = true;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0gum.a.getContext(), R.color.__res_0x7f0603d9);
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJJIIZI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        c1386110m462.LJIIIZ = 80;
        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0gum.a.getContext(), R.color.__res_0x7f0603d9));
        c1386130m48.LIZ(-1);
        c1386130m48.LIZ.LIZIZ = PageSessionHandleDelay.DEFAULT;
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.LJII()) {
            f = 1 + ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale - 1.15f) * 2);
        } else {
            f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
        }
        c1386130m48.LIZJ(14.0f / f);
        c1386130m48.LIZ.LJIIL = "图片示例收到这里啦";
        if (iPadCommonServiceDelegate.LJII()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -144, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -120, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        c1386130m48.LIZ.LJI = iRoundToInt;
        c1386130m48.LIZ.LJII = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iPadCommonServiceDelegate.LJII()) {
            fApplyDimension = TypedValue.applyDimension(1, 153, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        } else {
            fApplyDimension = TypedValue.applyDimension(1, 129, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        C1386110m46 c1386110m463 = c1386130m48.LIZ;
        c1386110m463.LJIIIIZZ = fApplyDimension;
        c1386110m463.LJJ = new InterfaceC1386190m4E() { // from class: X.0GXJ
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                c0gum.g = false;
            }
        };
        c1386110m463.LIZLLL = true;
        c1386110m463.LJJII = false;
        c1386110m463.LJIIZILJ = true;
        c1386110m463.LJ = false;
        c1386110m463.LJFF = true;
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1671, c1386130m48);
        c0gum.h = interfaceC1386040m3zLIZ;
        if (interfaceC1386040m3zLIZ != null) {
            ImageView imageView = c0gum.e;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tipsIv");
                imageView = null;
            }
            interfaceC1386040m3zLIZ.LJIILIIL(imageView, 80, false);
        }
        String currentUserID2 = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        if (keva2 == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("first_show_tip_");
        sb2.append(currentUserID2);
        keva2.storeBoolean(StringBuilderCache.release(sb2), false);
    }
}
