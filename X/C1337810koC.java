package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.new_model.MusicPassThroughResult;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.IShortVideoConfig;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0koC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1337810koC implements InterfaceC1337830koE {
    public final /* synthetic */ Activity LIZ;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ int LJFF;
    public final /* synthetic */ int LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ String LJIIIIZZ;
    public final /* synthetic */ String LJIIIZ;
    public final /* synthetic */ String LJIIJ;
    public final /* synthetic */ String LJIIJJI;
    public final /* synthetic */ String LJIIL;
    public final /* synthetic */ String LJIILIIL;
    public final /* synthetic */ Bundle LJIILJJIL;
    public final /* synthetic */ C1337310knO LJIILL;

    @Override // X.InterfaceC1337830koE
    public final void LIZ(String str, final MusicModel musicModel, C1281390jLC c1281390jLC) {
        IShortVideoConfig iShortVideoConfigShortVideoConfig = C1337870koI.LIZIZ().configService().shortVideoConfig();
        if (iShortVideoConfigShortVideoConfig.isRecording() && !iShortVideoConfigShortVideoConfig.isAllowReopenRecord()) {
            C1337870koI.LIZIZ().publishService().addMusic(musicModel);
            Intent intent = new Intent();
            intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            intent.putExtra("music_model", musicModel);
            intent.putExtra("music_origin", 0);
            MusicBuzModel musicBuzModelCover2MusicBuzModel = MusicBuzModel.cover2MusicBuzModel(musicModel);
            musicBuzModelCover2MusicBuzModel.setLocalPath(str);
            MusicPassThroughResult musicPassThroughResult = new MusicPassThroughResult();
            musicPassThroughResult.setSelectMusic(musicBuzModelCover2MusicBuzModel);
            intent.putExtra(MusicPassThroughResult.class.getName(), musicPassThroughResult);
            this.LIZ.setResult(-1, intent);
            this.LIZ.finish();
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
        asyncServiceAsyncSpi.withDialog(this.LIZ);
        asyncServiceAsyncSpi.setSnapshot(c1281390jLC);
        final boolean z = this.LIZIZ;
        final String str2 = this.LIZJ;
        final String str3 = this.LIZLLL;
        final Activity activity = this.LIZ;
        final int i = this.LJ;
        final int i2 = this.LJFF;
        final int i3 = this.LJI;
        final String str4 = this.LJII;
        final String str5 = this.LJIIIIZZ;
        final String str6 = this.LJIIIZ;
        final String str7 = this.LJIIJ;
        final String str8 = this.LJIIJJI;
        final String str9 = this.LJIIL;
        final String str10 = this.LJIILIIL;
        final Bundle bundle = this.LJIILJJIL;
        asyncServiceAsyncSpi.execute(new Function1() { // from class: X.0koB
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C1337810koC c1337810koC = this.a;
                boolean z2 = z;
                MusicModel musicModel2 = musicModel;
                String str11 = str2;
                String str12 = str3;
                Activity activity2 = activity;
                int i4 = i;
                int i5 = i2;
                int i6 = i3;
                String str13 = str4;
                String str14 = str5;
                String str15 = str6;
                String str16 = str7;
                String str17 = str8;
                String str18 = str9;
                String str19 = str10;
                Bundle bundle2 = bundle;
                c1337810koC.getClass();
                ((IExternalService) obj).asyncService("MusicRecordService", new SimpleServiceLoadCallback(z2, musicModel2, str11, str12, activity2, i4, i5, i6, str13, str14, str15, str16, str17, str18, str19, bundle2) { // from class: X.0koA
                    public final /* synthetic */ MusicModel LIZ;
                    public final /* synthetic */ String LIZIZ;
                    public final /* synthetic */ String LIZJ;
                    public final /* synthetic */ Activity LIZLLL;
                    public final /* synthetic */ int LJ;
                    public final /* synthetic */ int LJFF;
                    public final /* synthetic */ int LJI;
                    public final /* synthetic */ String LJII;
                    public final /* synthetic */ String LJIIIIZZ;
                    public final /* synthetic */ String LJIIIZ;
                    public final /* synthetic */ String LJIIJ;
                    public final /* synthetic */ String LJIIJJI;
                    public final /* synthetic */ String LJIIL;
                    public final /* synthetic */ String LJIILIIL;
                    public final /* synthetic */ Bundle LJIILJJIL;

                    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x0228  */
                    /* JADX WARN: Removed duplicated region for block: B:82:0x023e  */
                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onLoad(com.ss.android.ugc.aweme.services.AsyncAVService r37, long r38) {
                        /*
                            Method dump skipped, instructions count: 677
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1337790koA.onLoad(com.ss.android.ugc.aweme.services.AsyncAVService, long):void");
                    }

                    {
                        this.LIZ = musicModel2;
                        this.LIZIZ = str11;
                        this.LIZJ = str12;
                        this.LIZLLL = activity2;
                        this.LJ = i4;
                        this.LJFF = i5;
                        this.LJI = i6;
                        this.LJII = str13;
                        this.LJIIIIZZ = str14;
                        this.LJIIIZ = str15;
                        this.LJIIJ = str16;
                        this.LJIIJJI = str17;
                        this.LJIIL = str18;
                        this.LJIILIIL = str19;
                        this.LJIILJJIL = bundle2;
                    }
                });
                return null;
            }
        });
    }

    public C1337810koC(C1337310knO c1337310knO, Activity activity, boolean z, String str, String str2, int i, int i2, int i3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Bundle bundle) {
        this.LJIILL = c1337310knO;
        this.LIZ = activity;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = bundle;
    }
}
