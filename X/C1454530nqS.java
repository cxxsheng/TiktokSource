package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454530nqS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        builder.LJI(R.string.__res_0x7f11b1e8);
        builder.LJFF(R.string.__res_0x7f1197ab);
        builder.LIZIZ(0, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0nqV
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.LJIIIIZZ(true);
    }

    @JvmStatic
    public static final Disposable LIZ(Context context, Function0<Unit> onStart) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        if (!PermissionUtil.canBackgroundStart(context) && !C0JUG.LIZ(context)) {
            if (Intrinsics.areEqual(Build.MANUFACTURER, "Xiaomi") && new SSettingKey<C1454550nqU>() { // from class: X.0nqT
                {
                    new C1454550nqU();
                    new C1454550nqU();
                }
            }.getValue().LIZIZ()) {
                String miuiVersion = PermissionUtil.getMiuiVersion();
                Intrinsics.checkNotNull(miuiVersion);
                if (StringsKt__StringsKt.contains$default((CharSequence) miuiVersion, (CharSequence) "V", false, 2, (Object) null) && miuiVersion != null) {
                    try {
                        Integer numValueOf = Integer.valueOf(Integer.parseInt(StringsKt__StringsKt.removePrefix(miuiVersion, (CharSequence) "V")));
                        if (numValueOf != null && numValueOf.intValue() >= 10) {
                            numValueOf.intValue();
                            onStart.invoke();
                            Disposable disposableSubscribe = Observable.timer(new SSettingKey<C1454550nqU>() { // from class: X.0nqT
                                {
                                    new C1454550nqU();
                                    new C1454550nqU();
                                }
                            }.getValue().LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(context, 60), RxUtil.LIZIZ);
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            return disposableSubscribe;
                        }
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.liv679", "chxienv", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    }
                }
            }
            LIZIZ(context);
            return null;
        }
        onStart.invoke();
        return null;
    }
}
