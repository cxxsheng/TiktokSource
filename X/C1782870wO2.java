package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782870wO2 extends BaseAdapter {
    public final Context a;
    public final List<C1782900wO5> b;
    public final Function1<C1782890wO4, Unit> c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.b.get(i).LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1782870wO2(Context context, List<C1782900wO5> dataList, Function1<? super C1782890wO4, Unit> itemClickCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(itemClickCallback, "itemClickCallback");
        this.a = context;
        this.b = dataList;
        this.c = itemClickCallback;
    }

    @Override // android.widget.Adapter
    public final View getView(final int i, View view, ViewGroup viewGroup) {
        String str;
        float f;
        TextView textView = new TextView(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-1, -2));
        textView.setGravity(17);
        if (this.b.size() > i) {
            str = this.b.get(i).LIZIZ;
        } else {
            str = "";
        }
        textView.setText(str);
        textView.setTextSize(2, 12.0f);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#2B2318"));
        textView.setBackgroundResource(R.drawable.__res_0x7f0817a6);
        Context context = this.a;
        float f2 = 0.0f;
        if (context != null) {
            f = (context.getResources().getDisplayMetrics().density * 8.0f) + 0.5f;
        } else {
            f = 0.0f;
        }
        int i2 = (int) f;
        Context context2 = this.a;
        if (context2 != null) {
            f2 = (context2.getResources().getDisplayMetrics().density * 8.0f) + 0.5f;
        }
        textView.setPadding(0, i2, 0, (int) f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0wO3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C1782870wO2 this$0 = this.a;
                int i3 = i;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Function1<C1782890wO4, Unit> function1 = this$0.c;
                C1782890wO4 c1782890wO4 = new C1782890wO4(0);
                c1782890wO4.LIZ = 1;
                c1782890wO4.LIZIZ = Integer.valueOf(i3);
                c1782890wO4.LIZJ = Integer.valueOf(this$0.b.get(i3).LIZ);
                c1782890wO4.LIZLLL = this$0.b.get(i3).LIZIZ;
                function1.invoke(c1782890wO4);
            }
        });
        return textView;
    }
}
