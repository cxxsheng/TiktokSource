package X;

import android.content.Intent;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ewu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112570ewu {
    public static C1112560ewt LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("arg_data_process_items");
        ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("arg_data_all_items");
        ArrayList parcelableArrayListExtra3 = intent.getParcelableArrayListExtra("arg_data_text_items");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            return new C1112560ewt((ArrayList<MediaItem>) parcelableArrayListExtra, (ArrayList<MediaItem>) parcelableArrayListExtra2, (ArrayList<TextItem>) parcelableArrayListExtra3);
        }
        return null;
    }
}
