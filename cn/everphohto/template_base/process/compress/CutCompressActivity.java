package cn.everphohto.template_base.process.compress;

import X.C0MDV;
import X.C1098960eax;
import X.C1112560ewt;
import X.C1113830eyw;
import X.C1395270mIs;
import X.C708710RkI;
import X.InterfaceC1112330ewW;
import X.InterfaceC2148708Ne;
import X.RunnableC1098980eaz;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import cn.everphohto.template_base.process.compress.CutCompressActivity;
import cn.everphohto.template_base.widget.DmtCancelableProgressDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.prepare.FeatureConfig;
import com.bytedance.ies.cutsame.prepare.MediaPrepareHelper;
import com.bytedance.ies.cutsame.prepare.VECompileBpsConfig;
import com.bytedance.ies.cutsame.prepare.VEConfig;
import com.bytedance.ies.nle.editor_jni.NLETemplateMattingService;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.cut_ui.CutSource;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import com.ss.android.ugc.cut_ui.process.CutProcessInterface;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes19.dex */
public class CutCompressActivity extends AppCompatActivity implements CoroutineScope {
    public DmtCancelableProgressDialog d;
    public int e;
    public int f;
    public String g;
    public Intent h;
    public String j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public NLETemplateMattingService f5115m;
    public final CoroutineContext a = C0MDV.LIZ.plus(JobKt__JobKt.Job$default((Job) null, 1, (Object) null));
    public final double b = 0.2d;
    public final long c = 500;
    public boolean i = true;
    public final RunnableC1098980eaz n = new Runnable() { // from class: X.0eaz
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            CutCompressActivity cutCompressActivity = this.a;
            if (cutCompressActivity.e < 99) {
                if (!C433130Grs.LIZ(cutCompressActivity)) {
                    MediaPrepareHelper.LIZ();
                    this.a.W3();
                    CutCompressActivity cutCompressActivity2 = this.a;
                    Intent intent = new Intent();
                    intent.putExtra("cut_compress_error", this.a.g);
                    intent.putExtra("cut_compress_code", -10001);
                    cutCompressActivity2.setResult(0, intent);
                    this.a.finish();
                    return;
                }
                CutCompressActivity cutCompressActivity3 = this.a;
                cutCompressActivity3.X3(cutCompressActivity3.e + 1);
            }
        }
    };

    public Object Y3(CutSource cutSource, String str, Continuation<? super Triple<? extends ArrayList<MediaItem>, ? extends ArrayList<TextItem>, ? extends NLETemplateModel>> continuation) {
        return Z3(this, cutSource, str, continuation);
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
        cancel();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        this.i = false;
        super.onPause();
    }

    public final void W3() {
        if (getIntent().getBooleanExtra("show_compress_dialog", true)) {
            DmtCancelableProgressDialog dmtCancelableProgressDialog = this.d;
            if (dmtCancelableProgressDialog != null) {
                dmtCancelableProgressDialog.dismiss();
                return;
            }
            return;
        }
        InterfaceC1112330ewW interfaceC1112330ewW = C708710RkI.LIZ;
        if (interfaceC1112330ewW == null) {
            return;
        }
        interfaceC1112330ewW.hide();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        RunnableC1098980eaz run = this.n;
        Lazy lazy = C1395270mIs.LIZ;
        Intrinsics.checkNotNullParameter(run, "run");
        QmiHandler.removeCallbacks2(C1395270mIs.LIZ(), run);
        JobKt__JobKt.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.i = true;
        Intent intent = this.h;
        if (intent != null) {
            setResult(-1, intent);
            finish();
        }
        this.h = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public final void cancel() {
        MediaPrepareHelper.LIZ();
        W3();
        NLETemplateMattingService nLETemplateMattingService = this.f5115m;
        if (nLETemplateMattingService != null) {
            nLETemplateMattingService.LIZ();
        }
        Intent intent = new Intent();
        intent.putExtra("cut_compress_error", this.g);
        intent.putExtra("cut_compress_code", -10002);
        setResult(0, intent);
        finish();
    }

    public final void X3(int i) {
        if (this.e >= i || i > 100) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, C0MDV.LIZ, null, new CutCompressActivity$updateProgress$1(this, i, null), 2, null);
        this.e = i;
        RunnableC1098980eaz run = this.n;
        Lazy lazy = C1395270mIs.LIZ;
        Intrinsics.checkNotNullParameter(run, "run");
        QmiHandler.removeCallbacks2(C1395270mIs.LIZ(), run);
        C1395270mIs.LIZIZ(1000L, this.n);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        overridePendingTransition(0, 0);
        getWindow().setStatusBarColor(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), 0);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        if (getIntent().getBooleanExtra("show_compress_dialog", true)) {
            DmtCancelableProgressDialog dmtCancelableProgressDialog = new DmtCancelableProgressDialog(this);
            this.d = dmtCancelableProgressDialog;
            dmtCancelableProgressDialog.setCancelable(true);
            DmtCancelableProgressDialog dmtCancelableProgressDialog2 = this.d;
            if (dmtCancelableProgressDialog2 != null) {
                dmtCancelableProgressDialog2.setMessage(getString(R.string.__res_0x7f111e5b));
            }
            DmtCancelableProgressDialog dmtCancelableProgressDialog3 = this.d;
            if (dmtCancelableProgressDialog3 != null) {
                dmtCancelableProgressDialog3.setProgress(0);
            }
            DmtCancelableProgressDialog dmtCancelableProgressDialog4 = this.d;
            if (dmtCancelableProgressDialog4 != null) {
                GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dmtCancelableProgressDialog4, new DialogInterface.OnCancelListener() { // from class: X.0ewX
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        this.a.cancel();
                    }
                });
            }
            DmtCancelableProgressDialog dmtCancelableProgressDialog5 = this.d;
            if (dmtCancelableProgressDialog5 != null) {
                dmtCancelableProgressDialog5.setOnCancelViewListener(new InterfaceC2148708Ne() { // from class: X.0ewY
                    @Override // X.InterfaceC2148708Ne
                    public final void LIZ() {
                        this.LIZ.cancel();
                    }
                });
            }
            DmtCancelableProgressDialog dmtCancelableProgressDialog6 = this.d;
            if (dmtCancelableProgressDialog6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtCancelableProgressDialog6);
            }
        } else {
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(this, 2);
            InterfaceC1112330ewW interfaceC1112330ewW = C708710RkI.LIZ;
            if (interfaceC1112330ewW != null) {
                interfaceC1112330ewW.LIZ(aLambdaS856S0100000_25);
            }
            InterfaceC1112330ewW interfaceC1112330ewW2 = C708710RkI.LIZ;
            if (interfaceC1112330ewW2 != null) {
                interfaceC1112330ewW2.show();
            }
        }
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        C1112560ewt c1112560ewtLIZIZ = CutProcessInterface.LIZIZ(intent);
        CutSource cutSource = (CutSource) getIntent().getParcelableExtra("arg_cut_source");
        String stringExtra = getIntent().getStringExtra("zip_md5");
        VEConfig vEConfig = (VEConfig) getIntent().getParcelableExtra("config");
        if (vEConfig == null) {
            vEConfig = new VEConfig(true, 30, 35, new VECompileBpsConfig(ViewCompat.MEASURED_STATE_TOO_SMALL, 10485760, false), 10000000, "high", new FeatureConfig(40, 3686400));
        }
        VEConfig vEConfig2 = C1098960eax.LIZ;
        C1098960eax.LIZ = vEConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compress : ");
        sb.append(c1112560ewtLIZIZ);
        C1113830eyw.LIZ("cutui_Compress", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wait :cutSource =  ");
        sb2.append(cutSource);
        sb2.append(", cutZipMd5 = ");
        sb2.append(stringExtra);
        C1113830eyw.LIZ("cutui_Compress", StringBuilderCache.release(sb2));
        if (c1112560ewtLIZIZ == null) {
            finish();
        } else {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new CutCompressActivity$startCompressAndWait$1(cutSource, this, stringExtra, c1112560ewtLIZIZ, null), 3, null);
        }
        RunnableC1098980eaz run = this.n;
        Lazy lazy = C1395270mIs.LIZ;
        Intrinsics.checkNotNullParameter(run, "run");
        QmiHandler.removeCallbacks2(C1395270mIs.LIZ(), run);
        C1395270mIs.LIZIZ(1000L, this.n);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object Z3(final cn.everphohto.template_base.process.compress.CutCompressActivity r8, com.ss.android.ugc.cut_ui.CutSource r9, java.lang.String r10, kotlin.coroutines.Continuation<? super kotlin.Triple<? extends java.util.ArrayList<com.ss.android.ugc.cut_ui.MediaItem>, ? extends java.util.ArrayList<com.ss.android.ugc.cut_ui.TextItem>, ? extends com.bytedance.ies.nle.editor_jni.NLETemplateModel>> r11) {
        /*
            boolean r0 = r11 instanceof cn.everphohto.template_base.process.compress.CutCompressActivity$waitSourcePrepare$1
            if (r0 == 0) goto Ld4
            r5 = r11
            cn.everphohto.template_base.process.compress.CutCompressActivity$waitSourcePrepare$1 r5 = (cn.everphohto.template_base.process.compress.CutCompressActivity$waitSourcePrepare$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Ld4
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 3
            r2 = 2
            r7 = 1
            if (r0 == 0) goto L29
            if (r0 == r7) goto L47
            if (r0 == r2) goto Le3
            if (r0 != r3) goto Ldb
            kotlin.ResultKt.throwOnFailure(r1)
        L28:
            return r1
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            java.lang.String r1 = "cutui_Compress"
            java.lang.String r0 = "start prepare lv template source"
            X.C1113830eyw.LIZ(r1, r0)
            X.0lqd r0 = new X.0lqd
            r0.<init>(r8)
            r5.L$0 = r8
            r5.L$1 = r9
            r5.L$2 = r10
            r5.label = r7
            java.lang.Object r1 = r0.LIZJ(r5)
            if (r1 != r6) goto L56
            return r6
        L47:
            java.lang.Object r10 = r5.L$2
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r5.L$1
            com.ss.android.ugc.cut_ui.CutSource r9 = (com.ss.android.ugc.cut_ui.CutSource) r9
            java.lang.Object r8 = r5.L$0
            cn.everphohto.template_base.process.compress.CutCompressActivity r8 = (cn.everphohto.template_base.process.compress.CutCompressActivity) r8
            kotlin.ResultKt.throwOnFailure(r1)
        L56:
            X.0ebO r1 = (X.InterfaceC1099230ebO) r1
            if (r1 == 0) goto L8f
            r5.L$0 = r8
            r5.L$1 = r9
            r5.L$2 = r10
            r5.L$3 = r1
            r5.label = r2
            kotlinx.coroutines.CancellableContinuationImpl r2 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r2.<init>(r0, r7)
            r2.initCancellability()
            com.ss.android.ugc.cut_ui_impl.core.TemplateService$TemplateSourceBinder r1 = r1.LLFII(r9, r10)
            X.0eap r0 = new X.0eap
            r0.<init>()
            r1.LLJJ(r0)
            r1.LLJJI()
            java.lang.Object r1 = r2.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L8c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        L8c:
            if (r1 != r6) goto Le6
            return r6
        L8f:
            r4 = 0
            r5.L$0 = r4
            r5.L$1 = r4
            r5.L$2 = r4
            r5.label = r3
            r8.getClass()
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r5)
            r3.<init>(r0, r7)
            r3.initCancellability()
            com.bytedance.ies.cutsame.cut_android.TemplateSource r2 = new com.bytedance.ies.cutsame.cut_android.TemplateSource
            r2.<init>(r8, r9, r4, r10)
            X.0wUr r1 = new X.0wUr
            X.0wUx r0 = new X.0wUx
            r0.<init>(r8, r4)
            r1.<init>(r0)
            r2.LLJJJJJIL(r1)
            X.0ewa r0 = new X.0ewa
            r0.<init>()
            r2.LLJJ(r0)
            r2.LLJJJ()
            java.lang.Object r1 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto Ld1
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r5)
        Ld1:
            if (r1 != r6) goto L28
            return r6
        Ld4:
            cn.everphohto.template_base.process.compress.CutCompressActivity$waitSourcePrepare$1 r5 = new cn.everphohto.template_base.process.compress.CutCompressActivity$waitSourcePrepare$1
            r5.<init>(r8, r11)
            goto L12
        Ldb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Le3:
            kotlin.ResultKt.throwOnFailure(r1)
        Le6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.everphohto.template_base.process.compress.CutCompressActivity.Z3(cn.everphohto.template_base.process.compress.CutCompressActivity, com.ss.android.ugc.cut_ui.CutSource, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
