package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyFeedStyleConfig;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyTabDotInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bUU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979630bUU {
    public final NearbyPageType LIZ;
    public final ArrayList<InterfaceC979720bUd> LIZIZ;

    public C979630bUU(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = CollectionsKt__CollectionsKt.arrayListOf(new InterfaceC979720bUd() { // from class: X.0brL
            /* JADX WARN: Removed duplicated region for block: B:73:0x01be A[EDGE_INSN: B:194:0x01be->B:73:0x01be BREAK  A[LOOP:0: B:68:0x01aa->B:87:0x01ff]] */
            @Override // X.InterfaceC979720bUd
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C993790brK r20, java.lang.Object r21, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r22) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    Method dump skipped, instructions count: 882
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C993800brL.LIZ(X.0brK, java.lang.Object, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):void");
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUZ
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                String forceCity;
                String string;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                String str = "";
                boolean z = true;
                if (any instanceof Bundle) {
                    BaseBundle baseBundle = (BaseBundle) any;
                    try {
                        string = baseBundle.getString("clear_force_city");
                        if (string == null) {
                            string = "0";
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.cit2", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (Integer.parseInt(string) != 1) {
                        z = false;
                    }
                    paramModel.LJIILJJIL = z;
                    String string2 = baseBundle.getString("force_city");
                    if (string2 != null) {
                        str = string2;
                    }
                    paramModel.LJIILL = new C979700bUb(pageType2, str, paramModel.LJIILJJIL);
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct;
                    if (nearbyGeneralBubbleStruct == null || nearbyGeneralBubbleStruct.getClearForceCity() != 1) {
                        z = false;
                    }
                    paramModel.LJIILJJIL = z;
                    if (nearbyGeneralBubbleStruct != null && (forceCity = nearbyGeneralBubbleStruct.getForceCity()) != null) {
                        str = forceCity;
                    }
                    paramModel.LJIILL = new C979700bUb(pageType2, str, paramModel.LJIILJJIL);
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUV
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
                String diamondUpdateInfo;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                String str = "";
                if (any instanceof Bundle) {
                    String string = ((BaseBundle) any).getString("diamond_update_info", "");
                    if (string != null) {
                        str = string;
                    }
                    paramModel.getClass();
                    paramModel.LJIIL = str;
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyBubbleStruct nearbyBubbleStruct = (NearbyBubbleStruct) any;
                    if (nearbyBubbleStruct != null && (nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct) != null && (diamondUpdateInfo = nearbyGeneralBubbleStruct.getDiamondUpdateInfo()) != null) {
                        str = diamondUpdateInfo;
                    }
                    paramModel.getClass();
                    paramModel.LJIIL = str;
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUc
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                NearbyFeedStyleConfig feedStyleConfig;
                C979780bUj c979780bUj;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                NearbyFeedStyleConfig nearbyFeedStyleConfig = null;
                if (any instanceof Bundle) {
                    BaseBundle baseBundle = (BaseBundle) any;
                    try {
                        c979780bUj = (C979780bUj) C021T.LIZIZ().fromJson(baseBundle.getString("feed_dual_refresh_play_config"), C979780bUj.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.fee134", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                        c979780bUj = null;
                    }
                    if (pageType2 == NearbyPageType.TAB_NEARBY) {
                        try {
                            nearbyFeedStyleConfig = (NearbyFeedStyleConfig) C021T.LIZIZ().fromJson(baseBundle.getString("feed_style_config"), NearbyFeedStyleConfig.class);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.un.par.fee134", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    paramModel.LJIILLIIL = new C979800bUl(nearbyFeedStyleConfig, c979780bUj);
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct;
                    if (nearbyGeneralBubbleStruct != null) {
                        feedStyleConfig = nearbyGeneralBubbleStruct.getFeedStyleConfig();
                    } else {
                        feedStyleConfig = null;
                    }
                    paramModel.LJIILLIIL = new C979800bUl(feedStyleConfig, null);
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUS
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
                String floatBackInfo;
                NearbyFloatBackContextStruct nearbyFloatBackContextStruct;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                String str = "";
                if (!(any instanceof Bundle) ? !(!(any instanceof NearbyBubbleStruct) || (nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct) == null || (floatBackInfo = nearbyGeneralBubbleStruct.getFloatBackInfo()) == null) : (floatBackInfo = ((BaseBundle) any).getString("float_back_info", "")) != null) {
                    str = floatBackInfo;
                }
                if (str.length() == 0) {
                    return;
                }
                try {
                    nearbyFloatBackContextStruct = (NearbyFloatBackContextStruct) C021T.LIZIZ().fromJson(str, NearbyFloatBackContextStruct.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.flo41", "pa", "java/lang/Exception", ProfileManager.VERSION);
                    nearbyFloatBackContextStruct = null;
                }
                paramModel.LJIILIIL = nearbyFloatBackContextStruct;
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUQ
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                String guideContext;
                NearbyBottomDialogStruct nearbyBottomDialogStruct;
                Integer guideContextTrigger;
                NearbyHalfScreenStruct halfScreen;
                List<Integer> bubbleGuideScene;
                Integer guideContextTrigger2;
                NearbyBottomDialogStruct nearbyBottomDialogStruct2;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                NearbyHalfScreenStruct nearbyHalfScreenStructCopy = null;
                String str = "";
                if (any instanceof Bundle) {
                    String string = ((BaseBundle) any).getString("guide_context", "");
                    if (string != null) {
                        str = string;
                    }
                    paramModel.getClass();
                    paramModel.LJIIJJI = str;
                    try {
                        nearbyBottomDialogStruct2 = (NearbyBottomDialogStruct) GsonUtil.getGson().fromJson(paramModel.LJIIJJI, NearbyBottomDialogStruct.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.gui5", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (nearbyBottomDialogStruct2 != null) {
                        NearbyHalfScreenStruct halfScreen2 = nearbyBottomDialogStruct2.getHalfScreen();
                        if (halfScreen2 != null) {
                            halfScreen2.setEnterFrom(paramModel.LJJIJIL);
                        }
                        NearbyHalfScreenStruct halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen();
                        if (halfScreen3 != null) {
                            halfScreen3.setEnterMethod(paramModel.LJJIJL);
                        }
                    } else {
                        nearbyBottomDialogStruct2 = null;
                    }
                    if (C1000490c28.LIZJ() && nearbyBottomDialogStruct2 != null) {
                        NearbyHalfScreenStruct halfScreen4 = nearbyBottomDialogStruct2.getHalfScreen();
                        if (halfScreen4 != null) {
                            nearbyHalfScreenStructCopy = halfScreen4.copy(halfScreen4.contentUrl, halfScreen4.nativeViewType, halfScreen4.originHeightPercent, halfScreen4.maxHeightPercent, 0, halfScreen4.id, halfScreen4.requestSource, halfScreen4.fixHeight, halfScreen4.arrowXOffset, 1, halfScreen4.arrowColor, halfScreen4.nativeCloseBtn, halfScreen4.groupId, halfScreen4.nativeCloseStyle, halfScreen4.diamondCardHeight, halfScreen4.sendViewAppeared, halfScreen4.needHighlightFeed, halfScreen4.sendBackEvent, halfScreen4.halfClosedAction, halfScreen4.halfShowedAction, null, halfScreen4.bubbleGuideScene, halfScreen4.appendCommonParams, halfScreen4.forceDragBarStyle, halfScreen4.gesturesInfo, halfScreen4.paddingTop, halfScreen4.windowHeightConfig, halfScreen4.trackParams, halfScreen4.moduleId, halfScreen4.containerType);
                        }
                        nearbyBottomDialogStruct2.setHalfScreen(nearbyHalfScreenStructCopy);
                    }
                    paramModel.LJIIJ = nearbyBottomDialogStruct2;
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyBubbleStruct nearbyBubbleStruct = (NearbyBubbleStruct) any;
                    NearbyTabDotInfo nearbyTabDotInfo = nearbyBubbleStruct.nearbyDotInfo;
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = nearbyBubbleStruct.nearbyGeneralBubbleStruct;
                    if (nearbyGeneralBubbleStruct != null) {
                        guideContext = nearbyGeneralBubbleStruct.getGuideContext();
                    } else {
                        guideContext = null;
                    }
                    if (guideContext != null) {
                        str = guideContext;
                    }
                    paramModel.getClass();
                    paramModel.LJIIJJI = str;
                    try {
                        nearbyBottomDialogStruct = (NearbyBottomDialogStruct) C09E0.LIZ().fromJson(paramModel.LJIIJJI, NearbyBottomDialogStruct.class);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.un.par.gui5", "paneabubstr5", "java/lang/Exception", ProfileManager.VERSION);
                        nearbyBottomDialogStruct = null;
                    }
                    paramModel.LJIIJ = nearbyBottomDialogStruct;
                    int i = 2;
                    if (nearbyTabDotInfo == null) {
                        if (nearbyGeneralBubbleStruct != null && (guideContextTrigger2 = nearbyGeneralBubbleStruct.getGuideContextTrigger()) != null && guideContextTrigger2.intValue() == 2) {
                            paramModel.LJIIJ = null;
                        }
                    } else if (nearbyGeneralBubbleStruct != null && (guideContextTrigger = nearbyGeneralBubbleStruct.getGuideContextTrigger()) != null && guideContextTrigger.intValue() == 1) {
                        paramModel.LJIIJ = null;
                    }
                    if (nearbyGeneralBubbleStruct != null) {
                        nearbyGeneralBubbleStruct.getGuideContextTrigger();
                        nearbyGeneralBubbleStruct.getGuideContext();
                    }
                    if (nearbyTabDotInfo != null) {
                        if (nearbyTabDotInfo.getDotType() == 0) {
                            i = 3;
                        }
                    } else {
                        i = 1;
                    }
                    NearbyBottomDialogStruct nearbyBottomDialogStruct3 = paramModel.LJIIJ;
                    if (nearbyBottomDialogStruct3 != null && (halfScreen = nearbyBottomDialogStruct3.getHalfScreen()) != null && (bubbleGuideScene = halfScreen.getBubbleGuideScene()) != null && bubbleGuideScene.size() > 0 && !bubbleGuideScene.contains(Integer.valueOf(i))) {
                        paramModel.LJIIJ = null;
                    }
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUR
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                String enterBubble;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                if (any instanceof Bundle) {
                    paramModel.LJIJJ = C979370bU4.LIZ(((BaseBundle) any).getString("enter_bubble"));
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct;
                    if (nearbyGeneralBubbleStruct != null) {
                        enterBubble = nearbyGeneralBubbleStruct.getEnterBubble();
                    } else {
                        enterBubble = null;
                    }
                    paramModel.LJIJJ = C979370bU4.LIZ(enterBubble);
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUa
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                String nearbySubPage;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                NearbyOpenSubPageHandler nearbyOpenSubPageHandler = null;
                if (any instanceof Bundle) {
                    Bundle bundle = (Bundle) any;
                    String string = bundle.getString("open_sub_page");
                    Bundle bundle2 = bundle.getBundle("android_sub_page_extras");
                    if (string != null && string.length() != 0) {
                        try {
                            NearbyOpenSubPageStruct nearbyOpenSubPageStruct = (NearbyOpenSubPageStruct) C09E0.LIZ().fromJson(string, NearbyOpenSubPageStruct.class);
                            if (nearbyOpenSubPageStruct != null) {
                                nearbyOpenSubPageStruct.setExtraParam(bundle2);
                                nearbyOpenSubPageHandler = new NearbyOpenSubPageHandler(nearbyOpenSubPageStruct, pageType2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.ha.sub1.nea56", "neins1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    paramModel.LJIJI = nearbyOpenSubPageHandler;
                    return;
                }
                if (any instanceof NearbyBubbleStruct) {
                    NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct;
                    if (nearbyGeneralBubbleStruct != null && (nearbySubPage = nearbyGeneralBubbleStruct.getNearbySubPage()) != null && nearbySubPage.length() != 0) {
                        try {
                            NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = (NearbyOpenSubPageStruct) C09E0.LIZ().fromJson(nearbySubPage, NearbyOpenSubPageStruct.class);
                            if (nearbyOpenSubPageStruct2 != null) {
                                nearbyOpenSubPageHandler = new NearbyOpenSubPageHandler(nearbyOpenSubPageStruct2, pageType2);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.bi.un.ha.sub1.nea56", "neins1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    paramModel.LJIJI = nearbyOpenSubPageHandler;
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUT
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
                String grouponSearchParam;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                if (any instanceof Bundle) {
                    String string = ((BaseBundle) any).getString("groupon_search_params");
                    if (string != null && C0G0F.LIZ(string)) {
                        try {
                            Object param = C021T.LIZ(string, Object.class);
                            Intrinsics.checkNotNull(param);
                            Intrinsics.checkNotNullParameter(param, "param");
                            paramModel.LJIJJLI = new C1001390c3a(param, pageType2);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.un.par.GrouponSearchParser", "pabun", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                        return;
                    }
                    return;
                }
                if ((any instanceof NearbyBubbleStruct) && (nearbyGeneralBubbleStruct = ((NearbyBubbleStruct) any).nearbyGeneralBubbleStruct) != null && (grouponSearchParam = nearbyGeneralBubbleStruct.getGrouponSearchParam()) != null && C0G0F.LIZ(grouponSearchParam)) {
                    Object param2 = C021T.LIZ(grouponSearchParam, Object.class);
                    Intrinsics.checkNotNull(param2);
                    Intrinsics.checkNotNullParameter(param2, "param");
                    paramModel.LJIJJLI = new C1001390c3a(param2, pageType2);
                }
            }
        }, new InterfaceC979720bUd() { // from class: X.0bUW
            @Override // X.InterfaceC979720bUd
            public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                Intrinsics.checkNotNullParameter(any, "any");
                Intrinsics.checkNotNullParameter(pageType2, "pageType");
                if (pageType2 != NearbyPageType.TAB_GROUP_BUY) {
                    return;
                }
                C987290bgq.LIZ = new WeakReference<>(paramModel);
            }
        });
    }
}
