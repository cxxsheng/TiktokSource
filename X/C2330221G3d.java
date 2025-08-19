package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ixigua.videomanage.entity.CreateVideoItem;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.1G3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330221G3d extends RecyclerView.Adapter<C2330231G3e> {
    public final LayoutInflater a;
    public final CreateVideoItem b;
    public final List<String> c;
    public final Context d;
    public final String e;
    public final int f;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0026, code lost:
    
        if (r5 != 14) goto L20;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemCount() {
        /*
            r8 = this;
            com.ixigua.videomanage.entity.CreateVideoItem r1 = r8.b
            r7 = 0
            if (r1 != 0) goto L6
            return r7
        L6:
            java.util.List<java.lang.String> r0 = r8.c
            if (r0 != 0) goto L3a
            int r6 = r1.mStatus
            int r5 = r1.mDYStatus
            r4 = 3
            r3 = 6
            r2 = 1
            if (r6 != r5) goto L18
            if (r6 == r3) goto L17
            if (r6 != r4) goto L18
        L17:
            return r2
        L18:
            if (r6 == r5) goto L28
            r1 = 5
            r0 = 2
            if (r5 == r0) goto L36
            if (r5 == r4) goto L35
            if (r5 == r1) goto L32
            if (r5 == r3) goto L35
            r0 = 14
            if (r5 == r0) goto L35
        L28:
            if (r6 == r3) goto L31
            if (r6 == r4) goto L31
            r0 = 12
            if (r6 == r0) goto L31
            return r7
        L31:
            return r2
        L32:
            if (r6 != r0) goto L35
            return r7
        L35:
            return r2
        L36:
            if (r6 != r1) goto L39
            return r7
        L39:
            return r2
        L3a:
            int r0 = r0.size()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2330221G3d.getItemCount():int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C2330231G3e(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d4437, viewGroup, false));
    }

    public C2330221G3d(Context context, CreateVideoItem createVideoItem) {
        Context application = C1345780l13.LIZ().getApplication();
        this.d = application;
        this.e = application.getResources().getString(R.string.__res_0x7f11b708);
        this.f = 12;
        this.a = LayoutInflater.from(context);
        this.b = createVideoItem;
        this.c = createVideoItem.mStatusDesc;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0078, code lost:
    
        if (r12 != 12) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02ce  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r23, int r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2330221G3d.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLLIL(android.text.SpannableStringBuilder r11, int r12, java.lang.String r13, int r14, int r15) {
        /*
            r10 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r6 = 0
            if (r0 == 0) goto L8
            return r6
        L8:
            r1 = 2
            r3 = 1
            r0 = 33
            if (r12 == r1) goto L24
            r1 = 3
            if (r12 == r1) goto L84
            r1 = 6
            if (r12 == r1) goto L5b
            r1 = 7
            if (r12 == r1) goto L5b
            r1 = 10
            if (r12 == r1) goto L5b
            r1 = 12
            if (r12 == r1) goto L5b
            r1 = 14
            if (r12 == r1) goto L24
        L23:
            return r6
        L24:
            com.ixigua.videomanage.entity.CreateVideoItem r2 = r10.b
            boolean r1 = r2.mIsRewardAuthor
            if (r1 != 0) goto L2e
            boolean r1 = r2.mIsRewardProject
            if (r1 == 0) goto L23
        L2e:
            boolean r1 = r2.mHasDYItemData
            if (r1 == 0) goto L23
            r11.append(r13)
            android.text.style.TextAppearanceSpan r4 = new android.text.style.TextAppearanceSpan
            r5 = 0
            android.content.Context r2 = r10.d
            int r1 = r10.f
            float r1 = (float) r1
            float r1 = com.bytedance.common.utility.UIUtils.sp2px(r2, r1)
            int r7 = (int) r1
            android.content.Context r1 = r10.d
            android.content.res.Resources r2 = r1.getResources()
            r1 = 2131109043(0x7f0624b3, float:1.783071E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r2, r1)
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r1)
            r9 = r5
            r4.<init>(r5, r6, r7, r8, r9)
            r11.setSpan(r4, r14, r15, r0)
            return r3
        L5b:
            r11.append(r13)
            android.text.style.TextAppearanceSpan r4 = new android.text.style.TextAppearanceSpan
            r5 = 0
            android.content.Context r2 = r10.d
            int r1 = r10.f
            float r1 = (float) r1
            float r1 = com.bytedance.common.utility.UIUtils.sp2px(r2, r1)
            int r7 = (int) r1
            android.content.Context r1 = r10.d
            android.content.res.Resources r2 = r1.getResources()
            r1 = 2131109055(0x7f0624bf, float:1.7830735E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r2, r1)
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r1)
            r9 = r5
            r4.<init>(r5, r6, r7, r8, r9)
            r11.setSpan(r4, r14, r15, r0)
            return r3
        L84:
            r11.append(r13)
            android.text.style.TextAppearanceSpan r4 = new android.text.style.TextAppearanceSpan
            r5 = 0
            r6 = 0
            android.content.Context r2 = r10.d
            int r1 = r10.f
            float r1 = (float) r1
            float r1 = com.bytedance.common.utility.UIUtils.sp2px(r2, r1)
            int r7 = (int) r1
            android.content.Context r1 = r10.d
            android.content.res.Resources r2 = r1.getResources()
            r1 = 2131109053(0x7f0624bd, float:1.783073E38)
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r2, r1)
            android.content.res.ColorStateList r8 = android.content.res.ColorStateList.valueOf(r1)
            r9 = r5
            r4.<init>(r5, r6, r7, r8, r9)
            r11.setSpan(r4, r14, r15, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2330221G3d.LLLLIL(android.text.SpannableStringBuilder, int, java.lang.String, int, int):boolean");
    }
}
