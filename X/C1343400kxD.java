package X;

import Y.ACallableS406S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0kxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1343400kxD implements IEffectDownloadProgressListener {
    public final /* synthetic */ C1343360kx9 LIZ;

    public C1343400kxD(C1343360kx9 c1343360kx9) {
        this.LIZ = c1343360kx9;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onStart(Effect effect) {
        this.LIZ.LJJIJ = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013a  */
    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.Effect r18) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1343400kxD.onSuccess(java.lang.Object):void");
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
    public final void onFail(Effect effect, ExceptionResult exceptionResult) {
        int errorCode = exceptionResult.getErrorCode();
        if (errorCode != 2004 && errorCode != 2002 && errorCode != 2003 && errorCode != 2006) {
            C1343360kx9 c1343360kx9 = this.LIZ;
            if (!c1343360kx9.LJIL) {
                Context context = c1343360kx9.LJII;
                DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f112c8f)).show();
            }
            C0X1W.LIZ(this.LIZ.LJFF);
        } else {
            C1343360kx9 c1343360kx92 = this.LIZ;
            int i = c1343360kx92.LJ + 1;
            c1343360kx92.LJ = i;
            if (c1343360kx92.LJIJ && i < c1343360kx92.LIZJ.size()) {
                IAVEffectService iAVEffectServiceEffectService = IExternalService.Companion.getOrDefault().abilityService().effectService();
                C1343360kx9 c1343360kx93 = this.LIZ;
                String str = c1343360kx93.LIZJ.get(c1343360kx93.LJ);
                Map<String, String> mapLJJIIZI = this.LIZ.LJJIIZI();
                C1343360kx9 c1343360kx94 = this.LIZ;
                iAVEffectServiceEffectService.fetchEffectResource(str, true, mapLJJIIZI, c1343360kx94.LIZ, c1343360kx94.LJJLIIIJJI);
            } else {
                C1343360kx9 c1343360kx95 = this.LIZ;
                if (!c1343360kx95.LIZIZ) {
                    if (errorCode != 2004 && errorCode != 2002) {
                        if (errorCode == 2003) {
                            if (!c1343360kx95.LJIL) {
                                Context context2 = c1343360kx95.LJII;
                                DmtToast.makeNegativeToast(context2, context2.getResources().getString(R.string.__res_0x7f112472)).show();
                            }
                        } else if (errorCode == 2006) {
                            if (C01Z8.LIZIZ.LIZ.getStickerUpdateApp().booleanValue() && !CollectionUtils.isEmpty(this.LIZ.LIZJ) && !TextUtils.isEmpty(this.LIZ.LIZJ.get(0))) {
                                C1343360kx9 c1343360kx96 = this.LIZ;
                                if (c1343360kx96.LJII instanceof Activity) {
                                    String str2 = c1343360kx96.LIZJ.get(0);
                                    final C1343410kxE c1343410kxE = new C1343410kxE((Activity) this.LIZ.LJII, str2);
                                    if (!c1343410kxE.a.isFinishing()) {
                                        final C120O c120oLJJJJZI = ShareDependServiceImpl.LJJLIIIJ().LJJJJZI();
                                        c1343410kxE.d = c120oLJJJJZI;
                                        if (c120oLJJJJZI != null) {
                                            if (ShareDependServiceImpl.LJJLIIIJ().LJJIJIIJI(c120oLJJJJZI)) {
                                                AlertDialog.Builder builder = new AlertDialog.Builder(c1343410kxE.a);
                                                builder.setTitle(R.string.tip);
                                                builder.setMessage(R.string.__res_0x7f114e4e);
                                                builder.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                                                builder.show();
                                            } else if (!NetworkUtils.isNetworkAvailable(c1343410kxE.a)) {
                                                AlertDialog.Builder builder2 = new AlertDialog.Builder(c1343410kxE.a);
                                                builder2.setTitle(R.string.tip);
                                                builder2.setMessage(R.string.network_unavailable);
                                                builder2.setPositiveButton(R.string.__res_0x7f111e60, (DialogInterface.OnClickListener) null);
                                                builder2.show();
                                            } else {
                                                AlertDialog.Builder builder3 = new AlertDialog.Builder(c1343410kxE.a);
                                                builder3.setTitle(R.string.tip);
                                                builder3.setMessage(R.string.__res_0x7f111361);
                                                builder3.setCancelable(false);
                                                c1343410kxE.e = new WeakReference<>(builder3.show());
                                                Task.call(new ACallableS406S0100000_19(new Runnable() { // from class: X.0kxM
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        if (!ShareDependServiceImpl.LJJLIIIJ().LJJIJL(c120oLJJJJZI)) {
                                                            if (!NetworkUtils.isNetworkAvailable(c1343410kxE.a)) {
                                                                c1343410kxE.c.sendEmptyMessage(1);
                                                                return;
                                                            } else {
                                                                c1343410kxE.c.sendEmptyMessage(2);
                                                                return;
                                                            }
                                                        }
                                                        if (!ShareDependServiceImpl.LJJLIIIJ().LJFF(c120oLJJJJZI)) {
                                                            c1343410kxE.c.sendEmptyMessage(2);
                                                        } else {
                                                            c1343410kxE.c.sendEmptyMessage(3);
                                                        }
                                                    }
                                                }, 52), ThreadPoolHelper.getIOExecutor());
                                            }
                                        }
                                    }
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("update_type", "prop_reminder");
                                    eventMapBuilderNewBuilder.appendParam("prop_id", str2);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("app_update_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.helper.ReuseStickerHelper", "com.ss.android.ugc.aweme.tools.external.helper.ReuseStickerHelper", "modUpdateToastShow", "(Landroid/content/Context;Ljava/lang/String;)V", ProfileManager.VERSION);
                                }
                                InterfaceC1343620kxZ interfaceC1343620kxZ = this.LIZ.LJIJJ;
                                if (interfaceC1343620kxZ != null) {
                                    interfaceC1343620kxZ.onFinish(2006);
                                }
                            } else {
                                C1343360kx9 c1343360kx97 = this.LIZ;
                                if (!c1343360kx97.LJIL) {
                                    Context context3 = c1343360kx97.LJII;
                                    DmtToast.makeNegativeToast(context3, context3.getResources().getString(R.string.__res_0x7f11b52a)).show();
                                }
                                InterfaceC1343620kxZ interfaceC1343620kxZ2 = this.LIZ.LJIJJ;
                                if (interfaceC1343620kxZ2 != null) {
                                    interfaceC1343620kxZ2.onFinish(errorCode);
                                }
                            }
                        }
                    } else if (!c1343360kx95.LJIL) {
                        Context context4 = c1343360kx95.LJII;
                        DmtToast.makeNegativeToast(context4, context4.getResources().getString(R.string.__res_0x7f112a8a)).show();
                    }
                    C0X1W.LIZ(this.LIZ.LJFF);
                }
            }
        }
        InterfaceC1343620kxZ interfaceC1343620kxZ3 = this.LIZ.LJIJJ;
        if (interfaceC1343620kxZ3 != null && errorCode != 2006) {
            interfaceC1343620kxZ3.onFinish(errorCode);
        }
        IExternalService.Companion.getOrDefault().infoService().endDownloadEffectAlog(effect, this.LIZ.LJJIJ, System.currentTimeMillis() - this.LIZ.LJJIIZI, -1, exceptionResult);
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
    public final void onProgress(Effect effect, int i, long j) {
        this.LIZ.LJJIIJ(i);
        C1343360kx9 c1343360kx9 = this.LIZ;
        if (c1343360kx9.LJJIJ == 0 && j > 0) {
            c1343360kx9.LJJIJ = j;
            IExternalService.Companion.getOrDefault().infoService().startDownloadEffectAlog(effect, j);
        }
        C1343360kx9 c1343360kx92 = this.LIZ;
        if (c1343360kx92.LJIIIZ == null) {
            c1343360kx92.LJIIIZ = effect;
        }
    }
}
