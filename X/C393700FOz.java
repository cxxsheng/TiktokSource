package X;

import Y.ACListenerS537S0100000_8;
import Y.ADListenerS700S0100000_8;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.Editable;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.LengthLimitTextWatcher;
import com.ss.android.ugc.aweme.mate.apply.MateApplyReplyDialog$sendMessage$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0FOz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393700FOz {
    public DuxAlertDialog LIZ;
    public C0FP5 LIZIZ;
    public C378970Emi LIZJ;
    public Function1<? super String, Unit> LIZLLL;

    public C393700FOz() {
        RelationLog.i("Social_Friends_MateApplyReplyDialog", "init");
        RelationLog.i("Social_Friends_MateApplyReplyDialog", "initDialog");
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            final C0FP5 c0fp5 = new C0FP5(topActivity);
            this.LIZIZ = c0fp5;
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(topActivity);
            duxAlertDialogBuilder.title("回复");
            duxAlertDialogBuilder.body(c0fp5);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS537S0100000_8(c0fp5, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "发送", new DialogInterface.OnClickListener() { // from class: X.0EiM
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    String string;
                    String strLJFF;
                    C378970Emi c378970Emi;
                    List<C376280EiN> listLJI;
                    Editable text;
                    RelationLog.i("Social_Friends_MateApplyReplyDialog", "positiveButton onClick");
                    EditText editText = c0fp5.LIZJ;
                    if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    if (string.length() > 0) {
                        C393700FOz c393700FOz = this;
                        c393700FOz.getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendMessage, content: ");
                        sb.append(string);
                        RelationLog.i("Social_Friends_MateApplyReplyDialog", StringBuilderCache.release(sb));
                        C378970Emi c378970Emi2 = c393700FOz.LIZJ;
                        if (c378970Emi2 != null && (strLJFF = c378970Emi2.LJFF()) != null) {
                            C376280EiN c376280EiN = new C376280EiN();
                            String curUserId = AccountProxyService.userService().getCurUserId();
                            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                            c376280EiN.LIZLLL(StringsKt__StringNumberConversionsKt.toLongOrNull(curUserId));
                            c376280EiN.LIZJ(string);
                            C378970Emi c378970Emi3 = c393700FOz.LIZJ;
                            if ((c378970Emi3 == null || c378970Emi3.LJI() == null) && (c378970Emi = c393700FOz.LIZJ) != null) {
                                c378970Emi.LJIIJJI(new ArrayList());
                            }
                            C378970Emi c378970Emi4 = c393700FOz.LIZJ;
                            if (c378970Emi4 != null && (listLJI = c378970Emi4.LJI()) != null) {
                                listLJI.add(c376280EiN);
                            }
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new MateApplyReplyDialog$sendMessage$1(strLJFF, string, c393700FOz, c376280EiN, null), 2, null);
                        }
                    }
                    KeyboardUtils.dismissKeyboard(c0fp5.LIZJ);
                    dialogInterface.dismiss();
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0FP0
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    RelationLog.i("Social_Friends_MateApplyReplyDialog", "onShow");
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "MateApplyReplyDialog$initDialog$dialog$3_onShow");
                    final C0FP5 c0fp52 = c0fp5;
                    transmitHandler.postDelayed(new Runnable() { // from class: X.0FP2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            EditText editText = c0fp52.LIZJ;
                            if (editText != null) {
                                editText.requestFocus();
                            }
                            C1220130hkO.LJ(2, c0fp52.LIZJ);
                        }
                    }, 200L);
                }
            };
            duxAlertDialogBuilder.getClass();
            duxAlertDialogBuilder.LIZIZ = onShowListener;
            duxAlertDialogBuilder.cancelable(true);
            DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
            duxAlertDialogBuild.setCanceledOnTouchOutside(false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(duxAlertDialogBuild, new ADListenerS700S0100000_8(c0fp5, 8));
            final EditText editText = c0fp5.LIZJ;
            if (editText != null) {
                editText.addTextChangedListener(new LengthLimitTextWatcher(editText) { // from class: X.0FP1
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable editable) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("afterTextChanged, s: ");
                        sb.append((Object) editable);
                        RelationLog.i("Social_Friends_MateApplyReplyDialog", StringBuilderCache.release(sb));
                    }
                });
            }
            this.LIZ = duxAlertDialogBuild;
        }
    }
}
