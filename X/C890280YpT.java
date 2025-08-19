package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.music.SearchMusicPlayAllViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C890280YpT {
    public static SearchMusicPlayAllViewHolder LIZ(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3183, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SearchMusicPlayAllViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
