package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R1Y, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R1Y extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<C693240R1b> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<C693240R1b> list = this.a;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolList");
            list = null;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e6c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0R1Z(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C0R1Z) && i >= 0) {
            List<C693240R1b> list = this.a;
            List<C693240R1b> list2 = null;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolList");
                list = null;
            }
            if (i < list.size()) {
                C0R1Z c0r1z = (C0R1Z) holder;
                List<C693240R1b> list3 = this.a;
                if (list3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolList");
                } else {
                    list2 = list3;
                }
                final C693240R1b data = list2.get(i);
                c0r1z.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                c0r1z.a.setText(data.LIZIZ);
                c0r1z.b.setImageResource(data.LIZJ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0r1z.itemView, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0R1a
                    {
                        super(LivePhotoEditExperiments.DEFAULT, 2);
                    }

                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        data.LIZLLL.onClick(v);
                    }
                });
            }
        }
    }
}
