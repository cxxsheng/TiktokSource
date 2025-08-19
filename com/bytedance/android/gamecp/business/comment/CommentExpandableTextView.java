package com.bytedance.android.gamecp.business.comment;

import X.C05DN;
import X.C0XNL;
import X.C826900WPd;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.ui.ExpandableTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class CommentExpandableTextView extends ExpandableTextView {
    public boolean k;
    public Map<Integer, Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public int f5375m;
    public Function0<Unit> n;

    public final void setHighLightArray(Map<Integer, Integer> map) {
        this.l = map;
    }

    public final void setHighlightTextColor(int i) {
        setHighlightColor(i);
        this.f5375m = i;
    }

    public final void setTextExpandedClickListenerListener(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.n = action;
    }

    @Override // com.bytedance.android.gamecp.common.ui.ExpandableTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentExpandableTextView", "com_bytedance_android_gamecp_business_comment_CommentExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentExpandableTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0404dd, R.attr.__res_0x7f0405dc, R.attr.__res_0x7f0408d9, R.attr.__res_0x7f040927, R.attr.__res_0x7f04097c, R.attr.__res_0x7f040ed1, R.attr.__res_0x7f040ed2, R.attr.__res_0x7f040f4a});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.k = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        this.f5375m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
    }

    @Override // com.bytedance.android.gamecp.common.ui.ExpandableTextView
    public final void LJIL(String allText, boolean z) {
        Intrinsics.checkNotNullParameter(allText, "allText");
        SpannableString spannableString = new SpannableString(allText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.05DM
            @Override // android.text.style.ClickableSpan
            public final void onClick(View p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Function0<Unit> function0 = this.a.n;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(this.a.getCurrentTextColor());
                ds.setUnderlineText(false);
            }
        }, 0, allText.length(), 17);
        if (this.l != null && (!r0.isEmpty())) {
            LJJIFFI(spannableString, this.l);
        }
        setText(spannableString);
    }

    public final void LJJIFFI(SpannableString spannableString, Map map) {
        int iIntValue;
        if (map == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            Integer num = (Integer) entry.getKey();
            int length = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num2 = (Integer) entry.getValue();
            if (num2 != null) {
                length = num2.intValue();
            }
            if (iIntValue <= spannableString.length()) {
                if (length > spannableString.length()) {
                    length = spannableString.length();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(this.f5375m), iIntValue, length, 33);
                if (length == spannableString.length()) {
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.common.ui.ExpandableTextView
    public final void LJIJJLI(String workingText, boolean z, boolean z2) {
        int iLIZJ;
        SpannableString workingTextSpannableString;
        Intrinsics.checkNotNullParameter(workingText, "workingText");
        if (z) {
            LJJI(workingText, z2);
            if (!this.k && (workingTextSpannableString = getWorkingTextSpannableString()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(workingTextSpannableString, new C05DN(getCurrentTextColor(), new ALambdaS833S0100000_2(this, 9)), 0, workingText.length(), 33);
            }
            SpannableString workingTextSpannableString2 = getWorkingTextSpannableString();
            if (workingTextSpannableString2 != null) {
                if (this.l != null && (!r0.isEmpty())) {
                    LJJIFFI(workingTextSpannableString2, this.l);
                    setWorkingTextSpannableString(workingTextSpannableString2);
                }
                append(getWorkingTextSpannableString());
            }
            String unfoldText = getUnfoldText();
            if (!StringsKt__StringsKt.isBlank(getUnfoldTextColor())) {
                iLIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(getUnfoldTextColor());
            } else {
                iLIZJ = C826900WPd.LIZJ(R.color.__res_0x7f060d22);
            }
            C05DN c05dn = new C05DN(iLIZJ, new ALambdaS833S0100000_2(this, 10));
            setClosedSpannableString(new SpannableString(unfoldText));
            SpannableString closedSpannableString = getClosedSpannableString();
            if (closedSpannableString != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(closedSpannableString, c05dn, 0, unfoldText.length(), 33);
                append(closedSpannableString);
            }
            setMovementMethod(LinkMovementMethod.getInstance());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this, new View.OnLongClickListener() { // from class: X.050R
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C050R.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C050R c050r, View view) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c050r.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.CommentExpandableTextView$setCloseTextReal$4", "com_bytedance_android_gamecp_business_comment_CommentExpandableTextView$setCloseTextReal$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c050r.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            return;
        }
        SpannableString workingTextSpannableString3 = getWorkingTextSpannableString();
        if (workingTextSpannableString3 == null) {
            return;
        }
        if (this.l != null && (!r0.isEmpty())) {
            LJJIFFI(workingTextSpannableString3, this.l);
            setWorkingTextSpannableString(workingTextSpannableString3);
        }
        append(getWorkingTextSpannableString());
    }
}
