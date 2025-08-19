package X;

import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424610n4C implements InterfaceC1424630n4E {
    @Override // X.InterfaceC1424630n4E
    public final void LIZ(C1425210n5A chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!C1424270n3e.LIZ.getValue().booleanValue() && C1424180n3V.LIZ.getValue().LIZIZ() && chain.LIZJ == LiveEffectScene.Live) {
            List<String> list = LiveEffectContext.LJII;
            if (!C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(C1431860nFt.LIZLLL).isEmpty()) {
                Context context = chain.LIZ;
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_interactive_extension_conflict_popup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "show")), IRoom.class);
                C0BVD.LIZ().getClass();
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJJI = false;
                c297850BfA.LIZJ = "请先退出当前互动特效";
                c297850BfA.LIZLLL = "最多可同时使用一种特效/互动特效";
                builder.LIZJ(0, "我知道了", new DialogInterface.OnClickListener() { // from class: X.0n4D
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                builder.LIZLLL(0, true);
                builder.LJII();
                chain.LJIIIIZZ = false;
                return;
            }
            chain.LIZ();
            return;
        }
        chain.LIZ();
    }
}
