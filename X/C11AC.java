package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11AC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11AC implements JsEventSubscriber {
    public IProfileCardEntryView a;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String str;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (TextUtils.equals(jsEvent.getEventName(), "livesdk_dynamic_appointment_make")) {
            LiveDynamicViewModel liveDynamicViewModel = C11A9.b;
            if (liveDynamicViewModel != null) {
                liveDynamicViewModel.LIZIZ = true;
            }
            IProfileCardEntryView iProfileCardEntryView = this.a;
            if (iProfileCardEntryView != null) {
                if (new SettingKey<Boolean>() { // from class: X.080m
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    str = "主播动态";
                } else {
                    str = "直播动态";
                }
                iProfileCardEntryView.LJIILJJIL(str);
            }
            IProfileCardEntryView iProfileCardEntryView2 = this.a;
            if (iProfileCardEntryView2 != null) {
                iProfileCardEntryView2.LJIIIZ("已约该主播直播");
            }
        }
    }
}
