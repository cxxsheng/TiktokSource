package X;

import Y.AObjectS164S0100000_26;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.mob.SimilarCommodityMobEvent;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.Status;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197450h9o extends PhotoSearchResultFragment {
    public C13391055u G3;
    public final AObjectS164S0100000_26 H3 = new AObjectS164S0100000_26(this, 192);

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/videosearch/VideoSearchResultFragmentNew";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoSearchResultFragmentNew";
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final Observer<C1197710hAE<C1197550h9y>> CV() {
        return this.H3;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void OV() {
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            photoSearchModel.f12164O = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void RV() {
        PhotoEnterModel photoEnterModel;
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            photoSearchModel.o = System.currentTimeMillis();
        }
        PhotoSearchModel photoSearchModel2 = this.g;
        if (photoSearchModel2 != null) {
            C1189180gwT c1189180gwT = this.h;
            if (c1189180gwT != null) {
                photoEnterModel = c1189180gwT.a;
            } else {
                photoEnterModel = null;
            }
            photoSearchModel2.sl1(photoEnterModel);
        }
    }

    public final boolean pW() {
        String searchEntrance = getSearchEntrance();
        if (searchEntrance != null && searchEntrance.equals("short_video_comment_top_bar")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void fW(CommodityResultParam commodityResultParam) {
        CropImagesCard.CropImageView selectedEntityModel;
        CropImagesCard cropImagesCard = this.f12172t;
        if (cropImagesCard != null && (selectedEntityModel = cropImagesCard.getSelectedEntityModel()) != null) {
            selectedEntityModel.LJFF = false;
            CropImagesCard cropImagesCard2 = this.f12172t;
            if (cropImagesCard2 != null) {
                int i = selectedEntityModel.LJI;
                cropImagesCard2.LIZLLL(Integer.valueOf(i), this.L, selectedEntityModel.LJIIJ, selectedEntityModel.LJIIIZ, selectedEntityModel.LJIIJJI, selectedEntityModel.LJIIIIZZ, this.M, BV(commodityResultParam), commodityResultParam);
                return;
            }
            return;
        }
        rW(commodityResultParam);
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment
    public final void aW(String str) {
        int i;
        C1197800hAN c1197800hANYk1;
        String str2;
        String str3;
        String str4;
        final PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            String sortParams = null;
            photoSearchModel.k.setValue(new C1197710hAE<>(null, null, Status.LoadMoreLoading, null));
            C1197430h9m c1197430h9m = (C1197430h9m) photoSearchModel.K.getValue();
            C1197730hAG c1197730hAG = photoSearchModel.i;
            C1197550h9y c1197550h9y = photoSearchModel.g;
            if (c1197550h9y != null) {
                i = c1197550h9y.v;
            } else {
                i = 0;
            }
            c1197730hAG.LJIIJ = i;
            C1197790hAM c1197790hAM = photoSearchModel.n;
            if (c1197790hAM != null) {
                c1197800hANYk1 = c1197790hAM.Yk1();
            } else {
                c1197800hANYk1 = null;
            }
            String str5 = c1197730hAG.LIZIZ;
            if (str5 == null || str5.length() == 0) {
                if (c1197800hANYk1 != null) {
                    str2 = c1197800hANYk1.LJ;
                } else {
                    str2 = null;
                }
                c1197730hAG.LIZIZ = str2;
            }
            String str6 = c1197730hAG.LJ;
            if (str6 == null || str6.length() == 0) {
                if (c1197800hANYk1 != null) {
                    str3 = c1197800hANYk1.LIZ;
                } else {
                    str3 = null;
                }
                c1197730hAG.LJ = str3;
            }
            String str7 = c1197730hAG.LIZJ;
            if (str7 == null || str7.length() == 0) {
                if (c1197800hANYk1 != null) {
                    str4 = c1197800hANYk1.LJFF;
                } else {
                    str4 = null;
                }
                c1197730hAG.LIZJ = str4;
            }
            c1197730hAG.LJIIIZ = str;
            photoSearchModel.Zk1(c1197730hAG);
            c1197730hAG.LJIILJJIL = photoSearchModel.T;
            CommodityResultParam commodityResultParam = photoSearchModel.x;
            if (commodityResultParam != null) {
                sortParams = commodityResultParam.getSortParams();
            }
            c1197430h9m.LIZ(c1197730hAG, sortParams, new InterfaceC1198660hBl<C1197550h9y>() { // from class: X.0h9z
                @Override // X.InterfaceC1198660hBl
                public final void onComplete(C1197550h9y finalResult) {
                    Intrinsics.checkNotNullParameter(finalResult, "finalResult");
                }

                @Override // X.InterfaceC1198660hBl
                public final void onException(Throwable th) {
                    Exception exc;
                    MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData = photoSearchModel.k;
                    if (th instanceof Exception) {
                        exc = (Exception) th;
                    } else {
                        exc = null;
                    }
                    mutableLiveData.setValue(new C1197710hAE<>(null, exc, Status.LoadMoreFailed, null));
                }

                @Override // X.InterfaceC1198660hBl
                public final void onSuccess(C1197550h9y c1197550h9y2) {
                    C1197550h9y result = c1197550h9y2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    photoSearchModel.dl1(result);
                    photoSearchModel.bl1(result);
                    PhotoSearchModel photoSearchModel2 = photoSearchModel;
                    photoSearchModel2.g = result;
                    photoSearchModel2.k.setValue(new C1197710hAE<>(result, null, Status.LoadMoreSuccess, null));
                    photoSearchModel.ll1(result);
                    PhotoSearchModel photoSearchModel3 = photoSearchModel;
                    PhotoEnterModel photoEnterModel = photoSearchModel3.d;
                    String str8 = photoSearchModel3.P;
                    C1197730hAG c1197730hAG2 = photoSearchModel3.i;
                    C1193800h3v.LIZIZ(result, photoEnterModel, str8, c1197730hAG2.LJIIIIZZ, c1197730hAG2.LJ);
                }
            });
        }
    }

    public final void rW(CommodityResultParam commodityResultParam) {
        String enterFrom;
        String enterMethod;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoSearchModel photoSearchModel = this.g;
        if (photoSearchModel != null) {
            C1197730hAG c1197730hAG = new C1197730hAG();
            c1197730hAG.LIZ = this.L;
            c1197730hAG.LJFF = this.M;
            C1189180gwT c1189180gwT = this.h;
            String federationInfo = null;
            if (c1189180gwT != null && (photoEnterModel3 = c1189180gwT.a) != null) {
                enterFrom = photoEnterModel3.getEnterFrom();
            } else {
                enterFrom = null;
            }
            c1197730hAG.LJI = enterFrom;
            C1189180gwT c1189180gwT2 = this.h;
            if (c1189180gwT2 != null && (photoEnterModel2 = c1189180gwT2.a) != null) {
                enterMethod = photoEnterModel2.getEnterMethod();
            } else {
                enterMethod = null;
            }
            c1197730hAG.LJII = enterMethod;
            C1189180gwT c1189180gwT3 = this.h;
            if (c1189180gwT3 != null && (photoEnterModel = c1189180gwT3.a) != null) {
                federationInfo = photoEnterModel.getFederationInfo();
            }
            c1197730hAG.LJIIJJI = federationInfo;
            photoSearchModel.pl1(c1197730hAG, commodityResultParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        final Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        rW(null);
        if (pW() && (context = getContext()) != null) {
            C13391055u c13391055u = new C13391055u(context);
            c13391055u.setIllustrateClickLister(new InterfaceC13392055v() { // from class: X.0hA6
                @Override // X.InterfaceC13392055v
                public final void LIZ() {
                    String searchEnterFrom;
                    String strLIZIZ;
                    PhotoEnterModel photoEnterModel;
                    C1197450h9o c1197450h9o = this.LIZ;
                    String str = c1197450h9o.L;
                    C1189180gwT c1189180gwT = c1197450h9o.h;
                    if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                        searchEnterFrom = photoEnterModel.getSearchEnterFrom();
                    } else {
                        searchEnterFrom = null;
                    }
                    SimilarCommodityMobEvent.IntroduceIconClick introduceIconClick = new SimilarCommodityMobEvent.IntroduceIconClick();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    introduceIconClick.LJ("group_id", str, c8398039t);
                    introduceIconClick.LJ("search_position", searchEnterFrom, c8398039t);
                    introduceIconClick.LJ("photo_source", "comment_find_similar", c8398039t);
                    introduceIconClick.post();
                    Context context2 = context;
                    C817010Vua c817010Vua = C817000VuZ.LIZIZ;
                    if (c817010Vua == null || (strLIZIZ = c817010Vua.LIZIZ()) == null) {
                        strLIZIZ = C817000VuZ.LIZ.LIZIZ();
                    }
                    SmartRouter.buildRoute(context2, strLIZIZ).open();
                }
            });
            this.G3 = c13391055u;
            ViewGroup viewGroup = this.V0;
            if (viewGroup != null) {
                viewGroup.addView(c13391055u, 0, new LinearLayout.LayoutParams(-2, -2));
            }
        }
    }
}
