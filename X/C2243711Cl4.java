package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1Cl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243711Cl4 extends RecyclerView.Adapter<C2239631CeU> {
    public final Context a;
    public final List<C2243731Cl6> b = new ArrayList();
    public final ClipboardManager c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C2243711Cl4(Context context) {
        this.a = context;
        if (context != null) {
            this.c = (ClipboardManager) context.getSystemService("clipboard");
        }
    }

    public final void LLLLIL(C2243731Cl6 c2243731Cl6) {
        if (c2243731Cl6 != null && !TextUtils.isEmpty(c2243731Cl6.LIZIZ)) {
            String str = c2243731Cl6.LIZIZ;
            String str2 = c2243731Cl6.LIZJ;
            C2243731Cl6 c2243731Cl6LLLLJI = LLLLJI(str);
            if (c2243731Cl6LLLLJI == null) {
                ((ArrayList) this.b).add(c2243731Cl6);
                notifyDataSetChanged();
            } else {
                if (str2.equals(c2243731Cl6LLLLJI.LIZJ)) {
                    return;
                }
                ((ArrayList) this.b).set(((ArrayList) this.b).indexOf(c2243731Cl6LLLLJI), c2243731Cl6);
                notifyDataSetChanged();
            }
        }
    }

    public final C2243731Cl6 LLLLJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            C2243731Cl6 c2243731Cl6 = (C2243731Cl6) it.next();
            if (c2243731Cl6.LIZIZ.equals(str)) {
                return c2243731Cl6;
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C2239631CeU(LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1e66, (ViewGroup) null));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final TextView textView = ((C2239631CeU) viewHolder).a;
        if (textView != null) {
            C2243731Cl6 c2243731Cl6 = (C2243731Cl6) ((ArrayList) this.b).get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2243731Cl6.LIZIZ);
            sb.append(": ");
            sb.append(c2243731Cl6.LIZJ);
            textView.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.1Cl3
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    C2243711Cl4 c2243711Cl4 = this.a;
                    TextView textView2 = textView;
                    if (c2243711Cl4.c == null) {
                        return false;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip(c2243711Cl4.c, ClipData.newPlainText("NormalItem", textView2.getText()));
                    ((IUtilsCommonService) ServiceManager.getService(IUtilsCommonService.class)).showSystemToast(c2243711Cl4.a.getResources().getString(R.string.__res_0x7f11a9ef), 80);
                    return true;
                }
            });
        }
    }
}
