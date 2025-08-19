package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.span.HookCommentSpan;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.mention.ExpandableMentionTextView;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1EqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298021EqT extends C1217440hg3 {
    public boolean c;
    public int d;
    public float e;
    public int f;
    public int g;

    public void setOnSpanClickListener(C0WOF c0wof) {
    }

    public int getSpanColor() {
        return this.f;
    }

    public float getSpanSize() {
        return this.e;
    }

    public int getSpanStyle() {
        return this.d;
    }

    public void setShowUnderline(boolean z) {
        this.c = z;
    }

    public void setSpanColor(int i) {
        this.g = i;
    }

    public void setSpanSize(float f) {
        this.e = f;
    }

    public void setSpanStyle(int i) {
        this.d = i;
    }

    public void setMaxSize(int i) {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
    }

    @Override // X.C1217440hg3, com.ss.android.ugc.tools.view.style.StyleTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.men23", "com_ss_android_ugc_aweme_tools_draftui_draftbox_widget_mention_MentionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C2298021EqT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.d = 0;
        this.e = getTextSize();
        this.f = getCurrentTextColor();
        setHighlightColor(0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        try {
            super.onMeasure(i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.w.men2.men23", "omea", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, e);
        }
    }

    public final void LJIL(List list, C426740GhZ c426740GhZ) {
        int start;
        int end;
        Bitmap bitmapDecodeResource;
        if (list != null && !list.isEmpty()) {
            SpannableString spannableString = new SpannableString(getText());
            if (TextUtils.isEmpty(spannableString.toString())) {
                return;
            }
            int length = spannableString.length();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
                if (textExtraStruct.getStart() <= textExtraStruct.getEnd() && textExtraStruct.getStart() <= length && textExtraStruct.getEnd() >= 0) {
                    if (textExtraStruct.getStart() < 0) {
                        start = 0;
                    } else {
                        start = textExtraStruct.getStart();
                    }
                    if (textExtraStruct.getEnd() > length) {
                        end = length;
                    } else {
                        end = textExtraStruct.getEnd();
                    }
                    if (end > start) {
                        if (textExtraStruct.getType() == 65281) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, textExtraStruct.getCustomSpan(), start, end, 33);
                        } else if (textExtraStruct.getType() != 4) {
                            if (textExtraStruct.getType() == 65282) {
                                final int color = textExtraStruct.getColor();
                                final ExpandableMentionTextView expandableMentionTextView = (ExpandableMentionTextView) this;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC2298051EqW(expandableMentionTextView, textExtraStruct, color) { // from class: X.1EqV
                                    public final int c;
                                    public final boolean d;
                                    public final /* synthetic */ C2298021EqT e;

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View view) {
                                        C13384055n.LIZ(view);
                                    }

                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint textPaint) {
                                        int iArgb = this.c;
                                        if (iArgb == 0) {
                                            iArgb = textPaint.linkColor;
                                        }
                                        if (this.a) {
                                            this.e.getClass();
                                            iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                        }
                                        textPaint.setColor(iArgb);
                                        textPaint.setUnderlineText(this.e.c);
                                        textPaint.setFakeBoldText(this.d);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(expandableMentionTextView);
                                        this.e = expandableMentionTextView;
                                        this.c = color;
                                        this.d = textExtraStruct.isBoldText();
                                    }
                                }, start, end, 33);
                            } else if (textExtraStruct.getType() == 5) {
                                final int color2 = textExtraStruct.getColor();
                                final ExpandableMentionTextView expandableMentionTextView2 = (ExpandableMentionTextView) this;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC2298051EqW(expandableMentionTextView2, textExtraStruct, color2) { // from class: X.1EqV
                                    public final int c;
                                    public final boolean d;
                                    public final /* synthetic */ C2298021EqT e;

                                    @Override // android.text.style.ClickableSpan
                                    public final void onClick(View view) {
                                        C13384055n.LIZ(view);
                                    }

                                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                    public final void updateDrawState(TextPaint textPaint) {
                                        int iArgb = this.c;
                                        if (iArgb == 0) {
                                            iArgb = textPaint.linkColor;
                                        }
                                        if (this.a) {
                                            this.e.getClass();
                                            iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                        }
                                        textPaint.setColor(iArgb);
                                        textPaint.setUnderlineText(this.e.c);
                                        textPaint.setFakeBoldText(this.d);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(expandableMentionTextView2);
                                        this.e = expandableMentionTextView2;
                                        this.c = color2;
                                        this.d = textExtraStruct.isBoldText();
                                    }
                                }, start, end, 33);
                            } else if (textExtraStruct.getType() == 65285) {
                                Object customSpan = textExtraStruct.getCustomSpan();
                                int i = start + 1;
                                if (i > end) {
                                    i = end;
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, customSpan, start, i, 33);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(this.d), start, end, 33);
                                if (customSpan instanceof InterfaceC2298061EqX) {
                                    final int i2 = this.f;
                                    final InterfaceC2298061EqX interfaceC2298061EqX = (InterfaceC2298061EqX) customSpan;
                                    final ExpandableMentionTextView expandableMentionTextView3 = (ExpandableMentionTextView) this;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC2298051EqW(expandableMentionTextView3, textExtraStruct, i2, interfaceC2298061EqX) { // from class: X.1EqU
                                        public final int c;
                                        public final InterfaceC2298061EqX d;
                                        public final /* synthetic */ C2298021EqT e;

                                        @Override // android.text.style.ClickableSpan
                                        public final void onClick(View view) {
                                            C13384055n.LIZ(view);
                                        }

                                        @Override // X.AbstractC2298051EqW
                                        public final void LIZ(boolean z) {
                                            InterfaceC2298061EqX interfaceC2298061EqX2 = this.d;
                                            if (interfaceC2298061EqX2 != null) {
                                                interfaceC2298061EqX2.LIZ();
                                            }
                                            super.LIZ(z);
                                        }

                                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                        public final void updateDrawState(TextPaint textPaint) {
                                            int iArgb = this.e.g;
                                            if (iArgb == 0 && (iArgb = this.c) == 0) {
                                                iArgb = textPaint.linkColor;
                                            }
                                            if (this.a) {
                                                iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                            }
                                            textPaint.setColor(iArgb);
                                            textPaint.setUnderlineText(this.e.c);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(expandableMentionTextView3);
                                            this.e = expandableMentionTextView3;
                                            this.c = i2;
                                            if (expandableMentionTextView3.g != 0) {
                                                expandableMentionTextView3.getPaint().setColor(expandableMentionTextView3.g);
                                            } else {
                                                expandableMentionTextView3.getPaint().setColor(i2 == 0 ? expandableMentionTextView3.getPaint().linkColor : i2);
                                            }
                                            this.d = interfaceC2298061EqX;
                                        }
                                    }, start, end, 33);
                                }
                            } else {
                                if (textExtraStruct.getType() == 2) {
                                    this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary);
                                } else if (textExtraStruct.getType() != 0 && textExtraStruct.getType() != 1) {
                                    if (textExtraStruct.getType() == 3) {
                                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary);
                                    }
                                } else {
                                    this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601f2);
                                }
                                if (textExtraStruct.getType() == 0 && (textExtraStruct.getSubtype() == 2 || textExtraStruct.getSubtype() == 5)) {
                                    C763390TqI c763390TqI = new C763390TqI();
                                    c763390TqI.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0600fd);
                                    c763390TqI.LIZIZ = 15.0f;
                                    c763390TqI.LIZJ = 15.0f;
                                    c763390TqI.LIZLLL = 20.0f;
                                    c763390TqI.LJ = 16.0f;
                                    c763390TqI.LJFF = 1.0f;
                                    HookCommentSpan hookCommentSpan = new HookCommentSpan(getContext(), this, c763390TqI);
                                    if (textExtraStruct.getSubtype() == 2) {
                                        bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0806b8);
                                    } else {
                                        bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f0806b9);
                                    }
                                    hookCommentSpan.n = bitmapDecodeResource;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, hookCommentSpan, start, end, 33);
                                } else {
                                    final int i3 = this.f;
                                    final InterfaceC2298061EqX interfaceC2298061EqX2 = null;
                                    final ExpandableMentionTextView expandableMentionTextView4 = (ExpandableMentionTextView) this;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbstractC2298051EqW(expandableMentionTextView4, textExtraStruct, i3, interfaceC2298061EqX2) { // from class: X.1EqU
                                        public final int c;
                                        public final InterfaceC2298061EqX d;
                                        public final /* synthetic */ C2298021EqT e;

                                        @Override // android.text.style.ClickableSpan
                                        public final void onClick(View view) {
                                            C13384055n.LIZ(view);
                                        }

                                        @Override // X.AbstractC2298051EqW
                                        public final void LIZ(boolean z) {
                                            InterfaceC2298061EqX interfaceC2298061EqX22 = this.d;
                                            if (interfaceC2298061EqX22 != null) {
                                                interfaceC2298061EqX22.LIZ();
                                            }
                                            super.LIZ(z);
                                        }

                                        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                        public final void updateDrawState(TextPaint textPaint) {
                                            int iArgb = this.e.g;
                                            if (iArgb == 0 && (iArgb = this.c) == 0) {
                                                iArgb = textPaint.linkColor;
                                            }
                                            if (this.a) {
                                                iArgb = Color.argb(Math.round(Color.alpha(iArgb) * 0.75f), Color.red(iArgb), Color.green(iArgb), Color.blue(iArgb));
                                            }
                                            textPaint.setColor(iArgb);
                                            textPaint.setUnderlineText(this.e.c);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(expandableMentionTextView4);
                                            this.e = expandableMentionTextView4;
                                            this.c = i3;
                                            if (expandableMentionTextView4.g != 0) {
                                                expandableMentionTextView4.getPaint().setColor(expandableMentionTextView4.g);
                                            } else {
                                                expandableMentionTextView4.getPaint().setColor(i3 == 0 ? expandableMentionTextView4.getPaint().linkColor : i3);
                                            }
                                            this.d = interfaceC2298061EqX2;
                                        }
                                    }, start, end, 33);
                                    if (textExtraStruct.getType() == 3) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), start, end, 33);
                                    } else {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(this.d), start, end, 33);
                                    }
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan((int) this.e), start, end, 33);
                                }
                            }
                        }
                    }
                }
            }
            setText(spannableString);
        }
    }
}
