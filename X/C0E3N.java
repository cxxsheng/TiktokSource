package X;

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E3N, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0E3N extends ClickableSpan {
    public final String a;
    public final int b;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setColor(this.b);
        ds.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            IECHostRouterManager.DefaultImpls.openWebUrl$default(ECRouterService.INSTANCE, this.a, currentActivity, null, false, false, 28, null);
        }
    }

    public C0E3N(String mUrl, int i) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        this.a = mUrl;
        this.b = i;
    }
}
