package X;

import Y.ADListenerS711S0100000_25;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.dialog.alert.view.DialogMultiTextView;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.contact.permission.manager.ContactDataManager;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS107S1200000_25;
import kotlin.jvm.internal.ALambdaS601S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148430fsk {
    public static final C1148430fsk LIZ = new C1148430fsk();

    @JvmStatic
    public static final AbstractDialog LIZ(final Context context, C1146020for params, final C1148410fsi c1148410fsi) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        C1148440fsl c1148440fsl = (C1148440fsl) ContactDataManager.LIZ.getValue();
        Intrinsics.checkNotNullParameter(c1148440fsl, "<this>");
        C1109330erg c1109330erg = new C1109330erg(c1148440fsl.LJI(), c1148440fsl.LJ(), c1148440fsl.LIZJ(), c1148440fsl.LIZIZ(), c1148440fsl.LIZ(), c1148440fsl.LIZLLL(), 32644);
        final String str2 = c1109330erg.LIZIZ;
        String str3 = c1109330erg.LIZ;
        final String str4 = c1109330erg.LIZLLL;
        String str5 = c1109330erg.LJ;
        boolean z = !c1109330erg.LJI;
        String str6 = c1109330erg.LJFF;
        C1146250fpE c1146250fpE = new C1146250fpE();
        Map<String, String> mobMap = params.LIZ;
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        c1146250fpE.LIZ.putAll(mobMap);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c1146250fpE.LIZLLL("has_reject_button", str);
        c1146250fpE.LIZLLL(MiPushMessage.KEY_TITLE, str3);
        final C1146020for c1146020forLIZ = c1146250fpE.LIZ();
        C1148430fsk c1148430fsk = LIZ;
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title(str3);
        duxAlertDialogBuilder.body(new StyleController() { // from class: X.040H
            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToDialog(DuxAlertDialog dialog) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
            }

            @Override // com.bytedance.dux.dialog.alert.StyleController
            public final void attachToParent(Context context2, FrameLayout parent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                LinearLayout linearLayout = new LinearLayout(context2);
                String str7 = str4;
                linearLayout.setOrientation(1);
                DialogMultiTextView dialogMultiTextView = new DialogMultiTextView(context2, null, false, 6, null);
                dialogMultiTextView.getContentTextView().setText(str7);
                dialogMultiTextView.getContentTextView().setGravity(17);
                linearLayout.addView(dialogMultiTextView);
                parent.addView(linearLayout);
            }
        });
        duxAlertDialogBuilder.LJIILL(new InterfaceC857550Xdm() { // from class: X.08ds
            @Override // X.InterfaceC857550Xdm
            public final void loadTopImg(final ImageView imageView) {
                Intrinsics.checkNotNullParameter(imageView, "imageView");
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str2);
                lightenImageRequestBuilderLoad.with(context);
                lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.08dr
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCanceled() {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onProgress(float f) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        C1275970jCS.LIZ(bitmap);
                        imageView.setImageBitmap(bitmap);
                    }
                });
            }
        }, 1);
        duxAlertDialogBuilder.positiveButton(str5, new ALambdaS601S0200000_25(c1146020forLIZ, c1148410fsi, 5));
        ALambdaS107S1200000_25 aLambdaS107S1200000_25 = new ALambdaS107S1200000_25(str6, c1146020forLIZ, c1148410fsi, 2);
        c1148430fsk.getClass();
        if (z) {
            aLambdaS107S1200000_25.invoke(duxAlertDialogBuilder);
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = duxAlertDialogBuilder;
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0fsn
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C1124250fFk.LIZ("douyin_contact_notify_show", c1146020forLIZ);
                C1148410fsi c1148410fsi2 = c1148410fsi;
                if (c1148410fsi2 != null) {
                    c1148410fsi2.LJ();
                }
            }
        };
        duxAlertDialogBuilder2.getClass();
        duxAlertDialogBuilder2.LIZIZ = onShowListener;
        duxAlertDialogBuilder2.onDismiss(new ADListenerS711S0100000_25(c1148410fsi, 2));
        duxAlertDialogBuilder2.onCancel(new DialogInterface.OnCancelListener() { // from class: X.0fsj
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                C1148410fsi c1148410fsi2 = c1148410fsi;
                if (c1148410fsi2 != null) {
                    c1148410fsi2.LIZ();
                }
                C1124250fFk.LIZ("douyin_contact_notify_close", c1146020forLIZ);
            }
        });
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder2.build();
        final DuxAlertDialog duxAlertDialog = duxAlertDialogBuild;
        duxAlertDialog.setCancelable(true);
        duxAlertDialog.setCanceledOnTouchOutside(false);
        if (LocalTest.get().isFastbotRun(context)) {
            duxAlertDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0fsm
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C1124250fFk.LIZ("douyin_contact_notify_show", c1146020forLIZ);
                    C1148410fsi c1148410fsi2 = c1148410fsi;
                    if (c1148410fsi2 != null) {
                        c1148410fsi2.LJ();
                    }
                    C1124250fFk.LIZ("douyin_contact_notify_auth", c1146020forLIZ);
                    C1148410fsi c1148410fsi3 = c1148410fsi;
                    if (c1148410fsi3 != null) {
                        c1148410fsi3.LIZIZ();
                    }
                    duxAlertDialog.dismiss();
                }
            });
        }
        return duxAlertDialogBuild;
    }
}
