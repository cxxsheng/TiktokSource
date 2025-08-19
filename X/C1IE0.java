package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.base.AbsAlertCheckDialogMethod;
import com.bytedance.android.live.browser.jsbridge.base.AlertCheckDialogParamModel;
import com.bytedance.android.live.browser.jsbridge.base.AlertCheckDialogResultModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IE0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IE0 extends AbsAlertCheckDialogMethod<AlertCheckDialogParamModel, AlertCheckDialogResultModel> {
    public boolean b;
    public boolean c;

    public final void LJIIIIZZ() {
        AlertCheckDialogResultModel alertCheckDialogResultModel = new AlertCheckDialogResultModel();
        alertCheckDialogResultModel.setCode(AlertCheckDialogResultModel.Code.Success);
        C1IE2 c1ie2 = new C1IE2();
        c1ie2.LIZJ(Boolean.FALSE);
        c1ie2.LIZ(Boolean.TRUE);
        c1ie2.LIZIZ(Boolean.valueOf(this.b));
        alertCheckDialogResultModel.LIZ(c1ie2);
        finishWithResult(alertCheckDialogResultModel);
        this.c = true;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext callcontext) {
        String cancelText;
        String checkButtonText;
        boolean zBooleanValue;
        String content;
        String title;
        AlertCheckDialogParamModel params = (AlertCheckDialogParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callcontext, "callcontext");
        this.b = false;
        this.c = false;
        Context context = callcontext.getContext();
        if (context != null) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3910, (ViewGroup) null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ai2);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ai0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.aix);
            ToggleButton toggleButton = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.aiz);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.aiy);
            if (params.getTitle() != null && (title = params.getTitle()) != null && title.length() > 0) {
                Intrinsics.checkNotNull(textView);
                UtilityKotlinExtentionsKt.LJIL(textView);
                textView.setText(params.getTitle());
            }
            if (params.getContent() != null && (content = params.getContent()) != null && content.length() > 0) {
                Intrinsics.checkNotNull(textView2);
                UtilityKotlinExtentionsKt.LJIL(textView2);
                textView2.setText(params.getContent());
            }
            if (params.getCheckButtonText() != null && (checkButtonText = params.getCheckButtonText()) != null && checkButtonText.length() > 0) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                textView3.setText(params.getCheckButtonText());
                Boolean boolLIZ = params.LIZ();
                if (boolLIZ != null) {
                    zBooleanValue = boolLIZ.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.b = zBooleanValue;
                toggleButton.setChecked(zBooleanValue);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(toggleButton, new CompoundButton.OnCheckedChangeListener() { // from class: X.1IE4
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        this.a.b = z;
                    }
                });
            }
            Intrinsics.checkNotNull(viewInflate);
            ArrayList arrayList = new ArrayList();
            if (params.getCancelText() != null && (cancelText = params.getCancelText()) != null && cancelText.length() > 0) {
                C1263404qD c1263404qD = new C1263404qD();
                c1263404qD.LIZIZ = params.getCancelText();
                c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.1IE3
                    @Override // X.InterfaceC1818706xa
                    public final void LIZ(CommonAlertDialog commonAlertDialog) {
                        this.LIZIZ.LJIIIIZZ();
                    }
                };
                arrayList.add(c1263404qD);
            }
            C1263404qD c1263404qD2 = new C1263404qD();
            c1263404qD2.LIZIZ = params.getConfirmText();
            c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.1IE1
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    C1IE0 c1ie0 = this.LIZIZ;
                    c1ie0.getClass();
                    AlertCheckDialogResultModel alertCheckDialogResultModel = new AlertCheckDialogResultModel();
                    alertCheckDialogResultModel.setCode(AlertCheckDialogResultModel.Code.Success);
                    C1IE2 c1ie2 = new C1IE2();
                    c1ie2.LIZJ(Boolean.TRUE);
                    c1ie2.LIZ(Boolean.FALSE);
                    c1ie2.LIZIZ(Boolean.valueOf(c1ie0.b));
                    alertCheckDialogResultModel.LIZ(c1ie2);
                    c1ie0.finishWithResult(alertCheckDialogResultModel);
                    c1ie0.c = true;
                }
            };
            arrayList.add(c1263404qD2);
            C1872707Fa c1872707Fa = new C1872707Fa(context);
            c1872707Fa.LJ = viewInflate;
            c1872707Fa.LJFF = arrayList;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(c1872707Fa.LIZ(), new DialogInterface.OnDismissListener() { // from class: X.1IE5
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    C1IE0 c1ie0 = this.a;
                    if (!c1ie0.c) {
                        c1ie0.LJIIIIZZ();
                    }
                }
            });
        }
    }
}
