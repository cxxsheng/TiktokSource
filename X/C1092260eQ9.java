package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eQ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092260eQ9 extends C0QXI<C1092460eQT> {
    public static boolean b;
    public final List<C1092540eQb> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public C1092260eQ9(List<C1092540eQb> list) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d091e, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1092460eQT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        C1092460eQT viewHolder2 = (C1092460eQT) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        C1092540eQb item = (C1092540eQb) ((ArrayList) this.a).get(i);
        int size = ((ArrayList) this.a).size();
        viewHolder2.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        ImageView imageView = viewHolder2.a;
        if (imageView != null) {
            imageView.setImageResource(item.a.LIZ);
        }
        TextView textView = viewHolder2.b;
        if (textView != null) {
            CharSequence text = item.a.LJ;
            if (StringsKt__StringsKt.isBlank(text)) {
                text = viewHolder2.itemView.getContext().getResources().getText(item.a.LIZIZ);
            }
            textView.setText(text);
        }
        View view = viewHolder2.itemView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(item, 4635));
        }
        if (!b) {
            OptionAction optionAction = item.b;
            if (optionAction instanceof InterfaceC928680aAJ) {
                optionAction.LIZJ(AFLambdaS356S0000000_4.get$arr$(320));
                b = true;
            }
        }
        if (i == 0) {
            View view2 = viewHolder2.itemView;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.__res_0x7f0812f6);
                return;
            }
            return;
        }
        if (i == size - 1) {
            View view3 = viewHolder2.itemView;
            if (view3 == null) {
                return;
            }
            view3.setBackgroundResource(R.drawable.__res_0x7f0812f8);
            return;
        }
        View view4 = viewHolder2.itemView;
        if (view4 == null) {
            return;
        }
        view4.setBackgroundColor(-1);
    }
}
