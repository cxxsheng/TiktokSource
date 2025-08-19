package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.DynamicDrawableSpan;
import androidx.core.content.ContextCompat;
import com.bytedance.common.ultra.danmaku.render.elements.canvas.SpanItem;
import com.bytedance.common.ultra.danmaku.render.elements.canvas.span.CustomDrawSpan;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuIconStyle;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuRichStyle;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuTextStyle;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAD {
    public static final Set<C0XAA> LIZ;
    public static final List<C0XAE> LIZIZ;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LIZ = linkedHashSet;
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        linkedHashSet.add(new C0XAA() { // from class: X.0XAC
            @Override // X.C0XAA
            public final SpanItem LIZ(DanmakuRichStyle richStyle, DanmakuStruct struct) {
                Intrinsics.checkNotNullParameter(richStyle, "richStyle");
                Intrinsics.checkNotNullParameter(struct, "struct");
                DanmakuTextStyle textStyle = richStyle.getTextStyle();
                if (textStyle == null || !textStyle.getUnderline()) {
                    return null;
                }
                String curUserId = AccountProxyService.get().userService().getCurUserId();
                if (curUserId == null) {
                    curUserId = "";
                }
                if (richStyle.getSource() == 1 && curUserId.length() > 0 && Intrinsics.areEqual(curUserId, struct.getUserId())) {
                    return null;
                }
                return new SpanItem(new CustomDrawSpan() { // from class: X.0XAK
                    public static final float d = UtilsKt.LIZ(1.0f);
                    public static final float e = UtilsKt.LIZ(2.0f);
                    public static final float f = UtilsKt.LIZ(2.0f);
                    public float b;
                    public final TextPaint a = new TextPaint();
                    public final Path c = new Path();

                    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.span.CustomDrawSpan
                    public final void updateDrawPaintState(Paint tp) {
                        Intrinsics.checkNotNullParameter(tp, "tp");
                        this.a.set(tp);
                        this.a.setPathEffect(new DashPathEffect(new float[]{e, f}, 0.0f));
                        this.a.setStyle(Paint.Style.STROKE);
                        this.a.setStrokeWidth(d);
                    }

                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint tp) {
                        Intrinsics.checkNotNullParameter(tp, "tp");
                        this.a.set(tp);
                        this.a.setPathEffect(new DashPathEffect(new float[]{e, f}, 0.0f));
                        this.a.setStyle(Paint.Style.STROKE);
                        this.a.setStrokeWidth(d);
                    }

                    @Override // com.bytedance.common.ultra.danmaku.render.elements.canvas.span.CustomDrawSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f2, int i3, int i4, int i5, Paint paint) {
                        float fMeasureText;
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        if (charSequence != null && charSequence.length() != 0) {
                            if (TextUtils.isEmpty(charSequence)) {
                                fMeasureText = 0.0f;
                            } else {
                                fMeasureText = paint.measureText(charSequence, 0, i2 - i);
                            }
                            this.b = fMeasureText;
                            canvas.save();
                            float f3 = i5 - d;
                            Path path = this.c;
                            TextPaint textPaint = this.a;
                            path.reset();
                            path.moveTo(f2, f3);
                            path.lineTo(f2 + this.b, f3);
                            canvas.drawPath(path, textPaint);
                            canvas.restore();
                        }
                    }
                }, textStyle.getStart(), textStyle.getStart() + textStyle.getLength(), true, false);
            }
        });
        linkedHashSet.add(new C0XAA() { // from class: X.0XA9
            @Override // X.C0XAA
            public final SpanItem LIZ(DanmakuRichStyle richStyle, DanmakuStruct struct) {
                String icon;
                Intrinsics.checkNotNullParameter(richStyle, "richStyle");
                Intrinsics.checkNotNullParameter(struct, "struct");
                DanmakuIconStyle iconStyle = richStyle.getIconStyle();
                if (iconStyle == null) {
                    return null;
                }
                String curUserId = AccountProxyService.get().userService().getCurUserId();
                if (curUserId == null) {
                    curUserId = "";
                }
                if ((iconStyle.getSource() == 1 && curUserId.length() > 0 && Intrinsics.areEqual(curUserId, struct.getUserId())) || (icon = iconStyle.getIcon()) == null || icon.length() == 0) {
                    return null;
                }
                return new SpanItem(new DynamicDrawableSpan(ContextCompat.getDrawable(AppContextManager.INSTANCE.getApplicationContext(), R.drawable.__res_0x7f081703), Uri.parse(iconStyle.getIcon())) { // from class: X.0XA8
                    public final Uri a;
                    public Drawable b;
                    public final Drawable c;

                    @Override // android.text.style.DynamicDrawableSpan
                    public final Drawable getDrawable() {
                        Drawable drawable;
                        Drawable drawable2 = this.b;
                        Drawable drawable3 = drawable2;
                        if (drawable2 == null) {
                            Uri uri = this.a;
                            if (uri == null) {
                                drawable = this.c;
                            } else {
                                C0XA5 c0xa5 = C0XA4.LIZ;
                                String string = uri.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                c0xa5.getClass();
                                Bitmap bitmap = c0xa5.LIZ.get(string);
                                if (bitmap == null) {
                                    drawable = this.c;
                                } else {
                                    BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
                                    bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                                    drawable = bitmapDrawable;
                                }
                            }
                            this.b = drawable;
                            drawable3 = drawable;
                        }
                        return drawable3;
                    }

                    {
                        this.a = uri;
                        this.c = drawable;
                        if (drawable != null) {
                            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        }
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        Drawable drawable = getDrawable();
                        if (drawable == null) {
                            return 0;
                        }
                        Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
                        int i3 = fontMetricsInt2.bottom - fontMetricsInt2.ascent;
                        Intrinsics.checkNotNullExpressionValue(drawable.getBounds(), "getBounds(...)");
                        int intrinsicWidth = (int) ((i3 * drawable.getIntrinsicWidth()) / drawable.getIntrinsicHeight());
                        Rect rect = new Rect();
                        rect.left = 0;
                        rect.top = 0;
                        rect.right = intrinsicWidth;
                        rect.bottom = i3;
                        drawable.setBounds(rect);
                        return intrinsicWidth;
                    }

                    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                        Intrinsics.checkNotNullParameter(canvas, "canvas");
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        if (getDrawable() == null) {
                            return;
                        }
                        super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                    }
                }, iconStyle.getIconIndex(), iconStyle.getIconIndex() + 1, false, true);
            }
        });
        arrayList.add(new C0XAE() { // from class: X.0XAB
            public boolean LIZ;

            @Override // X.C0XAE
            public final void LIZ(DanmakuStruct struct) {
                List<DanmakuRichStyle> richStyleList;
                boolean z;
                Intrinsics.checkNotNullParameter(struct, "struct");
                DanmakuExtraStruct extra = struct.getExtra();
                if (extra != null && (richStyleList = extra.getRichStyleList()) != null) {
                    String text = struct.getText();
                    DanmakuExtraStruct extra2 = struct.getExtra();
                    String bubbleSearchSchema = null;
                    if (extra2 != null) {
                        bubbleSearchSchema = extra2.getBubbleSearchSchema();
                    }
                    if (text != null && bubbleSearchSchema != null) {
                        Iterator<T> it = richStyleList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            DanmakuRichStyle danmakuRichStyle = (DanmakuRichStyle) it.next();
                            if (danmakuRichStyle.getSource() == 1 && danmakuRichStyle.getTextStyle() != null) {
                                DanmakuTextStyle textStyle = danmakuRichStyle.getTextStyle();
                                if (textStyle != null) {
                                    String queryParameter = Uri.parse(bubbleSearchSchema).getQueryParameter("keyword");
                                    int start = textStyle.getStart();
                                    int length = textStyle.getLength() + start;
                                    if (queryParameter == null || start < 0 || length > text.length() || length <= start) {
                                        break;
                                    }
                                    String strSubstring = text.substring(start, length);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    if (Intrinsics.areEqual(queryParameter, strSubstring)) {
                                        z = true;
                                    }
                                }
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                    }
                    this.LIZ = !z;
                }
            }

            @Override // X.C0XAE
            public final boolean LIZIZ(DanmakuRichStyle richStyle, DanmakuStruct struct) {
                Intrinsics.checkNotNullParameter(richStyle, "richStyle");
                Intrinsics.checkNotNullParameter(struct, "struct");
                if (richStyle.getSource() != 1) {
                    return false;
                }
                return this.LIZ;
            }
        });
    }
}
