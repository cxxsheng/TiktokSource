package X;

import Y.ACallableS17S1000000_40;
import Y.ARunnableS376S0100000_40;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.video.simplayer.IVideoThumbInfo;
import com.ss.android.ugc.aweme.video.simplayer.KeepState;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider;
import com.ss.android.ugc.aweme.video.simplayer.tt.IVideoThumbAbility;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONException;

/* renamed from: X.13Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20073213Zf extends VideoInfoProvider {
    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final IVideoThumbInfo LJIJ() {
        return this.LIZIZ.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public void LJFF() throws JSONException {
        ARunnableS376S0100000_40 aRunnableS376S0100000_40 = new ARunnableS376S0100000_40(this, 29);
        if (PlayerSettingCenter.isThumbCacheDirOpt().booleanValue()) {
            C20059413Tx.LIZLLL.execute(aRunnableS376S0100000_40);
        } else {
            aRunnableS376S0100000_40.run();
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final Callable<C1399070mP0> LJ(final float f) {
        List<String> list;
        if (this.LIZ.LJJJJ()) {
            boolean zLJJJI = this.LIZ.LJJJI(f);
            final float fLJJIJIL = this.LIZ.LJJIJIL(f);
            if (zLJJJI) {
                PrepareData prepareData = this.LIZIZ.LJIIJJI;
                if (prepareData != null && (list = prepareData.LLFZ) != null) {
                    return new ACallableS17S1000000_40(list.get(0), 4);
                }
            } else {
                final IPlayer.VideoInfo videoInfo = getVideoInfo();
                final VideoModel videoModelLIZ = C13RD.LIZ(this.LIZIZ.LJI);
                final C20081113aw c20081113awLIZ = C20092313ck.LIZ(this.LIZIZ.LJIIIIZZ);
                return new Callable<C1399070mP0>() { // from class: X.13au
                    @Override // java.util.concurrent.Callable
                    public final C1399070mP0 call() {
                        C1399070mP0 c1399070mP0 = new C1399070mP0();
                        c1399070mP0.LIZ = C20081013av.LIZIZ(fLJJIJIL, videoInfo, videoModelLIZ, c20081113awLIZ);
                        return c1399070mP0;
                    }
                };
            }
        }
        final IPlayer.VideoInfo videoInfo2 = getVideoInfo();
        final VideoModel videoModelLIZ2 = C13RD.LIZ(this.LIZIZ.LJI);
        final C20081113aw c20081113awLIZ2 = C20092313ck.LIZ(this.LIZIZ.LJIIIIZZ);
        return new Callable<C1399070mP0>() { // from class: X.13au
            @Override // java.util.concurrent.Callable
            public final C1399070mP0 call() {
                C1399070mP0 c1399070mP0 = new C1399070mP0();
                c1399070mP0.LIZ = C20081013av.LIZIZ(f, videoInfo2, videoModelLIZ2, c20081113awLIZ2);
                return c1399070mP0;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer.IVideoInfoProvider
    public final Bitmap LJIIJ(float f) {
        List<String> list;
        if (this.LIZ.LJJJJ()) {
            boolean zLJJJI = this.LIZ.LJJJI(f);
            float fLJJIJIL = this.LIZ.LJJIJIL(f);
            if (zLJJJI) {
                PrepareData prepareData = this.LIZIZ.LJIIJJI;
                if (prepareData != null && (list = prepareData.LLFZ) != null) {
                    String str = list.get(0);
                    IVideoThumbAbility iVideoThumbAbility = (IVideoThumbAbility) InjectedConfigManager.getConfig(IVideoThumbAbility.class);
                    if (iVideoThumbAbility == null || !iVideoThumbAbility.enable()) {
                        return null;
                    }
                    return iVideoThumbAbility.getThumbBitmap(str, null);
                }
            } else {
                return C20081013av.LIZIZ(fLJJIJIL, getVideoInfo(), C13RD.LIZ(this.LIZIZ.LJI), C20092313ck.LIZ(this.LIZIZ.LJIIIIZZ));
            }
        }
        return C20081013av.LIZIZ(f, getVideoInfo(), C13RD.LIZ(this.LIZIZ.LJI), C20092313ck.LIZ(this.LIZIZ.LJIIIIZZ));
    }

    public C20073213Zf(ISimplifyPlayer iSimplifyPlayer, SimPlayer simPlayer, KeepState keepState) {
        super(iSimplifyPlayer, simPlayer, keepState);
        C20091713ce.LJIJI.LJFF.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13ca
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                C20081013av.LJFF();
            }
        });
    }
}
