package X;

import Y.ACListenerS562S0100000_42;
import android.content.DialogInterface;
import android.view.View;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.AddressInfo;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;

/* renamed from: X.16bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20850216bh extends DebounceOnClickListener {
    public final /* synthetic */ AddressInfo a;
    public final /* synthetic */ InterfaceC20850416bj b;
    public final /* synthetic */ C20850116bg c;

    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
    public final void doClick(View view) {
        DmtDialog.Builder builder = new DmtDialog.Builder(this.c.j);
        builder.setMessage(R.string.__res_0x7f110309);
        builder.setPositiveButton(R.string.__res_0x7f11230c, new ACListenerS562S0100000_42(this, 21));
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.create().showDmtDialog();
    }

    public C20850216bh(C20850116bg c20850116bg, AddressInfo addressInfo, C20850316bi c20850316bi) {
        this.c = c20850116bg;
        this.a = addressInfo;
        this.b = c20850316bi;
    }
}
