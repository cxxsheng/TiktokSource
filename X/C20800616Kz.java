package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.CollectionCardImageView;

/* renamed from: X.16Kz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20800616Kz extends RecyclerView.ViewHolder {
    public final CollectionCardImageView a;
    public final CollectionCardImageView b;
    public final CollectionCardImageView c;
    public final DmtTextView d;
    public final DmtTextView e;

    public C20800616Kz(View view, boolean z) {
        super(view);
        CollectionCardImageView collectionCardImageView = (CollectionCardImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7a);
        this.a = collectionCardImageView;
        CollectionCardImageView collectionCardImageView2 = (CollectionCardImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7b);
        this.b = collectionCardImageView2;
        CollectionCardImageView collectionCardImageView3 = (CollectionCardImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7c);
        this.c = collectionCardImageView3;
        collectionCardImageView.setIsSquare(z);
        collectionCardImageView2.setIsSquare(z);
        collectionCardImageView3.setIsSquare(z);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwd);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uwe);
    }
}
