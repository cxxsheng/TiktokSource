package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439180nRh extends AbstractC1414950moc<C1439220nRl, JsonObject> {
    public final String a;
    public final WeakReference<View> b;
    public final Boolean c = C1439190nRi.LIZ.getValue();

    public C1439180nRh(View view, String str) {
        this.a = str;
        this.b = new WeakReference<>(view);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        final C1439220nRl params = (C1439220nRl) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.b.get();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke: params=");
        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), params));
        sb.append(" view=");
        sb.append(view);
        ALogger.i("BannerAccessibilityMethod", StringBuilderCache.release(sb));
        if (view == null) {
            finishWithFailure(new Exception("view已被销毁"));
            return;
        }
        LiveAccessibilityHelper.LIZLLL(view, new AccessibilityDelegateCompat() { // from class: X.0nRk
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                String strLIZ = params.LIZ();
                if (strLIZ == null) {
                    strLIZ = this.a;
                }
                info.setContentDescription(strLIZ);
                if (!Intrinsics.areEqual(params.LIZJ(), Boolean.FALSE)) {
                    info.setClassName(Button.class.getName());
                }
                info.setHintText("点按两次并按住0.5秒即可打开");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.c.booleanValue() && child.getId() == R.id.yz3 && event.getEventType() == 32768) {
                    ALogger.i("BannerAccessibilityMethod", "block banner focus event");
                    return false;
                }
                return super.onRequestSendAccessibilityEvent(host, child, event);
            }
        });
        if (Intrinsics.areEqual(params.LIZIZ(), Boolean.TRUE)) {
            if (view.getVisibility() == 0) {
                view.sendAccessibilityEvent(128);
            } else {
                ALogger.i("BannerAccessibilityMethod", "view cannot request focus because it is invisible");
                finishWithFailure(new Exception("view cannot request focus because it is invisible"));
                return;
            }
        }
        finishWithSuccess();
    }
}
