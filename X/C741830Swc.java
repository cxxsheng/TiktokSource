package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.external.api.abtest.ShootPositionAnchorIconConfig;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Swc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C741830Swc extends FrameLayout implements InterfaceC742780Sy9 {
    public static final /* synthetic */ int n = 0;
    public TagInteractionStickerStruct a;
    public final int b;
    public final C741850Swe c;
    public final C741840Swd d;
    public final ImageView e;
    public final int f;
    public final ImageView g;
    public final int h;
    public final int i;
    public final int j;
    public final TextView k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2258m;

    public final TagInteractionStickerStruct getBean() {
        return this.a;
    }

    public final int getCurOrientation() {
        return this.f2258m;
    }

    public final int getJumpImageLeftMargin() {
        return this.i;
    }

    public final int getJumpImageSize() {
        return this.h;
    }

    public final ImageView getJumpImageView() {
        return this.g;
    }

    public final TextView getTextView() {
        return this.k;
    }

    public final int getTopBottomOffset() {
        return this.j;
    }

    public final ImageView getTypeImageView() {
        return this.e;
    }

    @Override // X.InterfaceC742780Sy9
    public int getOffsetY() {
        return (-this.l) / 2;
    }

    @Override // X.InterfaceC742780Sy9
    public int getOffsetX() {
        return -((int) this.c.LIZ());
    }

    private final boolean getHasImage() {
        int i = this.a.type;
        if (i == 2 || i == 3 || i == 4 || i == 5 || i == 8) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC742780Sy9
    public final void reverse() {
        int i;
        TagInteractionStickerStruct tagInteractionStickerStruct = this.a;
        if (tagInteractionStickerStruct.orientation == 0) {
            i = 1;
        } else {
            i = 0;
        }
        tagInteractionStickerStruct.orientation = i;
        this.f2258m = i;
        this.d.LIZ();
        requestLayout();
    }

    public final Pair<Integer, Integer> LIZIZ() {
        int i;
        int i2;
        String str = this.a.title;
        if (str == null) {
            str = "";
        }
        int iMin = Math.min((int) LIZ(180.0f), (int) this.k.getPaint().measureText(str));
        if (!getHasImage()) {
            C741840Swd c741840Swd = this.d;
            int i3 = c741840Swd.LJIIIIZZ;
            i2 = c741840Swd.LJFF;
            i = i3 + i2 + iMin;
        } else {
            C741840Swd c741840Swd2 = this.d;
            i = c741840Swd2.LJIIIIZZ + c741840Swd2.LJI + iMin;
            i2 = c741840Swd2.LJII;
        }
        int i4 = i + i2;
        int i5 = this.b;
        if (1 <= i5 && i5 < i4) {
            return TuplesKt.to(Integer.valueOf(i5 - (i4 - iMin)), Integer.valueOf(i5));
        }
        return TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(i4));
    }

    public final void setCurOrientation(int i) {
        this.f2258m = i;
    }

    public final void setBean(TagInteractionStickerStruct tagInteractionStickerStruct) {
        Intrinsics.checkNotNullParameter(tagInteractionStickerStruct, "<set-?>");
        this.a = tagInteractionStickerStruct;
    }

    public final float LIZ(float f) {
        return getContext().getResources().getDisplayMetrics().density * f;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tag.w.tagView.TagView", "com_ss_android_ugc_aweme_tag_widget_tagView_TagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C741840Swd c741840Swd = this.d;
        c741840Swd.getClass();
        RectF rectF = c741840Swd.LIZ;
        canvas.drawRoundRect(rectF, rectF.height() / 2.0f, c741840Swd.LIZ.height() / 2.0f, c741840Swd.LIZIZ);
        RectF rectF2 = c741840Swd.LIZJ;
        canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, c741840Swd.LIZJ.height() / 2.0f, c741840Swd.LJ);
        C741850Swe c741850Swe = this.c;
        c741850Swe.getClass();
        float f = 2;
        canvas.drawCircle(c741850Swe.LIZ(), c741850Swe.LJ.getHeight() / 2.0f, c741850Swe.LIZJ / f, c741850Swe.LIZLLL);
        canvas.drawCircle(c741850Swe.LIZ(), c741850Swe.LJ.getHeight() / 2.0f, c741850Swe.LIZ / f, c741850Swe.LIZIZ);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        this.e.measure(View.MeasureSpec.makeMeasureSpec(this.f, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
        this.g.measure(View.MeasureSpec.makeMeasureSpec(this.h, 1073741824), View.MeasureSpec.makeMeasureSpec(this.f, 1073741824));
        Pair<Integer, Integer> pairLIZIZ = LIZIZ();
        this.k.measure(View.MeasureSpec.makeMeasureSpec(pairLIZIZ.getFirst().intValue(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.l, 1073741824));
        setMeasuredDimension(pairLIZIZ.getSecond().intValue(), this.l);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C741830Swc(Context context, TagInteractionStickerStruct bean, int i) {
        int i2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        this.a = bean;
        this.b = i;
        LIZ(180.0f);
        TypedValue.applyDimension(2, 12.0f, context.getResources().getDisplayMetrics());
        TypedValue.applyDimension(1, 12.0f, context.getResources().getDisplayMetrics());
        this.c = new C741850Swe(this);
        this.d = new C741840Swd(this);
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        this.f = (int) LIZ(12.0f);
        ImageView imageView2 = new ImageView(context);
        this.g = imageView2;
        this.h = (int) LIZ(12.0f);
        this.i = (int) LIZ(2.0f);
        this.j = (int) LIZ(1.0f);
        TextView textView = new TextView(context);
        textView.setTextSize(12.0f);
        textView.setTextColor(-1);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        this.k = textView;
        this.l = (int) LIZ(26.0f);
        this.f2258m = this.a.orientation;
        setWillNotDraw(false);
        textView.setText(this.a.title);
        addView(textView);
        int i3 = this.a.type;
        if (i3 != 2) {
            if (i3 != 3) {
                if (i3 != 4) {
                    if (i3 != 8) {
                        imageView.setVisibility(8);
                    } else {
                        if (((Boolean) ShootPositionAnchorIconConfig.LIZ.getValue()).booleanValue()) {
                            i2 = R.drawable.__res_0x7f08313d;
                        } else {
                            i2 = R.drawable.__res_0x7f08313c;
                        }
                        imageView.setImageResource(i2);
                    }
                } else {
                    imageView.setImageResource(R.drawable.__res_0x7f083141);
                }
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f083140);
            }
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f083142);
        }
        addView(imageView);
        imageView2.setImageResource(R.drawable.__res_0x7f08313e);
        addView(imageView2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d.LIZ();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        if (this.f2258m != 0) {
            if (!getHasImage()) {
                i7 = this.d.LJFF;
            } else {
                i7 = this.d.LJI;
            }
            this.k.layout(i7, ((getHeight() - this.k.getMeasuredHeight()) / 2) - this.j, this.k.getMeasuredWidth() + i7, ((getHeight() + this.k.getMeasuredHeight()) / 2) - this.j);
        } else {
            if (!getHasImage()) {
                C741840Swd c741840Swd = this.d;
                i5 = c741840Swd.LJIIIIZZ;
                i6 = c741840Swd.LJFF;
            } else {
                C741840Swd c741840Swd2 = this.d;
                i5 = c741840Swd2.LJIIIIZZ;
                i6 = c741840Swd2.LJI;
            }
            int i8 = i5 + i6;
            this.k.layout(i8, ((getHeight() - this.k.getMeasuredHeight()) / 2) - this.j, this.k.getMeasuredWidth() + i8, ((getHeight() + this.k.getMeasuredHeight()) / 2) - this.j);
        }
        if (!getHasImage()) {
            this.e.layout(0, 0, 0, 0);
            this.g.layout(0, 0, 0, 0);
            return;
        }
        if (this.f2258m != 0) {
            int iLIZ = (int) LIZ(8.0f);
            ImageView imageView = this.e;
            int height = getHeight();
            int i9 = this.f;
            imageView.layout(iLIZ, (height - i9) / 2, i9 + iLIZ, (getHeight() + this.f) / 2);
        } else {
            int iLIZ2 = (int) (this.d.LJIIIIZZ + LIZ(8.0f));
            ImageView imageView2 = this.e;
            int height2 = getHeight();
            int i10 = this.f;
            imageView2.layout(iLIZ2, (height2 - i10) / 2, i10 + iLIZ2, (getHeight() + this.f) / 2);
        }
        int right = this.k.getRight() + this.i;
        ImageView imageView3 = this.g;
        int height3 = getHeight();
        int i11 = this.h;
        imageView3.layout(right, (height3 - i11) / 2, i11 + right, (getHeight() + this.h) / 2);
    }
}
