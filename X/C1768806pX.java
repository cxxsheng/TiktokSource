package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.chatroom.liverecord.RecordEntranceDialog;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1768806pX {
    @JvmStatic
    public static void LIZ(Context context, List list, InterfaceC1768706pW interfaceC1768706pW, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            RecordEntranceDialog recordEntranceDialog = new RecordEntranceDialog();
            recordEntranceDialog.actionItems = list;
            recordEntranceDialog.itemSelectedListener = interfaceC1768706pW;
            recordEntranceDialog.isPortrait = z;
            recordEntranceDialog.showNow(supportFragmentManager, "RecordEntranceDialog");
        }
    }
}
