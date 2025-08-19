package X;

import bolts.Task;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelFirstScreenPrefetchCounts;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0xV9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825720xV9 {
    public static void LIZ(final List list) {
        final int iIntValue = ((Number) EditGenericEffectPanelFirstScreenPrefetchCounts.LIZ.getValue()).intValue();
        if (list != null && !list.isEmpty() && iIntValue > 0) {
            Task.callInBackground(new Callable() { // from class: X.0xV8
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str;
                    int size = list.size();
                    for (int i = 0; i < size && i < iIntValue; i++) {
                        String str2 = list.get(i).LJI;
                        if (str2 != null && str2.length() != 0) {
                            str = list.get(i).LJI;
                        } else {
                            str = list.get(i).LJFF;
                        }
                        if (str != null) {
                            AVFrescoHelper.tryDownloadImage(str);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
