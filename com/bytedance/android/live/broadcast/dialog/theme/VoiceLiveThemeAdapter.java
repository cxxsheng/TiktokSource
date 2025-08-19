package com.bytedance.android.live.broadcast.dialog.theme;

import X.C0QAB;
import X.InterfaceC310640Bzn;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.audio.VoiceLiveThemeManager;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VoiceLiveThemeAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final VoiceLiveThemeManager b;
    public final InterfaceC310640Bzn c;
    public int d;
    public String e;
    public final List<IVoiceLiveTheme> f;
    public int g;
    public boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.d;
    }

    public static IVoiceLiveTheme LLLLIL(ArrayList themeList) {
        Intrinsics.checkNotNullParameter(themeList, "themeList");
        Object obj = null;
        if (themeList.size() <= 0) {
            return null;
        }
        Iterator it = themeList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((IVoiceLiveTheme) next).getPlayMode() > 0) {
                obj = next;
                break;
            }
        }
        return (IVoiceLiveTheme) obj;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3d5e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0QAB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b3  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.theme.VoiceLiveThemeAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public VoiceLiveThemeAdapter(Context context, VoiceLiveThemeManager themeManager, InterfaceC310640Bzn interfaceC310640Bzn, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(themeManager, "themeManager");
        this.a = context;
        this.b = themeManager;
        this.c = interfaceC310640Bzn;
        this.d = i;
        this.e = str;
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.clear();
        IVoiceLiveTheme iVoiceLiveThemeLLLLIL = LLLLIL(themeManager.LJIJ(this.d));
        if (iVoiceLiveThemeLLLLIL != null) {
            iVoiceLiveThemeLLLLIL.getPlayMode();
        }
    }
}
