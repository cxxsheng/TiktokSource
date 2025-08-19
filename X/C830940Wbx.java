package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.live.photoviewer.game.PhotoViewerDialogActivity;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.live.photoviewer.transition.PhotoViewerDialog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0Wbx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830940Wbx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, ArrayList arrayList, int i, View view, String str, PhotoViewerListener photoViewerListener, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        if ((i2 & 8) != 0) {
            view = null;
        }
        if ((i2 & 16) != 0) {
            str = "";
        }
        if ((i2 & 32) != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((i2 & 64) != 0) {
            photoViewerListener = null;
        }
        if ((i2 & 128) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            PhotoViewerDialog photoViewerDialog = new PhotoViewerDialog(context);
            photoViewerDialog.setAdapter(new C834200WhD(context, arrayList, null));
            if (view != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            photoViewerDialog.setNeedEnterAnimation(z3);
            Iterator it = arrayList.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                if (((PVMediaModel) it.next()).b == 2) {
                    i3++;
                }
            }
            photoViewerDialog.setCacheSize(i3);
            if (view != null) {
                photoViewerDialog.showAnimated(i, view, new int[]{view.getHeight(), view.getWidth()});
                return;
            } else {
                PhotoViewerDialog.show$default(photoViewerDialog, i, null, 2, null);
                return;
            }
        }
        Intent intent = new Intent(context, (Class<?>) PhotoViewerDialogActivity.class);
        intent.putExtra("position", i);
        intent.putExtra("total", arrayList.size());
        intent.putExtra(MiPushMessage.KEY_TITLE, str);
        intent.putParcelableArrayListExtra("model_list", arrayList);
        intent.putExtra("show_back", z2);
        if (photoViewerListener != null) {
            C830970Wc0.LIZ = new SoftReference<>(photoViewerListener);
        }
        if (view != null) {
            intent.putExtra("start_rect", C2243808jx.LIZ(view, new int[]{view.getHeight(), view.getWidth()}));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
