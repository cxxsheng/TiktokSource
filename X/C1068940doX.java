package X;

import android.view.View;
import android.widget.Button;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0doX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068940doX {
    public static final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0LxB
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
            }
        });
    }

    public static final JSONObject LIZIZ(Aweme aweme) {
        int iIntValue;
        String id;
        String title;
        String groupIdForMob;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        String logExtra;
        Integer intOrNull;
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null && (logExtra = anchorInfo3.getLogExtra()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(logExtra)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = -1;
        }
        C1068950doY c1068950doY = new C1068950doY();
        ((HashMap) c1068950doY.LIZ).put("anchor_type", "photo_filter");
        String str = "";
        if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
            id = "";
        }
        ((HashMap) c1068950doY.LIZ).put("filter_id", id);
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (title = anchorInfo.getTitle()) == null) {
            title = "";
        }
        ((HashMap) c1068950doY.LIZ).put("filter_name", title);
        if (aweme != null && (groupIdForMob = aweme.getGroupIdForMob()) != null) {
            str = groupIdForMob;
        }
        ((HashMap) c1068950doY.LIZ).put("group_id", str);
        ((HashMap) c1068950doY.LIZ).put("pic_location", Integer.valueOf(iIntValue + 1));
        return new JSONObject(c1068950doY.LIZ);
    }
}
