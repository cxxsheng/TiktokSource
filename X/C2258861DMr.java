package X;

import com.ss.android.ugc.aweme.choosemusic.fragment.ChooseMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.fragment.SearchMusicDataModel;
import com.ss.android.ugc.aweme.choosemusic.model.SearchSugEntity;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateView;
import com.ss.android.ugc.aweme.choosemusic.view.SearchMusicIntermediateWrapper;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.choosemusic.history.MusicSearchHistory;
import com.ss.android.ugc.aweme.music.dependencies.IMusicInternalService;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.adapter.bean.TabBean;
import com.ss.android.ugc.aweme.music.uipack.adapter.viewholder.ChooseMusicGeneralViewHolder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2258861DMr implements InterfaceC2259321DOl {
    public final /* synthetic */ SearchMusicIntermediateView a;

    @Override // X.InterfaceC2259321DOl
    public final void F2() {
    }

    @Override // X.C1DP6
    public final void Kh() {
    }

    @Override // X.InterfaceC2259321DOl
    public final void UC() {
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

    @Override // X.InterfaceC2259361DOp
    public final void DK() {
        String str;
        String str2;
        AbstractC2239811Cem searchHistoryManager = this.a.getSearchHistoryManager();
        ((ArrayList) searchHistoryManager.LJFF).clear();
        searchHistoryManager.LJI();
        this.a.E1();
        IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
        C1DNW c1dnwLJFF = iMusicInternalService.LJFF();
        C1DMG pageDate = this.a.getPageDate();
        String str3 = null;
        if (pageDate != null) {
            str = pageDate.LIZ;
        } else {
            str = null;
        }
        c1dnwLJFF.LJJIFFI(str, "clear_search_records");
        if (!this.a.getModel().n) {
            C1DNW c1dnwLJFF2 = iMusicInternalService.LJFF();
            ChooseMusicDataModel chooseMusicDataModel = this.a.getChooseMusicDataModel();
            if (chooseMusicDataModel != null) {
                str2 = chooseMusicDataModel.M;
            } else {
                str2 = null;
            }
            C1DMG pageDate2 = this.a.getPageDate();
            if (pageDate2 != null) {
                str3 = pageDate2.LIZIZ;
            }
            c1dnwLJFF2.LJJJLL(null, str2, "clear_all", str3, null);
        }
    }

    @Override // X.InterfaceC2259361DOp
    public final void Oc() {
        String str;
        String str2;
        SearchMusicDataModel model = this.a.getModel();
        if (model.f8900m) {
            model.f8900m = false;
            model.il1();
        }
        IMusicInternalService iMusicInternalService = C1234190i74.LIZ;
        C1DNW c1dnwLJFF = iMusicInternalService.LJFF();
        C1DMG pageDate = this.a.getPageDate();
        String str3 = null;
        if (pageDate != null) {
            str = pageDate.LIZ;
        } else {
            str = null;
        }
        c1dnwLJFF.LJJIFFI(str, "expand_search_records");
        if (!this.a.getModel().n) {
            C1DNW c1dnwLJFF2 = iMusicInternalService.LJFF();
            ChooseMusicDataModel chooseMusicDataModel = this.a.getChooseMusicDataModel();
            if (chooseMusicDataModel != null) {
                str2 = chooseMusicDataModel.M;
            } else {
                str2 = null;
            }
            C1DMG pageDate2 = this.a.getPageDate();
            if (pageDate2 != null) {
                str3 = pageDate2.LIZIZ;
            }
            c1dnwLJFF2.LJJJLL(null, str2, "show_all", str3, null);
        }
    }

    public C2258861DMr(SearchMusicIntermediateView searchMusicIntermediateView) {
        this.a = searchMusicIntermediateView;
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
    public final void nO(C1DMK sugWord) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        C1DMG pageDate = this.a.getPageDate();
        String str3 = null;
        if (pageDate != null) {
            str = pageDate.LIZ;
        } else {
            str = null;
        }
        C1DMG pageDate2 = this.a.getPageDate();
        if (pageDate2 != null) {
            str2 = pageDate2.LIZIZ;
        } else {
            str2 = null;
        }
        String strLIZ = sugWord.LIZ();
        String strLIZIZ = sugWord.LIZIZ();
        Integer num = sugWord.LIZJ;
        C1DMG pageDate3 = this.a.getPageDate();
        if (pageDate3 != null) {
            str3 = pageDate3.LIZJ;
        }
        c1dnwLJFF.LJJJJZ(num, str, str2, strLIZ, strLIZIZ, str3);
    }

    @Override // X.InterfaceC2259361DOp
    public final void aV(C1DMK sugWord) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sugWord, "sugWord");
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.a.b;
        if (searchMusicIntermediateWrapper != null) {
            searchMusicIntermediateWrapper.setLastKeyWordInEditText(sugWord.LIZIZ());
        }
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper2 = this.a.b;
        String str3 = "";
        if (searchMusicIntermediateWrapper2 != null) {
            String strLIZIZ = sugWord.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            searchMusicIntermediateWrapper2.setEditText(strLIZIZ);
        }
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper3 = this.a.b;
        if (searchMusicIntermediateWrapper3 != null) {
            String strLIZIZ2 = sugWord.LIZIZ();
            if (strLIZIZ2 != null) {
                str3 = strLIZIZ2;
            }
            searchMusicIntermediateWrapper3.LJI(str3, "search_discovery");
        }
        C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
        C1DMG pageDate = this.a.getPageDate();
        String str4 = null;
        if (pageDate != null) {
            str = pageDate.LIZ;
        } else {
            str = null;
        }
        C1DMG pageDate2 = this.a.getPageDate();
        if (pageDate2 != null) {
            str2 = pageDate2.LIZIZ;
        } else {
            str2 = null;
        }
        String strLIZ = sugWord.LIZ();
        String strLIZIZ3 = sugWord.LIZIZ();
        Integer num = sugWord.LIZJ;
        C1DMG pageDate3 = this.a.getPageDate();
        if (pageDate3 != null) {
            str4 = pageDate3.LIZJ;
        }
        c1dnwLJFF.LJJIJ(num, str, str2, strLIZ, strLIZIZ3, str4);
    }

    @Override // X.InterfaceC2259361DOp
    public final void Ag(SearchSugEntity searchSugEntity, C287520B8p c287520B8p) {
        C2258881DMt.LJJ(searchSugEntity, c287520B8p);
    }

    @Override // X.InterfaceC2259211DOa
    public final void C(MusicBuzModel musicBuzModel, ChooseMusicGeneralViewHolder chooseMusicGeneralViewHolder) {
        C2258881DMt.LJIILIIL(musicBuzModel, chooseMusicGeneralViewHolder);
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

    @Override // X.InterfaceC2259311DOk
    public final void wE(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIJ(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259311DOk
    public final void x7(C532600Knv c532600Knv, C1DOR c1dor) {
        C2258881DMt.LJIILLIIL(c532600Knv, c1dor);
    }

    @Override // X.InterfaceC2259361DOp
    public final void Dy(MusicSearchHistory history, C288120BAx viewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper = this.a.b;
        if (searchMusicIntermediateWrapper != null) {
            searchMusicIntermediateWrapper.setLastKeyWordInEditText(history.getKeyword());
        }
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper2 = this.a.b;
        String str2 = "";
        if (searchMusicIntermediateWrapper2 != null) {
            String keyword = history.getKeyword();
            if (keyword == null) {
                keyword = "";
            }
            searchMusicIntermediateWrapper2.setEditText(keyword);
        }
        SearchMusicIntermediateWrapper searchMusicIntermediateWrapper3 = this.a.b;
        if (searchMusicIntermediateWrapper3 != null) {
            String keyword2 = history.getKeyword();
            if (keyword2 != null) {
                str2 = keyword2;
            }
            searchMusicIntermediateWrapper3.LJI(str2, "search_history");
        }
        Integer numD1 = SearchMusicIntermediateView.D1(this.a.getModel(), history);
        if (!this.a.getModel().n) {
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            ChooseMusicDataModel chooseMusicDataModel = this.a.getChooseMusicDataModel();
            String str3 = null;
            if (chooseMusicDataModel != null) {
                str = chooseMusicDataModel.M;
            } else {
                str = null;
            }
            C1DMG pageDate = this.a.getPageDate();
            if (pageDate != null) {
                str3 = pageDate.LIZIZ;
            }
            c1dnwLJFF.LJJJLL(numD1, str, "click", str3, history.getKeyword());
        }
    }

    @Override // X.InterfaceC2259361DOp
    public final void ml(MusicSearchHistory history, C288120BAx viewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Integer numD1 = SearchMusicIntermediateView.D1(this.a.getModel(), history);
        if (!this.a.getModel().n) {
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            ChooseMusicDataModel chooseMusicDataModel = this.a.getChooseMusicDataModel();
            String str2 = null;
            if (chooseMusicDataModel != null) {
                str = chooseMusicDataModel.M;
            } else {
                str = null;
            }
            C1DMG pageDate = this.a.getPageDate();
            if (pageDate != null) {
                str2 = pageDate.LIZIZ;
            }
            c1dnwLJFF.LJJJLL(numD1, str, "show_single", str2, history.getKeyword());
        }
    }

    @Override // X.InterfaceC2259361DOp
    public final void uv(MusicSearchHistory history, C288120BAx viewHolder) {
        String str;
        Intrinsics.checkNotNullParameter(history, "history");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Integer numD1 = SearchMusicIntermediateView.D1(this.a.getModel(), history);
        AbstractC2239811Cem searchHistoryManager = this.a.getSearchHistoryManager();
        ((ArrayList) searchHistoryManager.LJFF).remove(history);
        searchHistoryManager.LJI();
        this.a.E1();
        if (!this.a.getModel().n) {
            C1DNW c1dnwLJFF = C1234190i74.LIZ.LJFF();
            ChooseMusicDataModel chooseMusicDataModel = this.a.getChooseMusicDataModel();
            String str2 = null;
            if (chooseMusicDataModel != null) {
                str = chooseMusicDataModel.M;
            } else {
                str = null;
            }
            C1DMG pageDate = this.a.getPageDate();
            if (pageDate != null) {
                str2 = pageDate.LIZIZ;
            }
            c1dnwLJFF.LJJJLL(numD1, str, "clear", str2, history.getKeyword());
        }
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
