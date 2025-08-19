package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.open.WechatOpenUtilsImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.ChallengeElasticLayer;
import com.ss.android.ugc.aweme.discover.model.DownloadComponent;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.discover.model.TaskDownloadInfo;
import com.ss.android.ugc.aweme.discover.model.WeChatMiniAppStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0ka1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329020ka1 extends RecyclerView.ViewHolder {
    public static final Regex c = new Regex("\\${2}(.*?)\\${2}(.*?)\\${2}");
    public String a;
    public SimpleAdInfo b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329020ka1(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h2(ChallengeElasticLayer challengeElasticLayer, int i, String str, SimpleAdInfo simpleAdInfo, final Runnable runnable) throws Resources.NotFoundException {
        boolean z;
        Intrinsics.checkNotNullParameter(challengeElasticLayer, "challengeElasticLayer");
        this.a = str;
        this.b = simpleAdInfo;
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1k0_res_0x7f0ab379).getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1k0_res_0x7f0ab379), layoutParams);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1k0_res_0x7f0ab379)).setText(challengeElasticLayer.getTag());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328);
        String desc = challengeElasticLayer.getDesc();
        int last = 0;
        if (desc != null && desc.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            desc = "";
        } else {
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getResources(), R.color.__res_0x7f060156);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (MatchResult matchResult : Regex.findAll$default(c, desc, 0, 2, null)) {
                MatchResult.Destructured destructured = matchResult.getDestructured();
                final String str2 = destructured.getMatch().getGroupValues().get(1);
                final String str3 = destructured.getMatch().getGroupValues().get(2);
                spannableStringBuilder.append(desc.subSequence(last, matchResult.getRange().getFirst()));
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) str2);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0kZd
                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                    }

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        Context context = this.a.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C1328770kZc.LIZIZ(context, Uri.decode(str3), str2, null);
                    }
                }, length, spannableStringBuilder.length(), 33);
                last = matchResult.getRange().getLast() + 1;
            }
            if (last < desc.length()) {
                String strSubstring = desc.substring(last);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                spannableStringBuilder.append((CharSequence) strSubstring);
            }
            if (last > 0) {
                desc = spannableStringBuilder;
            }
        }
        textView.setText(desc);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328)).setMovementMethod(LinkMovementMethod.getInstance());
        final WeChatMiniAppStruct wechatMiniAppStruct = challengeElasticLayer.getWechatMiniAppStruct();
        if (wechatMiniAppStruct != null) {
            final String linkText = wechatMiniAppStruct.getLinkText();
            String desc2 = challengeElasticLayer.getDesc();
            Intrinsics.checkNotNullExpressionValue(desc2, "getDesc(...)");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) desc2, "\n2", 0, false, 6, (Object) null);
            StringBuffer stringBuffer = new StringBuffer(((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328)).getText().toString());
            stringBuffer.insert(iIndexOf$default, "      ");
            String string = stringBuffer.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
            final Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            final int i2 = R.drawable.__res_0x7f08346f;
            ReplacementSpan replacementSpan = new ReplacementSpan(context, linkText, i2) { // from class: X.04GA
                public final Context a;
                public final float b;
                public final float c;
                public final float d;
                public final float e;
                public final RectF f;
                public final float g;
                public final float h;
                public int i;
                public int j;
                public int k;
                public Paint l;

                /* renamed from: m, reason: collision with root package name */
                public TextPaint f1162m;
                public String n;
                public WeakReference<Drawable> o;

                {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    float fWidth;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    this.a = applicationContext;
                    float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
                    this.b = fApplyDimension;
                    this.c = 16 * fApplyDimension;
                    this.d = 2 * fApplyDimension;
                    float f = 12 * fApplyDimension;
                    this.e = f;
                    this.f = new RectF();
                    this.g = f;
                    this.n = "";
                    if (linkText != null && linkText.length() != 0) {
                        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#05168EF9");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.dow22", "indefva", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                        }
                        this.j = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9");
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com15.v.dow22", "indefva", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        this.k = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
                        this.n = linkText;
                        this.i = i2;
                        Paint paint = new Paint();
                        this.l = paint;
                        paint.setColor(this.j);
                        Paint paint2 = this.l;
                        TextPaint textPaint = null;
                        if (paint2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paint");
                            paint2 = null;
                        }
                        paint2.setStyle(Paint.Style.FILL);
                        Paint paint3 = this.l;
                        if (paint3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("paint");
                            paint3 = null;
                        }
                        paint3.setAntiAlias(true);
                        TextPaint textPaint2 = new TextPaint();
                        this.f1162m = textPaint2;
                        textPaint2.setColor(this.k);
                        TextPaint textPaint3 = this.f1162m;
                        if (textPaint3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                            textPaint3 = null;
                        }
                        textPaint3.setTextSize(this.e);
                        TextPaint textPaint4 = this.f1162m;
                        if (textPaint4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                            textPaint4 = null;
                        }
                        textPaint4.setAntiAlias(true);
                        if (this.n.length() > 0) {
                            Rect rect = new Rect();
                            TextPaint textPaint5 = this.f1162m;
                            if (textPaint5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                            } else {
                                textPaint = textPaint5;
                            }
                            String str4 = this.n;
                            textPaint.getTextBounds(str4, 0, str4.length(), rect);
                            fWidth = rect.width() + (11 * this.b) + this.g;
                        } else {
                            fWidth = this.c;
                        }
                        this.h = fWidth;
                    }
                }

                @Override // android.text.style.ReplacementSpan
                public final int getSize(Paint paint, CharSequence charSequence, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    return (int) this.h;
                }

                @Override // android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) throws Resources.NotFoundException {
                    Drawable drawable;
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    TextPaint textPaint = this.f1162m;
                    TextPaint textPaint2 = null;
                    if (textPaint == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                        textPaint = null;
                    }
                    Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                    float f2 = i6;
                    float f3 = fontMetrics.ascent + f2;
                    float f4 = fontMetrics.descent + f2;
                    float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(f3, canvas.getHeight() - f4), (this.c - (f4 - f3)) * 0.5f);
                    RectF rectF = new RectF(f, f3 - fCoerceAtMost, this.h + f, f4 + fCoerceAtMost);
                    float f5 = this.d;
                    Paint paint2 = this.l;
                    if (paint2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paint");
                        paint2 = null;
                    }
                    canvas.drawRoundRect(rectF, f5, f5, paint2);
                    WeakReference<Drawable> weakReference = this.o;
                    if (weakReference == null || (drawable = weakReference.get()) == null) {
                        drawable = this.a.getResources().getDrawable(this.i);
                        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                        this.o = new WeakReference<>(drawable);
                    }
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    Intrinsics.checkNotNull(bitmapDrawable);
                    Bitmap bitmap = bitmapDrawable.getBitmap();
                    Paint paint3 = new Paint();
                    canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                    paint3.setFilterBitmap(true);
                    float f6 = this.b;
                    float f7 = (f6 * 4.0f) + f;
                    float f8 = this.g;
                    float f9 = (f2 - f8) + (f6 * 1.5f);
                    this.f.set(f7, f9, f7 + f8, f8 + f9);
                    canvas.drawBitmap(bitmap, (Rect) null, this.f, paint3);
                    if (this.n.length() != 0) {
                        String str4 = this.n;
                        float f10 = f + (this.b * 4.0f) + this.g;
                        TextPaint textPaint3 = this.f1162m;
                        if (textPaint3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                        } else {
                            textPaint2 = textPaint3;
                        }
                        canvas.drawText(str4, f10, f2, textPaint2);
                    }
                }
            };
            int i3 = iIndexOf$default + 6;
            spannableStringBuilder2.setSpan(replacementSpan, iIndexOf$default, i3, 17);
            spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: X.0ka7
                @Override // android.text.style.ClickableSpan
                public final void onClick(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    WechatOpenUtilsImpl.LJI().LJ(this.a.itemView.getContext(), wechatMiniAppStruct);
                }
            }, iIndexOf$default, i3, 17);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328)).setText(spannableStringBuilder2);
            return;
        }
        DownloadComponent downloadComponent = challengeElasticLayer.getDownloadComponent();
        if (downloadComponent == null) {
            return;
        }
        final String linkText2 = downloadComponent.getLinkText();
        String desc3 = challengeElasticLayer.getDesc();
        Intrinsics.checkNotNullExpressionValue(desc3, "getDesc(...)");
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) desc3, "\n2", 0, false, 6, (Object) null);
        StringBuffer stringBuffer2 = new StringBuffer(((DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328)).getText().toString());
        stringBuffer2.insert(iIndexOf$default2, "      ");
        String string2 = stringBuffer2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(string2);
        final Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final int i4 = R.drawable.__res_0x7f0832fd;
        ReplacementSpan replacementSpan2 = new ReplacementSpan(context2, linkText2, i4) { // from class: X.04GA
            public final Context a;
            public final float b;
            public final float c;
            public final float d;
            public final float e;
            public final RectF f;
            public final float g;
            public final float h;
            public int i;
            public int j;
            public int k;
            public Paint l;

            /* renamed from: m, reason: collision with root package name */
            public TextPaint f1162m;
            public String n;
            public WeakReference<Drawable> o;

            {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                float fWidth;
                Intrinsics.checkNotNullParameter(context2, "context");
                Context applicationContext = context2.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                this.a = applicationContext;
                float fApplyDimension = TypedValue.applyDimension(1, 1.0f, context2.getResources().getDisplayMetrics());
                this.b = fApplyDimension;
                this.c = 16 * fApplyDimension;
                this.d = 2 * fApplyDimension;
                float f = 12 * fApplyDimension;
                this.e = f;
                this.f = new RectF();
                this.g = f;
                this.n = "";
                if (linkText2 != null && linkText2.length() != 0) {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#05168EF9");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.dow22", "indefva", "java/lang/Exception", ProfileManager.VERSION);
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -1;
                    }
                    this.j = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9");
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com15.v.dow22", "indefva", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    this.k = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
                    this.n = linkText2;
                    this.i = i4;
                    Paint paint = new Paint();
                    this.l = paint;
                    paint.setColor(this.j);
                    Paint paint2 = this.l;
                    TextPaint textPaint = null;
                    if (paint2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paint");
                        paint2 = null;
                    }
                    paint2.setStyle(Paint.Style.FILL);
                    Paint paint3 = this.l;
                    if (paint3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paint");
                        paint3 = null;
                    }
                    paint3.setAntiAlias(true);
                    TextPaint textPaint2 = new TextPaint();
                    this.f1162m = textPaint2;
                    textPaint2.setColor(this.k);
                    TextPaint textPaint3 = this.f1162m;
                    if (textPaint3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                        textPaint3 = null;
                    }
                    textPaint3.setTextSize(this.e);
                    TextPaint textPaint4 = this.f1162m;
                    if (textPaint4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                        textPaint4 = null;
                    }
                    textPaint4.setAntiAlias(true);
                    if (this.n.length() > 0) {
                        Rect rect = new Rect();
                        TextPaint textPaint5 = this.f1162m;
                        if (textPaint5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                        } else {
                            textPaint = textPaint5;
                        }
                        String str4 = this.n;
                        textPaint.getTextBounds(str4, 0, str4.length(), rect);
                        fWidth = rect.width() + (11 * this.b) + this.g;
                    } else {
                        fWidth = this.c;
                    }
                    this.h = fWidth;
                }
            }

            @Override // android.text.style.ReplacementSpan
            public final int getSize(Paint paint, CharSequence charSequence, int i32, int i42, Paint.FontMetricsInt fontMetricsInt) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                return (int) this.h;
            }

            @Override // android.text.style.ReplacementSpan
            public final void draw(Canvas canvas, CharSequence charSequence, int i32, int i42, float f, int i5, int i6, int i7, Paint paint) throws Resources.NotFoundException {
                Drawable drawable;
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                Intrinsics.checkNotNullParameter(paint, "paint");
                TextPaint textPaint = this.f1162m;
                TextPaint textPaint2 = null;
                if (textPaint == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                    textPaint = null;
                }
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                float f2 = i6;
                float f3 = fontMetrics.ascent + f2;
                float f4 = fontMetrics.descent + f2;
                float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(f3, canvas.getHeight() - f4), (this.c - (f4 - f3)) * 0.5f);
                RectF rectF = new RectF(f, f3 - fCoerceAtMost, this.h + f, f4 + fCoerceAtMost);
                float f5 = this.d;
                Paint paint2 = this.l;
                if (paint2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paint");
                    paint2 = null;
                }
                canvas.drawRoundRect(rectF, f5, f5, paint2);
                WeakReference<Drawable> weakReference = this.o;
                if (weakReference == null || (drawable = weakReference.get()) == null) {
                    drawable = this.a.getResources().getDrawable(this.i);
                    Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                    this.o = new WeakReference<>(drawable);
                }
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Intrinsics.checkNotNull(bitmapDrawable);
                Bitmap bitmap = bitmapDrawable.getBitmap();
                Paint paint3 = new Paint();
                canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                paint3.setFilterBitmap(true);
                float f6 = this.b;
                float f7 = (f6 * 4.0f) + f;
                float f8 = this.g;
                float f9 = (f2 - f8) + (f6 * 1.5f);
                this.f.set(f7, f9, f7 + f8, f8 + f9);
                canvas.drawBitmap(bitmap, (Rect) null, this.f, paint3);
                if (this.n.length() != 0) {
                    String str4 = this.n;
                    float f10 = f + (this.b * 4.0f) + this.g;
                    TextPaint textPaint3 = this.f1162m;
                    if (textPaint3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("textPaint");
                    } else {
                        textPaint2 = textPaint3;
                    }
                    canvas.drawText(str4, f10, f2, textPaint2);
                }
            }
        };
        int i5 = iIndexOf$default2 + 6;
        spannableStringBuilder3.setSpan(replacementSpan2, iIndexOf$default2, i5, 17);
        final Activity activity = ViewUtils.getActivity(this.itemView);
        String pageUrl = downloadComponent.getPageUrl();
        if (pageUrl == null) {
            return;
        }
        Intrinsics.checkNotNull(activity);
        String str4 = this.a;
        TaskDownloadInfo taskDownloadInfo = downloadComponent.getTaskDownloadInfo();
        Runnable runnable2 = new Runnable() { // from class: X.0WAp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                activity.findViewById(R.id.yy3).setVisibility(0);
            }
        };
        SimpleAdInfo simpleAdInfo2 = this.b;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1329000kZz.LIZ(activity) == null) {
            final C1329050ka4 c1329050ka4 = new C1329050ka4(activity);
            c1329050ka4.setId(R.id.efh);
            SceneContextHookUtil.setViewInvokePoint(c1329050ka4, "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.DownloadInfoPopUpView$Companion.init()");
            c1329050ka4.e = str4;
            c1329050ka4.d = taskDownloadInfo;
            c1329050ka4.c = runnable2;
            c1329050ka4.f = simpleAdInfo2;
            Rifle.Companion companion = Rifle.Companion;
            String string3 = BulletUriBuilder.LIZIZ(pageUrl, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), null, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())).toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(string3, new ContainerViewStrategy() { // from class: X.0ka2
                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup.LayoutParams getLayoutParams() {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.topMargin = UnitUtils.dp2px(8.0d);
                    return layoutParams2;
                }

                @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                public final ViewGroup getContainerView() {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1329050ka4.a, R.id.gd__res_0x7f0a2daa);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                }
            });
            rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kaA
                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onKitViewCreate(uri, iKitViewService);
                    if (iKitViewService instanceof WebKitView) {
                        c1329050ka4.h = ((WebKitView) iKitViewService).h;
                    }
                }
            });
            IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
            Intrinsics.checkNotNull(iRifleContainerHandlerLoad, "null cannot be cast to non-null type com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler");
            c1329050ka4.g = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
            FrameLayout frameLayoutLJIIJ = C1257830ijC.LIZ.LIZ().LJIIJ(activity);
            if (frameLayoutLJIIJ != null) {
                frameLayoutLJIIJ.addView(c1329050ka4);
            }
            c1329050ka4.setTranslationY(c1329050ka4.getContext().getResources().getDisplayMetrics().heightPixels);
        }
        spannableStringBuilder3.setSpan(new ClickableSpan() { // from class: X.0ka0
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                Activity activity2 = activity;
                Intrinsics.checkNotNull(activity2);
                Intrinsics.checkNotNullParameter(activity2, "activity");
                final C1329050ka4 c1329050ka4LIZ = C1329000kZz.LIZ(activity2);
                if (c1329050ka4LIZ != null && c1329050ka4LIZ.getVisibility() == 8) {
                    c1329050ka4LIZ.setVisibility(0);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(c1329050ka4LIZ.a, "translationY", 0.0f).setDuration(300L);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.04st
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation, boolean z2) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1329050ka4 c1329050ka42 = c1329050ka4LIZ;
                            c1329050ka42.setBackground(c1329050ka42.getContext().getResources().getDrawable(R.drawable.__res_0x7f080b11));
                        }
                    });
                    duration.start();
                    IRifleContainerViewHandler iRifleContainerViewHandler = c1329050ka4LIZ.g;
                    if (iRifleContainerViewHandler != null) {
                        iRifleContainerViewHandler.onEvent("webViewDidShow", null);
                    }
                }
                activity.findViewById(R.id.yy3).setVisibility(8);
                C1329020ka1 c1329020ka1 = this;
                c1329020ka1.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "task_challenge_detail");
                String str5 = c1329020ka1.a;
                String str6 = "";
                if (str5 == null) {
                    str5 = "";
                }
                eventMapBuilderNewBuilder.appendParam("task_id", str5);
                String secUid = C1257830ijC.LIZ.LIZ().getSecUid();
                if (secUid != null) {
                    str6 = secUid;
                }
                eventMapBuilderNewBuilder.appendParam("sec_user_id", str6);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_task_challenge_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.ElasticLayerHolder", "com.ss.android.ugc.aweme.commerce_challenge_impl.adapter.ElasticLayerHolder", "mobDownloadPopShow", "()V", "0");
            }
        }, iIndexOf$default2, i5, 17);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1i0_res_0x7f0ab328)).setText(spannableStringBuilder3);
    }
}
