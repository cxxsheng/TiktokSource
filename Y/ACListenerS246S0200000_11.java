package Y;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.View;
import android.webkit.PermissionRequest;
import android.widget.EditText;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.debug.ProjectSettingsActivity;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* loaded from: classes4.dex */
public class ACListenerS246S0200000_11 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS246S0200000_11(ACListenerS20S0200000_7 aCListenerS20S0200000_7, View view, int i) {
        this.$t = i;
        this.l1 = aCListenerS20S0200000_7;
        this.l0 = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS246S0200000_11(PermissionRequest permissionRequest, PermissionRequest permissionRequest2, List<String> list) {
        this.$t = list;
        if (1 - list != 0) {
            this.l0 = permissionRequest;
            this.l1 = permissionRequest2;
        } else {
            this.l0 = permissionRequest;
            this.l1 = permissionRequest2;
        }
    }

    public static final void onClick$0(ACListenerS246S0200000_11 aCListenerS246S0200000_11, DialogInterface dialogInterface, int i) {
        String string;
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aCListenerS246S0200000_11.l0, R.id.q2r);
        if (editText != null) {
            string = editText.getText().toString();
        } else {
            string = "nihao";
        }
        SharedPreferences sharedPreferences = BdpAppKVUtil.getInstance().getSharedPreferences((ProjectSettingsActivity) ((ACListenerS20S0200000_7) aCListenerS246S0200000_11.l1).l1, string);
        if (sharedPreferences != null && sharedPreferences.getAll().size() != 0) {
            sharedPreferences.edit().clear().commit();
            if (sharedPreferences.getAll().size() == 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectSettingsActivity) ((ACListenerS20S0200000_7) aCListenerS246S0200000_11.l1).l1, "clear success", 0));
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText((ProjectSettingsActivity) ((ACListenerS20S0200000_7) aCListenerS246S0200000_11.l1).l1, "empty sp, no need to clear", 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS246S0200000_11 r9, android.content.DialogInterface r10, int r11) {
        /*
            java.lang.Object r6 = r9.l0
            android.webkit.PermissionRequest r6 = (android.webkit.PermissionRequest) r6
            if (r6 == 0) goto L4f
            java.lang.Object r1 = r9.l1
            java.util.List r1 = (java.util.List) r1
            r3 = 0
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r2 = 102605(0x190cd, float:1.4378E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L53
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r7[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L53
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "([Ljava/lang/String;)V"
            r9.<init>(r3, r0)
            r0 = -1171140144(0xffffffffba31d1d0, float:-6.7832787E-4)
            r9.setHashTokenValue(r0)
            r9.psm = r3
            r3 = 102605(0x190cd, float:1.4378E-40)
            java.lang.String r4 = "android/webkit/PermissionRequest"
            java.lang.String r5 = "grant"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L53
        L4f:
            r10.dismiss()
            return
        L53:
            r6.grant(r1)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS246S0200000_11.onClick$1(Y.ACListenerS246S0200000_11, android.content.DialogInterface, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS246S0200000_11 r9, android.content.DialogInterface r10, int r11) {
        /*
            java.lang.Object r6 = r9.l0
            android.webkit.PermissionRequest r6 = (android.webkit.PermissionRequest) r6
            java.lang.Object r1 = r9.l1
            java.util.List r1 = (java.util.List) r1
            java.lang.String r0 = "$permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            if (r6 == 0) goto L54
            r3 = 0
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            r2 = 102605(0x190cd, float:1.4378E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L58
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r7[r3] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L58
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "([Ljava/lang/String;)V"
            r9.<init>(r3, r0)
            r0 = 859760232(0x333ee668, float:4.4447376E-8)
            r9.setHashTokenValue(r0)
            r9.psm = r3
            r3 = 102605(0x190cd, float:1.4378E-40)
            java.lang.String r4 = "android/webkit/PermissionRequest"
            java.lang.String r5 = "grant"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L58
        L54:
            r10.dismiss()
            return
        L58:
            r6.grant(r1)
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS246S0200000_11.onClick$2(Y.ACListenerS246S0200000_11, android.content.DialogInterface, int):void");
    }
}
