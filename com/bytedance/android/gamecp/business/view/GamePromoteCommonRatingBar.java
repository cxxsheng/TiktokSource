package com.bytedance.android.gamecp.business.view;

import X.C19679011sH;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteCommonRatingBar extends View {
    public int a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f5485m;
    public GameCpInfo n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public final int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f5486t;
    public C19679011sH u;

    public final GameCpInfo getGameInfo() {
        return this.n;
    }

    public final boolean getNeedNetworkRequest() {
        return this.o;
    }

    public final int getProgress() {
        return this.l;
    }

    public final float getScore() {
        return this.f5485m;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class StarType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StarType[] $VALUES;
        public static final StarType HALF;
        public static final StarType NORMAL;
        public static final StarType WHOLE;

        public static EnumEntries<StarType> getEntries() {
            return $ENTRIES;
        }

        public static StarType[] values() {
            return (StarType[]) $VALUES.clone();
        }

        static {
            StarType starType = new StarType("NORMAL", 0);
            NORMAL = starType;
            StarType starType2 = new StarType("HALF", 1);
            HALF = starType2;
            StarType starType3 = new StarType("WHOLE", 2);
            WHOLE = starType3;
            StarType[] starTypeArr = {starType, starType2, starType3};
            $VALUES = starTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(starTypeArr);
        }

        public static StarType valueOf(String str) {
            return (StarType) Enum.valueOf(StarType.class, str);
        }

        public StarType(String str, int i) {
        }
    }

    private final Bitmap getStarBgBitmap() {
        return (Bitmap) this.q.getValue();
    }

    private final Bitmap getStarBitmap() {
        return (Bitmap) this.p.getValue();
    }

    private final float getStarProgressWidth() {
        float fCeil;
        int i;
        float f;
        float f2 = (this.l / 100.0f) * this.a;
        int i2 = this.f;
        if (i2 == StarType.HALF.ordinal()) {
            fCeil = LIZIZ(f2) * this.c;
            i = (int) f2;
            f = this.b;
        } else if (i2 == StarType.WHOLE.ordinal()) {
            fCeil = ((float) Math.ceil(f2)) * this.c;
            i = (int) f2;
            f = this.b;
        } else {
            fCeil = this.c * f2;
            i = (int) f2;
            f = this.b;
        }
        return fCeil + (i * ((int) f));
    }

    public final void setGameInfo(GameCpInfo gameCpInfo) {
        this.n = gameCpInfo;
    }

    public final void setNeedNetworkRequest(boolean z) {
        this.o = z;
    }

    public final void setScore(float f) {
        this.f5485m = f;
    }

    public final void setOnCommonRatingBarScoreListener(C19679011sH listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.u = listener;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.g && !this.h) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void setProgress(int i) {
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        this.l = i;
        this.f5485m = LIZ(i);
        postInvalidate();
    }

    public static float LIZIZ(float f) {
        double d = f;
        double d2 = d % 0.5d;
        if (d2 == 0.0d) {
            return f;
        }
        float fRint = (float) Math.rint(d);
        if (fRint < f) {
            if (d2 >= 0.25d) {
                return fRint + 0.5f;
            }
            return fRint;
        }
        if (fRint > f) {
            if (d2 < 0.25d) {
                return fRint - 0.5f;
            }
            return fRint;
        }
        return f;
    }

    public final float LIZ(int i) {
        float f = (i / 100.0f) * this.a;
        int i2 = this.f;
        if (i2 == StarType.HALF.ordinal()) {
            return LIZIZ(f);
        }
        if (i2 != StarType.WHOLE.ordinal()) {
            return f;
        }
        return (float) Math.ceil(f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.e == -1) {
            return;
        }
        int iSave = canvas.save();
        int i = this.a;
        for (int i2 = 0; i2 < i; i2++) {
            canvas.drawBitmap(getStarBgBitmap(), (this.c + ((int) this.b)) * i2, 0.0f, this.i);
        }
        if (this.d == -1) {
            canvas.drawRect(0.0f, 0.0f, getStarProgressWidth(), getHeight(), this.k);
        } else {
            Paint paint = this.j;
            Bitmap starBitmap = getStarBitmap();
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            paint.setShader(new BitmapShader(starBitmap, tileMode, tileMode));
            canvas.drawRect(0.0f, 0.0f, getStarProgressWidth(), getHeight(), this.j);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.view.GamePromoteCommonRatingBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight();
        this.c = measuredHeight;
        int i3 = this.a;
        setMeasuredDimension((i3 * measuredHeight) + ((i3 - 1) * ((int) this.b)), measuredHeight);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GamePromoteCommonRatingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 5;
        this.c = 30;
        this.d = -1;
        this.e = -1;
        StarType starType = StarType.NORMAL;
        this.f = starType.ordinal();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F7B500");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.i = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        this.j = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.k = paint3;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, context, 36));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS564S0200000_39(this, context, 35));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040cde, R.attr.__res_0x7f040cdf, R.attr.__res_0x7f040ce0, R.attr.__res_0x7f040ce1, R.attr.__res_0x7f040ce2, R.attr.__res_0x7f040ce7, R.attr.__res_0x7f040ce8, R.attr.__res_0x7f040cea});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.a = typedArrayObtainStyledAttributes.getInt(3, 5);
        this.b = typedArrayObtainStyledAttributes.getDimension(5, 10.0f);
        this.d = typedArrayObtainStyledAttributes.getResourceId(4, -1);
        this.e = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        this.f = typedArrayObtainStyledAttributes.getInt(7, starType.ordinal());
        paint3.setColor(typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F7B500")));
        this.g = typedArrayObtainStyledAttributes.getBoolean(1, false);
        this.h = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
        this.r = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}
