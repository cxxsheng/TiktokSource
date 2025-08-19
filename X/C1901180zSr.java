package X;

import android.content.Context;
import com.bytedance.common.utility.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMusicHelper;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901180zSr<T> implements SingleOnSubscribe {
    public final /* synthetic */ AVMusic LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ InterfaceC679930Qey LIZJ;

    public C1901180zSr(Context context, AVMusic aVMusic, InterfaceC679930Qey interfaceC679930Qey) {
        this.LIZ = aVMusic;
        this.LIZIZ = context;
        this.LIZJ = interfaceC679930Qey;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<C545340LKf> emitter) {
        String strLIZIZ;
        String strLIZ;
        String urlKey;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strLJIJJLI = C2317371Fga.LJII.LJIJJLI(this.LIZ);
        if (FileUtils.LIZJ(strLJIJJLI)) {
            emitter.onSuccess(new C545340LKf(null, this.LIZ.getMusicId(), strLJIJJLI, null));
            return;
        }
        InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
        if (interfaceC2259851DQmLJ != null) {
            UrlModel urlModel = this.LIZ.playUrl;
            if (urlModel != null) {
                strLIZ = C414940G8r.LIZ(urlModel);
            } else {
                strLIZ = null;
            }
            UrlModel urlModel2 = this.LIZ.playUrl;
            if (urlModel2 != null) {
                urlKey = urlModel2.getUrlKey();
            } else {
                urlKey = null;
            }
            strLIZIZ = interfaceC2259851DQmLJ.LIZIZ(strLIZ, urlKey);
        } else {
            strLIZIZ = null;
        }
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            emitter.onSuccess(new C545340LKf(null, this.LIZ.getMusicId(), strLIZIZ, null));
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.LIZIZ)) {
            C701690RXo.LJ().LJI(null, false);
            emitter.onSuccess(new C545340LKf(null, null, null, this.LIZIZ.getString(R.string.__res_0x7f112186)));
            return;
        }
        if (MusicSupportStreamDownload.LIZ()) {
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === DraftMusicHelper.downloadMusicOnNext : start stream download ===");
            InterfaceC2259851DQm interfaceC2259851DQmLJ2 = MusicExternalServiceImpl.LJIIJJI().LJ();
            if (interfaceC2259851DQmLJ2 != null) {
                UrlModel urlModel3 = this.LIZ.playUrl;
                String simpleName = DraftMusicHelper.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                final AVMusic aVMusic = this.LIZ;
                final Context context = this.LIZIZ;
                interfaceC2259851DQmLJ2.LIZJ(urlModel3, simpleName, new InterfaceC722480SFn() { // from class: X.0zSs
                    @Override // X.InterfaceC722480SFn
                    public final void onFinish(String str) {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void LIZ(final String str) {
                        if (str != null) {
                            String musicId = aVMusic.getMusicId();
                            Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                            StickerBindMusicKeva.LIZ(musicId, str);
                            final SingleEmitter<C545340LKf> singleEmitter = emitter;
                            final AVMusic aVMusic2 = aVMusic;
                            C0SH1.LIZ(str, false, new C0SH4() { // from class: X.0zSu
                                @Override // X.C0SH4
                                public final void LIZ(Object obj) {
                                    SingleEmitter<C545340LKf> singleEmitter2 = singleEmitter;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean");
                                    singleEmitter2.onSuccess(new C545340LKf((AVMusicWaveBean) obj, aVMusic2.getMusicId(), str, null));
                                }
                            });
                        }
                    }

                    @Override // X.InterfaceC722480SFn
                    public final void onError(String str, String str2) {
                        C701690RXo.LJ().LJI(null, false);
                        emitter.onSuccess(new C545340LKf(null, null, null, context.getString(R.string.__res_0x7f112186)));
                    }
                });
            }
            ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === DraftMusicHelper.downloadMusicOnNext : end stream download ===");
            return;
        }
        C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === DraftMusicHelper.downloadMusicOnNext : start normal download ===");
        C1AOH c1aoh = C2317371Fga.LJII;
        final Context context2 = this.LIZIZ;
        final AVMusic aVMusic2 = this.LIZ;
        final InterfaceC679930Qey interfaceC679930Qey = this.LIZJ;
        c1aoh.LJJJLIIL(context2, aVMusic2, 5, true, new C1DR4() { // from class: X.0zSt
            @Override // X.C1DR4
            public final void onStart() {
            }

            @Override // X.C1DR4
            public final void onProgress(int i) {
                InterfaceC679930Qey interfaceC679930Qey2 = interfaceC679930Qey;
                if (interfaceC679930Qey2 != null) {
                    interfaceC679930Qey2.T1(i);
                }
            }

            @Override // X.C1DR4
            public final void LIZIZ(Integer num, String str) {
                C701690RXo.LJ().LJI(null, false);
                emitter.onSuccess(new C545340LKf(null, null, null, context2.getString(R.string.__res_0x7f112186)));
            }

            @Override // X.C1DR4
            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                String musicId = aVMusic2.getMusicId();
                Intrinsics.checkNotNullExpressionValue(musicId, "<get-musicId>(...)");
                StickerBindMusicKeva.LIZ(musicId, musicFile);
                emitter.onSuccess(new C545340LKf(C2268221DjV.LIZ().LJLJLLL().LJJJJI(musicWaveBean), aVMusic2.getMusicId(), musicFile, null));
            }
        });
        ToolsLogUtil.i(c432510Gqs2, "=== MusicStreamDownload: === DraftMusicHelper.downloadMusicOnNext : end normal download ===");
    }
}
