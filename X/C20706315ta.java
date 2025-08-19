package X;

import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.ug.expore.diafrequency.DialogFrequencyServiceImpl;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.example.ug.explore.api.DialogKey;
import com.example.ug.explore.api.IDialogFrequencyService;
import com.ss.android.ugc.aweme.backflow.command.CommandObserver$checkClipboardPermission$1;
import com.ss.android.ugc.aweme.refactor.clipboard.TopClipboardPermissionDialog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20706315ta {
    public static final /* synthetic */ int LIZ = 0;

    public static C20706415tb LIZ(CommandObserver$checkClipboardPermission$1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HashMap map = new HashMap(1);
        UGClipboardUtils uGClipboardUtils = UGClipboardUtils.INSTANCE;
        if (!UGClipboardUtils.LJ(uGClipboardUtils)) {
            map.put("msg", "has no primary");
            C1155710g4U.LIZ(" check clipboard permission", map);
            callback.onFail();
            return null;
        }
        if (uGClipboardUtils.canReadClipboard()) {
            callback.onSuccess();
            return null;
        }
        if (!PopViewManager.LJFF().contains("TeenagerDialogRegistry")) {
            if (ActivityStack.getValidTopActivity() == null) {
                map.put("msg", "onFail activity null");
                C1155710g4U.LIZ(" check clipboard permission", map);
                callback.onFail();
                return null;
            }
            IDialogFrequencyService iDialogFrequencyServiceLIZLLL = DialogFrequencyServiceImpl.LIZLLL();
            if (iDialogFrequencyServiceLIZLLL != null && !iDialogFrequencyServiceLIZLLL.LIZIZ(DialogKey.DIALOG_CLIPBOARD_READ_PERMISSION)) {
                callback.onSuccess();
                return null;
            }
            TopClipboardPermissionDialog.l = new ALambdaS515S0200000_42((InterfaceC20706915tg) callback, (InterfaceC20706915tg) map, (HashMap<String, String>) 78);
            return new C20706415tb();
        }
        map.put("msg", "onFail");
        C1155710g4U.LIZ(" check clipboard permission", map);
        callback.onFail();
        return null;
    }
}
