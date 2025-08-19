package X;

import Y.AComparatorS77S0000000_24;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.text.TextSpanOpt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041030d5W {
    public final Comment LIZ;
    public final List<TextExtraStruct> LIZIZ;
    public final CommentColorMode LIZJ;
    public final ArrayList<AbstractC1041000d5T> LIZLLL;
    public int LJ;

    public C1041030d5W(Comment comment, final boolean z, final boolean z2, final boolean z3, final boolean z4, List<TextExtraStruct> textExtraStructs, int i, CommentColorMode colorMode, double d) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        Intrinsics.checkNotNullParameter(textExtraStructs, "textExtraStructs");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LIZ = comment;
        this.LIZIZ = textExtraStructs;
        this.LIZJ = colorMode;
        ArrayList<AbstractC1041000d5T> arrayList = new ArrayList<>();
        this.LIZLLL = arrayList;
        this.LJ = i;
        arrayList.add(new C1041050d5Y(d));
        arrayList.add(new C1041060d5Z(d));
        arrayList.add(new AbstractC1041000d5T(z, z4) { // from class: X.0d5a
            public final boolean LIZIZ;
            public final boolean LIZJ;
            public final int LIZLLL = 102;

            @Override // X.AbstractC1041000d5T
            public final int LIZLLL() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1041000d5T
            public final boolean LIZIZ(Comment comment2) {
                Intrinsics.checkNotNullParameter(comment2, "comment");
                CommentViewHolderParam commentViewHolderParam = comment2.getCommentViewHolderParam();
                if ((commentViewHolderParam != null && Intrinsics.areEqual(commentViewHolderParam.isFolded(), Boolean.TRUE)) || this.LIZIZ) {
                    return false;
                }
                return true;
            }

            {
                this.LIZIZ = z;
                this.LIZJ = z4;
            }

            @Override // X.AbstractC1041000d5T
            public final int LIZ(Comment comment2, List<TextExtraStruct> textExtraStructs2, int i2, CommentColorMode colorMode2, CommentItemViewState commentItemViewState) {
                String str;
                int iLIZ;
                Intrinsics.checkNotNullParameter(comment2, "comment");
                Intrinsics.checkNotNullParameter(textExtraStructs2, "textExtraStructs");
                Intrinsics.checkNotNullParameter(colorMode2, "colorMode");
                StringBuilder sb = StringBuilderCache.get();
                if (this.LIZJ) {
                    str = "\n";
                } else {
                    str = " ";
                }
                sb.append(str);
                int i3 = C1042140d7J.LIZIZ;
                if (TextUtils.isEmpty(comment2.getTimeFormat())) {
                    comment2.setTimeFormat(C1042140d7J.LJIILL(comment2));
                }
                sb.append(comment2.getTimeFormat());
                String strRelease = StringBuilderCache.release(sb);
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setType(65281);
                if (C1041280d5v.LJFF(colorMode2)) {
                    iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060187);
                } else if (C1041280d5v.LIZLLL(colorMode2)) {
                    iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060098);
                } else {
                    iLIZ = C1043930dAC.LIZ(R.color.__res_0x7f060192);
                }
                textExtraStruct.setCustomSpan(new C04BI(UnitUtils.sp2px(13.0d), iLIZ));
                textExtraStruct.setStart(i2 + 1);
                textExtraStruct.setEnd(i2 + strRelease.length());
                textExtraStructs2.add(textExtraStruct);
                return textExtraStruct.getEnd();
            }
        });
        final Boolean bool = Boolean.TRUE;
        arrayList.add(new AbstractC1041000d5T(z3, bool) { // from class: X.0d5X
            public final boolean LIZIZ;
            public final int LIZJ = 100;
            public final Boolean LIZLLL;

            @Override // X.AbstractC1041000d5T
            public final int LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1041000d5T
            public final boolean LIZIZ(Comment comment2) {
                Intrinsics.checkNotNullParameter(comment2, "comment");
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z3;
                this.LIZLLL = bool;
            }

            @Override // X.AbstractC1041000d5T
            public final int LIZ(Comment comment2, List<TextExtraStruct> textExtraStructs2, int i2, CommentColorMode colorMode2, CommentItemViewState commentItemViewState) throws Resources.NotFoundException {
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(comment2, "comment");
                Intrinsics.checkNotNullParameter(textExtraStructs2, "textExtraStructs");
                Intrinsics.checkNotNullParameter(colorMode2, "colorMode");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                int i5 = C1042140d7J.LIZIZ;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                String string = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f118cee);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                Boolean bool2 = this.LIZLLL;
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                Context applicationContext = appContextManager.getApplicationContext();
                textExtraStruct.setType(65281);
                Boolean bool3 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool2, bool3)) {
                    int i6 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i6 != 1) {
                        if (i6 != 2) {
                            i3 = R.color.__res_0x7f060156;
                        } else {
                            i3 = R.color.Secondary;
                        }
                    } else {
                        i3 = R.color.__res_0x7f060180;
                    }
                } else {
                    int i7 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            i3 = R.color.TextReverse3;
                        } else {
                            i3 = R.color.__res_0x7f060097;
                        }
                    } else {
                        i3 = R.color.__res_0x7f060198;
                    }
                }
                if (Intrinsics.areEqual(bool2, bool3)) {
                    int i8 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i8 != 1) {
                        if (i8 != 2) {
                            i4 = R.color.__res_0x7f060018;
                        } else {
                            i4 = R.color.__res_0x7f0603fc;
                        }
                    } else {
                        i4 = R.color.__res_0x7f060136;
                    }
                } else {
                    int i9 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i9 != 1) {
                        if (i9 != 2) {
                            i4 = R.color.BGInputReverse;
                        } else {
                            i4 = R.color.__res_0x7f060091;
                        }
                    } else {
                        i4 = R.color.__res_0x7f060040;
                    }
                }
                textExtraStruct.setCustomSpan(new ReplacementSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, i3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, i4)) { // from class: X.08o5
                    public final int a;
                    public final int b;
                    public final int c;
                    public final int d = UnitUtils.sp2px(10.0d);
                    public final int e;
                    public final int f;
                    public int g;
                    public TextPaint h;

                    {
                        this.a = i;
                        this.b = i;
                        int i10 = Constants.LJ;
                        this.e = i10;
                        this.f = i10;
                        this.c = Constants.LIZLLL;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence text, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
                        TextPaint textPaint;
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Intrinsics.checkNotNullParameter(text, "text");
                        if (!TextSpanOpt.LIZ() || (textPaint = this.h) == null) {
                            this.h = new TextPaint(paint);
                        } else {
                            Intrinsics.checkNotNull(textPaint);
                            textPaint.set(paint);
                        }
                        TextPaint textPaint2 = this.h;
                        Intrinsics.checkNotNull(textPaint2);
                        textPaint2.setTextSize(this.d);
                        String strSubstring = text.toString().substring(i10, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        TextPaint textPaint3 = this.h;
                        Intrinsics.checkNotNull(textPaint3);
                        int iMeasureText = (int) textPaint3.measureText(strSubstring);
                        this.g = iMeasureText;
                        return iMeasureText + this.e + this.f;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence text, int i10, int i11, float f, int i12, int i13, int i14, Paint paint) {
                        Paint.FontMetricsInt fontMetricsInt;
                        TextPaint textPaint;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        String strSubstring = text.toString().substring(i10, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!TextSpanOpt.LIZ() || (textPaint = this.h) == null) {
                            this.h = new TextPaint(paint);
                        } else {
                            textPaint.set(paint);
                        }
                        TextPaint textPaint2 = this.h;
                        if (textPaint2 != null) {
                            textPaint2.setTextSize(this.d);
                        }
                        TextPaint textPaint3 = this.h;
                        if (textPaint3 != null) {
                            textPaint3.setColor(this.b);
                        }
                        TextPaint textPaint4 = this.h;
                        Intrinsics.checkNotNull(textPaint4);
                        int i15 = textPaint4.getFontMetricsInt().descent;
                        TextPaint textPaint5 = this.h;
                        Intrinsics.checkNotNull(textPaint5);
                        int iDp2px = ((i14 - i12) - ((i15 - textPaint5.getFontMetricsInt().ascent) + (UnitUtils.dp2px(1.0d) * 2))) / 2;
                        RectF rectF = new RectF(f, i12 + iDp2px, this.g + f + this.e + this.f, i14 - iDp2px);
                        float f2 = this.c;
                        TextPaint textPaint6 = this.h;
                        Intrinsics.checkNotNull(textPaint6);
                        canvas.drawRoundRect(rectF, f2, f2, textPaint6);
                        TextPaint textPaint7 = this.h;
                        Intrinsics.checkNotNull(textPaint7);
                        textPaint7.setColor(this.a);
                        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                        TextPaint textPaint8 = this.h;
                        if (textPaint8 != null && (fontMetricsInt = textPaint8.getFontMetricsInt()) != null) {
                            int i16 = fontMetricsInt2.descent;
                            int i17 = ((i16 - fontMetricsInt2.ascent) / 2) - i16;
                            int i18 = fontMetricsInt.descent;
                            float f3 = i13 - (i17 - (((i18 - fontMetricsInt.ascent) / 2) - i18));
                            TextPaint textPaint9 = this.h;
                            Intrinsics.checkNotNull(textPaint9);
                            canvas.drawText(strSubstring, f + this.e, f3, textPaint9);
                        }
                    }
                });
                textExtraStruct.setStart(i2 + 1);
                textExtraStruct.setEnd(i2 + strRelease.length());
                textExtraStructs2.add(textExtraStruct);
                return textExtraStruct.getEnd();
            }
        });
        final Boolean bool2 = Boolean.FALSE;
        arrayList.add(new AbstractC1041000d5T(z2, bool2) { // from class: X.0d5X
            public final boolean LIZIZ;
            public final int LIZJ = 100;
            public final Boolean LIZLLL;

            @Override // X.AbstractC1041000d5T
            public final int LIZLLL() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1041000d5T
            public final boolean LIZIZ(Comment comment2) {
                Intrinsics.checkNotNullParameter(comment2, "comment");
                return this.LIZIZ;
            }

            {
                this.LIZIZ = z2;
                this.LIZLLL = bool2;
            }

            @Override // X.AbstractC1041000d5T
            public final int LIZ(Comment comment2, List<TextExtraStruct> textExtraStructs2, int i2, CommentColorMode colorMode2, CommentItemViewState commentItemViewState) throws Resources.NotFoundException {
                int i3;
                int i4;
                Intrinsics.checkNotNullParameter(comment2, "comment");
                Intrinsics.checkNotNullParameter(textExtraStructs2, "textExtraStructs");
                Intrinsics.checkNotNullParameter(colorMode2, "colorMode");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                int i5 = C1042140d7J.LIZIZ;
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                String string = appContextManager.getApplicationContext().getResources().getString(R.string.__res_0x7f118cee);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                sb.append(string);
                String strRelease = StringBuilderCache.release(sb);
                Boolean bool22 = this.LIZLLL;
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                Context applicationContext = appContextManager.getApplicationContext();
                textExtraStruct.setType(65281);
                Boolean bool3 = Boolean.TRUE;
                if (Intrinsics.areEqual(bool22, bool3)) {
                    int i6 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i6 != 1) {
                        if (i6 != 2) {
                            i3 = R.color.__res_0x7f060156;
                        } else {
                            i3 = R.color.Secondary;
                        }
                    } else {
                        i3 = R.color.__res_0x7f060180;
                    }
                } else {
                    int i7 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i7 != 1) {
                        if (i7 != 2) {
                            i3 = R.color.TextReverse3;
                        } else {
                            i3 = R.color.__res_0x7f060097;
                        }
                    } else {
                        i3 = R.color.__res_0x7f060198;
                    }
                }
                if (Intrinsics.areEqual(bool22, bool3)) {
                    int i8 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i8 != 1) {
                        if (i8 != 2) {
                            i4 = R.color.__res_0x7f060018;
                        } else {
                            i4 = R.color.__res_0x7f0603fc;
                        }
                    } else {
                        i4 = R.color.__res_0x7f060136;
                    }
                } else {
                    int i9 = C0X2X.LIZ[colorMode2.ordinal()];
                    if (i9 != 1) {
                        if (i9 != 2) {
                            i4 = R.color.BGInputReverse;
                        } else {
                            i4 = R.color.__res_0x7f060091;
                        }
                    } else {
                        i4 = R.color.__res_0x7f060040;
                    }
                }
                textExtraStruct.setCustomSpan(new ReplacementSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, i3), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, i4)) { // from class: X.08o5
                    public final int a;
                    public final int b;
                    public final int c;
                    public final int d = UnitUtils.sp2px(10.0d);
                    public final int e;
                    public final int f;
                    public int g;
                    public TextPaint h;

                    {
                        this.a = i;
                        this.b = i;
                        int i10 = Constants.LJ;
                        this.e = i10;
                        this.f = i10;
                        this.c = Constants.LIZLLL;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence text, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
                        TextPaint textPaint;
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Intrinsics.checkNotNullParameter(text, "text");
                        if (!TextSpanOpt.LIZ() || (textPaint = this.h) == null) {
                            this.h = new TextPaint(paint);
                        } else {
                            Intrinsics.checkNotNull(textPaint);
                            textPaint.set(paint);
                        }
                        TextPaint textPaint2 = this.h;
                        Intrinsics.checkNotNull(textPaint2);
                        textPaint2.setTextSize(this.d);
                        String strSubstring = text.toString().substring(i10, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        TextPaint textPaint3 = this.h;
                        Intrinsics.checkNotNull(textPaint3);
                        int iMeasureText = (int) textPaint3.measureText(strSubstring);
                        this.g = iMeasureText;
                        return iMeasureText + this.e + this.f;
                    }

                    @Override // android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence text, int i10, int i11, float f, int i12, int i13, int i14, Paint paint) {
                        Paint.FontMetricsInt fontMetricsInt;
                        TextPaint textPaint;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(text, "text");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        String strSubstring = text.toString().substring(i10, i11);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        if (!TextSpanOpt.LIZ() || (textPaint = this.h) == null) {
                            this.h = new TextPaint(paint);
                        } else {
                            textPaint.set(paint);
                        }
                        TextPaint textPaint2 = this.h;
                        if (textPaint2 != null) {
                            textPaint2.setTextSize(this.d);
                        }
                        TextPaint textPaint3 = this.h;
                        if (textPaint3 != null) {
                            textPaint3.setColor(this.b);
                        }
                        TextPaint textPaint4 = this.h;
                        Intrinsics.checkNotNull(textPaint4);
                        int i15 = textPaint4.getFontMetricsInt().descent;
                        TextPaint textPaint5 = this.h;
                        Intrinsics.checkNotNull(textPaint5);
                        int iDp2px = ((i14 - i12) - ((i15 - textPaint5.getFontMetricsInt().ascent) + (UnitUtils.dp2px(1.0d) * 2))) / 2;
                        RectF rectF = new RectF(f, i12 + iDp2px, this.g + f + this.e + this.f, i14 - iDp2px);
                        float f2 = this.c;
                        TextPaint textPaint6 = this.h;
                        Intrinsics.checkNotNull(textPaint6);
                        canvas.drawRoundRect(rectF, f2, f2, textPaint6);
                        TextPaint textPaint7 = this.h;
                        Intrinsics.checkNotNull(textPaint7);
                        textPaint7.setColor(this.a);
                        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                        TextPaint textPaint8 = this.h;
                        if (textPaint8 != null && (fontMetricsInt = textPaint8.getFontMetricsInt()) != null) {
                            int i16 = fontMetricsInt2.descent;
                            int i17 = ((i16 - fontMetricsInt2.ascent) / 2) - i16;
                            int i18 = fontMetricsInt.descent;
                            float f3 = i13 - (i17 - (((i18 - fontMetricsInt.ascent) / 2) - i18));
                            TextPaint textPaint9 = this.h;
                            Intrinsics.checkNotNull(textPaint9);
                            canvas.drawText(strSubstring, f + this.e, f3, textPaint9);
                        }
                    }
                });
                textExtraStruct.setStart(i2 + 1);
                textExtraStruct.setEnd(i2 + strRelease.length());
                textExtraStructs2.add(textExtraStruct);
                return textExtraStruct.getEnd();
            }
        });
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS77S0000000_24(10));
        }
    }
}
