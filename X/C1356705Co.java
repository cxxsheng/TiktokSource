package X;

import Y.ACListenerS1S0201000_2;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.commonui.view.dialog.SSDialog;
import com.ixigua.utility.XGUIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1356705Co {
    public static void LIZ(SSDialog sSDialog, TextView textView, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, int i) {
        if (!TextUtils.isEmpty(charSequence)) {
            textView.setText(charSequence);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS1S0201000_2(i, sSDialog, onClickListener, 55));
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0WD6] */
    public static void LIZIZ(final TextView textView, CharSequence charSequence, String str, final String str2, final boolean z) {
        int iIndexOf$default;
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequence);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || (iIndexOf$default = StringsKt__StringsKt.indexOf$default(charSequence, str, 0, false, 6, (Object) null)) == -1) {
            return;
        }
        final ?? r4 = new View.OnClickListener() { // from class: X.0WD6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0WD6.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0WD6 c0wd6, View view) {
                String simpleName;
                if (XGUIUtils.safeCastActivity(textView.getContext()) != null) {
                    if (z) {
                        InterfaceC838690WoS interfaceC838690WoSLIZ = C1345780l13.LIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sslocal://webview?url=");
                        sb.append(Uri.encode(str2));
                        StringBuilderCache.release(sb);
                        interfaceC838690WoSLIZ.LIZ();
                    } else {
                        InterfaceC838690WoS interfaceC838690WoSLIZ2 = C1345780l13.LIZ();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sslocal://webview?url=");
                        sb2.append(str2);
                        StringBuilderCache.release(sb2);
                        interfaceC838690WoSLIZ2.LIZ();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",2,");
                        sb3.append(c0wd6.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb3));
                    }
                } catch (Exception unused) {
                }
            }
        };
        SpannableString spannableString = new SpannableString(charSequence);
        final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f06250c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, r4) { // from class: X.05Cp
            public final int a;
            public final View.OnClickListener b;

            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                View.OnClickListener onClickListener = this.b;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                textPaint.setColor(this.a);
            }

            {
                this.a = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                this.b = r4;
            }
        }, iIndexOf$default, str.length() + iIndexOf$default, 33);
        textView.setText(spannableString);
        textView.setHighlightColor(0);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }
}
