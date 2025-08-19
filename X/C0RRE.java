package X;

import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0RRE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RRE extends AbstractC533090Koi {
    public static final /* synthetic */ int d = 0;
    public final InterfaceC692890Qzs b;
    public String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RRE(InterfaceC690560Qw7 cameraApiComponent, InterfaceC692890Qzs recordControlApi, LifecycleOwner lifecycleOwner, ShortVideoContext shortVideoContext) {
        super(cameraApiComponent);
        Intrinsics.checkNotNullParameter(cameraApiComponent, "cameraApiComponent");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.b = recordControlApi;
        recordControlApi.XG().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 337));
        recordControlApi.DK().observe(lifecycleOwner, new AObjectS286S0100000_16(this, 338));
    }

    @Override // X.InterfaceC8174031d
    public final void LIZ(String interfaceName, int i, JSONObject requestJsonObject, Effect effect) {
        String effectId;
        Intrinsics.checkNotNullParameter(interfaceName, "interfaceName");
        Intrinsics.checkNotNullParameter(requestJsonObject, "requestJsonObject");
        if (Intrinsics.areEqual(interfaceName, "matchID")) {
            String strOptString = requestJsonObject.optString("match_id");
            if (effect != null && (effectId = effect.getEffectId()) != null && effectId.length() != 0 && strOptString != null && strOptString.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(effectId);
                sb.append(':');
                sb.append(strOptString);
                this.c = StringBuilderCache.release(sb);
            }
        }
    }
}
