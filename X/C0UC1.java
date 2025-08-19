package X;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UC1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UC1 {
    public final Activity LIZ;

    public C0UC1(Activity mOwnerActivity) {
        Intrinsics.checkNotNullParameter(mOwnerActivity, "mOwnerActivity");
        this.LIZ = mOwnerActivity;
    }

    public final void LIZ(ImageTemplateActivityResult imageTemplateActivityResult) {
        if (imageTemplateActivityResult == null) {
            this.LIZ.setResult(0);
        } else {
            Activity activity = this.LIZ;
            Intent intent = new Intent();
            intent.putExtra("key_result", imageTemplateActivityResult);
            activity.setResult(-1, intent);
        }
        this.LIZ.finish();
    }
}
