package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.ImportMediaListView;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DNR, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DNR implements InterfaceC2259321DOl {
    public final /* synthetic */ ImportMediaListView a;

    @Override // X.InterfaceC2259361DOp
    public final void DK() {
    }

    @Override // X.C1DP6
    public final void Kh() {
    }

    @Override // X.InterfaceC2259361DOp
    public final void Oc() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void dismissKeyBoard() {
    }

    @Override // X.InterfaceC2259311DOk
    public final void eP() {
    }

    @Override // X.InterfaceC2259311DOk
    public final boolean enableLocalAudio() {
        return true;
    }

    @Override // X.InterfaceC2259321DOl
    public final void f3(boolean z) {
    }

    @Override // X.InterfaceC2259211DOa
    public final ChooseMusicGeneralViewHolder.StyleConfig j() {
        return new ChooseMusicGeneralViewHolder.StyleConfig();
    }

    @Override // X.InterfaceC2259321DOl
    public final void F2() {
        final Activity activity;
        Context context = this.a.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            final ImportMediaListView importMediaListView = this.a;
            C545800LLz.LIZLLL(activity, new TimonMediaCallback<Unit>() { // from class: X.12gn
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Unit unit, String str) {
                    if (i == ResultCode.RESULT_OK.getValue()) {
                        importMediaListView.LJIIJ();
                    } else {
                        FactoryPermissionUtils.openSettingActivity(activity);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.12go] */
    @Override // X.InterfaceC2259321DOl
    public final void UC() {
        Activity activity;
        Context context = this.a.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (!this.a.l) {
                C545800LLz.LJ(activity, new TimonMediaCallback<Unit>() { // from class: X.12go
                    @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                    public final void LIZ(int i, Unit unit, String str) {
                        if (i == ResultCode.RESULT_OK.getValue()) {
                            this.LIZ.LIZ();
                        }
                    }
                });
            } else {
                LIZ();
            }
        }
    }

    public final void LIZ() {
        Activity activity;
        Context context = this.a.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            ImportMediaListView importMediaListView = this.a;
            C681840Qi3 c681840Qi3 = new C681840Qi3(12);
            MusicEditMobParams musicEditMobParams = importMediaListView.f11407t;
            c681840Qi3.LIZIZ = musicEditMobParams.LIZ;
            c681840Qi3.LIZLLL = musicEditMobParams.LJ.invoke();
            c681840Qi3.LIZJ = importMediaListView.f11407t.LIZJ;
            c681840Qi3.LJJIIJ(AlbumSelectState.ONLY_MULTI_VIDEO);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, 1);
            c681840Qi3.LJII(1000L, 1200000L);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).albumService().startChooseMediaActivityForResult(activity, c681840Qi3.LIZLLL(), 2201);
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            MusicEditMobParams musicEditMobParams2 = importMediaListView.f11407t;
            c1dnwLJFF.LJJJJZI(musicEditMobParams2.LIZJ, musicEditMobParams2.LJ.invoke(), importMediaListView.f11407t.LIZ);
        }
    }

    public C1DNR(ImportMediaListView importMediaListView) {
        this.a = importMediaListView;
    }

    @Override // X.InterfaceC2259321DOl
    public final void A(TabBean.TabItem index) {
        Intrinsics.checkNotNullParameter(index, "index");
    }

    @Override // X.InterfaceC2259211DOa
    public final int Hy(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return -1;
    }

    @Override // X.InterfaceC2259211DOa
    public final boolean LJJLIIIJLLLLLLLZ(MusicBuzModel buzModel) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
        return false;
    }

    @Override // X.InterfaceC2259361DOp
    public final void Tj(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
    }

    @Override // X.InterfaceC2259361DOp
    public final void aV(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // X.InterfaceC2259361DOp
    public final void nO(C1DMK sugWord) {
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
    }

    @Override // X.InterfaceC2259361DOp
    public final void Ag(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJ(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259211DOa
    public final void C(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIILIIL(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259361DOp
    public final void Dy(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJ(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259211DOa
    public final void H0(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIJ(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259211DOa
    public final void LLLLIILLL(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIJJI(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259211DOa
    public final void V(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIIL(musicBuzModel, chooseMusicGeneralViewHolder);
    }

    @Override // X.InterfaceC2259311DOk
    public final void YK(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIIZILJ(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void ZT(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIJI(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void jn(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILL(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259361DOp
    public final void mA(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJI(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259361DOp
    public final void ml(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIL(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259311DOk
    public final void mx(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILJJIL(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259251DOe
    public final void pP(C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LIZJ(c1dog, c1dou);
    }

    @Override // X.C1DP6
    public final void pj(C2259071DNm c2259071DNm, String str) {
        C2258881DMt.LJIIIZ(c2259071DNm, str);
    }

    @Override // X.InterfaceC2259361DOp
    public final void uv(MusicSearchHistory musicSearchHistory, C288120BAx c288120BAx) {
        C2258881DMt.LJIJJLI(musicSearchHistory, c288120BAx);
    }

    @Override // X.InterfaceC2259311DOk
    public final void wE(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIJ(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void x7(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILLIIL(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259251DOe
    public final void E9(MusicBuzModel musicBuzModel, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LJFF(musicBuzModel, c1dog, c1dou);
    }

    @Override // X.InterfaceC2259321DOl
    public final void O5(C1DO0 c1do0, Banner banner, int i) {
        C2258881DMt.LIZ(c1do0, banner);
    }

    @Override // X.InterfaceC2259321DOl
    public final void vt(C1DO0 c1do0, Banner banner, int i) {
        C2258881DMt.LIZIZ(c1do0, banner);
    }

    @Override // X.InterfaceC2259211DOa
    public final void n0(MusicBuzModel buzModel, int i, int i2) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259211DOa
    public final void sU(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, Integer num) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259211DOa
    public final void yx(MusicBuzModel buzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1344750kzO c1344750kzO) {
        Intrinsics.checkNotNullParameter(buzModel, "buzModel");
    }

    @Override // X.InterfaceC2259251DOe
    public final void Pb(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LJ(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
    }

    @Override // X.InterfaceC2259251DOe
    public final void Rr(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LJIIIIZZ(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
    }

    @Override // X.InterfaceC2259251DOe
    public final void Y5(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LIZLLL(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
    }

    @Override // X.InterfaceC2259251DOe
    public final void ab(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LJI(musicBuzModel, chooseMusicGeneralViewHolder, c1dog, c1dou);
    }

    @Override // X.InterfaceC2259251DOe
    public final void ua(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder, C1DOG c1dog, C1DOU c1dou) {
        C2258881DMt.LJII(musicBuzModel, c1dog, c1dou);
    }
}
