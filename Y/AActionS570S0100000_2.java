package Y;

import X.C1114804Hn;
import X.C1902807Qp;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.android.livesdk.chatroom.profile.repository.UserSettingRepo;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.settingpanel.item.PermissionGrantedItem;
import com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AActionS570S0100000_2 implements Action {
    public final int $t;
    public Object l0;

    public static final void run$0(AActionS570S0100000_2 aActionS570S0100000_2) {
        ((LivePlayFragment) aActionS570S0100000_2.l0).lambda$ensureRotateEntrance$68();
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$1(AActionS570S0100000_2 aActionS570S0100000_2) {
        UserSettingRepo userSettingRepo = ((PermissionGrantedItem) aActionS570S0100000_2.l0).LIZJ;
        if (userSettingRepo != null) {
            userSettingRepo.LIZ.clear();
        }
    }

    public static final void run$3(AActionS570S0100000_2 aActionS570S0100000_2) {
        ((Function1) aActionS570S0100000_2.l0).invoke(Boolean.FALSE);
    }

    public static final void run$4(AActionS570S0100000_2 aActionS570S0100000_2) {
        C1902807Qp c1902807Qp = ((C1114804Hn) aActionS570S0100000_2.l0).u;
        if (c1902807Qp != null) {
            c1902807Qp.LJII();
        }
    }

    public static final void run$2(AActionS570S0100000_2 aActionS570S0100000_2) {
        View view = ((DigAccessibilityWidget) aActionS570S0100000_2.l0).a;
        final DigAccessibilityWidget digAccessibilityWidget = (DigAccessibilityWidget) aActionS570S0100000_2.l0;
        LiveAccessibilityHelper.LIZLLL(view, new AccessibilityDelegateCompat() { // from class: X.05A2
            /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onInitializeAccessibilityNodeInfo(android.view.View r5, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r6) {
                /*
                    r4 = this;
                    java.lang.String r0 = "host"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    java.lang.String r0 = "info"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    super.onInitializeAccessibilityNodeInfo(r5, r6)
                    com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget r0 = r1
                    com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.dataCenter
                    if (r2 == 0) goto L28
                    java.lang.String r1 = "data_is_scroll"
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    java.lang.Object r1 = r2.get(r1, r0)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L28
                    r0 = 0
                L24:
                    r6.setContentDescription(r0)
                    return
                L28:
                    com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget r3 = r1
                    android.content.Context r2 = r3.context
                    if (r2 == 0) goto L3b
                    int r0 = r3.b
                    if (r0 != 0) goto L3e
                    r0 = 2131858736(0x7f119530, float:1.9351269E38)
                    java.lang.String r0 = r2.getString(r0)
                L39:
                    if (r0 != 0) goto L24
                L3b:
                    java.lang.String r0 = ""
                    goto L24
                L3e:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 2131858735(0x7f11952f, float:1.9351266E38)
                    java.lang.String r0 = r2.getString(r0)
                    r1.append(r0)
                    int r0 = r3.b
                    r1.append(r0)
                    r0 = 2131858618(0x7f1194ba, float:1.935103E38)
                    java.lang.String r0 = r2.getString(r0)
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    goto L39
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C05A2.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                DataCenter dataCenter;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i == 64 && (dataCenter = digAccessibilityWidget.dataCenter) != null && Intrinsics.areEqual(dataCenter.get("data_is_scroll", (String) Boolean.FALSE), Boolean.TRUE)) {
                    return true;
                }
                return super.performAccessibilityAction(host, i, bundle);
            }
        });
    }

    public AActionS570S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
