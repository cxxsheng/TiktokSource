package com.bytedance.android.livesdk.interactivity.api.publicscreen.utils;

import X.AbstractC1587520rIx;
import X.C1578230r3y;
import X.C1614140rzt;
import X.C928320a9j;
import X.C944720aaB;
import X.InterfaceC1578220r3x;
import X.InterfaceC1589690rMS;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class TextMessageTracer implements InterfaceC1589690rMS {
    public static final TextMessageTracer LIZ = new TextMessageTracer();
    public static final boolean LIZIZ;

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
    }

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: X.082Q
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = value.booleanValue();
    }

    public static long LJIJJLI(AbstractC1587520rIx abstractC1587520rIx) {
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 != 0) {
            return t2.getMessageId();
        }
        return 0L;
    }

    public static String LJIL(AbstractC1587520rIx abstractC1587520rIx) {
        String messageMethod;
        T t2 = abstractC1587520rIx.LIZIZ;
        if (t2 == 0 || (messageMethod = t2.getMessageMethod()) == null) {
            return "UNKNOWN_PUBLIC_SCREEN_MESSAGE_TYPE";
        }
        return messageMethod;
    }

    public static String LJJ(IMessage iMessage) {
        String messageMethod;
        if (!(iMessage instanceof IBaseLiveMessage) || iMessage == null || (messageMethod = iMessage.getMessageMethod()) == null) {
            return "UNKNOWN_MESSAGE_TYPE";
        }
        return messageMethod;
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 218));
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 215));
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 221));
    }

    public static void LJJIFFI(String str) {
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a149.a999");
        spmLIZ.addArg("info", str);
        C928320a9j.LIZ(spmLIZ, "TextMessageTracer");
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown message view type: ");
        sb.append(i);
        LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 219));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 220));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
        if (iMessage != null) {
            LJJII(iMessage.getMessageId(), new ALambdaS863S0100000_32(iMessage, 213));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
        if (iMessage != null) {
            LJJII(iMessage.getMessageId(), new ALambdaS863S0100000_32(iMessage, 212));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 217));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
        if (iMessage != null) {
            LJJII(iMessage.getMessageId(), new ALambdaS863S0100000_32(iMessage, 214));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 222));
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        if (abstractC1587520rIx != null) {
            LJJII(LJIJJLI(abstractC1587520rIx), new ALambdaS863S0100000_32(abstractC1587520rIx, (AbstractC1587520rIx<?>) 216));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJJI(IWidget iWidget) {
        int visibility;
        Intrinsics.checkNotNull(iWidget, "null cannot be cast to non-null type com.bytedance.ies.sdk.widgets.Widget");
        Widget widget = (Widget) iWidget;
        ViewGroup viewGroup = widget.containerView;
        int visibility2 = -1;
        if (viewGroup == null) {
            visibility = -1;
        } else {
            visibility = viewGroup.getVisibility();
        }
        View view = widget.contentView;
        if (view != null) {
            visibility2 = view.getVisibility();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("container state: ");
        sb.append(visibility);
        sb.append(", content state: ");
        sb.append(visibility2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJIJJ(IWidget iWidget) {
        Intrinsics.checkNotNull(iWidget, "null cannot be cast to non-null type com.bytedance.ies.sdk.widgets.Widget");
        Widget widget = (Widget) iWidget;
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup != null && viewGroup.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = widget.containerView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("height: ");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                sb.append(marginLayoutParams.height);
                sb.append(", width: ");
                sb.append(marginLayoutParams.width);
                sb.append(", margin: (");
                sb.append(marginLayoutParams.leftMargin);
                sb.append('-');
                sb.append(marginLayoutParams.topMargin);
                sb.append('-');
                sb.append(marginLayoutParams.rightMargin);
                sb.append('-');
                sb.append(marginLayoutParams.bottomMargin);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("height: ");
            sb2.append(layoutParams.height);
            sb2.append(", width: ");
            sb2.append(layoutParams.width);
            return StringBuilderCache.release(sb2);
        }
        return "";
    }

    public static void LJJII(long j, Function0 function0) {
        if (!LIZIZ) {
            return;
        }
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a149.a100");
        spmLIZ.businessId(String.valueOf(j));
        spmLIZ.addArg("info", function0.invoke());
        C928320a9j.LIZ(spmLIZ, "TextMessageTracer");
    }

    public static void LJJIII(String cause, String result) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget visible state changed, cause by: ");
        sb.append(cause);
        sb.append(", changed to ");
        sb.append(result);
        String strRelease = StringBuilderCache.release(sb);
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.a100.a149.a999");
        spmLIZ.addArg("info", strRelease);
        C928320a9j.LIZ(spmLIZ, "TextMessageTracer");
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget widget, String cause) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(cause, "cause");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget visible state changed, cause by: ");
        sb.append(cause);
        sb.append(", ");
        sb.append(LJJI(widget));
        LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
        String strRelease;
        ContentResolver contentResolver;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget unloaded, roomId: ");
        sb.append(room.getId());
        sb.append(", ");
        sb.append(LJJI(widget));
        sb.append(", ");
        sb.append(LJIJJ(widget));
        sb.append(", ");
        Context context = widget.getContext();
        if (context != null && (contentResolver = context.getContentResolver()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("animationScale: ");
            sb2.append(Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f));
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "null";
        }
        sb.append(strRelease);
        LJJIFFI(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) throws JSONException {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget loaded, roomId: ");
        sb.append(room.getId());
        sb.append(", isPortrait: ");
        sb.append(z2);
        sb.append(", ");
        sb.append(LJJI(widget));
        sb.append(", ");
        sb.append(LJIJJ(widget));
        LJJIFFI(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(widget, "null cannot be cast to non-null type com.bytedance.ies.sdk.widgets.Widget");
        ViewGroup viewGroup = widget.containerView;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null && layoutParams.height == 0) {
            C944720aaB c944720aaB = new C944720aaB("ttlive_text_message_height_zero_error", LiveTracingMonitor.EventModule.TEXT_MESSAGE);
            c944720aaB.LIZJ("component_load");
            c944720aaB.LIZLLL("");
            c944720aaB.LIZ().LIZ();
        }
    }
}
