package Y;

import O.O;
import X.C1690370tyq;
import X.C2187308aq;
import X.C2199508co;
import X.C2213308f2;
import X.C2268608nx;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.ChallengeBillboard;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.PlayerControllerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ARunnableS77S0300000_4 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS77S0300000_4 aRunnableS77S0300000_4) {
        C1690370tyq c1690370tyq = (C1690370tyq) aRunnableS77S0300000_4.l0;
        Aweme aweme = (Aweme) aRunnableS77S0300000_4.l1;
        IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) aRunnableS77S0300000_4.l2;
        ((PlayerControllerV2) c1690370tyq.LJJIFFI).LJJIZ();
        c1690370tyq.LJJJJI(iFeedViewHolder, aweme);
    }

    public static final void run$0(ARunnableS77S0300000_4 aRunnableS77S0300000_4) {
        int intrinsicWidth;
        SpannableStringBuilder spannableStringBuilderLIZ;
        TextView textView = (TextView) aRunnableS77S0300000_4.l0;
        Challenge challenge = (Challenge) aRunnableS77S0300000_4.l1;
        ChallengeDetailParam challengeDetailParam = (ChallengeDetailParam) aRunnableS77S0300000_4.l2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());
        final ChallengeBillboard challengeBillboard = challenge.challengeBillboard;
        final String cid = challengeDetailParam.getCid();
        int verticalType = challenge.getVerticalType();
        int billBoardRank = challenge.getBillBoardRank();
        if (verticalType == 2 && billBoardRank > 0) {
            Context context = textView.getContext();
            TextPaint paint = textView.getPaint();
            int measuredWidth = textView.getMeasuredWidth();
            int maxLines = textView.getMaxLines();
            final String billBoardUrl = challenge.getBillBoardUrl();
            spannableStringBuilder.append("  ");
            C2213308f2 c2213308f2 = new C2213308f2(context, billBoardRank);
            spannableStringBuilder.setSpan(c2213308f2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08f8
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(billBoardUrl);
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            float textSize = paint.getTextSize();
            int size = c2213308f2.getSize(paint, spannableStringBuilder, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), paint.getFontMetricsInt());
            paint.setTextSize(textSize);
            spannableStringBuilderLIZ = C2199508co.LIZIZ(spannableStringBuilder, paint, measuredWidth, maxLines, 1, size, true);
        } else if (challengeBillboard != null) {
            Context context2 = textView.getContext();
            TextPaint paint2 = textView.getPaint();
            int measuredWidth2 = textView.getMeasuredWidth();
            int maxLines2 = textView.getMaxLines();
            spannableStringBuilder.append("  ");
            C2268608nx c2268608nx = new C2268608nx(challengeBillboard.getRank(), context2.getResources().getString(R.string.__res_0x7f1110ce));
            spannableStringBuilder.setSpan(c2268608nx, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08fB
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    String strC = O.C(challengeBillboard.getSchema(), "&tag_id=", cid);
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(strC);
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            float textSize2 = paint2.getTextSize();
            int size2 = c2268608nx.getSize(paint2, spannableStringBuilder, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), paint2.getFontMetricsInt());
            paint2.setTextSize(textSize2);
            spannableStringBuilderLIZ = C2199508co.LIZIZ(spannableStringBuilder, paint2, measuredWidth2, maxLines2, 1, size2, true);
        } else {
            if (!challenge.isTrending() || IHotSpotFeedService.CC.getInst().useNewBrand()) {
                return;
            }
            Context context3 = textView.getContext();
            TextPaint paint3 = textView.getPaint();
            int measuredWidth3 = textView.getMeasuredWidth();
            int maxLines3 = textView.getMaxLines();
            spannableStringBuilder.append("  ");
            spannableStringBuilder.setSpan(new C2187308aq(context3), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08VC
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    SmartRouter.buildRoute(view.getContext(), "aweme://search/trending").open();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("account_type", "click");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.challenge.ui.utils.DouyinChallengeTextUtils", "com.ss.android.ugc.aweme.challenge.ui.utils.DouyinChallengeTextUtils$1", "onClick", "(Landroid/view/View;)V", "0");
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            if (context3 != null) {
                intrinsicWidth = context3.getResources().getDrawable(R.drawable.__res_0x7f080f5c).getIntrinsicWidth();
            } else {
                intrinsicWidth = 164;
            }
            spannableStringBuilderLIZ = C2199508co.LIZ(spannableStringBuilder, paint3, measuredWidth3, maxLines3, 1, intrinsicWidth);
        }
        if (spannableStringBuilderLIZ != null) {
            textView.setText(spannableStringBuilderLIZ);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public static final void run$2(ARunnableS77S0300000_4 aRunnableS77S0300000_4) {
        int intrinsicWidth;
        SpannableStringBuilder spannableStringBuilderLIZ;
        TextView textView = (TextView) aRunnableS77S0300000_4.l0;
        Challenge challenge = (Challenge) aRunnableS77S0300000_4.l1;
        ChallengeDetailParam challengeDetailParam = (ChallengeDetailParam) aRunnableS77S0300000_4.l2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());
        final ChallengeBillboard challengeBillboard = challenge.challengeBillboard;
        final String cid = challengeDetailParam.getCid();
        int verticalType = challenge.getVerticalType();
        final int billBoardRank = challenge.getBillBoardRank();
        if (verticalType == 2 && billBoardRank > 0) {
            final Context context = textView.getContext();
            TextPaint paint = textView.getPaint();
            int measuredWidth = textView.getMeasuredWidth();
            int maxLines = textView.getMaxLines();
            final String billBoardUrl = challenge.getBillBoardUrl();
            spannableStringBuilder.append("  ");
            ReplacementSpan replacementSpan = new ReplacementSpan(context, billBoardRank) { // from class: X.08f3
                public final boolean a;
                public final String b;
                public final String c;
                public final Drawable d;
                public final Drawable e;
                public final int f;
                public final int g;
                public final Paint h;
                public final Paint i;
                public final Paint j;
                public final float k;
                public final float l;

                /* renamed from: m, reason: collision with root package name */
                public final int f1294m;
                public final int n;
                public final Drawable o;
                public final Drawable p;
                public final int q;

                public final float LIZ(Paint paint2) {
                    Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                    float f = fontMetrics.descent;
                    return ((this.q / 2) + ((f - fontMetrics.ascent) / 2)) - f;
                }

                {
                    boolean z;
                    String strRelease;
                    int iLIZIZ;
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (billBoardRank > 100) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.a = z;
                    String string = context.getResources().getText(R.string.__res_0x7f1179d1).toString();
                    this.b = string;
                    if (z) {
                        strRelease = "NO.100";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("NO.");
                        sb.append(billBoardRank);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    this.c = strRelease;
                    Drawable drawable = context.getResources().getDrawable(R.drawable.__res_0x7f0856ea);
                    drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                    this.d = drawable;
                    Drawable drawable2 = context.getResources().getDrawable(R.drawable.__res_0x7f0856ec);
                    drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                    this.e = drawable2;
                    int iLIZIZ2 = C2213508f4.LIZIZ(11);
                    int iLIZIZ3 = C2213508f4.LIZIZ(3);
                    this.f = iLIZIZ3;
                    if (z) {
                        iLIZIZ = C2213508f4.LIZIZ(5);
                    } else {
                        iLIZIZ = C2213508f4.LIZIZ(3);
                    }
                    this.g = C2213508f4.LIZIZ(4);
                    int iLIZ = C2213508f4.LIZ(8.5f);
                    Paint paint2 = new Paint();
                    paint2.setTypeface(Typeface.createFromAsset(context.getAssets(), "fonts/SairaExtraCondensed-Bold.ttf"));
                    paint2.setTextSize(iLIZIZ2);
                    paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    paint2.setAntiAlias(true);
                    paint2.setDither(true);
                    this.h = paint2;
                    Paint paint3 = new Paint();
                    paint3.setTextSize(paint2.getTextSize());
                    paint3.setTypeface(paint2.getTypeface());
                    paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4000C8"));
                    paint3.setStrokeWidth(C2213508f4.LIZIZ(1));
                    paint3.setStyle(Paint.Style.STROKE);
                    paint3.setAntiAlias(true);
                    paint3.setDither(true);
                    this.i = paint3;
                    Paint paint4 = new Paint();
                    paint4.setStyle(Paint.Style.FILL);
                    paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2C0087"));
                    paint4.setAntiAlias(true);
                    paint4.setDither(true);
                    Paint paint5 = new Paint();
                    paint5.setTextSize(iLIZ);
                    paint5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    paint5.setAntiAlias(true);
                    paint5.setDither(true);
                    this.j = paint5;
                    float fMeasureText = paint2.measureText(strRelease);
                    this.k = fMeasureText;
                    this.l = paint5.measureText(string);
                    int i = (int) (iLIZIZ3 + fMeasureText + iLIZIZ);
                    this.f1294m = i;
                    this.n = drawable2.getBounds().width();
                    Drawable drawable3 = context.getResources().getDrawable(R.drawable.__res_0x7f0856ed);
                    drawable3.setBounds(0, 0, drawable3.getIntrinsicWidth(), drawable3.getIntrinsicHeight());
                    this.o = drawable3;
                    Drawable drawable4 = context.getResources().getDrawable(R.drawable.__res_0x7f0856eb);
                    drawable4.setBounds(0, 0, i, drawable4.getIntrinsicHeight());
                    this.p = drawable4;
                    this.q = drawable4.getBounds().height();
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint2, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint2, "paint");
                    Intrinsics.checkNotNullParameter(text, "text");
                    return this.f1294m + this.n;
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint2) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(paint2, "paint");
                    Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
                    float f2 = fontMetrics.bottom;
                    float f3 = fontMetrics.top;
                    float f4 = i4 + f3;
                    canvas.save();
                    float f5 = 2;
                    float f6 = (f2 - f3) / f5;
                    canvas.translate(this.f1294m + f, (f6 - (this.q / 2)) + f4);
                    this.e.draw(canvas);
                    canvas.drawText(this.b, this.g, LIZ(this.j), this.j);
                    canvas.translate(this.g + this.l, ((this.e.getBounds().height() / f5) - (this.d.getBounds().height() / 2)) - C2213508f4.LIZ(0.5f));
                    this.d.draw(canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(f, (f6 - (this.q / 2)) + f4);
                    this.p.draw(canvas);
                    canvas.translate(this.f, 0.0f);
                    canvas.drawText(this.c, 0.0f, LIZ(this.i), this.i);
                    canvas.drawText(this.c, 0.0f, LIZ(this.h), this.h);
                    canvas.restore();
                    if (this.a) {
                        canvas.save();
                        canvas.translate((int) (((f + this.f) + this.k) - C2213508f4.LIZIZ(3)), (int) ((f6 - (this.q / 2)) + f4 + C2213508f4.LIZIZ(1)));
                        this.o.draw(canvas);
                        canvas.restore();
                    }
                }
            };
            spannableStringBuilder.setSpan(replacementSpan, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08f9
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(billBoardUrl);
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            float textSize = paint.getTextSize();
            int size = replacementSpan.getSize(paint, spannableStringBuilder, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), paint.getFontMetricsInt());
            paint.setTextSize(textSize);
            spannableStringBuilderLIZ = C2199508co.LIZIZ(spannableStringBuilder, paint, measuredWidth, maxLines, 1, size, true);
        } else if (challengeBillboard != null) {
            Context context2 = textView.getContext();
            TextPaint paint2 = textView.getPaint();
            int measuredWidth2 = textView.getMeasuredWidth();
            int maxLines2 = textView.getMaxLines();
            spannableStringBuilder.append("  ");
            C2268608nx c2268608nx = new C2268608nx(challengeBillboard.getRank(), context2.getResources().getString(R.string.__res_0x7f1179ce));
            spannableStringBuilder.setSpan(c2268608nx, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08fC
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    String strC = O.C(challengeBillboard.getSchema(), "&tag_id=", cid);
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(strC);
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            float textSize2 = paint2.getTextSize();
            int size2 = c2268608nx.getSize(paint2, spannableStringBuilder, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), paint2.getFontMetricsInt());
            paint2.setTextSize(textSize2);
            spannableStringBuilderLIZ = C2199508co.LIZIZ(spannableStringBuilder, paint2, measuredWidth2, maxLines2, 1, size2, true);
        } else {
            if (!challenge.isTrending()) {
                return;
            }
            final Context context3 = textView.getContext();
            TextPaint paint3 = textView.getPaint();
            int measuredWidth3 = textView.getMeasuredWidth();
            int maxLines3 = textView.getMaxLines();
            spannableStringBuilder.append("  ");
            spannableStringBuilder.setSpan(new ImageSpan(context3) { // from class: X.08ap
                public static int b;
                public WeakReference<Drawable> a;

                {
                    super(context3, R.drawable.__res_0x7f0856e5);
                    b = (int) UIUtils.dip2Px(context3, 2.0f);
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final int getSize(Paint paint4, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                    Drawable drawable;
                    WeakReference<Drawable> weakReference = this.a;
                    if (weakReference == null || (drawable = weakReference.get()) == null) {
                        drawable = getDrawable();
                        this.a = new WeakReference<>(drawable);
                    }
                    Rect bounds = drawable.getBounds();
                    if (fontMetricsInt != null) {
                        paint4.getFontMetricsInt();
                        int i3 = (-bounds.bottom) - ((paint4.getFontMetricsInt().ascent - paint4.getFontMetricsInt().top) + b);
                        fontMetricsInt.ascent = i3;
                        fontMetricsInt.descent = 0;
                        fontMetricsInt.top = i3;
                        fontMetricsInt.bottom = 0;
                    }
                    return bounds.right;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint4) {
                    Drawable drawable;
                    WeakReference<Drawable> weakReference = this.a;
                    if (weakReference == null || (drawable = weakReference.get()) == null) {
                        drawable = getDrawable();
                        this.a = new WeakReference<>(drawable);
                    }
                    canvas.save();
                    canvas.translate(f, ((i3 + paint4.getFontMetricsInt().ascent) - paint4.getFontMetricsInt().top) + b);
                    drawable.draw(canvas);
                    canvas.restore();
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.08VD
                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    SmartRouter.buildRoute(view.getContext(), "aweme://search/trending").open();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("account_type", "click");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "challenge");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_search_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.topic.utils.header.DouyinChallengeTextUtils", "com.ss.android.ugc.aweme.topic.utils.header.DouyinChallengeTextUtils$1", "onClick", "(Landroid/view/View;)V", "0");
                }
            }, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 18);
            if (context3 != null) {
                intrinsicWidth = context3.getResources().getDrawable(R.drawable.__res_0x7f0856e5).getIntrinsicWidth();
            } else {
                intrinsicWidth = 164;
            }
            spannableStringBuilderLIZ = C2199508co.LIZ(spannableStringBuilder, paint3, measuredWidth3, maxLines3, 1, intrinsicWidth);
        }
        if (spannableStringBuilderLIZ != null) {
            textView.setText(spannableStringBuilderLIZ);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public ARunnableS77S0300000_4(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
