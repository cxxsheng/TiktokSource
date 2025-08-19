package X;

import Y.ACListenerS7S0101000_2;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.05Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1389105Pa extends RecyclerView.Adapter<C1243404mz> {
    public final List<File> a;
    public final Function1<Integer, Unit> b;
    public final Function1<Integer, Unit> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<File> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0fb6, parent, false);
        Function1<Integer, Unit> function1 = this.b;
        Function1<Integer, Unit> function12 = this.c;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1243404mz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, function1, function12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        String strSubstring;
        int iLastIndexOf$default;
        C1243404mz holder = (C1243404mz) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<File> list = this.a;
        if (list != null) {
            File file = list.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(file, "file");
            DmtTextView dmtTextView = holder.c;
            String name = file.getName();
            if (name != null && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) name, ".", 0, false, 6, (Object) null)) > 0) {
                strSubstring = name.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            dmtTextView.setText(strSubstring);
            DmtTextView dmtTextView2 = holder.d;
            Locale locale = Locale.getDefault();
            String string = holder.itemView.getContext().getResources().getString(R.string.__res_0x7f112bae);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(locale, string, Arrays.copyOf(new Object[]{new SimpleDateFormat("yyyy.MM.dd HH:mm:ss", Locale.getDefault()).format(new Date(file.lastModified()))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            dmtTextView2.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.e, new ACListenerS7S0101000_2(i, holder, 25));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS7S0101000_2(i, holder, 26));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1389105Pa(List<File> list, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12) {
        this.a = list;
        this.b = function1;
        this.c = function12;
    }
}
