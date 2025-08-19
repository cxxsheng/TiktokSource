package X;

import Y.ACListenerS1S0400100_30;
import Y.ACListenerS554S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460160nzX {
    public static final C1460190nza LIZ(DataCenter dataCenter) {
        C1460190nza c1460190nza;
        C1460190nza c1460190nza2 = new C1460190nza();
        if (dataCenter != null && (c1460190nza = (C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) c1460190nza2)) != null) {
            return c1460190nza;
        }
        return c1460190nza2;
    }

    public static final String LIZIZ(ToolbarBroadcastFunction function) {
        Intrinsics.checkNotNullParameter(function, "function");
        switch (C1460130nzU.LIZ[function.ordinal()]) {
            case 1:
                return ProfileManager.VERSION;
            case 2:
                return "2";
            case 3:
            case 6:
                return "3";
            case 4:
                return "4";
            case 5:
                return "7";
            case 7:
                return "5";
            case 8:
                return "8";
            case 9:
                return "6";
            case 10:
                return GeckoXAdapter.DEFAULT_BUCKET_ID;
            default:
                return "";
        }
    }

    public static final String LIZJ(Context context, ToolbarBroadcastFunction function) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(function, "function");
        switch (C1460130nzU.LIZ[function.ordinal()]) {
            case 1:
                String string = context.getString(R.string.__res_0x7f11923a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(R.string.__res_0x7f11b197);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(R.string.__res_0x7f11a677);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(R.string.__res_0x7f11b367);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(R.string.__res_0x7f1199a4);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(R.string.__res_0x7f11a677);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(R.string.__res_0x7f11988e);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = context.getString(R.string.__res_0x7f11a999);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                return string8;
            case 9:
                return "互动玩法";
            case 10:
                String string9 = context.getString(R.string.__res_0x7f1197f4);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                return string9;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final void LIZLLL(Context context, C1460190nza curStatus, long j, ToolbarBroadcastFunction from, ToolbarBroadcastFunction to, Function0<Unit> activeAction, Function1<? super Boolean, Unit> switchAction, Function0<Unit> dismissAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(curStatus, "curStatus");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(activeAction, "activeAction");
        Intrinsics.checkNotNullParameter(switchAction, "switchAction");
        Intrinsics.checkNotNullParameter(dismissAction, "dismissAction");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openReplaceDialog: from: ");
        sb.append(from.name());
        sb.append(" to: ");
        sb.append(to.name());
        String info = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("info: ");
        sb2.append(info);
        sb2.append(" with status: ");
        sb2.append(curStatus);
        ALogger.d("ToolbarBroadcastStatus", StringBuilderCache.release(sb2));
        ToolbarBroadcastFunction toolbarBroadcastFunction = curStatus.LJIILL;
        Intrinsics.checkNotNullParameter(toolbarBroadcastFunction, "<this>");
        if (toolbarBroadcastFunction == ToolbarBroadcastFunction.MIX_MINI_APP || toolbarBroadcastFunction == ToolbarBroadcastFunction.MINI_GAME) {
            InteractGameContext.o.getClass();
            if (!InteractGameContext.Companion.LJI() && !InteractGameContext.Companion.LJIIJ() && !InteractGameContext.Companion.LJFF()) {
                activeAction.invoke();
                switchAction.invoke(Boolean.TRUE);
                return;
            }
        }
        String string = context.getString(R.string.__res_0x7f11b072, LIZJ(context, to));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f118df6, LIZJ(context, to), LIZJ(context, from));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIJJI = false;
        c297850BfA.LIZJ = string;
        c297850BfA.LIZLLL = string2;
        builder.LIZJ(0, context.getString(R.string.__res_0x7f118df5), new ACListenerS1S0400100_30(j, from, to, switchAction, activeAction, 2));
        builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS554S0100000_30(dismissAction, 72));
        builder.LJII();
    }
}
