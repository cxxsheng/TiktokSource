package X;

import X.C1116390f34;
import X.C1116810f3k;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.picture.InquiryGuideDialog;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "不迭代了，小米和vivo后续使用DirectAdd及其子类来做引导安装")
/* renamed from: X.0f3Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1116690f3Y extends C1116680f3X {
    public static Disposable LIZJ;
    public static int LIZLLL;
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1116690f3Y(C1116390f34 config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = "MiOrVivoSysGuideStrategy";
    }

    @Override // X.C1116680f3X, X.AbstractC464630I3u
    public final void LIZIZ(final Context context, Function0<Unit> onFinish, Function0<Unit> onCancel, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        ALog.e(this.LIZIZ, "InquiryGuideDialogStrategy");
        C1116390f34 c1116390f34 = this.LIZ;
        final InterfaceC1116770f3g interfaceC1116770f3g = c1116390f34.LJIIJ;
        c1116390f34.LJIIJ = LIZJ(c1116390f34.LIZ, new InterfaceC1116770f3g() { // from class: X.0f3Z
            @Override // X.InterfaceC1116770f3g
            public final void LJ(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJFF(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJI(Bundle bundle2) {
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZ(Bundle bundle2) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZ(bundle2);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZJ(Bundle bundle2) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZJ(bundle2);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZLLL(Bundle bundle2) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZLLL(bundle2);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZIZ(final Bundle bundle2) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZIZ(bundle2);
                }
                String str = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiVivo dialog click, bundle is ");
                sb.append(bundle2);
                ALog.i(str, StringBuilderCache.release(sb));
                final Context context2 = context;
                final C1116390f34 config = this.LIZ;
                final InterfaceC1116770f3g interfaceC1116770f3g3 = interfaceC1116770f3g;
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(config, "config");
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "MiOrVivoSysGuideStrategy$Companion_tryMiOrVivoSysPinWidget");
                transmitHandler.postDelayed(new Runnable() { // from class: com.example.ug.explore.api.widget.guide.xiaomi.MiOrVivoSysGuideStrategy$Companion$tryMiOrVivoSysPinWidget$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (DeviceUtils.isMiui()) {
                            Context context3 = context2;
                            C1116390f34 c1116390f342 = config;
                            C1116810f3k.LIZ(context3, c1116390f342, AFLambdaS323S0000000_25.get$arr$(143), new ALambdaS144S0400000_25(context3, c1116390f342, interfaceC1116770f3g3, bundle2, 1));
                            return;
                        }
                        DmtToast.makeNeutralToast(context2, "添加失败，设备不支持！").show();
                    }
                }, 500L);
            }
        }, bundle, onFinish, onCancel);
        ALog.e(this.LIZIZ, "request");
        C1116710f3a c1116710f3a = InquiryGuideDialog.Companion;
        C1116390f34 c1116390f342 = this.LIZ;
        c1116710f3a.getClass();
        C1116710f3a.LIZ(context, c1116390f342);
    }

    @Override // X.C1116680f3X
    public final InterfaceC1116770f3g LIZJ(final AppWidgetKey appWidgetKey, final InterfaceC1116770f3g interfaceC1116770f3g, final Bundle bundle, final Function0<Unit> onFinish, final Function0<Unit> onCancel) {
        final Bundle bundle2;
        Intrinsics.checkNotNullParameter(appWidgetKey, "appWidgetKey");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(appWidgetKey);
        if (baseAppWidgetActionLIZ == null || (bundle2 = baseAppWidgetActionLIZ.LJIJ(-1, bundle, null)) == null) {
            bundle2 = new Bundle();
        }
        return new InterfaceC1116770f3g() { // from class: X.0f3b
            @Override // X.InterfaceC1116770f3g
            public final void LJ(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJ(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJFF(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJFF(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LJI(Bundle bundle3) {
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LJI(bundle3);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZ(Bundle bundle3) {
                C0I3S.LJIIJJI(appWidgetKey, "guide_pop", bundle2);
                C0I3S.LJIL(appWidgetKey);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZIZ(Bundle bundle3) {
                onCancel.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "confirm", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZIZ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZJ(Bundle bundle3) {
                onFinish.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "cancel", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZJ(bundle);
                }
            }

            @Override // X.InterfaceC1116770f3g
            public final void LIZLLL(Bundle bundle3) {
                onFinish.invoke();
                C0I3S.LJIIIZ(appWidgetKey, "guide_pop", "close", bundle2);
                InterfaceC1116770f3g interfaceC1116770f3g2 = interfaceC1116770f3g;
                if (interfaceC1116770f3g2 != null) {
                    interfaceC1116770f3g2.LIZLLL(bundle);
                }
            }
        };
    }
}
