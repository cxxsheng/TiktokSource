package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.RateTagMode;
import com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTag;
import com.ss.android.ugc.aweme.poi.model.feed.RateTagBreakMode;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1383370lzg extends LinearLayout {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public RateTagMode b;

    public abstract int getMaxWidth();

    public abstract int getWidthRemaining();

    public abstract void setMaxWidth(int i);

    public abstract void setWidthRemaining(int i);

    public final String getTAG() {
        return this.a;
    }

    public final RateTagMode getTagMode() {
        return this.b;
    }

    public final void setTagMode(RateTagMode rateTagMode) {
        Intrinsics.checkNotNullParameter(rateTagMode, "<set-?>");
        this.b = rateTagMode;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.f.u.PoiUgcBaseTagView", "com_ss_android_ugc_aweme_newdetail_component_feed_ugc_PoiUgcBaseTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<RateCommonTag> LIZIZ(List<RateTag> list) {
        ArrayList arrayList = null;
        if (this.b == RateTagMode.TAG_MODE_PIC) {
            if (list != null) {
                arrayList = new ArrayList();
                for (RateTag rateTag : list) {
                    RateCommonTag picMode = rateTag.getPicMode();
                    if (picMode != null) {
                        picMode.setCellModeSplitType(rateTag.getCellModeSplitType());
                        picMode.setPicModeSplitType(rateTag.getPicModeSplitType());
                        arrayList.add(picMode);
                    }
                }
            }
        } else if (list != null) {
            arrayList = new ArrayList();
            for (RateTag rateTag2 : list) {
                RateCommonTag cellMode = rateTag2.getCellMode();
                if (cellMode != null) {
                    cellMode.setCellModeSplitType(rateTag2.getCellModeSplitType());
                    cellMode.setPicModeSplitType(rateTag2.getPicModeSplitType());
                    arrayList.add(cellMode);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC1383370lzg(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1383370lzg(Context context, AttributeSet attributeSet, int i) {
        RateTagMode rateTagMode;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = AbstractC1383370lzg.class.getSimpleName();
        setOrientation(0);
        setGravity(16);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0409fa});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.getInt(0, 0) == 1) {
            rateTagMode = RateTagMode.TAG_MODE_PIC;
        } else {
            rateTagMode = RateTagMode.TAG_MODE_CELL;
        }
        this.b = rateTagMode;
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.poi.model.feed.RateCommonTag> r18, java.util.Map<java.lang.String, java.lang.String> r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1383370lzg.LIZ(java.util.List, java.util.Map, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(DuxTextView view, String content, int i, Integer num) {
        int marginStart;
        int marginEnd;
        String strRelease;
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(content, "content");
        if (content.length() == 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int widthRemaining = (getWidthRemaining() - view.getPaddingStart()) - view.getPaddingRight();
        boolean z = layoutParams instanceof ViewGroup.MarginLayoutParams;
        if (z) {
            marginStart = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        } else {
            marginStart = 0;
        }
        int i2 = widthRemaining - marginStart;
        if (z) {
            marginEnd = ((ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        } else {
            marginEnd = 0;
        }
        int i3 = i2 - marginEnd;
        TextPaint paint = view.getPaint();
        float fMeasureText = paint.measureText(content);
        if (i3 > 0) {
            float f = i3;
            if (fMeasureText > f) {
                int length = content.length();
                int iMin = Math.min(Math.max((int) ((f - paint.measureText("…")) / paint.getTextSize()), 0), length);
                if (i == RateTagBreakMode.BREAK_MODE_START.getMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 8230);
                    String strSubstring = content.substring(length - iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    strRelease = StringBuilderCache.release(sb);
                    float fMeasureText2 = paint.measureText(strRelease);
                    while (fMeasureText2 < f && (iMin = iMin + 1) < length) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((char) 8230);
                        String strSubstring2 = content.substring(length - iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        sb2.append(strSubstring2);
                        strRelease = StringBuilderCache.release(sb2);
                        fMeasureText2 = paint.measureText(strRelease);
                    }
                    while (fMeasureText2 > f && iMin - 1 > 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append((char) 8230);
                        String strSubstring3 = content.substring(length - iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        sb3.append(strSubstring3);
                        strRelease = StringBuilderCache.release(sb3);
                        fMeasureText2 = paint.measureText(strRelease);
                    }
                } else if (i == RateTagBreakMode.BREAK_MODE_MIDDLE.getMode()) {
                    int i4 = iMin / 2;
                    int i5 = iMin - i4;
                    StringBuilder sb4 = StringBuilderCache.get();
                    String strSubstring4 = content.substring(0, i4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    sb4.append(strSubstring4);
                    sb4.append((char) 8230);
                    String strSubstring5 = content.substring(length - i5);
                    Intrinsics.checkNotNullExpressionValue(strSubstring5, "substring(...)");
                    sb4.append(strSubstring5);
                    strRelease = StringBuilderCache.release(sb4);
                    float fMeasureText3 = paint.measureText(strRelease);
                    while (fMeasureText3 < f && (iMin = iMin + 1) < length) {
                        i4 = iMin / 2;
                        i5 = iMin - i4;
                        StringBuilder sb5 = StringBuilderCache.get();
                        String strSubstring6 = content.substring(0, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring6, "substring(...)");
                        sb5.append(strSubstring6);
                        sb5.append((char) 8230);
                        String strSubstring7 = content.substring(length - i5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring7, "substring(...)");
                        sb5.append(strSubstring7);
                        strRelease = StringBuilderCache.release(sb5);
                        fMeasureText3 = paint.measureText(strRelease);
                    }
                    while (fMeasureText3 > f && i4 > i5 && i4 - 1 > 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        String strSubstring8 = content.substring(0, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring8, "substring(...)");
                        sb6.append(strSubstring8);
                        sb6.append((char) 8230);
                        String strSubstring9 = content.substring(length - i5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring9, "substring(...)");
                        sb6.append(strSubstring9);
                        strRelease = StringBuilderCache.release(sb6);
                        fMeasureText3 = paint.measureText(strRelease);
                    }
                    while (fMeasureText3 > f && i4 < i5 && i5 - 1 > 0) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        String strSubstring10 = content.substring(0, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring10, "substring(...)");
                        sb7.append(strSubstring10);
                        sb7.append((char) 8230);
                        String strSubstring11 = content.substring(length - i5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring11, "substring(...)");
                        sb7.append(strSubstring11);
                        strRelease = StringBuilderCache.release(sb7);
                        fMeasureText3 = paint.measureText(strRelease);
                    }
                    while (fMeasureText3 > f && i4 - 1 > 0 && i5 - 1 > 0) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        String strSubstring12 = content.substring(0, i4);
                        Intrinsics.checkNotNullExpressionValue(strSubstring12, "substring(...)");
                        sb8.append(strSubstring12);
                        sb8.append((char) 8230);
                        String strSubstring13 = content.substring(length - i5);
                        Intrinsics.checkNotNullExpressionValue(strSubstring13, "substring(...)");
                        sb8.append(strSubstring13);
                        strRelease = StringBuilderCache.release(sb8);
                        fMeasureText3 = paint.measureText(strRelease);
                    }
                } else {
                    StringBuilder sb9 = StringBuilderCache.get();
                    String strSubstring14 = content.substring(0, iMin);
                    Intrinsics.checkNotNullExpressionValue(strSubstring14, "substring(...)");
                    sb9.append(strSubstring14);
                    sb9.append((char) 8230);
                    strRelease = StringBuilderCache.release(sb9);
                    float fMeasureText4 = paint.measureText(strRelease);
                    while (fMeasureText4 < f && (iMin = iMin + 1) < length) {
                        StringBuilder sb10 = StringBuilderCache.get();
                        String strSubstring15 = content.substring(0, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring15, "substring(...)");
                        sb10.append(strSubstring15);
                        sb10.append((char) 8230);
                        strRelease = StringBuilderCache.release(sb10);
                        fMeasureText4 = paint.measureText(strRelease);
                    }
                    while (fMeasureText4 > f && iMin - 1 > 0) {
                        StringBuilder sb11 = StringBuilderCache.get();
                        String strSubstring16 = content.substring(0, iMin);
                        Intrinsics.checkNotNullExpressionValue(strSubstring16, "substring(...)");
                        sb11.append(strSubstring16);
                        sb11.append((char) 8230);
                        strRelease = StringBuilderCache.release(sb11);
                        fMeasureText4 = paint.measureText(strRelease);
                    }
                }
                if (strRelease.length() != 0) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        SpannableString spannableString = new SpannableString(strRelease);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = LivePhotoEditExperiments.DEFAULT;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C0XD2(iIntValue), 0, spannableString.length(), 17);
                        strRelease = spannableString;
                    }
                    view.setText(strRelease);
                }
            }
        }
    }
}
