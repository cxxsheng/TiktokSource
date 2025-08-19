package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0Fck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398270Fck extends RecyclerView.ItemDecoration {
    public final Context a;
    public final Resources b;
    public final float c;
    public final Paint d;
    public final Paint e;
    public final int f;
    public final int g;
    public final float h;
    public final float i;
    public final float j;
    public final Bitmap k;
    public final Rect l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f1559m;
    public boolean n;
    public String o;
    public final List<String> p;
    public final List<Integer> q;
    public int r;
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1560t;

    /* JADX WARN: Removed duplicated region for block: B:45:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(int r6) {
        /*
            r5 = this;
            r2 = 0
            r1 = 0
        L2:
            java.util.List<java.lang.Integer> r0 = r5.q
            int r0 = r0.size()
            r4 = -1
            if (r2 >= r0) goto L1d
            java.util.List<java.lang.Integer> r0 = r5.q
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r1 = r1 + r0
            if (r6 < r1) goto L1e
            int r2 = r2 + 1
            goto L2
        L1d:
            r2 = -1
        L1e:
            r1 = 0
            if (r2 == r4) goto Lb7
            java.util.List<java.lang.String> r0 = r5.p
            java.lang.Object r3 = r0.get(r2)
            java.lang.String r3 = (java.lang.String) r3
        L29:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L39
            java.lang.String r0 = r5.o
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L39
            java.lang.String r3 = r5.o
        L39:
            java.lang.String r0 = "recent"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L4d
            android.content.Context r1 = r5.a
            r0 = 2131838776(0x7f114738, float:1.9310785E38)
            java.lang.String r1 = r1.getString(r0)
        L4a:
            r5.o = r1
            return r1
        L4d:
            java.lang.String r0 = "live_admin"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L5f
            android.content.Context r1 = r5.a
            r0 = 2131837903(0x7f1143cf, float:1.9309014E38)
            java.lang.String r1 = r1.getString(r0)
            goto L4a
        L5f:
            java.lang.String r0 = "inRoom"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "inChatGroup"
            boolean r0 = r0.equals(r3)
            if (r0 != 0) goto L4a
            java.lang.String r0 = "active"
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L81
            android.content.Context r1 = r5.a
            r0 = 2131825283(0x7f111283, float:1.9283418E38)
            java.lang.String r1 = r1.getString(r0)
            goto L4a
        L81:
            java.lang.String r0 = "Friend"
            boolean r0 = r0.equals(r3)
            r2 = 2131836911(0x7f113fef, float:1.9307002E38)
            if (r0 == 0) goto L95
            int r0 = r5.s
            android.content.Context r0 = r5.a
            java.lang.String r1 = r0.getString(r2)
            goto L4a
        L95:
            if (r6 != 0) goto Lb5
            int r1 = r5.s
            if (r1 != 0) goto La2
            android.content.Context r0 = r5.a
            java.lang.String r1 = r0.getString(r2)
            goto L4a
        La2:
            if (r1 == r4) goto Lab
            r0 = 1
            if (r1 == r0) goto Lab
            r0 = 20
            if (r1 != r0) goto Lb5
        Lab:
            android.content.Context r1 = r5.a
            r0 = 2131838263(0x7f114537, float:1.9309744E38)
            java.lang.String r1 = r1.getString(r0)
            goto L4a
        Lb5:
            r1 = r3
            goto L4a
        Lb7:
            r3 = r1
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C398270Fck.LIZLLL(int):java.lang.String");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
    }

    public C398270Fck(Context context, List<String> list, List<Integer> list2) {
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.c = UIUtils.dip2Px(context, 32.0f);
        Paint paint = new Paint();
        this.d = paint;
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f0601cb));
        Paint paint2 = new Paint();
        this.e = paint2;
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.TextPrimary));
        paint2.setTextSize(UIUtils.dip2Px(context, 13.0f));
        Paint.FontMetrics fontMetrics = paint2.getFontMetrics();
        float f = fontMetrics.bottom;
        this.f = (int) (f - fontMetrics.top);
        this.g = (int) f;
        this.h = UIUtils.dip2Px(context, 16.0f);
        this.l = new Rect();
        this.i = UIUtils.dip2Px(context, 2.0f);
        this.k = ((BitmapDrawable) resources.getDrawable(R.drawable.im_relation_index_friend)).getBitmap();
        float fDip2Px = UIUtils.dip2Px(context, 16.0f);
        this.j = fDip2Px;
        this.f1559m = new Rect(0, 0, (int) fDip2Px, (int) fDip2Px);
        this.p = list;
        this.q = list2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        int iFindFirstVisibleItemPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        super.onDrawOver(canvas, recyclerView, state);
        this.f1560t = false;
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager != null && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) != -1 && iFindFirstVisibleItemPosition >= this.r) {
            int i = this.s;
            if (((i == 10 || (i != 0 && i == 12)) && linearLayoutManager.findFirstCompletelyVisibleItemPosition() == this.r) || (viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition)) == null) {
                return;
            }
            int i2 = iFindFirstVisibleItemPosition - this.r;
            View view = viewHolderFindViewHolderForAdapterPosition.itemView;
            String strLIZLLL = LIZLLL(i2);
            if (TextUtils.isEmpty(strLIZLLL)) {
                return;
            }
            boolean z = true;
            this.f1560t = true;
            this.n = false;
            if (TextUtils.equals(this.a.getString(R.string.__res_0x7f114538), strLIZLLL)) {
                this.n = true;
            }
            int i3 = i2 + 1;
            if (LIZLLL(i3) != null && !TextUtils.equals(LIZLLL(i3), strLIZLLL) && view.getHeight() + view.getTop() < this.c) {
                canvas.save();
                canvas.translate(0.0f, (view.getHeight() + view.getTop()) - this.c);
            } else {
                z = false;
            }
            this.l.set(0, 0, recyclerView.getRight() - recyclerView.getPaddingRight(), (int) (recyclerView.getPaddingTop() + this.c));
            this.d.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b, R.color.__res_0x7f060004));
            canvas.drawRect(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getRight() - recyclerView.getPaddingRight(), recyclerView.getPaddingTop() + this.c, this.d);
            float paddingLeft = view.getPaddingLeft() + this.h;
            float paddingTop = recyclerView.getPaddingTop();
            float f = this.c;
            canvas.drawText(strLIZLLL, paddingLeft, ((paddingTop + f) - ((f - this.f) / 2.0f)) - this.g, this.e);
            if (this.n) {
                this.e.getTextBounds(strLIZLLL, 0, strLIZLLL.length(), this.l);
                float paddingLeft2 = recyclerView.getPaddingLeft() + this.h + this.l.width() + this.i;
                float paddingTop2 = ((recyclerView.getPaddingTop() + ((this.c - this.f) / 2.0f)) + this.g) - this.i;
                float f2 = this.j;
                this.f1559m.set((int) paddingLeft2, (int) paddingTop2, (int) (paddingLeft2 + f2), (int) (paddingTop2 + f2));
                canvas.drawBitmap(this.k, (Rect) null, this.f1559m, this.e);
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
    }
}
