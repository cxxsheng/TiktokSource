package X;

import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1279004sj extends RecyclerView.Adapter<C1279204sl> {
    public final List<C392701Xu> a;
    public final Function0<Unit> b;
    public final ArrayList<Integer> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1279004sj(List<C392701Xu> data, Function0<Unit> onCheckedChange) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        this.a = data;
        this.b = onCheckedChange;
        this.c = new ArrayList<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0279, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1279204sl c1279204sl = new C1279204sl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(c1279204sl, 4426));
        return c1279204sl;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        C1279204sl holder = (C1279204sl) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C392701Xu c392701Xu = this.a.get(i);
        TextView textView = holder.a;
        if (textView != null) {
            c392701Xu.getClass();
            textView.setText((CharSequence) null);
        }
        c392701Xu.getClass();
        if (TextUtils.isEmpty(null)) {
            TextView textView2 = holder.b;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            TextView textView3 = holder.b;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = holder.b;
            if (textView4 != null) {
                textView4.setText((CharSequence) null);
            }
        }
        CheckBox checkBox = holder.c;
        if (checkBox != null) {
            checkBox.setChecked(this.c.contains(Integer.valueOf(i)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.04sk
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    C1279004sj c1279004sj = this.a;
                    int i2 = i;
                    if (z) {
                        if (!c1279004sj.c.contains(Integer.valueOf(i2))) {
                            c1279004sj.c.add(Integer.valueOf(i2));
                        }
                    } else {
                        c1279004sj.c.remove(Integer.valueOf(i2));
                    }
                    c1279004sj.b.invoke();
                }
            });
        }
    }
}
