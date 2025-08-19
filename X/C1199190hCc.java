package X;

import Y.AObjectS164S0100000_26;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.mob.ECSearchPageActionEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.vision.background.image.SearchPhotoDraweeView;
import com.ss.android.ugc.aweme.search.vision.crop.ScrollableCropWindowView;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchCostExperiment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import com.ss.android.ugc.aweme.search.vision.widget.scandot.PhotoSearchScanDotContainer;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199190hCc extends AmeBaseFragment {
    public static final /* synthetic */ int p = 0;
    public ViewGroup c;
    public SearchPhotoDraweeView d;
    public ScrollableCropWindowView e;
    public PhotoSearchModel f;
    public C1189180gwT g;
    public C1199050hCO h;
    public C1197790hAM j;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f3053m;
    public final C1199230hCg k = new C1199230hCg();
    public final AObjectS164S0100000_26 n = new AObjectS164S0100000_26(this, 224);
    public final C1199220hCf o = new BaseControllerListener<ImageInfo>() { // from class: X.0hCf
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFailure(String str, Throwable th) {
            MutableLiveData<ImageInfo> mutableLiveData;
            PhotoSearchModel photoSearchModel = this.LIZ.f;
            if (photoSearchModel != null && (mutableLiveData = photoSearchModel.l) != null) {
                mutableLiveData.setValue(null);
            }
            super.onFailure(str, th);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
        public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
            MutableLiveData<Boolean> mutableLiveData;
            C1199190hCc c1199190hCc;
            List<String> list;
            Object layoutParams;
            MutableLiveData<ImageInfo> mutableLiveData2;
            ImageInfo imageInfo = (ImageInfo) obj;
            super.onFinalImageSet(str, imageInfo, animatable);
            if (imageInfo != null) {
                PhotoSearchModel photoSearchModel = this.LIZ.f;
                if (photoSearchModel != null && (mutableLiveData2 = photoSearchModel.l) != null) {
                    mutableLiveData2.setValue(imageInfo);
                }
                if (imageInfo.getWidth() > 0) {
                    int screenWidth = ScreenUtils.getScreenWidth(this.LIZ.getContext());
                    int height = (int) (imageInfo.getHeight() * ((ScreenUtils.getScreenWidth(this.LIZ.getContext()) * 1.0f) / imageInfo.getWidth()));
                    ViewGroup.MarginLayoutParams marginLayoutParams = null;
                    if (height > ScreenUtils.getScreenHeight(this.LIZ.getContext())) {
                        ViewGroup viewGroup = this.LIZ.c;
                        if (viewGroup != null) {
                            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = -1;
                                layoutParams2.height = -1;
                            } else {
                                layoutParams2 = null;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
                        }
                        ViewGroup viewGroup2 = this.LIZ.c;
                        if (viewGroup2 != null) {
                            layoutParams = viewGroup2.getLayoutParams();
                        } else {
                            layoutParams = null;
                        }
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        }
                        if (marginLayoutParams != null) {
                            marginLayoutParams.topMargin = 0;
                        }
                        ScrollableCropWindowView scrollableCropWindowView = this.LIZ.e;
                        if (scrollableCropWindowView != null) {
                            scrollableCropWindowView.setNeedUpdateRect(false);
                        }
                        ScrollableCropWindowView scrollableCropWindowView2 = this.LIZ.e;
                        if (scrollableCropWindowView2 != null) {
                            scrollableCropWindowView2.setCanDrag(true);
                        }
                        SearchPhotoDraweeView searchPhotoDraweeView = this.LIZ.d;
                        if (searchPhotoDraweeView != null) {
                            searchPhotoDraweeView.setCanDrag(true);
                        }
                    } else {
                        ViewGroup viewGroup3 = this.LIZ.c;
                        if (viewGroup3 != null) {
                            ViewGroup.LayoutParams layoutParams3 = viewGroup3.getLayoutParams();
                            if (layoutParams3 != 0) {
                                layoutParams3.width = screenWidth;
                                layoutParams3.height = height;
                                marginLayoutParams = layoutParams3;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, marginLayoutParams);
                        }
                        ScrollableCropWindowView scrollableCropWindowView3 = this.LIZ.e;
                        if (scrollableCropWindowView3 != null) {
                            scrollableCropWindowView3.setNeedUpdateRect(true);
                        }
                    }
                    SearchPhotoDraweeView searchPhotoDraweeView2 = this.LIZ.d;
                    if (searchPhotoDraweeView2 != null) {
                        searchPhotoDraweeView2.update(imageInfo.getWidth(), imageInfo.getHeight());
                    }
                    C1199190hCc c1199190hCc2 = this.LIZ;
                    ScrollableCropWindowView scrollableCropWindowView4 = c1199190hCc2.e;
                    if (scrollableCropWindowView4 != null) {
                        scrollableCropWindowView4.f12162O = height;
                        scrollableCropWindowView4.P = screenWidth;
                    }
                    if (!c1199190hCc2.l && Utils.LJIILLIIL(c1199190hCc2.g) && (list = (c1199190hCc = this.LIZ).f3053m) != null) {
                        c1199190hCc.l = true;
                        c1199190hCc.wV(list, c1199190hCc.n);
                    }
                    View view = this.LIZ.getView();
                    if (view != null) {
                        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                    }
                    SearchPhotoDraweeView searchPhotoDraweeView3 = this.LIZ.d;
                    if (searchPhotoDraweeView3 != null) {
                        searchPhotoDraweeView3.setAlpha(1.0f);
                    }
                }
                PhotoSearchModel photoSearchModel2 = this.LIZ.f;
                if (photoSearchModel2 != null && (mutableLiveData = photoSearchModel2.f12165m) != null) {
                    mutableLiveData.setValue(Boolean.TRUE);
                }
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/background/PhotoSearchBackgroundFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhotoSearchBackgroundFragment";
    }

    public final void vV(String localFilePath) {
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        UrlModel urlModelLIZIZ = C526720KeR.LIZIZ(localFilePath);
        Uri uri = Uri.parse(localFilePath);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        C1217850hgi.LIZ(uri);
        C1199240hCh c1199240hCh = new C1199240hCh(this.d);
        c1199240hCh.LIZIZ = urlModelLIZIZ;
        c1199240hCh.LJFF = null;
        c1199240hCh.LJ = this.o;
        c1199240hCh.LJI = true;
        c1199240hCh.LJII = true;
        C1217850hgi.LIZLLL(c1199240hCh);
    }

    public final void uV(Function0<Unit> function0) {
        String searchChannel;
        String searchEntrance;
        int i;
        int canvasHeight;
        int i2;
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        String searchChannel2;
        int i3;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        ScrollableCropWindowView scrollableCropWindowView;
        ScrollableCropWindowView scrollableCropWindowView2 = this.e;
        int canvasHeight2 = 0;
        if (scrollableCropWindowView2 != null) {
            scrollableCropWindowView2.setVisibility(0);
        }
        if (!Utils.LJIILLIIL(this.g) && (scrollableCropWindowView = this.e) != null) {
            scrollableCropWindowView.LJIIL(function0);
        }
        C1189180gwT c1189180gwT = this.g;
        ViewGroup.LayoutParams layoutParams4 = null;
        searchEntrance = null;
        String searchEntrance2 = null;
        if (c1189180gwT != null && (photoEnterModel4 = c1189180gwT.a) != null) {
            searchChannel = photoEnterModel4.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1189180gwT c1189180gwT2 = this.g;
        if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
            searchEntrance = photoEnterModel3.getSearchEntrance();
        } else {
            searchEntrance = null;
        }
        if (C1198550hBa.LIZ(searchChannel, searchEntrance)) {
            i = 17;
        } else {
            i = 48;
        }
        ScrollableCropWindowView scrollableCropWindowView3 = this.e;
        if (scrollableCropWindowView3 != null) {
            canvasHeight = scrollableCropWindowView3.getCanvasHeight();
        } else {
            canvasHeight = 0;
        }
        C1199050hCO c1199050hCO = this.h;
        if (c1199050hCO != null) {
            i2 = c1199050hCO.b;
        } else {
            i2 = 0;
        }
        if (canvasHeight < i2) {
            SearchPhotoDraweeView searchPhotoDraweeView = this.d;
            if (searchPhotoDraweeView != null) {
                searchPhotoDraweeView.setCanDrag(false);
            }
            ScrollableCropWindowView scrollableCropWindowView4 = this.e;
            if (scrollableCropWindowView4 != null) {
                scrollableCropWindowView4.setCanDrag(false);
            }
            ViewGroup viewGroup = this.c;
            if (viewGroup != null) {
                layoutParams2 = viewGroup.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams2) != null) {
                C1189180gwT c1189180gwT3 = this.g;
                if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null) {
                    searchChannel2 = photoEnterModel2.getSearchChannel();
                } else {
                    searchChannel2 = null;
                }
                C1189180gwT c1189180gwT4 = this.g;
                if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null) {
                    searchEntrance2 = photoEnterModel.getSearchEntrance();
                }
                if (!C1198550hBa.LIZ(searchChannel2, searchEntrance2)) {
                    C1199050hCO c1199050hCO2 = this.h;
                    if (c1199050hCO2 != null) {
                        i3 = c1199050hCO2.b;
                    } else {
                        i3 = 0;
                    }
                    ScrollableCropWindowView scrollableCropWindowView5 = this.e;
                    if (scrollableCropWindowView5 != null) {
                        canvasHeight2 = scrollableCropWindowView5.getCanvasHeight();
                    }
                    canvasHeight2 = (i3 - canvasHeight2) / 2;
                }
                layoutParams3.topMargin = canvasHeight2;
                layoutParams3.gravity = i;
                ViewGroup viewGroup2 = this.c;
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams3);
                    return;
                }
                return;
            }
            return;
        }
        SearchPhotoDraweeView searchPhotoDraweeView2 = this.d;
        if (searchPhotoDraweeView2 != null) {
            searchPhotoDraweeView2.setCanDrag(true);
        }
        ScrollableCropWindowView scrollableCropWindowView6 = this.e;
        if (scrollableCropWindowView6 != null) {
            scrollableCropWindowView6.setCanDrag(true);
        }
        ViewGroup viewGroup3 = this.c;
        if (viewGroup3 != null) {
            layoutParams4 = viewGroup3.getLayoutParams();
        }
        if (!(layoutParams4 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams4) == null) {
            return;
        }
        layoutParams.topMargin = 0;
        layoutParams.gravity = i;
        ViewGroup viewGroup4 = this.c;
        if (viewGroup4 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup4, layoutParams);
    }

    public final void wV(List<String> list, Observer<C1197710hAE<C1197550h9y>> observer) {
        int iHashCode;
        PhotoSearchModel photoSearchModel;
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData;
        RectF rectF;
        PhotoEnterModel photoEnterModel;
        Intrinsics.checkNotNullParameter(observer, "observer");
        try {
            C1189180gwT c1189180gwT = this.g;
            if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null) {
                iHashCode = photoEnterModel.hashCode();
            } else {
                iHashCode = -1;
            }
            ECSearchPageActionEvent eCSearchPageActionEventLIZ = C1198830hC2.LIZ(iHashCode);
            if (eCSearchPageActionEventLIZ != null) {
                eCSearchPageActionEventLIZ.LJJIIJZLJL = 3;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String detection = (String) obj;
                    ScrollableCropWindowView scrollableCropWindowView = this.e;
                    if (scrollableCropWindowView != null) {
                        Intrinsics.checkNotNullParameter(detection, "detection");
                        rectF = C617960O5n.LIZ(scrollableCropWindowView.P, scrollableCropWindowView.f12162O, detection);
                    } else {
                        rectF = new RectF();
                    }
                    arrayList.add(new C1199830hDe(i, rectF, true, false, 116));
                    i = i2;
                }
                ScrollableCropWindowView scrollableCropWindowView2 = this.e;
                if (scrollableCropWindowView2 != null) {
                    scrollableCropWindowView2.setPointList(arrayList);
                }
                ScrollableCropWindowView scrollableCropWindowView3 = this.e;
                if (scrollableCropWindowView3 != null) {
                    scrollableCropWindowView3.LJIIIZ();
                }
                ScrollableCropWindowView scrollableCropWindowView4 = this.e;
                if (scrollableCropWindowView4 != null) {
                    scrollableCropWindowView4.setOnRectMoveListener(new InterfaceC1199900hDl() { // from class: X.0hCD
                        @Override // X.InterfaceC1199900hDl
                        public final void LIZ(RectF rect, C1199830hDe c1199830hDe) {
                            String strLJIILL;
                            MutableLiveData<C1197800hAN> mutableLiveData2;
                            int i3;
                            Intrinsics.checkNotNullParameter(rect, "rect");
                            ScrollableCropWindowView scrollableCropWindowView5 = this.LIZ.e;
                            if (scrollableCropWindowView5 == null || (strLJIILL = scrollableCropWindowView5.LJIILL(rect)) == null) {
                                strLJIILL = "";
                            }
                            C1197790hAM c1197790hAM = this.LIZ.j;
                            if (c1197790hAM != null && (mutableLiveData2 = c1197790hAM.b) != null) {
                                if (c1199830hDe != null) {
                                    i3 = c1199830hDe.LIZ;
                                } else {
                                    i3 = 0;
                                }
                                mutableLiveData2.setValue(new C1197800hAN(strLJIILL, Integer.valueOf(i3), "user_draw", 56));
                            }
                        }

                        @Override // X.InterfaceC1199900hDl
                        public final void LIZIZ(RectF rect, C1199830hDe c1199830hDe) {
                            String strLJIILL;
                            MutableLiveData<String> mutableLiveData2;
                            int iValueOf;
                            String imageQueryUri;
                            String enterFromSecond;
                            C1183050gma c1183050gma;
                            SearchEnterParam searchEnterParamLJJJZ;
                            C1197550h9y c1197550h9y;
                            PhotoSearchBusinessConfig photoSearchBusinessConfig;
                            C1183050gma c1183050gma2;
                            C1183050gma c1183050gma3;
                            Intrinsics.checkNotNullParameter(rect, "rect");
                            ScrollableCropWindowView scrollableCropWindowView5 = this.LIZ.e;
                            if (scrollableCropWindowView5 == null || (strLJIILL = scrollableCropWindowView5.LJIILL(rect)) == null) {
                                strLJIILL = "";
                            }
                            boolean zLIZ = PhotoSearchCostExperiment.LIZ();
                            if (zLIZ) {
                                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                                PhotoSearchModel photoSearchModel2 = this.LIZ.f;
                                if (photoSearchModel2 != null) {
                                    c1183050gma3 = photoSearchModel2.e;
                                } else {
                                    c1183050gma3 = null;
                                }
                                c1182980gmT.getClass();
                                SearchResultShowEvent searchResultShowEventLJIIJJI = C1182980gmT.LJIIJJI(17, c1183050gma3, null, 0L);
                                if (searchResultShowEventLJIIJJI != null) {
                                    searchResultShowEventLJIIJJI.LJJIFFI(Utils.LIZJ(this.LIZ.g));
                                }
                            }
                            PhotoSearchModel photoSearchModel3 = this.LIZ.f;
                            if (photoSearchModel3 != null) {
                                SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
                                C1199190hCc c1199190hCc = this.LIZ;
                                if (zLIZ) {
                                    C1182980gmT c1182980gmT2 = C1182980gmT.LIZ;
                                    PhotoSearchModel photoSearchModel4 = c1199190hCc.f;
                                    if (photoSearchModel4 != null) {
                                        c1183050gma2 = photoSearchModel4.e;
                                    } else {
                                        c1183050gma2 = null;
                                    }
                                    SearchResultShowEvent.LJJIJLIJ(C1182980gmT.LJIIIZ(c1183050gma2));
                                }
                                searchPhotoRequest.LIZLLL = strLJIILL;
                                if (c1199830hDe != null && !c1199830hDe.LJI) {
                                    iValueOf = Integer.valueOf(c1199830hDe.LIZ);
                                } else {
                                    iValueOf = 100;
                                }
                                searchPhotoRequest.LJ = iValueOf;
                                searchPhotoRequest.LJI = "user_draw";
                                PhotoSearchModel photoSearchModel5 = c1199190hCc.f;
                                if (photoSearchModel5 != null && (c1197550h9y = photoSearchModel5.g) != null && (photoSearchBusinessConfig = c1197550h9y.D) != null) {
                                    imageQueryUri = photoSearchBusinessConfig.getImageQueryUri();
                                } else {
                                    imageQueryUri = null;
                                }
                                searchPhotoRequest.LIZIZ = imageQueryUri;
                                ISearchBusinessService.LIZ.getClass();
                                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                                if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(c1199190hCc.getContext())) != null) {
                                    enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
                                } else {
                                    enterFromSecond = null;
                                }
                                searchPhotoRequest.LJIIIZ = enterFromSecond;
                                if (zLIZ) {
                                    C1182980gmT c1182980gmT3 = C1182980gmT.LIZ;
                                    PhotoSearchModel photoSearchModel6 = c1199190hCc.f;
                                    if (photoSearchModel6 != null) {
                                        c1183050gma = photoSearchModel6.e;
                                    } else {
                                        c1183050gma = null;
                                    }
                                    C1182980gmT.LJIIIZ(c1183050gma).LJJIJL(null);
                                }
                                photoSearchModel3.ol1(searchPhotoRequest, null);
                            }
                            C1197790hAM c1197790hAM = this.LIZ.j;
                            if (c1197790hAM != null && (mutableLiveData2 = c1197790hAM.a) != null) {
                                mutableLiveData2.setValue(strLJIILL);
                            }
                        }
                    });
                }
            }
            ScrollableCropWindowView scrollableCropWindowView5 = this.e;
            if (scrollableCropWindowView5 != null && scrollableCropWindowView5.getHeight() > 0 && (photoSearchModel = this.f) != null && (mutableLiveData = photoSearchModel.k) != null) {
                mutableLiveData.removeObserver(observer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.bac2.pho64", "secrocovwi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String localFilePath;
        String searchChannel;
        PhotoEnterModel photoEnterModel;
        String searchEntrance;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData;
        SearchPhotoRequest searchPhotoRequest;
        String str;
        C1197550h9y c1197550h9y;
        PhotoSearchBusinessConfig photoSearchBusinessConfig;
        List<String> imageQueryDetections;
        String string;
        ViewOnTouchListenerC1200740hF7 attacher;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bkj);
        this.d = (SearchPhotoDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_j_res_0x7f0a65fd);
        ScrollableCropWindowView scrollableCropWindowView = (ScrollableCropWindowView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ffu);
        this.e = scrollableCropWindowView;
        if (scrollableCropWindowView != null) {
            scrollableCropWindowView.setDotContainer((PhotoSearchScanDotContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wu0));
        }
        ScrollableCropWindowView scrollableCropWindowView2 = this.e;
        String searchImageUrl = null;
        if (scrollableCropWindowView2 != null) {
            SearchPhotoDraweeView searchPhotoDraweeView = this.d;
            if (searchPhotoDraweeView != null) {
                attacher = searchPhotoDraweeView.getAttacher();
            } else {
                attacher = null;
            }
            scrollableCropWindowView2.setAttacher(attacher);
        }
        SearchPhotoDraweeView searchPhotoDraweeView2 = this.d;
        if (searchPhotoDraweeView2 != null) {
            searchPhotoDraweeView2.setOnViewDragListener(new InterfaceC1200100hE5() { // from class: X.0hCj
                @Override // X.InterfaceC1200100hE5
                public final void LIZ(float f, float f2) {
                    ScrollableCropWindowView scrollableCropWindowView3 = this.LIZ.e;
                    if (scrollableCropWindowView3 != null) {
                        scrollableCropWindowView3.LIZ(f, f2);
                    }
                }
            });
        }
        FragmentActivity activity = getActivity();
        String str2 = "";
        if (activity != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                string = arguments.getString("modle_type", "");
            } else {
                string = null;
            }
            if (Intrinsics.areEqual(string, "fragment")) {
                this.f = (PhotoSearchModel) ViewModelProviders.of(requireParentFragment()).get(PhotoSearchModel.class);
                this.g = (C1189180gwT) ViewModelProviders.of(requireParentFragment()).get(C1189180gwT.class);
            } else {
                this.f = C1181550gkA.LIZ(activity);
                this.g = C0YNI.LIZIZ(activity);
            }
            this.h = C1181560gkB.LIZ(activity);
            C1197910hAY.LIZ(activity);
            this.j = C1197900hAX.LIZ(activity);
        }
        ScrollableCropWindowView scrollableCropWindowView3 = this.e;
        if (scrollableCropWindowView3 != null) {
            scrollableCropWindowView3.setMBottomPanelViewModel(this.h);
        }
        SearchPhotoDraweeView searchPhotoDraweeView3 = this.d;
        if (searchPhotoDraweeView3 != null) {
            searchPhotoDraweeView3.setMBottomPanelViewModel(this.h);
        }
        PhotoSearchModel photoSearchModel = this.f;
        if (photoSearchModel != null && (searchPhotoRequest = photoSearchModel.h) != null) {
            searchPhotoRequest.LJ = 0;
            PhotoSearchModel photoSearchModel2 = this.f;
            if (photoSearchModel2 != null && (c1197550h9y = photoSearchModel2.g) != null && (photoSearchBusinessConfig = c1197550h9y.D) != null && (imageQueryDetections = photoSearchBusinessConfig.getImageQueryDetections()) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(imageQueryDetections, 0);
            } else {
                str = null;
            }
            searchPhotoRequest.LIZLLL = str;
        }
        PhotoSearchModel photoSearchModel3 = this.f;
        if (photoSearchModel3 != null) {
            photoSearchModel3.N = true;
            MutableLiveData<C1197710hAE<C1197550h9y>> mutableLiveData2 = photoSearchModel3.k;
            if (mutableLiveData2 != null) {
                mutableLiveData2.removeObserver(this.n);
            }
        }
        PhotoSearchModel photoSearchModel4 = this.f;
        if (photoSearchModel4 != null && (mutableLiveData = photoSearchModel4.k) != null) {
            mutableLiveData.observeForever(this.n);
        }
        SearchPhotoDraweeView searchPhotoDraweeView4 = this.d;
        if (searchPhotoDraweeView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(searchPhotoDraweeView4, new View.OnLongClickListener() { // from class: X.050z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, ViewOnLongClickListenerC13266050z.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(ViewOnLongClickListenerC13266050z viewOnLongClickListenerC13266050z, View view2) {
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(viewOnLongClickListenerC13266050z.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.bac2.PhotoSearchBackgroundFragment$onViewCreated$4", "com_ss_android_ugc_aweme_search_vision_background_PhotoSearchBackgroundFragment$onViewCreated$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    viewOnLongClickListenerC13266050z.getClass();
                    if (Boolean.TRUE != null) {
                        return true;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        C1189180gwT c1189180gwT = this.g;
        if (c1189180gwT != null && (photoEnterModel4 = c1189180gwT.a) != null) {
            localFilePath = photoEnterModel4.getLocalFilePath();
        } else {
            localFilePath = null;
        }
        C1189180gwT c1189180gwT2 = this.g;
        if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
            searchImageUrl = photoEnterModel3.getSearchImageUrl();
        }
        if (!TextUtils.isEmpty(localFilePath)) {
            Intrinsics.checkNotNull(localFilePath);
            vV(localFilePath);
        } else if (!TextUtils.isEmpty(searchImageUrl)) {
            Intrinsics.checkNotNull(searchImageUrl);
            C1198580hBd.LIZ(new InterfaceC1894670zIM() { // from class: X.0hCX
                @Override // X.InterfaceC1894670zIM
                public final void onError() {
                }

                @Override // X.InterfaceC1894670zIM
                public final void onFinish(String path) {
                    PhotoEnterModel photoEnterModel5;
                    Intrinsics.checkNotNullParameter(path, "path");
                    C1189180gwT c1189180gwT3 = this.LIZ.g;
                    if (c1189180gwT3 != null && (photoEnterModel5 = c1189180gwT3.a) != null) {
                        photoEnterModel5.setLocalFilePath(path);
                    }
                    this.LIZ.vV(path);
                }
            }, searchImageUrl);
        }
        C1199230hCg c1199230hCg = this.k;
        C1189180gwT c1189180gwT3 = this.g;
        if (c1189180gwT3 == null || (photoEnterModel2 = c1189180gwT3.a) == null || (searchChannel = photoEnterModel2.getSearchChannel()) == null) {
            searchChannel = "";
        }
        c1199230hCg.getClass();
        c1199230hCg.LIZIZ = searchChannel;
        C1199230hCg c1199230hCg2 = this.k;
        C1189180gwT c1189180gwT4 = this.g;
        if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null && (searchEntrance = photoEnterModel.getSearchEntrance()) != null) {
            str2 = searchEntrance;
        }
        c1199230hCg2.getClass();
        c1199230hCg2.LIZJ = str2;
        C1199230hCg c1199230hCg3 = this.k;
        ViewGroup viewGroup = this.c;
        c1199230hCg3.getClass();
        if (C1198550hBa.LIZ(c1199230hCg3.LIZIZ, c1199230hCg3.LIZJ)) {
            c1199230hCg3.LIZ = viewGroup;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ffd, viewGroup, false);
    }
}
