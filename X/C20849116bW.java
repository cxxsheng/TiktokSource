package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.widget.dialog.ImBottomPhoneClickDialog;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.utils.Options;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16bW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20849116bW extends ClickableSpan {
    public final int a;
    public final boolean b;
    public final int c;
    public final String d;
    public String e;
    public final boolean f;
    public final String g;
    public final long h;
    public final boolean i;
    public String j = "text";
    public Message k;
    public Map<String, String> l;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.a);
        textPaint.setUnderlineText(this.b);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(final View view) {
        IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin;
        InterfaceC1739030vFK mobService;
        if (this.f) {
            C1854550yFe.LJJJJZ(this.g, String.valueOf(this.h), "link");
        } else {
            new C1854550yFe();
            String str = this.e;
            C1854620yFl c1854620yFl = (C1854620yFl) C1866710yZG.LJ();
            c1854620yFl.LIZ.setEventName("click_link");
            c1854620yFl.LIZ.setLabelName("chat");
            c1854620yFl.LIZ.setValue(str);
            C1866710yZG.onEvent(c1854620yFl);
            if (ImUrlParseToVideoSetting.LIZ() && this.k != null && (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false)) != null && (mobService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getMobService()) != null) {
                mobService.LJIIJ(this.k);
            }
        }
        int i = this.c;
        if (i != 1) {
            if (i != 2) {
                if (i == 4) {
                    final String str2 = this.d;
                    Float fValueOf = Float.valueOf(16.0f);
                    Float fValueOf2 = Float.valueOf(56.0f);
                    C20849216bX c20849216bX = new C20849216bX(view.getContext());
                    c20849216bX.LJFF = R.layout.__res_0x7f0d16ae;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(view.getContext().getString(R.string.__res_0x7f113e63));
                    String titleValue = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(titleValue, "titleValue");
                    c20849216bX.LJI = titleValue;
                    String cancelValue = view.getContext().getString(R.string.__res_0x7f113bee);
                    Intrinsics.checkNotNullParameter(cancelValue, "cancelValue");
                    c20849216bX.LJII = cancelValue;
                    c20849216bX.LIZ(view.getContext().getString(R.string.__res_0x7f113e5f), fValueOf.floatValue(), fValueOf2.floatValue(), new Runnable() { // from class: X.0Maw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C575560Mb1.LIZ(view.getContext(), str2);
                        }
                    });
                    c20849216bX.LIZ(view.getContext().getString(R.string.__res_0x7f113e62), fValueOf.floatValue(), fValueOf2.floatValue(), new Runnable() { // from class: X.0xqM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Options.copyToClipboard(view.getContext(), str2, "bpea-im_text_message_linkified_phone_number_copy");
                        }
                    });
                    Context context = c20849216bX.LIZIZ;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogContext");
                        context = null;
                    }
                    ImBottomPhoneClickDialog imBottomPhoneClickDialog = new ImBottomPhoneClickDialog(context, R.style.__res_0x7f1208a4);
                    Window window = imBottomPhoneClickDialog.getWindow();
                    if (window != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.width = -1;
                        attributes.height = -2;
                        attributes.gravity = 80;
                        window.setAttributes(attributes);
                    }
                    Context context2 = c20849216bX.LIZIZ;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogContext");
                        context2 = null;
                    }
                    View viewInflate = LayoutInflater.from(context2).inflate(c20849216bX.LJFF, (ViewGroup) null);
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    c20849216bX.LJ = viewInflate;
                    imBottomPhoneClickDialog.setContentView(viewInflate);
                    View view2 = c20849216bX.LJ;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogLayoutView");
                        view2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._15g_res_0x7f0ab6b3);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogTitle");
                        textView = null;
                    }
                    textView.setText(c20849216bX.LJI);
                    View view3 = c20849216bX.LJ;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogLayoutView");
                        view3 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._15b_res_0x7f0ab6ae);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    c20849216bX.LIZLLL = textView2;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogCancel");
                        textView2 = null;
                    }
                    textView2.setText(c20849216bX.LJII);
                    TextView textView3 = c20849216bX.LIZLLL;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dialogCancel");
                        textView3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(imBottomPhoneClickDialog, 2689));
                    ArrayList<C20849316bY> arrayList = c20849216bX.LJIIIIZZ;
                    if (arrayList != null && arrayList.size() > 0) {
                        View view4 = c20849216bX.LJ;
                        if (view4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogLayoutView");
                            view4 = null;
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ohl);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        c20849216bX.LIZJ = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        int size = c20849216bX.LJIIIIZZ.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            C20849316bY c20849316bY = c20849216bX.LJIIIIZZ.get(i2);
                            Intrinsics.checkNotNullExpressionValue(c20849316bY, "get(...)");
                            C20849316bY c20849316bY2 = c20849316bY;
                            Context context3 = c20849216bX.LIZIZ;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContext");
                                context3 = null;
                            }
                            TextView textView4 = new TextView(context3);
                            textView4.setText(c20849316bY2.LIZ);
                            textView4.setTextSize(c20849216bX.LIZ, c20849316bY2.LIZIZ);
                            Context context4 = c20849216bX.LIZIZ;
                            if (context4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContext");
                                context4 = null;
                            }
                            textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context4.getResources(), c20849316bY2.LIZLLL));
                            textView4.setGravity(c20849316bY2.LJ);
                            textView4.setBackgroundResource(c20849316bY2.LJFF);
                            Context context5 = c20849216bX.LIZIZ;
                            if (context5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContext");
                                context5 = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, new LinearLayout.LayoutParams(-1, (int) C0IED.LIZ(context5, c20849316bY2.LIZJ)));
                            LinearLayout linearLayout = c20849216bX.LIZJ;
                            if (linearLayout == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogLayoutContent");
                                linearLayout = null;
                            }
                            linearLayout.addView(textView4);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS16S0200000_2(c20849316bY2, imBottomPhoneClickDialog, 699));
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imBottomPhoneClickDialog);
                    boolean z = this.i;
                    String str3 = this.j;
                    Message message = this.k;
                    Map map = this.l;
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put("contact_info_type", "phone");
                    C20848916bU.LJI(z, str3, message, map);
                    return;
                }
                return;
            }
            String strLJII = C20848916bU.LJII(this.d, C20848916bU.LIZLLL);
            Context context6 = view.getContext();
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(strLJII));
            if (context6 != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context6, intent);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.int103", "trstac", "java/lang/Exception", ProfileManager.VERSION);
                    UIUtils.displayToast(context6, R.string.__res_0x7f114b85);
                }
            }
            boolean z2 = this.i;
            String str4 = this.j;
            Message message2 = this.k;
            Map map2 = this.l;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put("contact_info_type", "email");
            C20848916bU.LJI(z2, str4, message2, map2);
            return;
        }
        C20848916bU.LJIIJJI(view.getContext(), this.d, this.i, this.j, this.k, view, this.l, null);
    }

    public C20849116bW(int i, boolean z, String str, String str2, boolean z2, boolean z3, int i2, long j) {
        this.d = str;
        this.a = i;
        this.b = z;
        this.c = i2;
        this.f = z2;
        this.g = str2;
        this.h = j;
        this.i = z3;
    }
}
