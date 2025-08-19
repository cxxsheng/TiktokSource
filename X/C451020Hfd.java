package X;

import com.bytedance.android.push.permission.boot.dialog.BasePermissionBootDialog;
import com.bytedance.android.push.permission.boot.dialog.DefaultPermissionDialog;
import com.bytedance.android.push.permission.boot.dialog.PopUpPermissionDialog;
import com.bytedance.android.push.permission.boot.dialog.SysPermissionDialog;
import com.bytedance.android.push.permission.boot.model.DialogType;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Hfd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451020Hfd {
    public static final C451020Hfd LIZIZ = new C451020Hfd();
    public static final List<BasePermissionBootDialog> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new DefaultPermissionDialog(), new PopUpPermissionDialog(), new SysPermissionDialog());

    public final boolean LIZ(PermissionBootRequestParam permissionBootRequestParam, DialogType dialogType, C451060Hfh c451060Hfh) {
        BasePermissionBootDialog defaultPermissionDialog;
        int i = C451090Hfk.LIZ[dialogType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    defaultPermissionDialog = null;
                } else {
                    defaultPermissionDialog = new SysPermissionDialog(permissionBootRequestParam);
                }
            } else {
                defaultPermissionDialog = new PopUpPermissionDialog(permissionBootRequestParam);
            }
        } else {
            defaultPermissionDialog = new DefaultPermissionDialog(permissionBootRequestParam);
        }
        if (defaultPermissionDialog != null) {
            if (!defaultPermissionDialog.isSupport()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showDialog failed because ");
                sb.append(defaultPermissionDialog.getDialogType());
                sb.append(" is not support");
                C0HZA.LIZIZ("PermissionBootDialogServiceImpl", StringBuilderCache.release(sb));
                return false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showDialog with ");
            sb2.append(defaultPermissionDialog.getDialogType());
            C0HZA.LIZIZ("PermissionBootDialogServiceImpl", StringBuilderCache.release(sb2));
            boolean zShowDialog = defaultPermissionDialog.showDialog(c451060Hfh);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("showDialogResult: ");
            sb3.append(zShowDialog);
            C0HZA.LIZIZ("PermissionBootDialogServiceImpl", StringBuilderCache.release(sb3));
            return zShowDialog;
        }
        C0HZA.LIZIZ("PermissionBootDialogServiceImpl", "showDialog failed because dialog type is null");
        return false;
    }
}
