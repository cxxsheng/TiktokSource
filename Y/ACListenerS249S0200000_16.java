package Y;

import X.C0RVK;
import X.C2317371Fga;
import X.C700060RRh;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.sticker.inteceptor.StickerCheckStoragePermissionInterceptor;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class ACListenerS249S0200000_16 implements DialogInterface.OnClickListener {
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

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS249S0200000_16(Object obj, StickerCheckStoragePermissionInterceptor stickerCheckStoragePermissionInterceptor, C0RVK<T> c0rvk) {
        this.$t = c0rvk;
        this.l0 = obj;
        this.l1 = stickerCheckStoragePermissionInterceptor;
    }

    public static final void onClick$0(ACListenerS249S0200000_16 aCListenerS249S0200000_16, DialogInterface dialogInterface, int i) {
        C700060RRh.LJIIIZ(((StickerCheckStoragePermissionInterceptor) aCListenerS249S0200000_16.l0).LIZIZ, (C0RVK) aCListenerS249S0200000_16.l1);
    }

    public static final void onClick$1(ACListenerS249S0200000_16 aCListenerS249S0200000_16, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ(((StickerCheckStoragePermissionInterceptor) aCListenerS249S0200000_16.l0).LIZ, "storage");
        Lazy lazy = CreativePermissionMob.LIZ;
        CreativePermissionMob.LJFF("storage", "unknown");
        C700060RRh.LJIIIZ(((StickerCheckStoragePermissionInterceptor) aCListenerS249S0200000_16.l0).LIZIZ, (C0RVK) aCListenerS249S0200000_16.l1);
    }

    public static final void onClick$2(ACListenerS249S0200000_16 aCListenerS249S0200000_16, DialogInterface dialogInterface, int i) {
        MvThemeData mvThemeData = (MvThemeData) aCListenerS249S0200000_16.l0;
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS249S0200000_16.l1;
        String key = mvThemeData.a.getId();
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C2317371Fga.LIZ, "mv_template", 0).edit();
        editorEdit.putBoolean(key, true);
        SharedPrefsEditorCompat.apply(editorEdit);
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }
}
