package Y;

import X.C05JZ;
import X.C16YZ;
import X.C16Z1;
import X.C16Z3;
import X.C16Z4;
import X.C16Z5;
import X.C16Z6;
import X.C16Z7;
import X.C16Z9;
import X.C16ZA;
import X.C1878450ysC;
import X.C1907990zdq;
import X.C1909810zgm;
import X.C20835016Yf;
import X.C20835216Yh;
import X.C20836916Yy;
import X.C20846016b1;
import X.C785460Ukn;
import X.InterfaceC20835416Yj;
import android.content.Context;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView;
import com.bytedance.locallife.pdp.container.view.GoodsDetailNewLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.util.UriUtil;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.ab.ECCommonAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.ECCommonPublishExtension;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.anchor.ui.GeneralAnchorExtension;
import com.ss.android.ugc.aweme.commercialize.settings.GeneralAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.ui.AddCompilationPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.goods.publish.EditGoodsAnchorExtension;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.settings.CouponAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.settings.GameAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.settings.LiveReserveAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.settings.MediumAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.settings.PostAnchorPublishExtensionStarSetting;
import com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.LocationActivityPublishExtension;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.MixChargeStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AObjectS93S0200000_42 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
        }
    }

    public static final void onChanged$9(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            PoiTaskPublishExtension poiTaskPublishExtension = (PoiTaskPublishExtension) aObjectS93S0200000_42.l0;
            poiTaskPublishExtension.a.Yk1(poiTaskPublishExtension.d);
        }
        ((IAVPublishExtension.Callback) aObjectS93S0200000_42.l1).onPrepared();
    }

    public static final void onChanged$0(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) throws JSONException {
        C1907990zdq c1907990zdq = (C1907990zdq) obj;
        IPoiLynxKitDelegate delegate = ((GoodsDetailBaseLynxView) aObjectS93S0200000_42.l0).getDelegate();
        if (delegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contentOffset", C1878450ysC.LIZJ((Context) aObjectS93S0200000_42.l1, c1907990zdq.LIZLLL));
            delegate.sendEvent("poi_d_event_scroll", jSONObject);
        }
    }

    public static final void onChanged$1(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) throws JSONException {
        C1907990zdq c1907990zdq = (C1907990zdq) obj;
        IPoiLynxKitDelegate delegate = ((GoodsDetailNewLynxView) aObjectS93S0200000_42.l0).getDelegate();
        if (delegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contentOffset", C1878450ysC.LIZJ((Context) aObjectS93S0200000_42.l1, c1907990zdq.LIZLLL));
            delegate.sendEvent("poi_d_event_scroll", jSONObject);
        }
    }

    public static final void onChanged$12(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l0;
            LocationActivityPublishExtension locationActivityPublishExtension = (LocationActivityPublishExtension) aObjectS93S0200000_42.l1;
            boolean zBooleanValue = bool.booleanValue();
            extensionMisc.getExtensionDataRepo().getLocationActivityExtension().setValue(Boolean.valueOf(zBooleanValue));
            C05JZ c05jzLIZ = locationActivityPublishExtension.LIZ();
            if (c05jzLIZ != null) {
                if (zBooleanValue) {
                    i = 0;
                } else {
                    i = 8;
                }
                c05jzLIZ.setVisibility(i);
            }
        }
    }

    public static final void onChanged$19(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) throws JSONException {
        C1909810zgm c1909810zgm = (C1909810zgm) obj;
        com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate delegate = ((com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView) aObjectS93S0200000_42.l0).getDelegate();
        if (delegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contentOffset", UIUtils.px2dip((Context) aObjectS93S0200000_42.l1, c1909810zgm.LIZLLL));
            delegate.sendEvent("poi_d_event_scroll", jSONObject);
        }
    }

    public static final void onChanged$20(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) throws JSONException {
        C1909810zgm c1909810zgm = (C1909810zgm) obj;
        com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate delegate = ((com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailNewLynxView) aObjectS93S0200000_42.l0).getDelegate();
        if (delegate != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("contentOffset", UIUtils.px2dip((Context) aObjectS93S0200000_42.l1, c1909810zgm.LIZLLL));
            delegate.sendEvent("poi_d_event_scroll", jSONObject);
        }
    }

    public static final void onChanged$4(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l0;
            GoodsPublishExtension goodsPublishExtension = (GoodsPublishExtension) aObjectS93S0200000_42.l1;
            boolean zBooleanValue = bool.booleanValue();
            if (zBooleanValue) {
                Boolean value = extensionMisc.getExtensionDataRepo().getAddedTagsInfo().getValue();
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool2) || Intrinsics.areEqual(extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolSelected().getValue(), bool2)) {
                    goodsPublishExtension.LJII(!zBooleanValue);
                    return;
                }
            }
            goodsPublishExtension.LJII(zBooleanValue);
        }
    }

    public static final void onChanged$11(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        boolean z;
        String strLIZLLL;
        AnchorPublishStruct anchorPublishStruct;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        String strLIZIZ = FunctoolsKt.LIZIZ((GamePromotePublishExtension) aObjectS93S0200000_42.l0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAnchor anchor ");
        if (anchorTransData == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.d(strLIZIZ, StringBuilderCache.release(sb));
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        if (anchorTransData == null) {
            C16Z7 c16z72 = ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).a;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z72;
            }
            c16z7.LJI();
            ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).LIZJ(true);
            return;
        }
        if (anchorTransData.getBusinessType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            C16Z7 c16z73 = ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).a;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            UrlModel anchorIcon = anchorTransData.getAnchorIcon();
            if (anchorIcon == null && ((anchorPublishStruct = ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).c) == null || (anchorIcon = anchorPublishStruct.LIZ()) == null)) {
                anchorIcon = new UrlModel();
            }
            String title = anchorTransData.getTitle();
            String str = "";
            if (title == null) {
                title = "";
            }
            String anchorTag = anchorTransData.getAnchorTag();
            if (anchorTag != null) {
                str = anchorTag;
            }
            Integer source = anchorTransData.getSource();
            if (source != null) {
                source.intValue();
            }
            c16z73.LJIIIIZZ(anchorIcon, title, str, new ALambdaS316S0300000_42((GamePromotePublishExtension) aObjectS93S0200000_42.l0, anchorTransData, (ExtensionMisc) aObjectS93S0200000_42.l1, 17));
            ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).LIZIZ(anchorTransData);
            C16Z1.LJIIJ(anchorTransData, ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).c);
            ((ExtensionMisc) aObjectS93S0200000_42.l1).getExtensionDataRepo().getLocationState().postValue(Boolean.FALSE);
            GamePromotePublishExtension gamePromotePublishExtension = (GamePromotePublishExtension) aObjectS93S0200000_42.l0;
            AnchorPublishStruct anchorPublishStruct2 = gamePromotePublishExtension.c;
            if (anchorPublishStruct2 != null) {
                strLIZLLL = anchorPublishStruct2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct3 = ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).c;
            if (anchorPublishStruct3 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct3.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(gamePromotePublishExtension, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        if (anchorTransData.getBusinessType() != AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
            return;
        }
        ((GamePromotePublishExtension) aObjectS93S0200000_42.l0).LIZJ(false);
    }

    public static final void onChanged$14(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C16Z7 c16z7 = null;
        C16Z7 c16z72 = null;
        C16Z7 c16z73 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            C20836916Yy c20836916Yy = (C20836916Yy) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) CouponAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C16Z7 c16z74 = c20836916Yy.b;
                    if (c16z74 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    } else {
                        c16z72 = c16z74;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    Integer source2 = anchorTransData.getSource();
                    if (source2 != null) {
                        source2.intValue();
                    }
                    c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(313));
                    return;
                }
                C16Z7 c16z75 = c20836916Yy.b;
                if (c16z75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z73 = c16z75;
                }
                c16z73.LJI();
                return;
            }
            C16Z7 c16z76 = c20836916Yy.b;
            if (c16z76 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z76 = null;
            }
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 == null) {
                anchorIcon2 = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
            }
            String title2 = anchorTransData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String anchorTag2 = anchorTransData.getAnchorTag();
            if (anchorTag2 != null) {
                str = anchorTag2;
            }
            Integer source3 = anchorTransData.getSource();
            if (source3 != null) {
                source3.intValue();
            }
            c16z76.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, c20836916Yy, extensionMisc, 16));
            AnchorPublishStruct anchorPublishStruct = c20836916Yy.c;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = c20836916Yy.c;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c20836916Yy, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C16Z7 c16z77 = ((C20836916Yy) aObjectS93S0200000_42.l0).b;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.LJI();
    }

    public static final void onChanged$15(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C16Z7 c16z7 = null;
        C16Z7 c16z72 = null;
        C16Z7 c16z73 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            C16Z6 c16z6 = (C16Z6) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) MediumAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C16Z7 c16z74 = c16z6.a;
                    if (c16z74 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
                    } else {
                        c16z72 = c16z74;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    Integer source2 = anchorTransData.getSource();
                    if (source2 != null) {
                        source2.intValue();
                    }
                    c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(317));
                    return;
                }
                C16Z7 c16z75 = c16z6.a;
                if (c16z75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
                } else {
                    c16z73 = c16z75;
                }
                c16z73.LJI();
                return;
            }
            C16Z7 c16z76 = c16z6.a;
            if (c16z76 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
                c16z76 = null;
            }
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 == null) {
                anchorIcon2 = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
            }
            String title2 = anchorTransData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String anchorTag2 = anchorTransData.getAnchorTag();
            if (anchorTag2 != null) {
                str = anchorTag2;
            }
            Integer source3 = anchorTransData.getSource();
            if (source3 != null) {
                source3.intValue();
            }
            c16z76.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, c16z6, extensionMisc, 20));
            AnchorPublishStruct anchorPublishStruct = c16z6.b;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = c16z6.b;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c16z6, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C16Z7 c16z77 = ((C16Z6) aObjectS93S0200000_42.l0).a;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediumPublishSettingItem");
        } else {
            c16z7 = c16z77;
        }
        c16z7.LJI();
    }

    public static final void onChanged$16(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C16Z7 c16z7 = null;
        C16Z7 c16z72 = null;
        C16Z7 c16z73 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            C16Z4 c16z4 = (C16Z4) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) GameAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C16Z7 c16z74 = c16z4.a;
                    if (c16z74 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    } else {
                        c16z72 = c16z74;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    Integer source2 = anchorTransData.getSource();
                    if (source2 != null) {
                        source2.intValue();
                    }
                    c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(314));
                    return;
                }
                C16Z7 c16z75 = c16z4.a;
                if (c16z75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z73 = c16z75;
                }
                c16z73.LJI();
                return;
            }
            C16Z7 c16z76 = c16z4.a;
            if (c16z76 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z76 = null;
            }
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 == null) {
                anchorIcon2 = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
            }
            String title2 = anchorTransData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String anchorTag2 = anchorTransData.getAnchorTag();
            if (anchorTag2 != null) {
                str = anchorTag2;
            }
            Integer source3 = anchorTransData.getSource();
            if (source3 != null) {
                source3.intValue();
            }
            c16z76.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, c16z4, extensionMisc, 18));
            AnchorPublishStruct anchorPublishStruct = c16z4.b;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = c16z4.b;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c16z4, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C16Z7 c16z77 = ((C16Z4) aObjectS93S0200000_42.l0).a;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.LJI();
    }

    public static final void onChanged$18(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C16Z7 c16z7 = null;
        C16Z7 c16z72 = null;
        C16Z7 c16z73 = null;
        C16Z7 c16z74 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            C16Z5 c16z5 = (C16Z5) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) LiveReserveAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C16Z7 c16z75 = c16z5.a;
                    if (c16z75 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    } else {
                        c16z72 = c16z75;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    Integer source2 = anchorTransData.getSource();
                    if (source2 != null) {
                        source2.intValue();
                    }
                    c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(316));
                    return;
                }
                C16Z7 c16z76 = c16z5.a;
                if (c16z76 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z73 = c16z76;
                }
                c16z73.LJI();
                return;
            }
            if (extensionMisc.getHasLiveSticker()) {
                C16Z7 c16z77 = c16z5.a;
                if (c16z77 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z74 = c16z77;
                }
                c16z74.LJI();
                return;
            }
            C16Z7 c16z78 = c16z5.a;
            if (c16z78 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z78 = null;
            }
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 == null) {
                anchorIcon2 = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
            }
            String title2 = anchorTransData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String anchorTag2 = anchorTransData.getAnchorTag();
            if (anchorTag2 != null) {
                str = anchorTag2;
            }
            Integer source3 = anchorTransData.getSource();
            if (source3 != null) {
                source3.intValue();
            }
            c16z78.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, c16z5, extensionMisc, 19));
            AnchorPublishStruct anchorPublishStruct = c16z5.b;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = c16z5.b;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c16z5, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C16Z7 c16z79 = ((C16Z5) aObjectS93S0200000_42.l0).a;
        if (c16z79 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z79;
        }
        c16z7.LJI();
    }

    public static final void onChanged$3(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C20835016Yf c20835016Yf = null;
        C20835016Yf c20835016Yf2 = null;
        C20835016Yf c20835016Yf3 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            ECCommonPublishExtension eCCommonPublishExtension = (ECCommonPublishExtension) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) ECCommonAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C20835016Yf c20835016Yf4 = eCCommonPublishExtension.a;
                    if (c20835016Yf4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                    } else {
                        c20835016Yf2 = c20835016Yf4;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = ECCommonPublishExtension.LIZ(anchorTransData.getBusinessType());
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    c20835016Yf2.LJII(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(78));
                    return;
                }
                C20835016Yf c20835016Yf5 = eCCommonPublishExtension.a;
                if (c20835016Yf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                } else {
                    c20835016Yf3 = c20835016Yf5;
                }
                c20835016Yf3.LJI();
                return;
            }
            C20835016Yf c20835016Yf6 = eCCommonPublishExtension.a;
            if (c20835016Yf6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
                c20835016Yf6 = null;
            }
            UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
            if (anchorIcon2 == null) {
                anchorIcon2 = ECCommonPublishExtension.LIZ(anchorTransData.getBusinessType());
            }
            String title2 = anchorTransData.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String anchorTag2 = anchorTransData.getAnchorTag();
            if (anchorTag2 != null) {
                str = anchorTag2;
            }
            c20835016Yf6.LJII(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, eCCommonPublishExtension, extensionMisc, 3));
            AnchorPublishStruct anchorPublishStruct = eCCommonPublishExtension.e;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = eCCommonPublishExtension.e;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(eCCommonPublishExtension, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C20835016Yf c20835016Yf7 = ((ECCommonPublishExtension) aObjectS93S0200000_42.l0).a;
        if (c20835016Yf7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDelegate");
        } else {
            c20835016Yf = c20835016Yf7;
        }
        c20835016Yf.LJI();
    }

    public static final void onChanged$5(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        if (anchorTransData != null) {
            C20835216Yh c20835216Yh = (C20835216Yh) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            if (source != null && source.intValue() == 999) {
                InterfaceC20835416Yj interfaceC20835416Yj = c20835216Yh.a;
                if (interfaceC20835416Yj != null) {
                    ((C16Z7) interfaceC20835416Yj).LJI();
                    return;
                }
                return;
            }
            InterfaceC20835416Yj interfaceC20835416Yj2 = c20835216Yh.a;
            if (interfaceC20835416Yj2 != null) {
                UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                if (anchorIcon == null) {
                    anchorIcon = new UrlModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(UriUtil.getUriForResourceId(R.drawable.__res_0x7f081951).toString());
                    anchorIcon.setUrlList(arrayList);
                }
                String title = anchorTransData.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String anchorTag = anchorTransData.getAnchorTag();
                if (anchorTag != null) {
                    str = anchorTag;
                }
                Integer source2 = anchorTransData.getSource();
                if (source2 != null) {
                    source2.intValue();
                }
                ((C16Z7) interfaceC20835416Yj2).LJIIIIZZ(anchorIcon, title, str, new ALambdaS316S0300000_42(anchorTransData, c20835216Yh, extensionMisc, 2));
            }
            AnchorPublishStruct anchorPublishStruct = c20835216Yh.c;
            Integer numValueOf = null;
            if (anchorPublishStruct != null) {
                strLIZLLL = anchorPublishStruct.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct2 = c20835216Yh.c;
            if (anchorPublishStruct2 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct2.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c20835216Yh, zIsNotNullOrEmpty, numValueOf, null, 4, null);
        }
    }

    public static final void onChanged$7(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        MixStatisStruct mixStatisStruct;
        UrlModel urlModel;
        List<String> urlList;
        String str5;
        MixChargeStruct mixChargeStruct;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selected compilation =");
        MixStruct mixStruct = ((AddCompilationViewModel) aObjectS93S0200000_42.l0).e;
        String str6 = "";
        if (mixStruct == null || (str = mixStruct.mixName) == null) {
            str = "";
        }
        sb.append(str);
        sb.append("，selected compilation id=");
        MixStruct mixStruct2 = ((AddCompilationViewModel) aObjectS93S0200000_42.l0).e;
        if (mixStruct2 == null || (str2 = mixStruct2.mixId) == null) {
            str2 = "";
        }
        sb.append(str2);
        CrashlyticsWrapper.log("AddCompilation", StringBuilderCache.release(sb));
        AddCompilationPublishExtension addCompilationPublishExtension = (AddCompilationPublishExtension) aObjectS93S0200000_42.l1;
        MixStruct mixStruct3 = ((AddCompilationViewModel) aObjectS93S0200000_42.l0).e;
        if (mixStruct3 == null || (str3 = mixStruct3.mixId) == null) {
            str3 = "";
        }
        addCompilationPublishExtension.f = str3;
        int i = 0;
        if (str3.length() > 0) {
            AddCompilationPublishExtension addCompilationPublishExtension2 = (AddCompilationPublishExtension) aObjectS93S0200000_42.l1;
            addCompilationPublishExtension2.j = Intrinsics.areEqual(addCompilationPublishExtension2.f, addCompilationPublishExtension2.g);
        }
        AddCompilationPublishExtension addCompilationPublishExtension3 = (AddCompilationPublishExtension) aObjectS93S0200000_42.l1;
        MixStruct mixStruct4 = ((AddCompilationViewModel) aObjectS93S0200000_42.l0).e;
        if (mixStruct4 == null || (str4 = mixStruct4.mixName) == null) {
            str4 = "";
        }
        addCompilationPublishExtension3.h = str4;
        if (mixStruct4 != null && (mixChargeStruct = mixStruct4.chargeInfo) != null) {
            i = mixChargeStruct.chargeType;
        }
        addCompilationPublishExtension3.l = i;
        if (mixStruct4 != null && (urlModel = mixStruct4.cover) != null && (urlList = urlModel.getUrlList()) != null && (str5 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
            str6 = str5;
        }
        addCompilationPublishExtension3.k = str6;
        AddCompilationPublishExtension addCompilationPublishExtension4 = (AddCompilationPublishExtension) aObjectS93S0200000_42.l1;
        MixStruct mixStruct5 = ((AddCompilationViewModel) aObjectS93S0200000_42.l0).e;
        if (mixStruct5 != null && (mixStatisStruct = mixStruct5.statis) != null) {
            j = mixStatisStruct.updatedToEpisode;
        } else {
            j = 0;
        }
        addCompilationPublishExtension4.i = j;
        addCompilationPublishExtension4.LIZJ(mixStruct5);
        ((AddCompilationPublishExtension) aObjectS93S0200000_42.l1).LIZIZ();
    }

    public static final void onChanged$17(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        Object next;
        String strLIZLLL;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        C16Z7 c16z7 = null;
        Integer numValueOf = null;
        if (anchorTransData != null) {
            C16Z3 c16z3 = (C16Z3) aObjectS93S0200000_42.l0;
            ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS93S0200000_42.l1;
            Integer source = anchorTransData.getSource();
            String str = "";
            if (source != null && source.intValue() == 999) {
                if (((Boolean) PostAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                    C16Z7 c16z72 = c16z3.a;
                    if (c16z72 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z72 = null;
                    }
                    UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                    if (anchorIcon == null) {
                        anchorIcon = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                    String title = anchorTransData.getTitle();
                    if (title == null) {
                        title = "";
                    }
                    String anchorTag = anchorTransData.getAnchorTag();
                    if (anchorTag != null) {
                        str = anchorTag;
                    }
                    Integer source2 = anchorTransData.getSource();
                    if (source2 != null) {
                        source2.intValue();
                    }
                    c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(319));
                } else {
                    C16Z7 c16z73 = c16z3.a;
                    if (c16z73 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z73 = null;
                    }
                    c16z73.LJI();
                }
            } else {
                C16Z7 c16z74 = c16z3.a;
                if (c16z74 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z74 = null;
                }
                UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
                if (anchorIcon2 == null) {
                    Iterator<T> it = C20846016b1.LIZIZ.getAnchorList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((AnchorPublishStruct) next).getType() == anchorTransData.getBusinessType()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) next;
                    if (anchorPublishStruct == null || (anchorIcon2 = anchorPublishStruct.LIZ()) == null) {
                        anchorIcon2 = C16ZA.LIZIZ(Integer.valueOf(anchorTransData.getBusinessType()));
                    }
                }
                String title2 = anchorTransData.getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                String anchorTag2 = anchorTransData.getAnchorTag();
                if (anchorTag2 != null) {
                    str = anchorTag2;
                }
                Integer source3 = anchorTransData.getSource();
                if (source3 != null) {
                    source3.intValue();
                }
                c16z74.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, c16z3, extensionMisc, 22));
            }
            AnchorPublishStruct anchorPublishStruct2 = c16z3.b;
            if (anchorPublishStruct2 != null) {
                strLIZLLL = anchorPublishStruct2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct3 = c16z3.b;
            if (anchorPublishStruct3 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct3.getType());
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(c16z3, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            return;
        }
        C16Z7 c16z75 = ((C16Z3) aObjectS93S0200000_42.l0).a;
        if (c16z75 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z75;
        }
        c16z7.LJI();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS93S0200000_42 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS93S0200000_42.onChanged$2(Y.AObjectS93S0200000_42, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$21(Y.AObjectS93S0200000_42 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS93S0200000_42.onChanged$21(Y.AObjectS93S0200000_42, java.lang.Object):void");
    }

    public static final void onChanged$6(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        boolean z;
        String strLIZLLL;
        String strLJFF;
        AnchorPublishStruct anchorPublishStruct;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralAnchorExtension anchor ");
        if (anchorTransData == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AdALogHelper.LIZIZ("AnchorExtension", StringBuilderCache.release(sb));
        Integer numValueOf = null;
        C16Z7 c16z7 = null;
        C16Z7 c16z72 = null;
        C16Z7 c16z73 = null;
        if (anchorTransData == null) {
            C16Z7 c16z74 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z74 = null;
            }
            c16z74.LJI();
            GeneralAnchorExtension generalAnchorExtension = (GeneralAnchorExtension) aObjectS93S0200000_42.l0;
            if (generalAnchorExtension.f && generalAnchorExtension.LIZLLL()) {
                C16Z7 c16z75 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
                if (c16z75 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z7 = c16z75;
                }
                c16z7.setVisibility(8);
                return;
            }
            return;
        }
        Integer source = anchorTransData.getSource();
        String str = "";
        if (source != null && source.intValue() == 999) {
            if (((Boolean) GeneralAnchorPublishExtensionStarSetting.LIZ.getValue()).booleanValue()) {
                C16Z7 c16z76 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
                if (c16z76 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                } else {
                    c16z72 = c16z76;
                }
                UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                if (anchorIcon == null) {
                    anchorIcon = new UrlModel();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(UriUtil.getUriForResourceId(R.drawable.__res_0x7f08324f).toString());
                    anchorIcon.setUrlList(arrayList);
                }
                String title = anchorTransData.getTitle();
                if (title == null) {
                    title = "";
                }
                String anchorTag = anchorTransData.getAnchorTag();
                if (anchorTag != null) {
                    str = anchorTag;
                }
                Integer source2 = anchorTransData.getSource();
                if (source2 != null) {
                    source2.intValue();
                }
                c16z72.LJIIIIZZ(anchorIcon, title, str, AFLambdaS340S0000000_42.get$arr$(91));
                return;
            }
            C16Z7 c16z77 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z77 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z73 = c16z77;
            }
            c16z73.LJI();
            return;
        }
        if (((GeneralAnchorExtension) aObjectS93S0200000_42.l0).f && anchorTransData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE() && ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).LIZLLL()) {
            C16Z7 c16z78 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z78 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z78 = null;
            }
            c16z78.setVisibility(0);
        }
        UrlModel anchorIcon2 = anchorTransData.getAnchorIcon();
        if (anchorIcon2 == null && ((anchorPublishStruct = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).c) == null || (anchorIcon2 = anchorPublishStruct.LIZ()) == null)) {
            anchorIcon2 = new UrlModel();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(UriUtil.getUriForResourceId(R.drawable.__res_0x7f08324f).toString());
            anchorIcon2.setUrlList(arrayList2);
        }
        C16Z7 c16z79 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
        C16Z7 c16z710 = c16z79;
        if (c16z79 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z710 = null;
        }
        String title2 = anchorTransData.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        String anchorTag2 = anchorTransData.getAnchorTag();
        if (anchorTag2 != null) {
            str = anchorTag2;
        }
        Integer source3 = anchorTransData.getSource();
        if (source3 != null) {
            source3.intValue();
        }
        c16z710.LJIIIIZZ(anchorIcon2, title2, str, new ALambdaS316S0300000_42(anchorTransData, (GeneralAnchorExtension) aObjectS93S0200000_42.l0, (ExtensionMisc) aObjectS93S0200000_42.l1, 4));
        if (anchorTransData.getBusinessType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
            ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).LJ(anchorTransData);
            C16Z7 c16z711 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z711 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z711 = null;
            }
            if (c16z711.getVisibility() == 0) {
                C16Z1.LJIIJ(anchorTransData, ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).c);
            }
        }
        int businessType = anchorTransData.getBusinessType();
        AnchorBusinessType anchorBusinessType = AnchorBusinessType.LUNA_MUSIC;
        if (businessType == anchorBusinessType.getTYPE()) {
            AnchorPublishStruct anchorPublishStruct2 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).c;
            if (anchorPublishStruct2 != null && anchorPublishStruct2.getType() == anchorBusinessType.getTYPE()) {
                strLJFF = anchorPublishStruct2.LJFF();
            } else {
                strLJFF = null;
            }
            C785460Ukn.LIZ(anchorTransData, strLJFF);
            ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).LJ(anchorTransData);
        }
        GeneralAnchorExtension generalAnchorExtension2 = (GeneralAnchorExtension) aObjectS93S0200000_42.l0;
        AnchorPublishStruct anchorPublishStruct3 = generalAnchorExtension2.c;
        if (anchorPublishStruct3 != null) {
            strLIZLLL = anchorPublishStruct3.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
        AnchorPublishStruct anchorPublishStruct4 = ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).c;
        if (anchorPublishStruct4 != null) {
            numValueOf = Integer.valueOf(anchorPublishStruct4.getType());
        }
        AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(generalAnchorExtension2, zIsNotNullOrEmpty, numValueOf, null, 4, null);
        ((GeneralAnchorExtension) aObjectS93S0200000_42.l0).LIZ(anchorTransData.getBusinessType(), true, anchorTransData.getSource());
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0212, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r11.getAppUrl(), r1.getAppUrl()) == false) goto L95;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$13(Y.AObjectS93S0200000_42 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS93S0200000_42.onChanged$13(Y.AObjectS93S0200000_42, java.lang.Object):void");
    }

    public static final void onChanged$8(AObjectS93S0200000_42 aObjectS93S0200000_42, Object obj) {
        boolean z;
        String string;
        AnchorPublishStruct anchorPublishStruct;
        String strLIZLLL;
        Integer numValueOf;
        AnchorTransData anchorTransData = (AnchorTransData) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralAnchorExtension anchor ");
        int iIntValue = 1;
        if (anchorTransData == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALog.d("AnchorExtension", StringBuilderCache.release(sb));
        CommerceModel commerceModel = null;
        C16Z9 c16z9 = null;
        if (anchorTransData == null) {
            C16Z9 c16z92 = ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z92 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z9 = c16z92;
            }
            c16z9.LJI();
            return;
        }
        if (anchorTransData.getBusinessType() == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
            C16Z9 c16z93 = ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).a;
            if (c16z93 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z93 = null;
            }
            c16z93.setVisibility(0);
            if (anchorTransData.getAddFromPoiExtension()) {
                EditGoodsAnchorExtension editGoodsAnchorExtension = (EditGoodsAnchorExtension) aObjectS93S0200000_42.l0;
                if (!editGoodsAnchorExtension.d) {
                    editGoodsAnchorExtension.LIZLLL(false);
                    ((ExtensionMisc) aObjectS93S0200000_42.l1).getExtensionDataRepo().getLocationState().postValue(Boolean.TRUE);
                }
            } else {
                UrlModel anchorIcon = anchorTransData.getAnchorIcon();
                if (anchorIcon == null && ((anchorPublishStruct = ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).b) == null || (anchorIcon = anchorPublishStruct.LIZ()) == null)) {
                    anchorIcon = new UrlModel();
                }
                C16Z9 c16z94 = ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).a;
                if (c16z94 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z94 = null;
                }
                String title = anchorTransData.getTitle();
                if (title == null) {
                    title = "";
                }
                String anchorTag = anchorTransData.getAnchorTag();
                if (anchorTag == null) {
                    anchorTag = "";
                }
                Integer source = anchorTransData.getSource();
                if (source != null) {
                    source.intValue();
                }
                ALambdaS567S0200000_42 aLambdaS567S0200000_42 = new ALambdaS567S0200000_42((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0, (ExtensionMisc) aObjectS93S0200000_42.l1, 36);
                c16z94.getClass();
                FrescoHelper.LJIIJJI(anchorIcon, c16z94.getLeftDrawableView());
                c16z94.setDrawableRight(R.drawable.__res_0x7f084d82);
                ImageView iconRight = c16z94.getIconRight();
                Context context = c16z94.getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f11232d);
                } else {
                    string = null;
                }
                iconRight.setContentDescription(string);
                c16z94.setRightIconListener(new ACListenerS17S0200000_3(c16z94, aLambdaS567S0200000_42, 82));
                c16z94.setTagText(anchorTag);
                c16z94.setTitle(title);
                c16z94.setSubtitle("");
                c16z94.setLabelText("");
                EditGoodsAnchorExtension editGoodsAnchorExtension2 = (EditGoodsAnchorExtension) aObjectS93S0200000_42.l0;
                if (editGoodsAnchorExtension2.d) {
                    C16Z9 c16z95 = editGoodsAnchorExtension2.a;
                    if (c16z95 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z95 = null;
                    }
                    c16z95.setDrawableRight(R.drawable.__res_0x7f08345e);
                }
                ((ExtensionMisc) aObjectS93S0200000_42.l1).getExtensionDataRepo().getLocationState().postValue(Boolean.FALSE);
            }
            EditGoodsAnchorExtension editGoodsAnchorExtension3 = (EditGoodsAnchorExtension) aObjectS93S0200000_42.l0;
            AnchorPublishStruct anchorPublishStruct2 = editGoodsAnchorExtension3.b;
            if (anchorPublishStruct2 != null) {
                strLIZLLL = anchorPublishStruct2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(strLIZLLL);
            AnchorPublishStruct anchorPublishStruct3 = ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).b;
            if (anchorPublishStruct3 != null) {
                numValueOf = Integer.valueOf(anchorPublishStruct3.getType());
            } else {
                numValueOf = null;
            }
            AbsAVPublishAnchorMobCommonExtension.mobUpdateData$default(editGoodsAnchorExtension3, zIsNotNullOrEmpty, numValueOf, null, 4, null);
            EditGoodsAnchorExtension editGoodsAnchorExtension4 = (EditGoodsAnchorExtension) aObjectS93S0200000_42.l0;
            CommerceModel commerceModelLIZ = editGoodsAnchorExtension4.LIZ();
            Anchor anchor = commerceModelLIZ.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModelLIZ.setAnchor(anchor);
            Anchor anchor2 = commerceModelLIZ.getAnchor();
            if (anchor2 != null) {
                anchor2.setType(anchorTransData.getBusinessType());
                anchor2.setContent(anchorTransData.getAnchorContent());
                anchor2.setTitle(anchorTransData.getTitle());
                anchor2.setTag(anchorTransData.getAnchorTag());
                anchor2.setId(anchorTransData.getId());
                anchor2.setIcon(anchorTransData.getAnchorIcon());
                Integer source2 = anchorTransData.getSource();
                if (source2 != null) {
                    iIntValue = source2.intValue();
                }
                anchor2.setSource(iIntValue);
                anchor2.setSilentAdd(anchorTransData.isSilentAdd());
                anchor2.setFrom(anchorTransData.getFrom());
            }
            editGoodsAnchorExtension4.c = commerceModelLIZ;
            C16YZ publishExtensionDataContainer = editGoodsAnchorExtension4.getExtensionMisc().getPublishExtensionDataContainer();
            if (publishExtensionDataContainer == null) {
                return;
            }
            CommerceModel commerceModel2 = editGoodsAnchorExtension4.c;
            if (commerceModel2 != null) {
                commerceModel = commerceModel2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("data");
            }
            publishExtensionDataContainer.setCommerceModel(commerceModel);
            return;
        }
        if (anchorTransData.getBusinessType() != AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE()) {
            return;
        }
        ((EditGoodsAnchorExtension) aObjectS93S0200000_42.l0).LIZLLL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x05b0  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05b8  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:303:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$10(Y.AObjectS93S0200000_42 r20, java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 1522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS93S0200000_42.onChanged$10(Y.AObjectS93S0200000_42, java.lang.Object):void");
    }

    public AObjectS93S0200000_42(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
