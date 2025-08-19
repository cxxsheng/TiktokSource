package Y;

import android.content.DialogInterface;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.android.annie.business.web.AnnieXLiveWebChromeClient;
import com.bytedance.ies.bullet.secure.WebViewPermissionKeva;
import com.bytedance.ies.bullet.service.base.web.IPermissionRequest;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultBulletWebChromeClient;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes26.dex */
public class ACListenerS3S0600000_31 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S0600000_31 aCListenerS3S0600000_31, DialogInterface dialogInterface, int i) {
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    Lazy lazy = WebViewPermissionKeva.LIZ;
                    WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, true, false);
                    ((AnnieXLiveWebChromeClient) aCListenerS3S0600000_31.l3).LJII((AppCompatActivity) aCListenerS3S0600000_31.l4, (List) aCListenerS3S0600000_31.l5, (IPermissionRequest) aCListenerS3S0600000_31.l2);
                }
            } else {
                Lazy lazy2 = WebViewPermissionKeva.LIZ;
                WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, false, false);
                ((IPermissionRequest) aCListenerS3S0600000_31.l2).deny();
            }
        } else {
            Lazy lazy3 = WebViewPermissionKeva.LIZ;
            WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, true, true);
            ((AnnieXLiveWebChromeClient) aCListenerS3S0600000_31.l3).LJII((AppCompatActivity) aCListenerS3S0600000_31.l4, (List) aCListenerS3S0600000_31.l5, (IPermissionRequest) aCListenerS3S0600000_31.l2);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS3S0600000_31 aCListenerS3S0600000_31, DialogInterface dialogInterface, int i) {
        if (i != -3) {
            if (i != -2) {
                if (i == -1) {
                    Lazy lazy = WebViewPermissionKeva.LIZ;
                    WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, true, false);
                    ((DefaultBulletWebChromeClient) aCListenerS3S0600000_31.l3).LJII((AppCompatActivity) aCListenerS3S0600000_31.l4, (List) aCListenerS3S0600000_31.l5, (IPermissionRequest) aCListenerS3S0600000_31.l2);
                }
            } else {
                Lazy lazy2 = WebViewPermissionKeva.LIZ;
                WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, false, false);
                ((IPermissionRequest) aCListenerS3S0600000_31.l2).deny();
            }
        } else {
            Lazy lazy3 = WebViewPermissionKeva.LIZ;
            WebViewPermissionKeva.LIZLLL((Uri) aCListenerS3S0600000_31.l0, (List) aCListenerS3S0600000_31.l1, true, true);
            ((DefaultBulletWebChromeClient) aCListenerS3S0600000_31.l3).LJII((AppCompatActivity) aCListenerS3S0600000_31.l4, (List) aCListenerS3S0600000_31.l5, (IPermissionRequest) aCListenerS3S0600000_31.l2);
        }
        dialogInterface.dismiss();
    }

    public ACListenerS3S0600000_31(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj5;
        this.l2 = obj4;
        this.l3 = obj3;
        this.l4 = obj2;
        this.l5 = obj6;
    }
}
