package X;

import Y.ACListenerS547S0100000_20;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.bdpplatform.service.ui.dialog.AlertDialog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0WVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828540WVl {
    public static void LIZ(final Context context, final String[] strArr, String str, String str2, final InterfaceC828610WVs interfaceC828610WVs) {
        if (!(context instanceof Activity)) {
            return;
        }
        Activity activity = (Activity) context;
        C828580WVp c828580WVp = new C828580WVp(activity);
        if (!TextUtils.isEmpty(str2)) {
            c828580WVp.LIZ.LIZJ = str2;
        }
        if (!TextUtils.isEmpty(str) && UIUtils.isColor(str)) {
            final int rGBAColor = UIUtils.parseRGBAColor(str, context.getResources().getString(R.color.__res_0x7f060469));
            ArrayAdapter<String> arrayAdapter = new ArrayAdapter<String>(context, strArr, rGBAColor) { // from class: X.0WVi
                public final LayoutInflater a;
                public final int b;

                {
                    super(context, R.id.bts, strArr);
                    this.a = (LayoutInflater) context.getSystemService("layout_inflater");
                    this.b = rGBAColor;
                }

                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
                    TextView textView;
                    if (view == null) {
                        view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d0583, viewGroup, false);
                        textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bts);
                        view.setTag(textView);
                    } else {
                        textView = (TextView) view.getTag();
                    }
                    textView.setTextColor(this.b);
                    return super.getView(i, view, viewGroup);
                }
            };
            ACListenerS547S0100000_20 aCListenerS547S0100000_20 = new ACListenerS547S0100000_20(interfaceC828610WVs, 2);
            C828550WVm c828550WVm = c828580WVp.LIZ;
            c828550WVm.LJFF = arrayAdapter;
            c828550WVm.LJI = aCListenerS547S0100000_20;
        } else {
            ACListenerS547S0100000_20 aCListenerS547S0100000_202 = new ACListenerS547S0100000_20(interfaceC828610WVs, 3);
            C828550WVm c828550WVm2 = c828580WVp.LIZ;
            c828550WVm2.LJ = strArr;
            c828550WVm2.LJI = aCListenerS547S0100000_202;
        }
        c828580WVp.LIZ.LIZLLL = new DialogInterface.OnCancelListener() { // from class: X.0WVr
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                InterfaceC828610WVs interfaceC828610WVs2 = interfaceC828610WVs;
                if (interfaceC828610WVs2 != null) {
                    interfaceC828610WVs2.onCancel();
                }
            }
        };
        AlertDialog alertDialog = new AlertDialog(c828580WVp.LIZ.LIZ);
        final C828550WVm c828550WVm3 = c828580WVp.LIZ;
        final C828530WVk c828530WVk = alertDialog.mAlert;
        CharSequence charSequence = c828550WVm3.LIZJ;
        if (charSequence != null) {
            c828530WVk.LIZLLL = charSequence;
            TextView textView = c828530WVk.LJJII;
            if (textView != null) {
                textView.setText(charSequence);
            }
        }
        if (c828550WVm3.LJ != null || c828550WVm3.LJFF != null) {
            ListView listView = (ListView) c828550WVm3.LIZIZ.inflate(c828530WVk.LJJIJ, (ViewGroup) null);
            final int i = c828530WVk.LJJIJIIJI;
            ListAdapter listAdapter = c828550WVm3.LJFF;
            if (listAdapter == null) {
                final Activity activity2 = c828550WVm3.LIZ;
                final CharSequence[] charSequenceArr = c828550WVm3.LJ;
                listAdapter = new ArrayAdapter<CharSequence>(activity2, i, charSequenceArr) { // from class: X.0WVe
                    @Override // android.widget.ArrayAdapter, android.widget.Adapter
                    public final long getItemId(int i2) {
                        return i2;
                    }

                    @Override // android.widget.BaseAdapter, android.widget.Adapter
                    public final boolean hasStableIds() {
                        return true;
                    }
                };
            }
            c828530WVk.LJJIIJZLJL = listAdapter;
            c828530WVk.LJJIIZ = -1;
            if (c828550WVm3.LJI != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, new AdapterView.OnItemClickListener() { // from class: X.0WHH
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
                        c828550WVm3.LJI.onClick(c828530WVk.LIZIZ, i2);
                        c828550WVm3.getClass();
                        c828530WVk.LIZIZ.dismiss();
                    }
                });
            }
            c828530WVk.LJFF = listView;
        }
        c828580WVp.LIZ.getClass();
        alertDialog.setCancelable(true);
        c828580WVp.LIZ.getClass();
        alertDialog.setCanceledOnTouchOutside(true);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(alertDialog, c828580WVp.LIZ.LIZLLL);
        c828580WVp.LIZ.getClass();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(alertDialog, null);
        c828580WVp.LIZ.getClass();
        alertDialog.setCanceledOnTouchOutside(true);
        if (!activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        }
    }
}
