package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0JX3, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JX3 {
    void buildDraft(Activity activity, AIGCStickerModel aIGCStickerModel, Intent intent, Function0<Unit> function0, Function0<Unit> function02);

    Dialog createRestoreDialog(Context context, String str);

    void editDraft(Context context, String str);

    void enqueueInnerPush(Context context, String str);

    String getStatusTag(Context context, Integer num, boolean z);

    void updateConsumed(String str);
}
