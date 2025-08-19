package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;

/* renamed from: X.10cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19329410cz extends RecyclerView.ViewHolder {
    public final DmtTextView a;
    public final /* synthetic */ ContactsActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19329410cz(ContactsActivity contactsActivity, View view) {
        super(view);
        this.b = contactsActivity;
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3o__res_0x7f0ac0c4);
    }
}
