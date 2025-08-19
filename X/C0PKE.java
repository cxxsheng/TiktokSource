package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.jsb.XplayExitGuideHandleResultResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.view.ExitGuideFullscreenDialog;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0PKE, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKE extends AbstractC667500Q0b<C535740Ksz, XplayExitGuideHandleResultResultModel> {
    public final WeakReference<C19758012Bz> a;

    public C0PKE(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameDialogHelper cloudGameDialogHelper;
        final CloudGameDialogHelper cloudGameDialogHelper2;
        CGRuntimeProvider cGRuntimeProvider;
        C535740Ksz params = (C535740Ksz) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C19758012Bz c19758012Bz = this.a.get();
        Context context2 = null;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        Integer numLIZ = params.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1) {
            if (anonymousClass1258LJJIJL != null && (cloudGameDialogHelper2 = anonymousClass1258LJJIJL.LJ) != null) {
                ThreadUtils.LIZJ(new Runnable() { // from class: X.0POb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context3;
                        FragmentActivity fragmentActivity;
                        FragmentManager supportFragmentManager;
                        InterfaceC197421125w interfaceC197421125w = cloudGameDialogHelper2.a.LIZ;
                        if (interfaceC197421125w != null) {
                            context3 = interfaceC197421125w.context();
                        } else {
                            context3 = null;
                        }
                        if ((context3 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context3) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                            ExitGuideFullscreenDialog exitGuideFullscreenDialog = cloudGameDialogHelper2.c;
                            if (exitGuideFullscreenDialog != null) {
                                exitGuideFullscreenDialog.dismissAllowingStateLoss();
                                cloudGameDialogHelper2.c = null;
                            }
                            CloudGameDialogHelper cloudGameDialogHelper3 = cloudGameDialogHelper2;
                            ExitGuideFullscreenDialog exitGuideFullscreenDialog2 = new ExitGuideFullscreenDialog();
                            CloudGameDialogHelper cloudGameDialogHelper4 = cloudGameDialogHelper2;
                            exitGuideFullscreenDialog2.setLastBackPressClickTime(System.currentTimeMillis());
                            exitGuideFullscreenDialog2.setMiddleWire(cloudGameDialogHelper4.a);
                            ((ArrayList) cloudGameDialogHelper4.h).add(exitGuideFullscreenDialog2);
                            C0X58.LIZ(supportFragmentManager, exitGuideFullscreenDialog2);
                            cloudGameDialogHelper3.c = exitGuideFullscreenDialog2;
                        }
                    }
                });
            }
        } else if (anonymousClass1258LJJIJL != null && (cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ) != null) {
            InterfaceC197421125w interfaceC197421125w = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w != null) {
                context2 = interfaceC197421125w.context();
            }
            cloudGameDialogHelper.LJIILJJIL(context2, "panel_quit");
        }
        XplayExitGuideHandleResultResultModel xplayExitGuideHandleResultResultModel = new XplayExitGuideHandleResultResultModel();
        xplayExitGuideHandleResultResultModel.LIZ(XplayExitGuideHandleResultResultModel.Code.Success);
        finishWithResult(xplayExitGuideHandleResultResultModel);
    }
}
