package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.widget.LiveMessageRecyclerView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0rOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591180rOr extends C1CW4 {
    public final C1603600rit c;

    @Override // X.C1CW4
    public final AccessibilityDelegateCompat LIZ() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rit] */
    public C1591180rOr(LiveMessageRecyclerView recyclerView) {
        super(recyclerView);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.c = new C1CW3(this) { // from class: X.0rit
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "recyclerViewDelegate");
            }

            @Override // X.C1CW3, androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                TextView textView;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (!TextUtils.isEmpty(info.getText()) || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(host, R.id.text)) == null) {
                    return;
                }
                String string = StringsKt__StringsKt.trimStart((CharSequence) textView.getText().toString()).toString();
                while (string.length() > 0 && StringsKt__StringsJVMKt.startsWith$default(string, "$", false, 2, null)) {
                    string = StringsKt__StringsKt.trimStart((CharSequence) StringsKt__StringsJVMKt.replaceFirst$default(string, "$", "", false, 4, (Object) null)).toString();
                }
                info.setContentDescription(string);
            }
        };
    }
}
