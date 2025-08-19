package X;

import Y.ACListenerS41S0200000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.widget.MayaAsyncImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362010lRE extends AbstractC1362050lRI<Emoji> {
    public final MayaAsyncImageView b;
    public Emoji c;
    public final int d;
    public final int e;
    public final /* synthetic */ C1362040lRH f;

    @Override // X.AbstractC1362050lRI
    public final void h2(int i, List list) {
        Emoji emoji;
        String displayName;
        UrlModel staticUrl;
        String uri = null;
        if (list != null) {
            emoji = (Emoji) ((ArrayList) list).get(i);
        } else {
            emoji = null;
        }
        this.c = emoji;
        this.b.setPlaceHolderImage(R.drawable.__res_0x7f08755e);
        MayaAsyncImageView mayaAsyncImageView = this.b;
        StringBuilder sb = StringBuilderCache.get();
        Emoji emoji2 = this.c;
        if (emoji2 != null) {
            displayName = emoji2.getDisplayName();
        } else {
            displayName = null;
        }
        sb.append(displayName);
        sb.append(this.f.c.getResources().getString(R.string.__res_0x7f11b9c8));
        mayaAsyncImageView.setContentDescription(StringBuilderCache.release(sb));
        Emoji emoji3 = this.c;
        if (emoji3 != null && emoji3.getStaticUrl() != null) {
            MayaAsyncImageView mayaAsyncImageView2 = this.b;
            Emoji emoji4 = this.c;
            if (emoji4 != null && (staticUrl = emoji4.getStaticUrl()) != null) {
                uri = staticUrl.getUri();
            }
            mayaAsyncImageView2.LJI(Integer.valueOf(this.d), Integer.valueOf(this.e), uri);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS41S0200000_29(this.f, this, 5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1362010lRE(C1362040lRH c1362040lRH, Context context, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4556, parent, false));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f = c1362040lRH;
        this.b = (MayaAsyncImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._5dd_res_0x7f0acb83);
        this.d = C1814130xCS.LIZ(40).intValue();
        this.e = C1814130xCS.LIZ(40).intValue();
    }
}
