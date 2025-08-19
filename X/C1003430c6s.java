package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003430c6s extends RecyclerView.ItemDecoration {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final InterfaceC1003420c6r e;
    public final NearbyPageType f;
    public final int g;
    public boolean h;
    public final Bitmap i;
    public final Paint j;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int itemCount;
        int iLIZLLL;
        int top;
        int bottom;
        int i;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.h) {
            super.onDraw(c, parent, state);
            return;
        }
        RecyclerView.Adapter adapter = parent.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        InterfaceC1003420c6r interfaceC1003420c6r = this.e;
        if (interfaceC1003420c6r != null) {
            iLIZLLL = interfaceC1003420c6r.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        while (true) {
            if (iLIZLLL < itemCount) {
                View childAt = parent.getChildAt(iLIZLLL);
                if (childAt != null) {
                    top = childAt.getTop();
                    break;
                }
                iLIZLLL++;
            } else {
                top = 0;
                break;
            }
        }
        View childAt2 = parent.getChildAt(parent.getChildCount() - 1);
        if (childAt2 != null) {
            bottom = childAt2.getBottom();
        } else {
            bottom = 0;
        }
        int i2 = this.c;
        if (top > i2) {
            i = top - i2;
        } else {
            i = 0;
        }
        Bitmap bitmap = this.i;
        if (bitmap != null) {
            c.drawBitmap(bitmap, (Rect) null, new Rect(0, i, parent.getWidth(), this.g + i), (Paint) null);
        }
        c.drawRect(0.0f, i + this.g, parent.getWidth(), bottom, this.j);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02e6 A[PHI: r6 r13
      0x02e6: PHI (r6v4 int) = (r6v3 int), (r6v9 int) binds: [B:142:0x02e3, B:132:0x02a9] A[DONT_GENERATE, DONT_INLINE]
      0x02e6: PHI (r13v2 X.0zhr) = (r13v1 X.0zhr), (r13v6 X.0zhr) binds: [B:142:0x02e3, B:132:0x02a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02eb A[PHI: r2 r6 r13
      0x02eb: PHI (r2v5 int) = (r2v4 int), (r2v8 int) binds: [B:145:0x02e8, B:135:0x02ba] A[DONT_GENERATE, DONT_INLINE]
      0x02eb: PHI (r6v5 int) = (r6v4 int), (r6v8 int) binds: [B:145:0x02e8, B:135:0x02ba] A[DONT_GENERATE, DONT_INLINE]
      0x02eb: PHI (r13v3 X.0zhr) = (r13v2 X.0zhr), (r13v5 X.0zhr) binds: [B:145:0x02e8, B:135:0x02ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b6 A[PHI: r8 r10
      0x01b6: PHI (r8v8 int) = (r8v7 int), (r8v11 int), (r8v11 int) binds: [B:78:0x01b3, B:61:0x0151, B:63:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r10v5 boolean) = (r10v4 boolean), (r10v7 boolean), (r10v7 boolean) binds: [B:78:0x01b3, B:61:0x0151, B:63:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getItemOffsets(android.graphics.Rect r15, android.view.View r16, androidx.recyclerview.widget.RecyclerView r17, androidx.recyclerview.widget.RecyclerView.State r18) {
        /*
            Method dump skipped, instructions count: 804
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1003430c6s.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }

    public C1003430c6s(int i, int i2, int i3, boolean z, Drawable drawable, InterfaceC1003420c6r interfaceC1003420c6r, NearbyPageType nearbyPageType) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = interfaceC1003420c6r;
        this.f = nearbyPageType;
        int iLJ = ExtKt.LJ(35);
        this.g = iLJ;
        int iLIZJ = C840900Ws1.LIZJ();
        this.h = true;
        if (drawable != null) {
            if (drawable instanceof BitmapDrawable) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = ((BitmapDrawable) drawable).getBitmap();
            } else {
                try {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZJ, iLJ, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                    drawable.draw(canvas);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.f.v.nea85", "dra1tbit", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        this.i = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Paint paint = new Paint();
        if (this.f == NearbyPageType.TAB_NEARBY) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F3F3F4");
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        this.j = paint;
    }
}
