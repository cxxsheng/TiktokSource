package com.bytedance.android.livesdk.chatroom.replay.hdr;

import X.C1734306jy;
import X.C1735606kB;
import X.C1736006kF;
import X.C1736306kI;
import X.C907870Zck;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayResolutionActionSheetAdapter extends C1735606kB {
    public final ReplayResolutionActionSheet b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayResolutionActionSheetAdapter(ReplayResolutionActionSheet actionSheet) {
        super(actionSheet);
        Intrinsics.checkNotNullParameter(actionSheet, "actionSheet");
        this.b = actionSheet;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String str;
        C1734306jy c1734306jy;
        List<C1734306jy> mItems = this.b.getMItems();
        if (mItems == null || (c1734306jy = mItems.get(i)) == null || (str = c1734306jy.LIZ) == null) {
            str = "";
        }
        return C907870Zck.LIZJ(str) ? 1 : 0;
    }

    @Override // X.C1735606kB
    public final C1736006kF LLLLJI(ViewGroup viewGroup) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (this.b.isPortrait()) {
            i = R.layout.__res_0x7f0d40d6;
        } else {
            i = R.layout.__res_0x7f0d40d5;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1736306kI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C1735606kB, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((C1736006kF) viewHolder, i);
    }

    @Override // X.C1735606kB, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLJI(viewGroup);
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0238  */
    @Override // X.C1735606kB
    /* renamed from: LLLLIL */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(X.C1736006kF r17, int r18) {
        /*
            Method dump skipped, instructions count: 630
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.hdr.ReplayResolutionActionSheetAdapter.onBindViewHolder(X.06kF, int):void");
    }
}
