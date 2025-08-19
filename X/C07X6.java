package X;

import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.AnchorStatusPanelMessage;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07X6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07X6 extends RoomRecyclableWidget implements C07X8 {
    public TextView a;

    @Override // X.C07X8
    public final void LJJZZI() {
    }

    @Override // X.C07X8
    public final void LLJJI() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37b7;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C07X8
    public final void onTabSelected() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // X.C07X8
    public final void V1(AnchorStatusPanelMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) findViewById(R.id.bz__res_0x7f0a110e);
    }

    @Override // X.C07X8
    public final void LLLILZ(C09V6 bizMessage) {
        Intrinsics.checkNotNullParameter(bizMessage, "bizMessage");
        if (bizMessage.b.equals("native2")) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setText(bizMessage.c);
                return;
            }
            return;
        }
        TextView textView2 = this.a;
        if (textView2 == null) {
            return;
        }
        textView2.setText("");
    }

    @Override // X.C07X8
    public final void Vb(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.get("tab_key") != null && map.get(MiPushMessage.KEY_CONTENT) != null) {
            C09V6 c09v6 = new C09V6();
            String str = map.get("tab_key");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            c09v6.b = str;
            String str3 = map.get(MiPushMessage.KEY_CONTENT);
            if (str3 != null) {
                str2 = str3;
            }
            c09v6.c = str2;
            LLLILZ(c09v6);
        }
    }
}
