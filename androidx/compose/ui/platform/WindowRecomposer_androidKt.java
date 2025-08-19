package androidx.compose.ui.platform;

import X.AbstractC2386651IOe;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.view.View;
import androidx.core.os.HandlerCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes6.dex */
public final class WindowRecomposer_androidKt {
    public static final Map<Context, StateFlow<Float>> LIZ = new LinkedHashMap();

    public static final AbstractC2386651IOe LIZIZ(View view) {
        Object tag = view.getTag(R.id.av__res_0x7f0a0a12);
        if (tag instanceof AbstractC2386651IOe) {
            return (AbstractC2386651IOe) tag;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0M6b] */
    public static final StateFlow<Float> LIZ(Context context) {
        StateFlow<Float> stateFlow;
        Map<Context, StateFlow<Float>> map = LIZ;
        synchronized (map) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object objStateIn = linkedHashMap.get(context);
            if (objStateIn == null) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                final Channel channelChannel$default = ChannelKt.Channel$default(-1, null, null, 6, null);
                final Handler handlerLIZ = HandlerCompat.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                objStateIn = FlowKt.stateIn(FlowKt.flow(new WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1(contentResolver, uriFor, new ContentObserver(handlerLIZ) { // from class: X.0M6b
                    public AsyncContext _async_context;

                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z, Uri uri) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            channelChannel$default.mo3514trySendJP2dKIU(Unit.INSTANCE);
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                }, channelChannel$default, context, null)), CoroutineScopeKt.MainScope(), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                linkedHashMap.put(context, objStateIn);
            }
            stateFlow = (StateFlow) objStateIn;
        }
        return stateFlow;
    }
}
