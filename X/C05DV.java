package X;

import Y.ACListenerS16S0200000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05DV, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05DV<T> extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final T a;
    public final C1294160jfn b;
    public final List<Field> c;
    public final Map<String, String> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C05DV(T t2, C1294160jfn typeConfig) {
        Intrinsics.checkNotNullParameter(typeConfig, "typeConfig");
        this.a = t2;
        this.b = typeConfig;
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1ba4, parent, false);
        T t2 = this.a;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C05DU(t2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.d, this.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        String strLIZLLL;
        String simpleName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C05DU) {
            Field field = (Field) ((ArrayList) this.c).get(i);
            C05DU c05du = (C05DU) holder;
            c05du.getClass();
            Intrinsics.checkNotNullParameter(field, "field");
            c05du.i = field;
            field.setAccessible(true);
            TextView textView = c05du.e;
            if (textView != null) {
                textView.setText(field.getName());
            }
            TextView textView2 = c05du.f;
            String string = null;
            if (textView2 != null) {
                Class<?> type = field.getType();
                if (type != null) {
                    simpleName = type.getSimpleName();
                } else {
                    simpleName = null;
                }
                textView2.setText(simpleName);
            }
            C1294160jfn c1294160jfn = c05du.d;
            T t2 = c05du.a;
            c1294160jfn.getClass();
            if (((ArrayList) C1294160jfn.LIZ).contains(field.getType().getName())) {
                Object obj = field.get(t2);
                if (obj != null) {
                    string = obj.toString();
                }
                strLIZLLL = C1294150jfm.LIZLLL(string);
            } else {
                Object obj2 = field.get(t2);
                if (obj2 != null) {
                    strLIZLLL = C1294150jfm.LIZLLL(GsonUtil.LJIIJJI(obj2));
                } else {
                    strLIZLLL = "";
                }
            }
            EditText editText = c05du.g;
            if (editText != null) {
                editText.setText(strLIZLLL);
            }
            c05du.h2(field);
            LinearLayout linearLayout = c05du.j;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS16S0200000_2(c05du, field, 1310));
            }
        }
    }
}
