package com.bytedance.android.live.search.impl.search.adapter;

import X.InterfaceC1485280oe3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS483S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveSearchUserAdapter extends RecyclerView.Adapter<LiveSearchUserViewHolder> {
    public List<User> a;
    public Function3<? super User, ? super LiveSearchUserViewHolder, ? super Boolean, Unit> b;
    public boolean c;
    public boolean d;
    public final String e;
    public Function1<? super User, Boolean> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public LiveSearchUserAdapter() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchUserAdapter[");
        sb.append(hashCode());
        sb.append(']');
        StringBuilderCache.release(sb);
        this.a = new ArrayList();
        this.b = AFLambdaS483S0000000_22.get$arr$(6);
        this.d = true;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        this.e = (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUser = interfaceC1485280oe3User.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) ? "0" : idString;
        this.f = AFLambdaS362S0000000_9.get$arr$(16);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3eda, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new LiveSearchUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00e1  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r16, int r17) {
        /*
            Method dump skipped, instructions count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.search.impl.search.adapter.LiveSearchUserAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
