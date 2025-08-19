package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionType;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.MobType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10AY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10AY {
    public final ActionHandler LIZ = new ActionHandler();

    public final String LIZIZ() {
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAuthority = builder.scheme("https").authority("button_action");
        if (builderAuthority != null) {
            ActionHandler actionHandler = this.LIZ;
            ActionType actionType = actionHandler.LJFF;
            if (actionType != ActionType.NO_MATCH) {
                builderAuthority.appendQueryParameter("action_type", String.valueOf(actionType.getType()));
            }
            MobType mobType = actionHandler.LJI;
            if (mobType != MobType.NO_MATCH) {
                builderAuthority.appendQueryParameter("mob_type", String.valueOf(mobType.getType()));
            }
            if (actionHandler.LJII.length() > 0) {
                builderAuthority.appendQueryParameter("schema", actionHandler.LJII);
            }
        }
        String string = builder.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZ(ActionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ActionHandler actionHandler = this.LIZ;
        actionHandler.getClass();
        actionHandler.LJFF = type;
    }

    public final void LIZJ(MobType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ActionHandler actionHandler = this.LIZ;
        actionHandler.getClass();
        actionHandler.LJI = type;
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            ActionHandler actionHandler = this.LIZ;
            actionHandler.getClass();
            actionHandler.LJII = str;
        }
    }
}
