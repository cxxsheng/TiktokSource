package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.previewsongs.KtvPreviewSongsViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.functions.Consumer;

/* renamed from: X.0PT3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PT3<T> implements Consumer {
    public static final C0PT3<T> a = new C0PT3<>();

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl1;
        KtvPreviewSongsViewModel value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162704ZyDl1 = c650040PUxLIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null && (interfaceC1162204ZtAl1 = value.al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Boolean.TRUE);
        }
        GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0PT2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl12;
                KtvPreviewSongsViewModel value2;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl12;
                InterfaceC1162704Zy<KtvPreviewSongsViewModel> interfaceC1162704ZyDl13;
                KtvPreviewSongsViewModel value3;
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl13;
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
                if (c650040PUxLIZ2 != null && (interfaceC1162704ZyDl12 = c650040PUxLIZ2.dl1()) != null && (value2 = interfaceC1162704ZyDl12.getValue()) != null && (interfaceC1162204ZtAl12 = value2.al1()) != null && interfaceC1162204ZtAl12.getValue().booleanValue()) {
                    ALogger.i("ktv_preview_song_log", "observeSingEndedFeedbackSei ; backup  need to resume needDelayToShow value");
                    C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
                    if (c650040PUxLIZ3 != null && (interfaceC1162704ZyDl13 = c650040PUxLIZ3.dl1()) != null && (value3 = interfaceC1162704ZyDl13.getValue()) != null && (interfaceC1162204ZtAl13 = value3.al1()) != null) {
                        interfaceC1162204ZtAl13.setValue(Boolean.FALSE);
                    }
                }
            }
        }, 4000L);
    }
}
