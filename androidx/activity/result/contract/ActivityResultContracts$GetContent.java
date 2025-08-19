package androidx.activity.result.contract;

import X.C1781740wMD;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.ComponentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ActivityResultContracts$GetContent extends ActivityResultContract<String, Uri> {
    @Override // androidx.activity.result.contract.ActivityResultContract
    public final C1781740wMD LIZIZ(ComponentActivity context, Object input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public final Uri LIZJ(int i, Intent intent) {
        boolean z;
        if (i == -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z || intent == null) {
            return null;
        }
        return intent.getData();
    }

    @Override // androidx.activity.result.contract.ActivityResultContract
    public final Intent LIZ(ComponentActivity context, Object obj) {
        String input = (String) obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(input);
        Intrinsics.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_GET…          .setType(input)");
        return type;
    }
}
