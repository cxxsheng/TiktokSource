package com.bytedance.android.livesdk.announcement.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AnnouncementFanGroupAdapter extends RecyclerView.Adapter<AnnouncementFanGroupViewHolder> {
    public final boolean a;
    public final String b;
    public final List<AnnouncementFanGroupInfo> c;
    public Function1<? super AnnouncementFanGroupInfo, Unit> d;
    public Function1<? super AnnouncementFanGroupInfo, Boolean> e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void setData(List<AnnouncementFanGroupInfo> list) {
        if (list != null) {
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(list);
            notifyDataSetChanged();
            return;
        }
        ALogger.e(this.b, "setData: null data");
    }

    public AnnouncementFanGroupAdapter(boolean z) {
        this.a = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnouncementFanGroupAdapter[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new ArrayList();
        this.d = AFLambdaS390S0000000_32.get$arr$(72);
        this.e = AFLambdaS390S0000000_32.get$arr$(73);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3e0c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new AnnouncementFanGroupViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS916S0100000_32(this, 128), new ALambdaS969S0100000_32(this, 9), this.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d5  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r8, int r9) {
        /*
            r7 = this;
            com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupViewHolder r8 = (com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupViewHolder) r8
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.List<com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo> r0 = r7.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r0.get(r9)
            com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo r2 = (com.bytedance.android.livesdk.announce.AnnouncementFanGroupInfo) r2
            r8.getClass()
            java.lang.String r0 = "fanGroupInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = r2.imageUrl
            r4 = 0
            if (r0 == 0) goto Ld5
            int r1 = r0.length()
            r0 = 1
            if (r1 <= 0) goto Ld5
        L25:
            java.lang.String r3 = "getValue(...)"
            if (r0 == 0) goto Lc3
            kotlin.Lazy r0 = r8.e
            java.lang.Object r6 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r3)
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            java.lang.String r0 = r2.imageUrl
            com.bytedance.android.live.base.model.ImageModel r5 = com.bytedance.android.live.base.model.ImageModel.genBy(r0)
            kotlin.Lazy r0 = r8.h
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            kotlin.Lazy r0 = r8.h
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils.LJIIL(r6, r5, r1, r0)
        L55:
            java.lang.String r6 = r2.name
            if (r6 != 0) goto L5b
            java.lang.String r6 = ""
        L5b:
            int r1 = r6.length()
            r0 = 7
            if (r1 <= r0) goto L7a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r4, r0)
            java.lang.String r0 = kotlin.text.StringsKt.substring(r6, r0)
            r1.append(r0)
            java.lang.String r0 = "..."
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L7a:
            long r1 = r2.groupNumber
            kotlin.Lazy r0 = r8.g
            java.lang.Object r5 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            android.widget.TextView r5 = (android.widget.TextView) r5
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r6)
            r0 = 40
            r4.append(r0)
            r4.append(r1)
            r0 = 41
            r4.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            r5.setText(r0)
            boolean r0 = r8.d
            if (r0 == 0) goto Lbf
            r0 = 2131108613(0x7f062305, float:1.7829838E38)
        La9:
            int r1 = X.C1621630sBy.LJ(r0)
            kotlin.Lazy r0 = r8.g
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setTextColor(r1)
            r8.h2()
            return
        Lbf:
            r0 = 2131108624(0x7f062310, float:1.782986E38)
            goto La9
        Lc3:
            kotlin.Lazy r0 = r8.e
            java.lang.Object r1 = r0.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
            com.facebook.drawee.view.SimpleDraweeView r1 = (com.facebook.drawee.view.SimpleDraweeView) r1
            r0 = 2131256890(0x7f08663a, float:1.813058E38)
            r1.setActualImageResource(r0)
            goto L55
        Ld5:
            r0 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.viewholder.AnnouncementFanGroupAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
