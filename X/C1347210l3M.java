package X;

import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicDetailModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.music_legacy.MusicProviderConfig;
import com.ss.android.ugc.musicprovider.util.RhythmMusicUtil;

/* renamed from: X.0l3M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347210l3M implements C1DR2 {
    public C1338440kpD LIZ;

    @Override // X.C1DR2
    public final String LJII() {
        MusicProviderConfig.getInstance().getClass();
        return MusicProviderConfig.LIZ();
    }

    @Override // X.C1DR2
    public final C1347220l3N LIZLLL(String str) {
        return new C1347220l3N(str);
    }

    @Override // X.C1DR2
    public final AVMusic LIZ(MusicModel musicModel) {
        if (musicModel != null) {
            return new C1DWQ().apply(musicModel);
        }
        return null;
    }

    @Override // X.C1DR2
    public final boolean LIZJ(int i) {
        if (MusicModel.MusicType.LOCAL.ordinal() == i) {
            return true;
        }
        return false;
    }

    @Override // X.C1DR2
    public final UrlModel LIZIZ(Object obj) {
        if (obj != null) {
            MusicModel musicModel = (MusicModel) obj;
            if (musicModel.getMusic() != null) {
                return musicModel.getMusic().getAudioTrack();
            }
            return null;
        }
        return null;
    }

    @Override // X.C1DR2
    public final String LJFF(String str) {
        String str2 = RhythmMusicUtil.MUSIC_RHYTHM_DIR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RhythmMusicUtil.MUSIC_RHYTHM_DIR);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(DigestUtils.md5Hex(str));
        sb2.append(".json");
        sb.append(StringBuilderCache.release(sb2));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kpD, X.1CmQ] */
    @Override // X.C1DR2
    public final void LJIIIIZZ(String str, final InterfaceC1347030l34 interfaceC1347030l34, Integer num) {
        ?? r1 = new C2244551CmQ<C0G80<MusicDetail>, V>() { // from class: X.0kpD
            {
                bindModel(new MusicDetailModel());
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onSuccess() {
                T t2;
                K k = this.mView;
                if (k != 0 && (t2 = this.mModel) != 0) {
                    ((InterfaceC1338450kpE) k).UX0((MusicDetail) t2.getData());
                }
            }

            @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                K k = this.mView;
                if (k != 0) {
                    ((InterfaceC1338450kpE) k).gM(exc);
                }
            }
        };
        this.LIZ = r1;
        r1.LJJ(new InterfaceC1338450kpE() { // from class: X.0l33
            @Override // X.InterfaceC1338450kpE
            public final void gM(Exception exc) {
                InterfaceC1347030l34 interfaceC1347030l342 = interfaceC1347030l34;
                if (interfaceC1347030l342 != null) {
                    interfaceC1347030l342.LIZ(exc);
                }
                this.b.LIZ = null;
            }

            @Override // X.InterfaceC1338450kpE
            public final void UX0(MusicDetail musicDetail) {
                AVMusic aVMusicApply;
                InterfaceC1347030l34 interfaceC1347030l342 = interfaceC1347030l34;
                if (interfaceC1347030l342 != null) {
                    if (musicDetail.LJJLIIIJLJLI() != null) {
                        aVMusicApply = new C1DWQ().apply(musicDetail.LJJLIIIJLJLI().convertToMusicModel());
                    } else {
                        aVMusicApply = null;
                    }
                    interfaceC1347030l342.LIZIZ(aVMusicApply);
                }
                this.b.LIZ = null;
            }
        });
        if (num != null) {
            sendRequest(str, 0, 0, 401);
        } else {
            sendRequest(str, 0);
        }
    }
}
