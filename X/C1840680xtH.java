package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0xtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840680xtH extends RecyclerView.ItemDecoration {
    public final ContactSelectListViewModel a;
    public final Context b;
    public final ContactParams c;
    public final float d;
    public final Paint e;
    public final Rect f;
    public Bitmap g;
    public VectorDrawable h;
    public final float i;
    public final Map<Integer, C1840660xtF> j;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(X.C1840660xtF r7) {
        /*
            r6 = this;
            java.lang.String r0 = "itemDecorationRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0xt6 r0 = r7.LIZLLL
            r5 = 10
            if (r0 == 0) goto L36
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r1 = r0.LIZJ
            if (r1 == 0) goto L36
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r5)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L1c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.lang.String r0 = r0.getSingleId()
            r2.add(r0)
            goto L1c
        L30:
            java.util.Set r4 = kotlin.collections.CollectionsKt.toSet(r2)
            if (r4 != 0) goto L3a
        L36:
            java.util.Set r4 = kotlin.collections.SetsKt__SetsKt.emptySet()
        L3a:
            boolean r0 = r4.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r0 = r6.a
            if (r0 == 0) goto L7b
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact>> r0 = r0.i
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L7b
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r5)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L60:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            java.lang.String r0 = r0.getSingleId()
            r2.add(r0)
            goto L60
        L74:
            boolean r0 = r2.containsAll(r4)
            if (r0 == 0) goto L7b
            return r3
        L7b:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840680xtH.LIZLLL(X.0xtF):boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        boolean z;
        AbstractC1840860xtZ abstractC1840860xtZ;
        AbstractC1840860xtZ abstractC1840860xtZ2;
        int i;
        C1840600xt9 c1840600xt9;
        String str;
        C1840600xt9 c1840600xt92;
        Integer num;
        C1840600xt9 c1840600xt93;
        C1840600xt9 c1840600xt94;
        String str2;
        String str3;
        String str4;
        C1840600xt9 c1840600xt95;
        C1840600xt9 c1840600xt96;
        C1840600xt9 c1840600xt97;
        C1840600xt9 c1840600xt98;
        C1840600xt9 c1840600xt99;
        String str5;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            if (parent.getAdapter() == null) {
                return;
            }
            RecyclerView.Adapter adapter = parent.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter");
            ((ContactSelectFragmentAdapter) adapter).getClass();
            int childCount = parent.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                int childAdapterPosition = parent.getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parent, i2));
                if (((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition)) != null) {
                    float top = r2.getTop() - UIUtils.dip2Px(C1740710vI2.LIZJ(), 8.0f);
                    C1840660xtF c1840660xtF = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                    if (c1840660xtF == null || !c1840660xtF.LIZIZ) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        float fDip2Px = UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
                        this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.__res_0x7f060198));
                        C1840660xtF c1840660xtF2 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        if (c1840660xtF2 == null || (str5 = c1840660xtF2.LIZ) == null) {
                            str5 = "";
                        }
                        c.drawText(str5, fDip2Px, top, this.e);
                    }
                    C1840660xtF c1840660xtF3 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                    VectorDrawable vectorDrawable = null;
                    if (c1840660xtF3 != null && (c1840600xt99 = c1840660xtF3.LIZJ) != null) {
                        abstractC1840860xtZ = c1840600xt99.LIZ;
                    } else {
                        abstractC1840860xtZ = null;
                    }
                    if (abstractC1840860xtZ instanceof C1840870xta) {
                        Object obj = ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        Intrinsics.checkNotNull(obj);
                        if (LIZLLL((C1840660xtF) obj)) {
                            C1840660xtF c1840660xtF4 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                            if (c1840660xtF4 != null && (c1840600xt98 = c1840660xtF4.LIZJ) != null) {
                                c1840600xt98.LIZIZ = "取消全选";
                            }
                        } else {
                            C1840660xtF c1840660xtF5 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                            if (c1840660xtF5 != null && (c1840600xt94 = c1840660xtF5.LIZJ) != null) {
                                c1840600xt94.LIZIZ = "全选";
                            }
                        }
                        this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), R.color.__res_0x7f060280));
                        this.e.setTextSize(UIUtils.dip2Px(C1740710vI2.LIZJ(), this.d));
                        Paint paint = this.e;
                        C1840660xtF c1840660xtF6 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        if (c1840660xtF6 != null && (c1840600xt97 = c1840660xtF6.LIZJ) != null) {
                            str2 = c1840600xt97.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        C1840660xtF c1840660xtF7 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        if (c1840660xtF7 != null && (c1840600xt96 = c1840660xtF7.LIZJ) != null) {
                            str3 = c1840600xt96.LIZIZ;
                        } else {
                            str3 = null;
                        }
                        Intrinsics.checkNotNull(str3);
                        paint.getTextBounds(str2, 0, str3.length(), this.f);
                        float screenWidth = (UIUtils.getScreenWidth(C1740710vI2.LIZJ()) - UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f)) - this.f.width();
                        C1840660xtF c1840660xtF8 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        if (c1840660xtF8 != null && (c1840600xt95 = c1840660xtF8.LIZJ) != null) {
                            str4 = c1840600xt95.LIZIZ;
                        } else {
                            str4 = null;
                        }
                        Intrinsics.checkNotNull(str4);
                        c.drawText(str4, screenWidth, top, this.e);
                    }
                    C1840660xtF c1840660xtF9 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                    if (c1840660xtF9 != null && c1840660xtF9.LJ) {
                        C1840660xtF c1840660xtF10 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                        if (c1840660xtF10 != null && (c1840600xt93 = c1840660xtF10.LIZJ) != null) {
                            abstractC1840860xtZ2 = c1840600xt93.LIZ;
                        } else {
                            abstractC1840860xtZ2 = null;
                        }
                        if (abstractC1840860xtZ2 instanceof AbstractC1840910xte) {
                            if (TiktokSkinHelper.isNightMode()) {
                                i = R.color.__res_0x7f061101;
                            } else {
                                i = R.color.__res_0x7f0611af;
                            }
                            this.e.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), i));
                            this.e.setTextSize(UIUtils.dip2Px(C1740710vI2.LIZJ(), this.d));
                            C1840660xtF c1840660xtF11 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                            if (c1840660xtF11 != null && (c1840600xt9 = c1840660xtF11.LIZJ) != null && (str = c1840600xt9.LIZIZ) != null) {
                                this.e.getTextBounds(str, 0, str.length(), this.f);
                                float screenWidth2 = (UIUtils.getScreenWidth(C1740710vI2.LIZJ()) - this.i) - this.f.width();
                                c.drawText(str, screenWidth2, top, this.e);
                                C1840660xtF c1840660xtF12 = (C1840660xtF) ((LinkedHashMap) this.j).get(Integer.valueOf(childAdapterPosition));
                                if (c1840660xtF12 != null && (c1840600xt92 = c1840660xtF12.LIZJ) != null && (num = c1840600xt92.LIZJ) != null) {
                                    int iIntValue = num.intValue();
                                    Drawable drawable = ContextCompat.getDrawable(this.b, iIntValue);
                                    if (drawable instanceof VectorDrawable) {
                                        vectorDrawable = (VectorDrawable) drawable;
                                    }
                                    this.h = vectorDrawable;
                                    if (vectorDrawable == null) {
                                        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(parent.getContext().getResources(), iIntValue);
                                        Paint paint2 = new Paint(3);
                                        paint2.setColorFilter(new PorterDuffColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.b.getResources(), i), PorterDuff.Mode.SRC_ATOP));
                                        c.drawBitmap(bitmapDecodeResource, (screenWidth2 - bitmapDecodeResource.getWidth()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), top - this.f.height(), paint2);
                                        this.g = bitmapDecodeResource;
                                    } else {
                                        vectorDrawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, i));
                                        float f = 4;
                                        vectorDrawable.setBounds(new Rect((int) ((screenWidth2 - vectorDrawable.getIntrinsicWidth()) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), (int) (top - this.f.height()), (int) (screenWidth2 - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), (int) ((top - this.f.height()) + vectorDrawable.getIntrinsicHeight())));
                                        vectorDrawable.draw(c);
                                        return;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.new24.mem28", "odra", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1840680xtH(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel r4, android.content.Context r5, com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter r6, com.ss.android.ugc.aweme.im.service.model.ContactParams r7) {
        /*
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "adapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3.<init>()
            r3.a = r4
            r3.b = r5
            r3.c = r7
            if (r7 == 0) goto L77
            com.ss.android.ugc.aweme.im.service.model.ListParams r0 = r7.LJIIIZ
            if (r0 == 0) goto L77
            boolean r1 = r0.LJJIII
            r0 = 1
            if (r1 != r0) goto L77
        L1e:
            r1 = 1095761920(0x41500000, float:13.0)
            if (r0 == 0) goto L2d
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r0.getShare()
            float r0 = r0.getBigFontScale()
            float r1 = r1 * r0
        L2d:
            r3.d = r1
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMVerticalSharePanelLargeModeFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6a
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r0, r1)
        L4a:
            r2.setTextSize(r0)
            r3.e = r2
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r3.f = r0
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 1098907648(0x41800000, float:16.0)
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            r3.i = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r3.j = r0
            return
        L6a:
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            float r0 = r2.getTextSize()
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
            goto L4a
        L77:
            r0 = 0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840680xtH.<init>(com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectListViewModel, android.content.Context, com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter, com.ss.android.ugc.aweme.im.service.model.ContactParams):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010d A[PHI: r14
      0x010d: PHI (r14v3 java.lang.String) = (r14v0 java.lang.String), (r14v4 java.lang.String) binds: [B:54:0x010b, B:52:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x016c A[PHI: r14
      0x016c: PHI (r14v1 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String), (r14v3 java.lang.String) binds: [B:54:0x010b, B:56:0x010f, B:58:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016e  */
    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void getItemOffsets(android.graphics.Rect r20, android.view.View r21, androidx.recyclerview.widget.RecyclerView r22, androidx.recyclerview.widget.RecyclerView.State r23) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1840680xtH.getItemOffsets(android.graphics.Rect, android.view.View, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$State):void");
    }
}
