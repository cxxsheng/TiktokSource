package X;

import android.content.DialogInterface;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.HostLocationService;
import org.json.JSONException;

/* renamed from: X.15Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class DialogInterfaceOnClickListenerC20550415Mt implements DialogInterface.OnClickListener {
    static {
        new DialogInterfaceOnClickListenerC20550415Mt();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        HostLocationService.a.LIZ(null, 0);
        dialogInterface.dismiss();
    }
}
