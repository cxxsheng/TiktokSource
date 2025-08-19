package X;

import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.share.viewmodel.SocialIMViewModel;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelPresenter;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0dqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070250dqe extends SocialEditPanelPresenter {
    public final boolean g = true;
    public final int h = -1;
    public SharePanelModel i;
    public DuxButton j;
    public DuxButton k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.l = false;
    }

    @Override // com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        boolean z;
        DialogFragment dialogFragment;
        SocialIMViewModel socialIMViewModel;
        MutableLiveData<List<IMContact>> mutableLiveData;
        ScrollView scrollView;
        String string;
        super.onBind(qModel);
        if (!(qModel instanceof SharePanelModel)) {
            return;
        }
        final SharePanelModel sharePanelModel = (SharePanelModel) qModel;
        this.i = sharePanelModel;
        EditText editText = this.c;
        if (editText != null) {
            Context context = editText.getContext();
            if (context == null || (string = context.getString(R.string.__res_0x7f1180ef)) == null) {
                string = "";
            }
            editText.setHint(ImSharePanelTextConfigExp.LIZIZ(string, ImSharePanelTextConfigExp.LIZ().LJ()));
        }
        this.j = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3n);
        this.k = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3m);
        IMProxy.get().getShareService().LJLLI(this.k, true, Boolean.FALSE, null);
        DuxButton duxButton = this.j;
        if (duxButton != null) {
            duxButton.setVisibility(8);
        }
        int i = this.h;
        if (i != -1 && (scrollView = this.d) != null) {
            C1044620dBJ.LJJJLL(scrollView, i);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video style onBind video sharePackage.extras ");
        sb.append(sharePanelModel.LJIIJ().LJFF.getExtras());
        CrashlyticsWrapper.log(4, "SocialEditPanelPresenter", StringBuilderCache.release(sb));
        if (!this.g && !((Boolean) this.f.getValue()).booleanValue()) {
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zd_);
            Intrinsics.checkNotNull(remoteImageView);
            ViewExtensionsKt.LJIIJJI(remoteImageView, true);
            ShareUtilImpl.LJJJLIIL().LJJJJL(remoteImageView, sharePanelModel.LJIIJ().LJFF);
        }
        AbstractC1069060doj abstractC1069060doj = sharePanelModel.l;
        if (abstractC1069060doj != null && (dialogFragment = abstractC1069060doj.LIZLLL) != null && (socialIMViewModel = (SocialIMViewModel) C1065070diI.LIZ(sharePanelModel, SocialIMViewModel.class, null)) != null && (mutableLiveData = socialIMViewModel.e) != null) {
            mutableLiveData.observe(dialogFragment, new C03H3(new ALambdaS497S0200000_24(this, sharePanelModel, 168)));
        }
        DuxButton duxButton2 = this.j;
        if (duxButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS37S0200000_24(sharePanelModel, this, 93));
        }
        final ArrayList arrayList = new ArrayList();
        DuxButton duxButton3 = this.k;
        if (duxButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelCreateGroupStylePresenter$setCreateGroupClickListener$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, SocialEditPanelCreateGroupStylePresenter$setCreateGroupClickListener$2.class.getName());
                        LIZ(this, view);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:25:0x016a  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x018e  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static void LIZ(com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelCreateGroupStylePresenter$setCreateGroupClickListener$2 r17, android.view.View r18) {
                    /*
                        Method dump skipped, instructions count: 521
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelCreateGroupStylePresenter$setCreateGroupClickListener$2.LIZ(com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SocialEditPanelCreateGroupStylePresenter$setCreateGroupClickListener$2, android.view.View):void");
                }
            });
        }
        SharePanelModel sharePanelModel2 = this.i;
        if (sharePanelModel2 != null && sharePanelModel2.c) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.zd_);
            AppCompatButton appCompatButton = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3n);
            AppCompatButton appCompatButton2 = (AppCompatButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x3m);
            C20647415k5 c20647415k5 = C20647415k5.LIZIZ;
            if (c20647415k5.LIZ()) {
                this.l = true;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    IMExtKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
            }
            float bigFontScale = c20647415k5.getBigFontScale();
            if (bigFontScale == 1.15f) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (!c20647415k5.LIZ() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
                }
                EditText editText2 = this.c;
                if (editText2 != null) {
                    editText2.setTextSize(1, 17.0f);
                }
                if (appCompatButton != null) {
                    appCompatButton.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    appCompatButton.setTextSize(1, 17.0f);
                }
                DuxButton duxButton4 = this.b;
                if (duxButton4 != null) {
                    duxButton4.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    duxButton4.setTextSize(1, 17.0f);
                }
                if (appCompatButton2 != null) {
                    appCompatButton2.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 51, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    appCompatButton2.setTextSize(1, 17.0f);
                    return;
                }
                return;
            }
            if (bigFontScale != 1.3f) {
                return;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null, false);
            }
            EditText editText3 = this.c;
            if (editText3 != null) {
                editText3.setTextSize(1, 20.0f);
            }
            if (appCompatButton != null) {
                appCompatButton.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                appCompatButton.setTextSize(1, 20.0f);
            }
            DuxButton duxButton5 = this.b;
            if (duxButton5 != null) {
                duxButton5.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                duxButton5.setTextSize(1, 20.0f);
            }
            if (appCompatButton2 == null) {
                return;
            }
            appCompatButton2.setHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 58, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            appCompatButton2.setTextSize(1, 20.0f);
        }
    }
}
