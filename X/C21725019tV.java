package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import java.util.ArrayList;

/* renamed from: X.19tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21725019tV {
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6 A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:13:0x003d, B:15:0x0043, B:16:0x0048, B:18:0x004e, B:20:0x0054, B:22:0x005a, B:23:0x005f, B:26:0x0070, B:28:0x0076, B:32:0x0085, B:34:0x0092, B:36:0x009a, B:37:0x00a0, B:39:0x00ab, B:49:0x00d6, B:50:0x00d9, B:42:0x00b5, B:44:0x00c0, B:46:0x00c6, B:51:0x00e4), top: B:90:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.ClipData LIZIZ(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21725019tV.LIZIZ(android.content.Context):android.content.ClipData");
    }

    public static void LIZ(Context context, String str, ClipData clipData) {
        ClipboardManager clipboardManagerLIZIZ;
        if (C21720919sq.LIZ(context)) {
            return;
        }
        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
        if (zlinkDependAbility != null && zlinkDependAbility.getEnableClipboardOutside()) {
            InterfaceC21728419u3 interfaceC21728419u3 = (InterfaceC21728419u3) C455620Hn3.LIZ(InterfaceC21728419u3.class);
            if (interfaceC21728419u3 != null) {
                interfaceC21728419u3.LIZIZ(str, clipData);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str) || clipData == null || (clipboardManagerLIZIZ = C21725219tX.LIZIZ(context)) == null) {
            return;
        }
        try {
            if (clipData.getItemCount() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < clipData.getItemCount(); i++) {
                    ClipData.Item itemAt = clipData.getItemAt(i);
                    if (itemAt != null && (itemAt.getText() == null || !str.equals(itemAt.getText().toString()))) {
                        arrayList.add(itemAt);
                    }
                }
                if (arrayList.size() > 0) {
                    ClipData clipData2 = new ClipData(clipData.getDescription(), (ClipData.Item) arrayList.get(0));
                    for (int i2 = 1; i2 < arrayList.size(); i2++) {
                        clipData2.addItem((ClipData.Item) arrayList.get(i2));
                    }
                    C21725219tX.LIZLLL(clipboardManagerLIZIZ, clipData2);
                    return;
                }
            }
            if (clipData.getItemCount() <= 0) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                C21725219tX.LIZ(clipboardManagerLIZIZ);
            } else {
                C21725219tX.LIZLLL(clipboardManagerLIZIZ, ClipData.newPlainText("", ""));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.cli14", "clecli1boa", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
