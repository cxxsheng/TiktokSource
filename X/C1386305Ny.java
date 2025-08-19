package X;

import Y.ACListenerS1S0201000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import java.util.List;
import kotlin.jvm.internal.ALambdaS57S0201000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1386305Ny extends RecyclerView.Adapter<C1386405Nz> {
    public final List<String> a;
    public final MutableLiveData<String> b;
    public final LifecycleOwner c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2aa6, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1386405Nz(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1386405Nz holder = (C1386405Nz) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.b.setText(holder.f.a.get(i));
        if (i == 0) {
            holder.c.setChecked(true);
            C1386305Ny c1386305Ny = holder.f;
            c1386305Ny.b.setValue(c1386305Ny.a.get(i));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS1S0201000_2(i, holder, holder.f, 45));
        C1386305Ny c1386305Ny2 = holder.f;
        c1386305Ny2.b.observe(c1386305Ny2.c, new C05O0(new ALambdaS57S0201000_2(holder, c1386305Ny2, i, 6)));
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.LIZLLL(20, holder.c);
        profileLargeFontModeUtil.LIZLLL(20, holder.d);
        profileLargeFontModeUtil.LIZLLL(20, holder.e);
        holder.b.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
    }

    public C1386305Ny(List<String> nicknameList, MutableLiveData<String> checkData, LifecycleOwner context) {
        Intrinsics.checkNotNullParameter(nicknameList, "nicknameList");
        Intrinsics.checkNotNullParameter(checkData, "checkData");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = nicknameList;
        this.b = checkData;
        this.c = context;
    }
}
