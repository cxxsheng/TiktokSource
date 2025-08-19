package com.bytedance.android.gamecp.common.ui;

import X.C05DN;
import X.C0XNL;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.LiveConfigSettingKeys;
import com.bytedance.android.gamecp.common.ui.ExpandableTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ExpandableTextView extends AppCompatTextView {
    public static final /* synthetic */ int j = 0;
    public String a;
    public String b;
    public String c;
    public int d;
    public boolean e;
    public SpannableString f;
    public SpannableString g;
    public final ACListenerS40S0100000_2 h;
    public Function0<Unit> i;

    public final void setNeedFoldedAfterUnFolded(boolean z) {
    }

    public final boolean getAppendShowAll() {
        return this.e;
    }

    public final Function0<Unit> getClickExpandListener() {
        return this.i;
    }

    public final SpannableString getClosedSpannableString() {
        return this.f;
    }

    public final String getOriginText() {
        return this.a;
    }

    public final String getUnfoldText() {
        return this.b;
    }

    public final String getUnfoldTextColor() {
        return this.c;
    }

    public final SpannableString getWorkingTextSpannableString() {
        return this.g;
    }

    public final void setAppendShowAll(boolean z) {
        this.e = z;
    }

    public final void setClickExpandListener(Function0<Unit> function0) {
        this.i = function0;
    }

    public final void setClosedSpannableString(SpannableString spannableString) {
        this.f = spannableString;
    }

    public final void setWorkingTextSpannableString(SpannableString spannableString) {
        this.g = spannableString;
    }

    public final void setOnExpandClickListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.i = action;
    }

    public final void setOriginText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public final void setUnfoldText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setUnfoldTextColor(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public final Layout LJIJJ(String str) {
        return new StaticLayout(str, getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.ExpandableTextView", "com_bytedance_android_gamecp_common_ui_ExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setExpandText(String originText) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        boolean z = false;
        this.e = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(originText);
        sb.append("  ");
        String strRelease = StringBuilderCache.release(sb);
        Layout layoutLJIJJ = LJIJJ(strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("------");
        if (LJIJJ(StringBuilderCache.release(sb2)).getLineCount() > layoutLJIJJ.getLineCount()) {
            z = true;
        }
        LJIL(strRelease, z);
        setMovementMethod(LinkMovementMethod.getInstance());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.050S
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C050S.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C050S c050s, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",3,");
                        sb3.append(c050s.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.ExpandableTextView$setExpandText$1", "com_bytedance_android_gamecp_common_ui_ExpandableTextView$setExpandText$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                c050s.getClass();
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LJIL(String allText, boolean z) {
        Intrinsics.checkNotNullParameter(allText, "allText");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(allText);
            sb.append('\n');
            setText(StringBuilderCache.release(sb));
            return;
        }
        setText(allText);
    }

    public final void LJJI(String workingText, boolean z) {
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(workingText, "workingText");
        CharacterStyle characterStyle = new CharacterStyle() { // from class: X.0XDy
            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                LinearGradient linearGradient;
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                this.LIZ.getPaint().setStyle(Paint.Style.FILL);
                this.LIZ.getClass();
                if (LiveConfigSettingKeys.LIVESDK_OPEN_PLATFORM_SHADER_REVERSE.getValue().contains(Build.DEVICE)) {
                    linearGradient = new LinearGradient(0.0f, 0.0f, 2 * textPaint.getTextSize(), 0.0f, new int[]{0, this.LIZ.getCurrentTextColor()}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR);
                } else {
                    linearGradient = new LinearGradient(0.0f, 0.0f, textPaint.getTextSize() * 2, 0.0f, new int[]{this.LIZ.getCurrentTextColor(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.MIRROR);
                }
                textPaint.setShader(linearGradient);
            }
        };
        if (z && (spannableString = this.g) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, characterStyle, workingText.length() - 2, workingText.length(), 17);
        }
    }

    public final void LJJ(final String originText, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.05DL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setOriginText(originText);
                if (!z2) {
                    ExpandableTextView expandableTextView = this.a;
                    String str = originText;
                    boolean z3 = z;
                    expandableTextView.e = false;
                    String string = new StringBuilder(str).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (expandableTextView.d != -1 && expandableTextView.LJIJJ(string).getLineCount() > expandableTextView.d) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(expandableTextView.b);
                        Layout layoutLJIJJ = expandableTextView.LJIJJ(StringBuilderCache.release(sb));
                        while (true) {
                            int lineCount = layoutLJIJJ.getLineCount();
                            int i = expandableTextView.d;
                            if (lineCount <= i) {
                                break;
                            }
                            int lineStart = layoutLJIJJ.getLineStart(i);
                            if (lineStart >= string.length()) {
                                lineStart = string.length();
                            }
                            if (lineStart == -1 || lineStart == 0 || string.length() == 0) {
                                break;
                            }
                            string = string.substring(0, lineStart - 1);
                            Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(string);
                            sb2.append(expandableTextView.b);
                            layoutLJIJJ = expandableTextView.LJIJJ(StringBuilderCache.release(sb2));
                        }
                        expandableTextView.e = true;
                    }
                    expandableTextView.setText("");
                    expandableTextView.g = new SpannableString(string);
                    expandableTextView.LJIJJLI(string, expandableTextView.e, z3);
                    return;
                }
                this.a.setExpandText(originText);
                this.a.setMaxLines(UserPublishActiveness.INVALID_VALUE);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = "";
        this.c = "";
        this.d = 1000;
        this.h = new ACListenerS40S0100000_2(this, 129);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404dd, R.attr.__res_0x7f0405dc, R.attr.__res_0x7f0408d9, R.attr.__res_0x7f040927, R.attr.__res_0x7f04097c, R.attr.__res_0x7f040ed1, R.attr.__res_0x7f040ed2, R.attr.__res_0x7f040f4a});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        if (indexCount >= 0) {
            int i2 = 0;
            while (true) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                int index2 = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index2 == 1) {
                    typedArrayObtainStyledAttributes.getString(index);
                } else if (index2 == 5) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.b = string == null ? "" : string;
                } else if (index2 == 6) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.c = string2 == null ? "" : string2;
                } else if (index2 == 4) {
                    String string3 = typedArrayObtainStyledAttributes.getString(index);
                    this.a = string3 == null ? "" : string3;
                } else if (index2 == 2) {
                    this.d = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index2 == 7) {
                    typedArrayObtainStyledAttributes.getFloat(index, 0.5f);
                }
                if (i2 == indexCount) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void LJIJJLI(String workingText, boolean z, boolean z2) {
        int iLIZJ;
        int length;
        Intrinsics.checkNotNullParameter(workingText, "workingText");
        if (z) {
            LJJI(workingText, z2);
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.05DK
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) throws Throwable {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    this.a.h.onClick(widget);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(this.a.getCurrentTextColor());
                    ds.setUnderlineText(false);
                }
            };
            SpannableString spannableString = this.g;
            if (spannableString != null) {
                if (workingText.length() - 10 >= 0) {
                    length = workingText.length() - 10;
                } else {
                    length = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, length, workingText.length(), 34);
            }
            SpannableString spannableString2 = this.g;
            if (spannableString2 != null) {
                append(spannableString2);
            }
            if (this.f == null) {
                String str = this.b;
                if (!StringsKt__StringsKt.isBlank(this.c)) {
                    iLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.c);
                } else {
                    iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060d22);
                }
                C05DN c05dn = new C05DN(iLIZJ, new ALambdaS833S0100000_2(this, 13));
                SpannableString spannableString3 = new SpannableString(str);
                this.f = spannableString3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString3, c05dn, 0, str.length(), 33);
            }
            SpannableString spannableString4 = this.f;
            if (spannableString4 != null) {
                append(spannableString4);
            }
            setMovementMethod(LinkMovementMethod.getInstance());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.050T
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C050T.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C050T c050t, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c050t.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.ExpandableTextView$setCloseTextReal$3", "com_bytedance_android_gamecp_common_ui_ExpandableTextView$setCloseTextReal$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c050t.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            return;
        }
        setText(workingText);
    }
}
