package Y;

import android.content.DialogInterface;
import com.bytedance.android.live.broadcast.widget.PreviewVoiceLiveThemeWidget;
import com.bytedance.android.live.soloktv.view.HomeGuideDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ADListenerS704S0100000_15 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public ADListenerS704S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS704S0100000_15 aDListenerS704S0100000_15, DialogInterface dialogInterface) {
        Function0<Unit> comfirmFunc = ((HomeGuideDialog) aDListenerS704S0100000_15.l0).getComfirmFunc();
        if (comfirmFunc != null) {
            comfirmFunc.invoke();
        }
    }

    public static final void onDismiss$0(ADListenerS704S0100000_15 aDListenerS704S0100000_15, DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ((PreviewVoiceLiveThemeWidget) aDListenerS704S0100000_15.l0).zh().bl1().postValue(0);
        ((PreviewVoiceLiveThemeWidget) aDListenerS704S0100000_15.l0).zh().dl1().postValue(Boolean.FALSE);
    }
}
