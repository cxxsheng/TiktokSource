package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUZ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUZ implements C0WEF {
    public final View LIZ;
    public final TextView LIZIZ;
    public final RecyclerView LIZJ;
    public C826780WOr LIZLLL;
    public SearchAdData LJ;

    public C0YUZ(View contentView) {
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
        this.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.xd);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.c_1_res_0x7f0a19af);
        this.LIZJ = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(contentView.getContext(), 0, false));
    }

    @Override // X.C0WEF
    public final void LIZ(int i) {
        Long lValueOf;
        SearchAdData searchAdData = this.LJ;
        String str = null;
        if (searchAdData != null) {
            lValueOf = Long.valueOf(searchAdData.id);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MiPushMessage.KEY_TOPIC);
        sb.append(i + 1);
        String strRelease = StringBuilderCache.release(sb);
        SearchAdData searchAdData2 = this.LJ;
        if (searchAdData2 != null) {
            str = searchAdData2.logExtra;
        }
        C0YUT.LIZIZ("otherclick", strValueOf, strRelease, str);
    }

    @Override // X.C0WEF
    public final void LIZIZ(int i) {
        Long lValueOf;
        SearchAdData searchAdData = this.LJ;
        String str = null;
        if (searchAdData != null) {
            lValueOf = Long.valueOf(searchAdData.id);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MiPushMessage.KEY_TOPIC);
        sb.append(i + 1);
        String strRelease = StringBuilderCache.release(sb);
        SearchAdData searchAdData2 = this.LJ;
        if (searchAdData2 != null) {
            str = searchAdData2.logExtra;
        }
        C0YUT.LIZIZ("othershow", strValueOf, strRelease, str);
    }
}
