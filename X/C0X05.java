package X;

import O.O;
import android.graphics.pdf.PdfRenderer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.ugc.aweme.classroom.material.preview.pdf.PdfPreviewFragment$showPdf$1;
import com.bytedance.ies.ugc.aweme.classroom.material.preview.view.PinchRecyclerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0X05, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X05 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int g = 0;
    public C23536093z c;
    public PdfRenderer d;
    public PinchRecyclerView e;
    public DuxVacantView f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/material/preview/pdf/PdfPreviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PdfPreviewFragment";
    }

    public C0X05() {
        super(R.layout.__res_0x7f0d068c);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        try {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                ImmersionBar.with(activity).destroy();
            }
            C23536093z c23536093z = this.c;
            if (c23536093z != null) {
                CoroutineScopeKt.cancel$default(c23536093z.c, null, 1, null);
                c23536093z.e.evictAll();
            }
            PdfRenderer pdfRenderer = this.d;
            if (pdfRenderer != null) {
                pdfRenderer.close();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.mat.pre2.pdf.pdf3", "odesv", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            C844080Wx9.LIZIZ("PdfPreviewFragment", O.C("PdfPreviewFragment.onDestroyView -> Release PdfRenderer failed: ", Log.getStackTraceString(th)));
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.titleBar(R.id.title_bar);
            immersionBarWith.statusBarColor(R.color.BGPrimary);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (PinchRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._01__res_0x7f0aafeb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxVacantView duxVacantView = (DuxVacantView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f = duxVacantView;
        if (duxVacantView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vacantView");
            duxVacantView = null;
        }
        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("pdf_file_path")) == null) {
            string = "";
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new PdfPreviewFragment$showPdf$1(this, string, null), 3, null);
    }
}
