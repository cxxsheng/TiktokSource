package X;

import Y.ACListenerS8S1300000_30;
import android.graphics.Rect;
import android.text.Editable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0niY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449630niY extends ClickableSpan {
    public final C2570009vT a;
    public final BackgroundColorSpan b;
    public String c;
    public String d;
    public final /* synthetic */ TextCorrectionEditText e;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(ds, "ds");
        try {
            Method method = TextPaint.class.getMethod("setUnderlineText", Integer.TYPE, Float.TYPE);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, ds, new Object[]{Integer.valueOf(C1621630sBy.LJ(R.color.__res_0x7f0622cd)), Float.valueOf(4.0f)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.tex55", "udrasta1", "java/lang/Exception", ProfileManager.VERSION);
            ds.setUnderlineText(true);
        }
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        int i;
        C1438100nPx c1438100nPx;
        C1438100nPx c1438100nPx2;
        Intrinsics.checkNotNullParameter(widget, "widget");
        final Editable text = this.e.getText();
        if (text != null) {
            TextCorrectionEditText textCorrectionEditText = this.e;
            C1438100nPx c1438100nPx3 = textCorrectionEditText.a;
            if (c1438100nPx3 != null && c1438100nPx3.LJII() && (c1438100nPx2 = textCorrectionEditText.a) != null) {
                c1438100nPx2.LIZLLL();
            }
            int spanStart = text.getSpanStart(this);
            String string = text.subSequence(spanStart, text.getSpanEnd(this)).toString();
            if (Intrinsics.areEqual(string, this.a.b)) {
                text.setSpan(this.b, spanStart, string.length() + spanStart, 33);
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(textCorrectionEditText.getContext());
                if (textCorrectionEditText.getPopDown()) {
                    i = R.layout.__res_0x7f0d419c;
                } else {
                    i = R.layout.__res_0x7f0d419d;
                }
                View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.crv);
                List<String> list = this.a.c;
                Intrinsics.checkNotNull(list);
                textView.setText(list.get(0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.crv), new ACListenerS8S1300000_30(text, this, textCorrectionEditText, string, 0));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.crd), new ACListenerS8S1300000_30(text, this, textCorrectionEditText, string, 1));
                C1438100nPx c1438100nPx4 = new C1438100nPx(textCorrectionEditText.getContext());
                c1438100nPx4.d = viewInflate;
                c1438100nPx4.e = 0;
                c1438100nPx4.l = true;
                c1438100nPx4.k = new PopupWindow.OnDismissListener() { // from class: X.0niZ
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        text.removeSpan(this.b);
                    }
                };
                textCorrectionEditText.a = c1438100nPx4;
                if (textCorrectionEditText.getAdjustSize() && (c1438100nPx = textCorrectionEditText.a) != null) {
                    c1438100nPx.u = 16;
                }
                C1438100nPx c1438100nPx5 = textCorrectionEditText.a;
                if (c1438100nPx5 != null) {
                    c1438100nPx5.LIZ();
                }
                C1438100nPx c1438100nPx6 = textCorrectionEditText.a;
                if (c1438100nPx6 != null) {
                    int spanStart2 = text.getSpanStart(this);
                    int spanEnd = text.getSpanEnd(this);
                    Editable text2 = this.e.getText();
                    if (text2 != null) {
                        TextCorrectionEditText textCorrectionEditText2 = this.e;
                        if (c1438100nPx6.LJ() != null && spanStart2 <= text2.length() && spanEnd <= text2.length()) {
                            Rect rect = new Rect();
                            Layout layout = textCorrectionEditText2.getLayout();
                            layout.getLineBounds(layout.getLineForOffset(spanStart2), rect);
                            int i2 = rect.top;
                            int measuredHeight = rect.bottom;
                            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart2);
                            textCorrectionEditText2.getPaint().getTextBounds(text2.toString(), spanStart2, spanEnd, new Rect());
                            c1438100nPx6.LJ().measure(0, 0);
                            int measuredWidth = (int) ((primaryHorizontal - (c1438100nPx6.LJ().getMeasuredWidth() / 2)) + (r5.width() / 2));
                            if (!textCorrectionEditText2.getPopDown()) {
                                measuredHeight = i2 - c1438100nPx6.LJ().getMeasuredHeight();
                            }
                            c1438100nPx6.LJIIIIZZ(textCorrectionEditText2, 3, 3, measuredWidth, measuredHeight);
                        }
                    }
                    List<String> list2 = this.a.c;
                    Intrinsics.checkNotNull(list2);
                    textCorrectionEditText.LIZIZ("show", string, list2.get(0));
                }
            }
        }
    }

    public C1449630niY(TextCorrectionEditText textCorrectionEditText, C2570009vT res) {
        Intrinsics.checkNotNullParameter(res, "res");
        this.e = textCorrectionEditText;
        this.a = res;
        this.b = new BackgroundColorSpan(C1621630sBy.LJ(R.color.__res_0x7f061e8e));
    }
}
