package Y;

import X.C1AQI;
import X.C2317371Fga;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.os.Bundle;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.services.DecoupleKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.MusicRecommendControl;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public class ACallableS0S2411000_16 implements Callable {
    public final int $t;
    public int i7 = 2;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public boolean z6;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S2411000_16 aCallableS0S2411000_16) {
        Context context = (Context) aCallableS0S2411000_16.l2;
        final String str = aCallableS0S2411000_16.s0;
        final boolean z = aCallableS0S2411000_16.z6;
        final InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aCallableS0S2411000_16.l3;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS0S2411000_16.l4;
        final int i = aCallableS0S2411000_16.i7;
        final MusicRecommendControl.MusicSource musicSource = (MusicRecommendControl.MusicSource) aCallableS0S2411000_16.l5;
        final String str2 = aCallableS0S2411000_16.s1;
        C2317371Fga.LJII.LJJIJIL(context, str, 0, z, interfaceC679930Qey, new C1AQI() { // from class: X.0RZh
            @Override // X.C1AQI
            public final void LIZ(AVMusic aVMusic) {
                interfaceC679930Qey.dismiss();
            }

            @Override // X.C1AQI
            public final void onFailed(Exception exc) {
                interfaceC679930Qey.dismiss();
                if (z) {
                    taskCompletionSource.LIZLLL(exc);
                } else {
                    taskCompletionSource.trySetResult(new Bundle());
                }
            }

            @Override // X.C1AQI
            public final void LIZIZ(AVMusic aVMusic, String str3) {
                Bundle bundle = new Bundle();
                if (DecoupleKt.getCommerceService(C2268221DjV.LIZ()).shouldUseCommerceMusic() && !aVMusic.isCommerceMusic()) {
                    taskCompletionSource.trySetResult(bundle);
                    return;
                }
                StickerBindMusicKeva.LIZ(str, str3);
                aVMusic.setMusicPriority(i);
                C701690RXo.LJ().LJI(aVMusic, false);
                Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                MusicRecommendControl.LIZLLL(musicSource, aVMusic, str2);
                bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
                taskCompletionSource.trySetResult(bundle);
            }
        });
        return null;
    }

    public static final Object call$1(ACallableS0S2411000_16 aCallableS0S2411000_16) {
        Context context = (Context) aCallableS0S2411000_16.l2;
        final String str = aCallableS0S2411000_16.s0;
        final boolean z = aCallableS0S2411000_16.z6;
        final InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aCallableS0S2411000_16.l3;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS0S2411000_16.l4;
        final int i = aCallableS0S2411000_16.i7;
        final MusicRecommendControl.MusicSource musicSource = (MusicRecommendControl.MusicSource) aCallableS0S2411000_16.l5;
        final String str2 = aCallableS0S2411000_16.s1;
        C2317371Fga.LJII.LJJIJIL(context, str, 0, z, interfaceC679930Qey, new C1AQI() { // from class: X.0RZg
            @Override // X.C1AQI
            public final void LIZ(AVMusic aVMusic) {
                interfaceC679930Qey.dismiss();
            }

            @Override // X.C1AQI
            public final void onFailed(Exception exc) {
                interfaceC679930Qey.dismiss();
                if (z) {
                    taskCompletionSource.LIZLLL(exc);
                } else {
                    taskCompletionSource.trySetResult(new Bundle());
                }
            }

            @Override // X.C1AQI
            public final void LIZIZ(AVMusic aVMusic, String str3) {
                Bundle bundle = new Bundle();
                if (DecoupleKt.getCommerceService(C2268221DjV.LIZ()).shouldUseCommerceMusic() && !aVMusic.isCommerceMusic()) {
                    taskCompletionSource.trySetResult(bundle);
                    return;
                }
                StickerBindMusicKeva.LIZ(str, str3);
                aVMusic.setMusicPriority(i);
                C701690RXo.LJ().LJI(aVMusic, false);
                Map<MusicRecommendControl.MusicSource, AVMusic> map = MusicRecommendControl.LIZ;
                MusicRecommendControl.LIZLLL(musicSource, aVMusic, str2);
                bundle.putString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
                taskCompletionSource.trySetResult(bundle);
            }
        });
        return null;
    }

    public ACallableS0S2411000_16(Context context, String str, boolean z, InterfaceC679930Qey interfaceC679930Qey, TaskCompletionSource taskCompletionSource, MusicRecommendControl.MusicSource musicSource, String str2, int i) {
        this.$t = i;
        this.l2 = context;
        this.s0 = str;
        this.z6 = z;
        this.l3 = interfaceC679930Qey;
        this.l4 = taskCompletionSource;
        this.l5 = musicSource;
        this.s1 = str2;
    }
}
