package com.bytedance.android.gamecp.business.comment.adapter;

import X.C19697811vJ;
import X.C19781112Kw;
import X.C2512709mE;
import X.C2543109r8;
import X.C674610QRk;
import X.C826900WPd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.CommentExpandableTextView;
import com.bytedance.android.gamecp.business.comment.CommentImageSummaryAdapter;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.view.GamePromoteCommonRatingBar;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.UserAvatarImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class GamePromoteCommentDetailViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: O, reason: collision with root package name */
    public static final /* synthetic */ int f5377O = 0;
    public final TextView A;
    public int B;
    public int C;
    public Drawable D;
    public Drawable E;
    public final Drawable F;
    public final Drawable G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5378J;
    public C19697811vJ K;
    public C19697811vJ L;
    public final C674610QRk M;
    public int N;
    public final UserAvatarImageView a;
    public final TextView b;
    public final TextView c;
    public final CommentExpandableTextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ImageView i;
    public final ImageView j;
    public final ImageView k;
    public final ConstraintLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f5379m;
    public final ConstraintLayout n;
    public final ConstraintLayout o;
    public final TextView p;
    public final ConstraintLayout q;
    public final GamePromoteCommonRatingBar r;
    public final ConstraintLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView f5380t;
    public final HSImageView u;
    public final ImageView v;
    public final View w;
    public final ImageView x;
    public boolean y;
    public final CommentImageSummaryAdapter z;

    public final void j2(Long l) {
        if (l != null && ((int) l.longValue()) > 0) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setText(StringsKt__StringsKt.trim((CharSequence) C19781112Kw.LIZ(l, true)).toString());
                return;
            }
            return;
        }
        TextView textView2 = this.f;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11982c));
    }

    public final void l2(Long l) {
        if (l != null && ((int) l.longValue()) > 0) {
            this.e.setText(StringsKt__StringsKt.trim((CharSequence) C19781112Kw.LIZ(l, true)).toString());
        } else {
            this.e.setText(C826900WPd.LJIIJ(R.string.__res_0x7f11983e));
        }
    }

    public final void o2(Long l) {
        if (l != null && ((int) l.longValue()) != 0) {
            this.p.setText(StringsKt__StringsKt.trim((CharSequence) C19781112Kw.LIZ(l, true)).toString());
        } else {
            this.p.setText(C826900WPd.LJIIJ(R.string.__res_0x7f119848));
        }
    }

    public final void p2(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.L = new C19697811vJ(0L, false, 0.0f, false, null, 63);
        C19697811vJ c19697811vJ = this.L;
        if (c19697811vJ != null) {
            c19697811vJ.LIZIZ(this.itemView, new Function2<Boolean, Float, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder$setItemViewObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f) {
                    boolean zBooleanValue = bool.booleanValue();
                    f.floatValue();
                    if (zBooleanValue) {
                        action.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void k2(Long l) {
        if (l != null && (l.longValue() & 1) == 1) {
            this.e.setTextColor(this.B);
            this.i.setImageDrawable(this.D);
        } else {
            this.e.setTextColor(this.C);
            this.i.setImageDrawable(this.E);
        }
        if (l != null && (l.longValue() & 2) == 2) {
            TextView textView = this.f;
            if (textView != null) {
                textView.setTextColor(this.B);
            }
            ImageView imageView = this.j;
            if (imageView != null) {
                imageView.setImageDrawable(this.F);
                return;
            }
            return;
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setTextColor(this.C);
        }
        ImageView imageView2 = this.j;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageDrawable(this.G);
    }

    public final void m2(List list) {
        final Boolean bool;
        final String nickName;
        String string;
        if (list != null && list.size() != 0 && this.f5378J) {
            this.l.setVisibility(0);
            final String str = "";
            this.f5379m.setText("");
            ReplyInfo replyInfo = (ReplyInfo) list.get(0);
            C2512709mE c2512709mE = replyInfo.o;
            if (c2512709mE != null) {
                bool = c2512709mE.b;
            } else {
                bool = null;
            }
            User user = replyInfo.e;
            if (user == null || (nickName = user.getNickName()) == null) {
                nickName = "";
            }
            String str2 = replyInfo.i;
            if (str2 != null && (string = StringsKt__StringsKt.trim((CharSequence) str2).toString()) != null) {
                str = string;
            }
            TimonTransmit.android_view_View_post(this.f5379m, new Runnable() { // from class: X.08eM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZ;
                    int length;
                    Boolean bool2 = bool;
                    Boolean bool3 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool2, bool3)) {
                        TextView textView = this.f5379m;
                        String str3 = nickName;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(": ");
                        sb.append(str);
                        strLIZ = C2209008eL.LIZ(textView, str3, StringBuilderCache.release(sb), "官方", C826900WPd.LIZ(9.0f), C826900WPd.LIZIZ(2.0f), C826900WPd.LIZIZ(4.0f));
                    } else {
                        TextView textView2 = this.f5379m;
                        String str4 = nickName;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(": ");
                        sb2.append(str);
                        strLIZ = C2209008eL.LIZ(textView2, str4, StringBuilderCache.release(sb2), "", this.f5379m.getTextSize(), 0, 0);
                    }
                    SpannableString spannableString = new SpannableString(strLIZ);
                    String str5 = nickName;
                    Boolean bool4 = bool;
                    GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder = this;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, str5.length(), 17);
                    if (Intrinsics.areEqual(bool4, bool3)) {
                        final TextPaint paint = gamePromoteCommentDetailViewHolder.f5379m.getPaint();
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        final int iLIZIZ = C826900WPd.LIZIZ(4.0f);
                        final int iLIZIZ2 = C826900WPd.LIZIZ(2.0f);
                        final int iLIZIZ3 = C826900WPd.LIZIZ(2.0f);
                        final float fLIZ = C826900WPd.LIZ(9.0f);
                        final int iLIZIZ4 = C826900WPd.LIZIZ(2.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ReplacementSpan(paint, iLIZIZ, iLIZIZ2, iLIZIZ3, fLIZ, iLIZIZ4) { // from class: X.08eN
                            public final TextPaint a;
                            public final int b;
                            public final int c;
                            public final int d;
                            public final float e;
                            public final int f;
                            public final String g;
                            public final Rect h;

                            @Override // android.text.style.ReplacementSpan
                            public final int getSize(Paint paint2, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                String string2;
                                CharSequence charSequenceSubSequence;
                                Intrinsics.checkNotNullParameter(paint2, "paint");
                                if (charSequence == null || (charSequenceSubSequence = charSequence.subSequence(i, i2)) == null || (string2 = charSequenceSubSequence.toString()) == null) {
                                    string2 = "";
                                }
                                float textSize = this.a.getTextSize();
                                this.a.setTextSize(this.e);
                                float fMeasureText = this.a.measureText(string2, 0, string2.length()) + (this.b * 2) + (this.c * 2);
                                this.a.setTextSize(textSize);
                                return MathKt__MathJVMKt.roundToInt(fMeasureText);
                            }

                            {
                                Intrinsics.checkNotNullParameter(paint, "textPaint");
                                this.a = paint;
                                this.b = iLIZIZ;
                                this.c = iLIZIZ2;
                                this.d = iLIZIZ3;
                                this.e = fLIZ;
                                this.f = iLIZIZ4;
                                this.g = Constants.COLON_SEPARATOR;
                                this.h = new Rect();
                            }

                            @Override // android.text.style.ReplacementSpan
                            public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint2) {
                                String string2;
                                CharSequence charSequenceSubSequence;
                                String string3;
                                CharSequence charSequenceSubSequence2;
                                Intrinsics.checkNotNullParameter(canvas, "canvas");
                                Intrinsics.checkNotNullParameter(paint2, "paint");
                                String str6 = this.g;
                                this.a.getTextBounds(str6, 0, str6.length(), this.h);
                                float fHeight = this.h.height();
                                String str7 = this.g;
                                this.a.getTextBounds(str7, 0, str7.length(), this.h);
                                float f2 = this.h.bottom;
                                float textSize = this.a.getTextSize();
                                this.a.setTextSize(this.e);
                                String str8 = "";
                                if (charSequence == null || (charSequenceSubSequence2 = charSequence.subSequence(i, i2)) == null || (string2 = charSequenceSubSequence2.toString()) == null) {
                                    string2 = "";
                                }
                                this.a.getTextBounds(string2, 0, string2.length(), this.h);
                                float fHeight2 = this.h.height();
                                this.a.getTextBounds(string2, 0, string2.length(), this.h);
                                float f3 = this.h.bottom;
                                float f4 = (this.d * 2) + fHeight2;
                                float fMeasureText = this.a.measureText(string2, 0, string2.length());
                                float f5 = (this.b * 2) + fMeasureText;
                                this.a.setTextSize(textSize);
                                float f6 = i4 - (((fHeight / 2.0f) - (fHeight2 / 2.0f)) - (f2 - f3));
                                float f7 = f6 - ((fHeight2 - f3) + this.d);
                                float f8 = f + this.c;
                                RectF rectF = new RectF(f8, f7, f8 + f5, f4 + f7);
                                paint2.setColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce7));
                                float f9 = this.f;
                                canvas.drawRoundRect(rectF, f9, f9, paint2);
                                if (charSequence != null && (charSequenceSubSequence = charSequence.subSequence(i, i2)) != null && (string3 = charSequenceSubSequence.toString()) != null) {
                                    str8 = string3;
                                }
                                paint2.setTextSize(this.e);
                                paint2.setTypeface(Typeface.create(this.a.getTypeface(), 0));
                                paint2.setColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce8));
                                canvas.drawText(str8, f + ((f5 / 2.0f) - (fMeasureText / 2.0f)) + this.c, f6, paint2);
                            }
                        }, str5.length(), str5.length() + 2, 17);
                    }
                    if (Intrinsics.areEqual(bool4, bool3)) {
                        length = str5.length() + 2;
                    } else {
                        length = str5.length();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), length, length + 1, 17);
                    this.f5379m.setText(spannableString);
                }
            });
            return;
        }
        this.l.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePromoteCommentDetailViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mr__res_0x7f0a5608);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (UserAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1zc_res_0x7f0ab5bf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1zg_res_0x7f0ab5c3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1y__res_0x7f0ab5bc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (CommentExpandableTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1zb_res_0x7f0ab5be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1za_res_0x7f0ab5bd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1y__res_0x7f0ab5bb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1zd_res_0x7f0ab5c0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mr__res_0x7f0a560a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.j = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mr_);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nh0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dn1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.l = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1zf_res_0x7f0ab5c2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f5379m = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dny);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.n = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.o = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dnw);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ze_res_0x7f0ab5c1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.msa), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dn0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.q = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ve3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.r = (GamePromoteCommonRatingBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dnx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.s = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wn0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        this.f5380t = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.njb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.u = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m6r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._35n_res_0x7f0ac358);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mr__res_0x7f0a560b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.x = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommentImageSummaryAdapter commentImageSummaryAdapter = new CommentImageSummaryAdapter(context);
        this.z = commentImageSummaryAdapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1z4_res_0x7f0ab5db);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(...)");
        this.A = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        this.B = C826900WPd.LIZJ(R.color.__res_0x7f060cbb);
        this.C = C826900WPd.LIZJ(R.color.__res_0x7f060cd9);
        Drawable drawableLJFF = C826900WPd.LJFF(R.drawable.__res_0x7f08222c);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF, "getDrawable(...)");
        this.D = drawableLJFF;
        Drawable drawableLJFF2 = C826900WPd.LJFF(R.drawable.__res_0x7f08222b);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF2, "getDrawable(...)");
        this.E = drawableLJFF2;
        Drawable drawableLJFF3 = C826900WPd.LJFF(R.drawable.__res_0x7f08222a);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF3, "getDrawable(...)");
        this.F = drawableLJFF3;
        Drawable drawableLJFF4 = C826900WPd.LJFF(R.drawable.__res_0x7f082229);
        Intrinsics.checkNotNullExpressionValue(drawableLJFF4, "getDrawable(...)");
        this.G = drawableLJFF4;
        this.f5378J = true;
        recyclerView.setAdapter(commentImageSummaryAdapter);
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(4);
        this.N = 3;
        C674610QRk c674610QRk = new C674610QRk(3, iLIZJ);
        this.M = c674610QRk;
        recyclerView.setLayoutManager(new GridLayoutManager(null, 3));
        recyclerView.addItemDecoration(c674610QRk);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.gamecp.business.comment.data.CommentDetail r19) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder.h2(com.bytedance.android.gamecp.business.comment.data.CommentDetail):void");
    }

    public final void q2(ConstraintLayout view, final Function0 action) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        this.K = new C19697811vJ(0L, false, 0.0f, false, null, 63);
        C19697811vJ c19697811vJ = this.K;
        if (c19697811vJ != null) {
            c19697811vJ.LIZIZ(view, new Function2<Boolean, Float, Unit>() { // from class: com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder$setViewObserver$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Float f) {
                    boolean zBooleanValue = bool.booleanValue();
                    f.floatValue();
                    if (zBooleanValue) {
                        action.invoke();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void i2(String str, List<C2543109r8> list) {
        Integer numValueOf;
        Integer numValueOf2;
        if (str != null) {
            String string = StringsKt__StringsKt.trim((CharSequence) str).toString();
            if (string.length() == 0) {
                CommentExpandableTextView commentExpandableTextView = this.d;
                String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f119842);
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
                commentExpandableTextView.LJJ(strLJIIJ, false, this.H);
                return;
            }
            LinkedHashMap linkedHashMap = null;
            if (this.I && list != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                for (C2543109r8 c2543109r8 : list) {
                    Long l = c2543109r8.a;
                    if (l != null) {
                        numValueOf = Integer.valueOf((int) l.longValue());
                    } else {
                        numValueOf = null;
                    }
                    Long l2 = c2543109r8.b;
                    if (l2 != null) {
                        numValueOf2 = Integer.valueOf((int) l2.longValue());
                    } else {
                        numValueOf2 = null;
                    }
                    Pair pair = new Pair(numValueOf, numValueOf2);
                    linkedHashMap2.put(pair.getFirst(), pair.getSecond());
                }
                linkedHashMap = linkedHashMap2;
            }
            this.d.setHighLightArray(linkedHashMap);
            this.d.LJJ(string, false, this.H);
        }
    }
}
