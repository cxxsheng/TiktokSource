package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585340rFR extends C1585360rFT {
    public final Fragment LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585340rFR(C1585380rFV contact, ChannelEmptyWidget channelEmptyWidget, WidgetManager widgetManager) {
        super(contact, false, channelEmptyWidget);
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.LIZLLL = widgetManager;
    }
}
