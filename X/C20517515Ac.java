package X;

import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.richtext.SpanUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.banner.StrangerBaseBarViewStub;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.15Ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20517515Ac extends StrangerBaseBarViewStub {
    public final InterfaceC205068155z c;
    public final C1233080i5H d;
    public final String e;
    public final String f;
    public DuxTips g;
    public int h;
    public final C20517415Ab i;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1b52;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r4 = this;
            r0 = 0
            java.lang.CharSequence r0 = r4.LIZJ(r0)
            r1 = 0
            r3 = 1
            if (r0 == 0) goto L1b
            int r0 = r0.length()
            if (r0 == 0) goto L1b
            r0 = 0
        L10:
            r2 = -1
            if (r0 == 0) goto L1d
            r0 = 8
            r4.setVisibility(r0, r3)
            r4.h = r2
            return
        L1b:
            r0 = 1
            goto L10
        L1d:
            r4.setVisibility(r1, r3)
            com.bytedance.dux.tips.DuxTips r1 = r4.g
            if (r1 == 0) goto L2d
            X.15Ab r0 = r4.i
            java.lang.CharSequence r0 = r4.LIZJ(r0)
            r1.setTipsText(r0)
        L2d:
            X.0i5H r0 = r4.d
            if (r0 == 0) goto L46
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L46
            int r1 = r4.h
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L46
            int r0 = r0.intValue()
            if (r1 != r0) goto L46
            return
        L46:
            X.0i5H r0 = r4.d
            if (r0 == 0) goto L5a
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L5a
            int r2 = r0.intValue()
        L5a:
            r4.h = r2
            X.0i5H r0 = r4.d
            if (r0 == 0) goto Lad
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.a
            if (r0 == 0) goto Lad
            java.lang.Object r2 = r0.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto Lad
            int r0 = r2.intValue()
            if (r0 != 0) goto L90
            java.lang.String r1 = "total"
        L74:
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "status"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "stranger_message"
            r2.LJJIFFI(r1, r0)
            java.lang.String r1 = "message_privacy_bar_show"
            java.util.Map r0 = r2.builder()
            X.C1866710yZG.LJFF(r1, r0)
            return
        L90:
            int r0 = r2.intValue()
            if (r0 != r3) goto L99
            java.lang.String r1 = "following"
            goto L74
        L99:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto La3
            java.lang.String r1 = "friends"
            goto L74
        La3:
            int r1 = r2.intValue()
            r0 = 4
            if (r1 != r0) goto Lad
            java.lang.String r1 = "mate"
            goto L74
        Lad:
            java.lang.String r1 = "nobody"
            goto L74
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20517515Ac.LIZLLL():void");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        TextView tipsTv;
        TextView tipsTv2;
        TextView tipsTv3;
        TextView tipsTv4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        DuxTips duxTips = (DuxTips) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.gov);
        this.g = duxTips;
        if (duxTips != null) {
            duxTips.setTipsText(LIZJ(this.i));
            DuxTips duxTips2 = this.g;
            if (duxTips2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxTips2, R.id.dos)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
            }
            DuxTips duxTips3 = this.g;
            if (duxTips3 != null && (tipsTv4 = duxTips3.getTipsTv()) != null) {
                tipsTv4.setClickable(true);
            }
            DuxTips duxTips4 = this.g;
            if (duxTips4 != null && (tipsTv3 = duxTips4.getTipsTv()) != null) {
                tipsTv3.setHighlightColor(0);
            }
            DuxTips duxTips5 = this.g;
            if (duxTips5 != null && (tipsTv2 = duxTips5.getTipsTv()) != null) {
                tipsTv2.setMovementMethod(new LinkMovementMethod() { // from class: X.0hVV
                    public static final int LIZIZ = ViewConfiguration.getLongPressTimeout();
                    public static long LIZJ;

                    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
                    public final boolean onTouchEvent(TextView widget, Spannable spannable, MotionEvent event) {
                        ClickableSpan clickableSpan;
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(event, "event");
                        int action = event.getAction();
                        if (action != 0 && action != 1) {
                            return super.onTouchEvent(widget, spannable, event);
                        }
                        int x = (int) event.getX();
                        int y = (int) event.getY();
                        int totalPaddingLeft = x - widget.getTotalPaddingLeft();
                        int totalPaddingTop = y - widget.getTotalPaddingTop();
                        int scrollX = totalPaddingLeft + widget.getScrollX();
                        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = totalPaddingTop + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(widget);
                        Layout layout = widget.getLayout();
                        if (layout != null) {
                            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY), scrollX) + 1;
                            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                            Intrinsics.checkNotNull(clickableSpanArr);
                            if (clickableSpanArr.length != 0 && (clickableSpan = clickableSpanArr[0]) != null) {
                                if (action != 0) {
                                    if (LIZJ > 0 && SystemClock.elapsedRealtime() - LIZJ >= LIZIZ) {
                                        LIZJ = 0L;
                                        return true;
                                    }
                                    clickableSpan.onClick(widget);
                                    return true;
                                }
                                Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(clickableSpan));
                                LIZJ = SystemClock.elapsedRealtime();
                                return true;
                            }
                        }
                        Selection.removeSelection(spannable);
                        return false;
                    }
                });
            }
            DuxTips duxTips6 = this.g;
            if (duxTips6 != null && (tipsTv = duxTips6.getTipsTv()) != null) {
                tipsTv.setTypeface(Typeface.create("PingFangSC-Medium", 1));
            }
        }
    }

    public final CharSequence LIZJ(ClickableSpan clickableSpan) {
        Integer value;
        String str;
        Context contextLIZJ;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cur set value = ");
        C1233080i5H c1233080i5H = this.d;
        Integer value2 = null;
        if (c1233080i5H != null && (mutableLiveData2 = c1233080i5H.a) != null) {
            value = mutableLiveData2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1233080i5H c1233080i5H2 = this.d;
        if (c1233080i5H2 != null && (mutableLiveData = c1233080i5H2.a) != null) {
            value2 = mutableLiveData.getValue();
        }
        if (value2 != null && value2.intValue() == 0) {
            str = "当前陌生人可给你发消息";
        } else if (value2 != null && value2.intValue() == 1) {
            str = "当前仅你关注的人可给你发消息";
        } else if (value2 != null && value2.intValue() == 2) {
            str = "当前仅互关的人可给你发消息";
        } else if (value2 == null || value2.intValue() != 4) {
            str = "";
        } else {
            str = "当前仅朋友可给你发消息";
        }
        try {
            SpanUtils spanUtils = new SpanUtils();
            spanUtils.append(str);
            int iLIZIZ = UExKt.LIZIZ(4);
            spanUtils.LIZ();
            spanUtils.LJJI = 2;
            spanUtils.LJIJJ = iLIZIZ;
            spanUtils.LJIJJLI = 0;
            spanUtils.append("修改");
            SpannableStringBuilder spannableStringBuilderCreate = spanUtils.create();
            Intrinsics.checkNotNull(spannableStringBuilderCreate);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableStringBuilderCreate, "修改", 0, false, 6, (Object) null);
            int i = iIndexOf$default + 2;
            if (iIndexOf$default > 0) {
                if (clickableSpan != null) {
                    spannableStringBuilderCreate.setSpan(clickableSpan, iIndexOf$default, i, 33);
                }
                DuxTips duxTips = this.g;
                if (duxTips == null || (contextLIZJ = duxTips.getContext()) == null) {
                    contextLIZJ = C1740710vI2.LIZJ();
                }
                spannableStringBuilderCreate.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f060280)), iIndexOf$default, i, 33);
            }
            return spannableStringBuilderCreate;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.ban.mes39", "getipte", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.15Ab] */
    public C20517515Ac(ViewStub viewStub, InterfaceC205068155z interfaceC205068155z, InterfaceC205063155u interfaceC205063155u, C1233080i5H c1233080i5H) {
        super(viewStub, interfaceC205063155u);
        this.c = interfaceC205068155z;
        this.d = c1233080i5H;
        this.e = "stranger_message";
        this.f = "stranger_message_bar";
        this.h = -1;
        this.i = new ClickableSpan() { // from class: X.15Ab
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                IMLog iMLog = IMLog.LIZ;
                C20517515Ac c20517515Ac = this.a;
                InterfaceC205068155z interfaceC205068155z2 = c20517515Ac.c;
                if (interfaceC205068155z2 != null) {
                    interfaceC205068155z2.E3(c20517515Ac.e, c20517515Ac.f);
                }
            }
        };
    }
}
