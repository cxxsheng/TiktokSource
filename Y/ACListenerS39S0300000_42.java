package Y;

import X.AbstractC1566370qkq;
import X.AnonymousClass0528;
import X.AnonymousClass1662;
import X.C0HDD;
import X.C0O6J;
import X.C0W6O;
import X.C0WZ5;
import X.C0XNL;
import X.C1534150pus;
import X.C1534160put;
import X.C1534170puu;
import X.C15IU;
import X.C15UM;
import X.C160M;
import X.C163M;
import X.C163N;
import X.C166Q;
import X.C166S;
import X.C16DW;
import X.C16YZ;
import X.C16Z7;
import X.C1866710yZG;
import X.C1908660zev;
import X.C1909230zfq;
import X.C1990407kB;
import X.C20635115i6;
import X.C20744315zi;
import X.C207613165w;
import X.C20833016Xl;
import X.C2227408hJ;
import X.C2320308wI;
import X.C2397141Ilx;
import X.C357840Dtj;
import X.C5805028a;
import X.C5806028b;
import X.InterfaceC1507250pDU;
import X.InterfaceC1863300yTl;
import X.InterfaceC20744215zh;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.flow.FlowLayout;
import com.bytedance.android.ec.core.widget.flow.TagAdapter;
import com.bytedance.android.ec.core.widget.flow.TagFlowLayout;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductSkuStruct;
import com.bytedance.android.ec.model.response.anchorv3.SkuTextViewGroup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentSkuPanelViewV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentTitleBarViewV2;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dito.poi.component.PoiCityLiveDitoView;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.PublishMediaTypeUtils;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.IdolInfo;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiPhoto;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.utils.PoiMobConstants;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.serverpush.ui.IMFriendsPushSettingType;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.OpenPlatformMicroAppExtraInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.commerce.CommerceModel;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ACListenerS39S0300000_42 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$0(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$1(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$1(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$10(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$10(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$11(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$11(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$2(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$2(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$3(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$3(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$4(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$4(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$5(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$5(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$6(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$6(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$7(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$7(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$8(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$8(aCListenerS39S0300000_42, view);
        }
    }

    public static final void onClick$9(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS39S0300000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS39S0300000_42.class.getName());
            LIZ$9(aCListenerS39S0300000_42, view);
        }
    }

    public static void LIZ$0(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        String simpleName;
        if (!((ArrayList) ((CommentTitleBarViewV2) aCListenerS39S0300000_42.l0).j).isEmpty() && ((CommentSkuPanelViewV2) aCListenerS39S0300000_42.l1).getVisibility() != 0) {
            CommentTitleBarViewV2 commentTitleBarViewV2 = (CommentTitleBarViewV2) aCListenerS39S0300000_42.l0;
            if (commentTitleBarViewV2.i) {
                final CommentSkuPanelViewV2 commentSkuPanelViewV2 = (CommentSkuPanelViewV2) aCListenerS39S0300000_42.l1;
                CommentViewModelV2 mViewModel = (CommentViewModelV2) aCListenerS39S0300000_42.l2;
                List<PromotionProductSkuStruct> skuInfoList = commentTitleBarViewV2.j;
                Function1<String, Unit> commentTitleChangeCB = commentTitleBarViewV2.l;
                Function0<Unit> splitLineVisibleCB = commentTitleBarViewV2.f7015m;
                commentSkuPanelViewV2.getClass();
                Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
                Intrinsics.checkNotNullParameter(skuInfoList, "skuInfoList");
                Intrinsics.checkNotNullParameter(commentTitleChangeCB, "commentTitleChangeCB");
                Intrinsics.checkNotNullParameter(splitLineVisibleCB, "splitLineVisibleCB");
                commentSkuPanelViewV2.c = mViewModel;
                commentSkuPanelViewV2.d = commentTitleChangeCB;
                commentSkuPanelViewV2.e = splitLineVisibleCB;
                LinearLayout linearLayout = new LinearLayout(commentSkuPanelViewV2.getContext());
                linearLayout.setOrientation(1);
                ArrayList arrayList = (ArrayList) skuInfoList;
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final PromotionProductSkuStruct promotionProductSkuStruct = (PromotionProductSkuStruct) next;
                    final SkuTextViewGroup skuTextViewGroup = new SkuTextViewGroup(promotionProductSkuStruct.getSpecKey(), new ArrayList());
                    TextView textView = new TextView(commentSkuPanelViewV2.getContext());
                    textView.setText(promotionProductSkuStruct.getSpecKey());
                    ResourceHelper.Companion companion = ResourceHelper.Companion;
                    Context context = textView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(companion.getColor(context, R.color.__res_0x7f06081f));
                    textView.setTextSize(1, 13.0f);
                    linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
                    TagFlowLayout tagFlowLayout = new TagFlowLayout(commentSkuPanelViewV2.getContext());
                    final List<String> specNameList = promotionProductSkuStruct.getSpecNameList();
                    tagFlowLayout.setAdapter(new TagAdapter<String>(specNameList) { // from class: X.15P6
                        @Override // com.bytedance.android.ec.core.widget.flow.TagAdapter
                        public final View getView(FlowLayout flowLayout, int i3, String str) {
                            Context context2 = commentSkuPanelViewV2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            promotionProductSkuStruct.getSpecKey();
                            TextView textView2 = new TextView(context2);
                            textView2.setText(str);
                            textView2.setTextColor(ResourceHelper.Companion.getColor(context2, R.color.TextReverse2));
                            textView2.setTextSize(1, 12.0f);
                            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                            marginLayoutParams.setMargins(0, 0, C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(8));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                            textView2.setPadding(C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(5), C357840Dtj.LIZIZ(16), C357840Dtj.LIZIZ(5));
                            textView2.setBackgroundResource(R.drawable.__res_0x7f081932);
                            textView2.setGravity(17);
                            skuTextViewGroup.getTextViewList().add(textView2);
                            return textView2;
                        }
                    });
                    tagFlowLayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() { // from class: X.15P8
                        @Override // com.bytedance.android.ec.core.widget.flow.TagFlowLayout.OnTagClickListener
                        public final boolean onTagClick(View view2, int i3, FlowLayout flowLayout) {
                            String str;
                            CommentSkuPanelViewV2 commentSkuPanelViewV22 = commentSkuPanelViewV2;
                            String specKey = promotionProductSkuStruct.getSpecKey();
                            List<String> specNameList2 = promotionProductSkuStruct.getSpecNameList();
                            if (specNameList2 != null) {
                                str = (String) CollectionsKt___CollectionsKt.getOrNull(specNameList2, i3);
                            } else {
                                str = null;
                            }
                            if (specKey != null) {
                                if (commentSkuPanelViewV22.h.containsKey(specKey)) {
                                    if (Intrinsics.areEqual(((LinkedHashMap) commentSkuPanelViewV22.h).get(specKey), str)) {
                                        commentSkuPanelViewV22.h.remove(specKey);
                                        commentSkuPanelViewV22.LIZ(specKey, str, str);
                                        return true;
                                    }
                                    if (str == null) {
                                        return true;
                                    }
                                    commentSkuPanelViewV22.LIZ(specKey, (String) ((LinkedHashMap) commentSkuPanelViewV22.h).get(specKey), str);
                                    commentSkuPanelViewV22.h.put(specKey, str);
                                    return true;
                                }
                                if (str == null) {
                                    return true;
                                }
                                commentSkuPanelViewV22.LIZ(specKey, null, str);
                                commentSkuPanelViewV22.h.put(specKey, str);
                                return true;
                            }
                            commentSkuPanelViewV22.getClass();
                            return true;
                        }
                    });
                    ((ArrayList) commentSkuPanelViewV2.f).add(skuTextViewGroup);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams.setMargins(0, C357840Dtj.LIZIZ(12), 0, 0);
                    linearLayout.addView(tagFlowLayout, layoutParams);
                    if (i < arrayList.size() - 1) {
                        View view2 = new View(commentSkuPanelViewV2.getContext());
                        Context context2 = view2.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        view2.setBackgroundColor(companion.getColor(context2, R.color.__res_0x7f06081c));
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, C357840Dtj.LIZIZ(Double.valueOf(0.5d)));
                        layoutParams2.setMargins(0, C357840Dtj.LIZIZ(8), 0, C357840Dtj.LIZIZ(Double.valueOf(11.5d)));
                        linearLayout.addView(view2, layoutParams2);
                    }
                    i = i2;
                }
                ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-1, -2);
                ScrollView scrollView = commentSkuPanelViewV2.a;
                if (scrollView != null) {
                    scrollView.addView(linearLayout, layoutParams3);
                }
                ((CommentTitleBarViewV2) aCListenerS39S0300000_42.l0).setFirstBindSkuInfo(false);
            }
            ((CommentSkuPanelViewV2) aCListenerS39S0300000_42.l1).setSelectedSkuInfo(((CommentViewModelV2) aCListenerS39S0300000_42.l2).q);
            Context context3 = ((CommentTitleBarViewV2) aCListenerS39S0300000_42.l0).getContext();
            if (context3 != null) {
                ((CommentTitleBarViewV2) aCListenerS39S0300000_42.l0).e.setBackgroundColor(ResourceHelper.Companion.getColor(context3, R.color.transparent));
            }
            ((CommentSkuPanelViewV2) aCListenerS39S0300000_42.l1).setVisibility(0);
            EventBusWrapper.post(new C0O6J(true));
            C15UM c15um = C15UM.LIZ;
            CommentParams commentParams = ((CommentViewModelV2) aCListenerS39S0300000_42.l2).u;
            Context context4 = ((CommentTitleBarViewV2) aCListenerS39S0300000_42.l0).getContext();
            c15um.getClass();
            C15UM.LJII(context4, commentParams, "show_select_comment");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.oldtitle.CommentTitleBarViewV2$bind$2", "com_bytedance_android_shopping_anchorv3_commentv2_oldtitle_CommentTitleBarViewV2$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        String str4;
        String str5;
        String simpleName = null;
        if (!AnonymousClass0528.LIZ((View) aCListenerS39S0300000_42.l0)) {
            C20744315zi c20744315zi = (C20744315zi) aCListenerS39S0300000_42.l1;
            C0WZ5 c0wz5 = (C0WZ5) aCListenerS39S0300000_42.l2;
            c20744315zi.getClass();
            String strLIZIZ = c0wz5.LIZIZ();
            if (strLIZIZ != null) {
                String str6 = "";
                if (TextUtils.equals(strLIZIZ, "location_error")) {
                    String strLIZJ = c0wz5.LIZJ();
                    if (strLIZJ != null) {
                        C5805028a c5805028aLIZ = C5806028b.LIZ(strLIZJ);
                        String installId = HostServiceUtilsKt.LJJII().getInstallId();
                        if (installId == null) {
                            installId = "";
                        }
                        c5805028aLIZ.LIZ("install_id", installId);
                        PoiBundle poiBundle = c20744315zi.b;
                        if (poiBundle != null && (str5 = poiBundle.sessionId) != null) {
                            str6 = str5;
                        }
                        c5805028aLIZ.LIZ("trace_session_id", str6);
                        c5805028aLIZ.LIZ("entry_from", "2");
                        c5805028aLIZ.LIZ("enter_method", "place_error");
                        c5805028aLIZ.LIZ("enter_from", "poi_page");
                        Uri uriLIZIZ = c5805028aLIZ.LIZIZ();
                        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                        Context context = c20744315zi.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        String string = uriLIZIZ.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "realUrl.toString()");
                        interfaceC1507250pDULJJJJI.LJFF(context, string).LIZ();
                    }
                } else if (TextUtils.equals(strLIZIZ, "poi_cover")) {
                    InterfaceC1507250pDU interfaceC1507250pDULJJJJI2 = HostServiceUtilsKt.LJJJJI();
                    Context context2 = c20744315zi.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    interfaceC1507250pDULJJJJI2.LJJJJL(context2, c20744315zi.b, "poi_more_option", null, false);
                } else {
                    String strLIZJ2 = c0wz5.LIZJ();
                    if (strLIZJ2 != null) {
                        C5805028a c5805028aLIZ2 = C5806028b.LIZ(strLIZJ2);
                        PoiBundle poiBundle2 = c20744315zi.b;
                        if (poiBundle2 != null && (str4 = poiBundle2.sessionId) != null) {
                            str6 = str4;
                        }
                        c5805028aLIZ2.LIZ("trace_session_id", str6);
                        Uri uriLIZIZ2 = c5805028aLIZ2.LIZIZ();
                        InterfaceC1507250pDU interfaceC1507250pDULJJJJI3 = HostServiceUtilsKt.LJJJJI();
                        Context context3 = c20744315zi.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "context");
                        String string2 = uriLIZIZ2.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "realUrl.toString()");
                        interfaceC1507250pDULJJJJI3.LJFF(context3, string2).LIZ();
                    }
                }
            }
            String strLIZIZ2 = ((C0WZ5) aCListenerS39S0300000_42.l2).LIZIZ();
            if (strLIZIZ2 != null) {
                C20744315zi c20744315zi2 = (C20744315zi) aCListenerS39S0300000_42.l1;
                PoiBundle poiBundle3 = c20744315zi2.b;
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("enter_from", "poi_page");
                PoiBundle poiBundle4 = c20744315zi2.b;
                if (poiBundle4 != null) {
                    str = poiBundle4.previousPage;
                } else {
                    str = null;
                }
                c1909230zfq.LJ("previous_page", str);
                c1909230zfq.LJ("position", strLIZIZ2);
                c1909230zfq.LJ("user_type", c20744315zi2.c);
                PoiBundle poiBundle5 = c20744315zi2.b;
                if (poiBundle5 != null) {
                    numValueOf = Integer.valueOf(poiBundle5.poiPicStatus);
                } else {
                    numValueOf = null;
                }
                c1909230zfq.LIZJ(numValueOf, "poi_pic_status");
                PoiBundle poiBundle6 = c20744315zi2.b;
                if (poiBundle6 != null) {
                    str2 = poiBundle6.enterId;
                } else {
                    str2 = null;
                }
                c1909230zfq.LJ("poi_enter_id", str2);
                PoiBundle poiBundle7 = c20744315zi2.b;
                if (poiBundle7 != null) {
                    str3 = poiBundle7.poiId;
                } else {
                    str3 = null;
                }
                c1909230zfq.LJ("poi_id", str3);
                C1908660zev.LIZIZ(poiBundle3, "poi_more_option_click", c1909230zfq);
            }
            InterfaceC20744215zh interfaceC20744215zh = ((C20744315zi) aCListenerS39S0300000_42.l1).d;
            if (interfaceC20744215zh != null) {
                interfaceC20744215zh.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.dit.p.ui.PoiDetailMorePopView$special$$inlined$setDebounceClickListener$1", "com_bytedance_locallife_poi_dito_poi_ui_PoiDetailMorePopView$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        ExtensionDataRepo extensionDataRepo = ((PoiPublishExtension) aCListenerS39S0300000_42.l0).e;
        String simpleName = null;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        if (!C20833016Xl.LIZ(extensionDataRepo)) {
            view.setContentDescription(view.getContext().getString(R.string.__res_0x7f11010f));
            view.sendAccessibilityEvent(1);
            view.setContentDescription(view.getContext().getString(R.string.__res_0x7f1168a0));
            ((PoiPublishExtension) aCListenerS39S0300000_42.l0).n.LIZ();
            if (((Ref.BooleanRef) aCListenerS39S0300000_42.l1).element) {
                LinearLayout linearLayout = ((PoiPublishExtension) aCListenerS39S0300000_42.l0).q;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
                    linearLayout = null;
                }
                linearLayout.setVisibility(0);
            }
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(new C1990407kB());
            if (((PoiPublishExtension) aCListenerS39S0300000_42.l0).LJIIJJI()) {
                ((PoiPublishExtension) aCListenerS39S0300000_42.l0).I = null;
            }
            PoiStruct poiStruct = (PoiStruct) aCListenerS39S0300000_42.l2;
            Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "video_post_page");
            eventMapBuilderNewBuilder.appendParam("poi_id", poiStruct.poiId);
            C207613165w.LJ(poiStruct, "hide_poi", eventMapBuilderNewBuilder);
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            String str = ((PoiStruct) aCListenerS39S0300000_42.l2).poiId;
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.DELETE_POI, str);
            C1534160put c1534160put = c1534150pusLIZ.LIZ;
            if (c1534160put != null) {
                c1534160put.LIZJ = "";
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$SelectedPoi$handleSelectPoi$2", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$SelectedPoi$handleSelectPoi$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$1(Y.ACListenerS39S0300000_42 r16, android.view.View r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$1(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$10(Y.ACListenerS39S0300000_42 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$10(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    public static void LIZ$2(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        String str;
        String str2;
        String str3;
        PoiPhoto poiPhoto;
        PoiSchema schema;
        String str4;
        String str5;
        String cityCode;
        String str6;
        String str7;
        String backendType;
        boolean z;
        PoiAddress poiAddress;
        String poiName;
        String poiId;
        UrlModel urlModelLIZ;
        String lat;
        String lng;
        String collectCount;
        String viewCount;
        String backendType2;
        String str8;
        String str9;
        String poiId2;
        String backendType3;
        String str10;
        CollectTextConfig collectTextConfig;
        PoiStruct poiStruct;
        PoiImageUrlModel poiImageUrlModel;
        PoiStruct poiStruct2;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        List<PoiPhoto> poiTopPhoto;
        Room room;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS39S0300000_42.l0)) {
            IRoom liveRoom = ((Aweme) aCListenerS39S0300000_42.l1).getLiveRoom();
            boolean z2 = true;
            boolean z3 = false;
            if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && room.isFinish()) {
                DmtToast.makeNeutralToast(((PoiCityLiveDitoView) aCListenerS39S0300000_42.l2).getContext(), R.string.__res_0x7f1169ca).show();
            } else {
                PoiCityLiveDitoView poiCityLiveDitoView = (PoiCityLiveDitoView) aCListenerS39S0300000_42.l2;
                Aweme aweme = (Aweme) aCListenerS39S0300000_42.l1;
                C166S model = poiCityLiveDitoView.getModel();
                Intrinsics.checkNotNull(model);
                C166Q.LIZJ("poi_page", model);
                if (poiCityLiveDitoView.F) {
                    str = "city_live_feeds";
                } else {
                    str = "city_rec_feeds";
                }
                Bundle bundle = new Bundle();
                bundle.putString("id", aweme.getAid());
                bundle.putString("refer", "poi_page");
                bundle.putString("video_from", "poi_page");
                bundle.putString("live_enter_method", str);
                bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
                bundle.putInt("page_type", 10);
                PoiBundle poiBundle = poiCityLiveDitoView.v;
                if (poiBundle != null) {
                    str2 = poiBundle.from;
                } else {
                    str2 = null;
                }
                bundle.putString("previous_page", str2);
                PoiBundle poiBundle2 = poiCityLiveDitoView.v;
                if (poiBundle2 != null) {
                    str3 = poiBundle2.awemeid;
                } else {
                    str3 = null;
                }
                bundle.putString("related_gid", str3);
                PoiDetail poiDetail = poiCityLiveDitoView.w;
                if (poiDetail != null && (poiTopPhoto = poiDetail.getPoiTopPhoto()) != null && poiTopPhoto.size() > 0) {
                    poiPhoto = poiTopPhoto.get(0);
                } else {
                    poiPhoto = null;
                }
                PoiDetail poiDetail2 = poiCityLiveDitoView.w;
                if (poiDetail2 != null && (poiStruct2 = poiDetail2.poiStruct) != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null) {
                    schema = poiItemAnchorInfo.getSchema();
                } else {
                    schema = null;
                }
                C16DW c16dw = new C16DW();
                PoiBundle poiBundle3 = poiCityLiveDitoView.v;
                String str11 = "";
                if (poiBundle3 == null || (str4 = poiBundle3.from) == null) {
                    str4 = "";
                }
                c16dw.LJI = str4;
                PoiBundle poiBundle4 = poiCityLiveDitoView.v;
                if (poiBundle4 == null || (str5 = poiBundle4.enterMethod) == null) {
                    str5 = "";
                }
                c16dw.LJII = str5;
                PoiDetail poiDetail3 = poiCityLiveDitoView.w;
                if (poiDetail3 != null) {
                    cityCode = poiDetail3.getCityCode();
                } else {
                    cityCode = null;
                }
                if (C160M.LIZJ(cityCode)) {
                    str6 = ProfileManager.VERSION;
                } else {
                    str6 = "0";
                }
                c16dw.LJJIL = str6;
                PoiBundle poiBundle5 = poiCityLiveDitoView.v;
                if (poiBundle5 == null || (str7 = poiBundle5.previousEnterFrom) == null) {
                    str7 = "";
                }
                c16dw.LJIIIZ = str7;
                PoiDetail poiDetail4 = poiCityLiveDitoView.w;
                if (poiDetail4 != null) {
                    backendType = poiDetail4.getBackendType();
                } else {
                    backendType = null;
                }
                c16dw.LJJIIJZLJL = backendType;
                PoiDetail poiDetail5 = poiCityLiveDitoView.w;
                if (poiDetail5 != null && poiDetail5.poiKeyUserRateInfoStruct != null) {
                    z = true;
                } else {
                    z = false;
                }
                c16dw.LJJLIIIJILLIZJL = z;
                if (poiDetail5 != null) {
                    poiAddress = poiDetail5.getPoiAddress();
                } else {
                    poiAddress = null;
                }
                c16dw.LJJJJJL = poiAddress;
                PoiDetail poiDetail6 = poiCityLiveDitoView.w;
                if (poiDetail6 != null) {
                    poiName = poiDetail6.getPoiName();
                } else {
                    poiName = null;
                }
                c16dw.LJJJJ = poiName;
                PoiDetail poiDetail7 = poiCityLiveDitoView.w;
                if (poiDetail7 != null) {
                    poiId = poiDetail7.getPoiId();
                } else {
                    poiId = null;
                }
                c16dw.LJIIL = poiId;
                if (poiPhoto != null && (poiImageUrlModel = poiPhoto.picMedium) != null) {
                    urlModelLIZ = C2227408hJ.LIZ(poiImageUrlModel);
                } else {
                    urlModelLIZ = null;
                }
                c16dw.LJJJIL = urlModelLIZ;
                PoiDetail poiDetail8 = poiCityLiveDitoView.w;
                if (poiDetail8 == null || !poiDetail8.isCollected()) {
                    z2 = false;
                }
                c16dw.LJJJJIZL = z2;
                PoiDetail poiDetail9 = poiCityLiveDitoView.w;
                if (poiDetail9 != null) {
                    lat = poiDetail9.getLat();
                } else {
                    lat = null;
                }
                c16dw.LJJJ = lat;
                PoiDetail poiDetail10 = poiCityLiveDitoView.w;
                if (poiDetail10 != null) {
                    lng = poiDetail10.getLng();
                } else {
                    lng = null;
                }
                c16dw.LJJJI = lng;
                PoiDetail poiDetail11 = poiCityLiveDitoView.w;
                if (poiDetail11 != null) {
                    collectCount = poiDetail11.getCollectCount();
                } else {
                    collectCount = null;
                }
                c16dw.LJJJJI = collectCount;
                PoiDetail poiDetail12 = poiCityLiveDitoView.w;
                if (poiDetail12 != null) {
                    viewCount = poiDetail12.getViewCount();
                } else {
                    viewCount = null;
                }
                c16dw.LJJJJJ = viewCount;
                PoiDetail poiDetail13 = poiCityLiveDitoView.w;
                if (poiDetail13 != null) {
                    backendType2 = poiDetail13.getBackendType();
                } else {
                    backendType2 = null;
                }
                c16dw.LJJJJLI = PoiMobConstants.LIZIZ(backendType2);
                PoiBundle poiBundle6 = poiCityLiveDitoView.v;
                if (poiBundle6 != null) {
                    str8 = poiBundle6.awemeid;
                } else {
                    str8 = null;
                }
                c16dw.LJJJJLL = str8;
                if (poiBundle6 != null) {
                    str9 = poiBundle6.enterId;
                } else {
                    str9 = null;
                }
                c16dw.LIZIZ = str9;
                PoiDetail poiDetail14 = poiCityLiveDitoView.w;
                if (poiDetail14 != null) {
                    poiId2 = poiDetail14.getPoiId();
                } else {
                    poiId2 = null;
                }
                c16dw.LJJIJL = poiId2;
                PoiDetail poiDetail15 = poiCityLiveDitoView.w;
                if (poiDetail15 != null) {
                    backendType3 = poiDetail15.getBackendType();
                } else {
                    backendType3 = null;
                }
                c16dw.LJJIJLIJ = backendType3;
                PoiDetail poiDetail16 = poiCityLiveDitoView.w;
                if (poiDetail16 != null && (poiStruct = poiDetail16.poiStruct) != null) {
                    z3 = poiStruct.isAdminArea;
                }
                c16dw.LJJJJL = z3;
                String str12 = poiCityLiveDitoView.getDitoViewModel().y.get("dito_trace_session_id");
                if (str12 != null) {
                    str11 = str12;
                }
                c16dw.LJJLIIIJL = str11;
                HashMap<String, String> mobParams = aweme.getMobParams();
                if (mobParams != null) {
                    str10 = mobParams.get("tt_log_id");
                } else {
                    str10 = null;
                }
                c16dw.LIZ = str10;
                String str13 = C163N.LIZ;
                c16dw.LIZ(C163M.LIZ());
                c16dw.LJJIZ = "poi_city";
                c16dw.LJJLIIIJLJLI = schema;
                bundle.putString("page_type", "xiang_guang_shi_ping");
                bundle.putString("tab_name", "xiang_guang_shi_ping");
                PoiFeedParam poiFeedParamLIZIZ = c16dw.LIZIZ();
                PoiDetail poiDetail17 = poiCityLiveDitoView.w;
                if (poiDetail17 != null) {
                    collectTextConfig = poiDetail17.collectTextConfig;
                } else {
                    collectTextConfig = null;
                }
                poiFeedParamLIZIZ.setCollectConfig(collectTextConfig);
                bundle.putSerializable("poi_feed_param", poiFeedParamLIZIZ);
                AnonymousClass1662.LIZ(C2320308wI.LIZ(poiCityLiveDitoView), bundle, poiCityLiveDitoView, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.PoiCityLiveDitoView$onBindData$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityLiveDitoView$onBindData$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS39S0300000_42 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 699
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$3(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x013b A[PHI: r10
      0x013b: PHI (r10v8 android.app.Activity) = (r10v6 android.app.Activity), (r10v9 android.app.Activity) binds: [B:83:0x0139, B:74:0x0121] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$5(Y.ACListenerS39S0300000_42 r16, android.view.View r17) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$5(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        String simpleName;
        Object[] objArr;
        Object[] objArr2;
        if (((C20635115i6) aCListenerS39S0300000_42.l2).isViewValid() && ((C20635115i6) aCListenerS39S0300000_42.l2).getContext() != null) {
            String str = (String) ((CommonItemView) aCListenerS39S0300000_42.l1).getTag();
            String str2 = "off";
            if (TextUtils.equals(str, "live_inner_push")) {
                InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                if (((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ()) {
                    objArr2 = "off";
                } else {
                    objArr2 = "on";
                }
                mobService.getClass();
                HashMap map = new HashMap();
                map.put("to_status", objArr2);
                C1866710yZG.LJFF("live_inner_push_setting", map);
                NotificationManager.LIZ().LJIL(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "im_inner_push")) {
                InterfaceC1863300yTl mobService2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                if (((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ()) {
                    objArr = "off";
                } else {
                    objArr = "on";
                }
                mobService2.getClass();
                HashMap map2 = new HashMap();
                map2.put("to_status", objArr);
                C1866710yZG.LJFF("inner_push_setting", map2);
                NotificationManager.LIZ().LJJIJIIJI(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "notice_inapp_push")) {
                NotificationManager.LIZ().LJIIJJI(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "friend_new_video_inapp_push")) {
                NotificationManager.LIZ().LJJJJIZL(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "social_friend_only_push")) {
                if (((Number) IMFriendsPushSettingType.LIZ.getValue()).intValue() == 2) {
                    ((C20635115i6) aCListenerS39S0300000_42.l2).zV(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
                }
            } else if (TextUtils.equals(str, "pigeon_kefu_inside_push")) {
                NotificationManager.LIZ().LJJJI(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "familiar_tab_yellow_point")) {
                FamiliarTabService.INSTANCE.dotService().LJIL(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else if (TextUtils.equals(str, "follow_tab_yellow_point")) {
                C2397141Ilx.LIZIZ.LJJIII().LJII(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0);
                if (!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ()) {
                    NoticeCountServiceImpl.LIZIZ().pullUnReadSocialCount(new BDNetworkTagContextProviderAdapter(), true, 0);
                }
            } else if (TextUtils.equals(str, "friend_online_push")) {
                NotificationManager.LIZ().LJIILL(Integer.valueOf(!((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ() ? 1 : 0));
            } else {
                C20635115i6 c20635115i6 = (C20635115i6) aCListenerS39S0300000_42.l2;
                if (!C0HDD.LIZJ(c20635115i6.getContext())) {
                    C15IU.LJ(c20635115i6.getContext(), true);
                }
            }
            if (TextUtils.equals(str, "live_push")) {
                C0W6O c0w6o = C0W6O.a;
                C0W6O.b = !((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ();
            }
            if (((PublishSubject) aCListenerS39S0300000_42.l0) == null) {
                PublishSubject publishSubjectCreate = PublishSubject.create();
                aCListenerS39S0300000_42.l0 = publishSubjectCreate;
                publishSubjectCreate.debounce(400L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42(aCListenerS39S0300000_42, 90));
            }
            CommonItemView commonItemView = (CommonItemView) aCListenerS39S0300000_42.l1;
            commonItemView.setChecked(true ^ commonItemView.LJIIIZ());
            ((PublishSubject) aCListenerS39S0300000_42.l0).onNext((CommonItemView) aCListenerS39S0300000_42.l1);
            C20635115i6 c20635115i62 = (C20635115i6) aCListenerS39S0300000_42.l2;
            boolean zLJIIIZ = ((CommonItemView) aCListenerS39S0300000_42.l1).LJIIIZ();
            c20635115i62.getClass();
            if (zLJIIIZ) {
                str2 = "on";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("label", str);
            eventMapBuilderNewBuilder.appendParam("to_status", str2);
            if (TextUtils.equals(str, "live_push")) {
                eventMapBuilderNewBuilder.appendParam("request_page", "setting");
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerFragment", "pushEvent", "(Ljava/lang/String;Z)V", "0");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.ui.PushSettingManagerFragment$3", "com_ss_android_ugc_aweme_setting_serverpush_ui_PushSettingManagerFragment$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$8(Y.ACListenerS39S0300000_42 r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$8(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$9(Y.ACListenerS39S0300000_42 r10, android.view.View r11) {
        /*
            Method dump skipped, instructions count: 587
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS39S0300000_42.LIZ$9(Y.ACListenerS39S0300000_42, android.view.View):void");
    }

    public static void LIZ$7(ACListenerS39S0300000_42 aCListenerS39S0300000_42, View view) {
        Integer numValueOf;
        boolean zIsPublishImageEditMode;
        CommerceModel commerceModel;
        int experimentType;
        String sourceAppId;
        IAVPublishService iAVPublishServicePublishService;
        BaseShortVideoContext editModel;
        MicroAppModel microAppModel;
        Object objCreateFailure;
        String str;
        String str2;
        String schema;
        String extra;
        String anchorContent;
        String anchorContent2;
        String simpleName;
        aCListenerS39S0300000_42.getClass();
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "video_post_page");
        eventMapBuilder.appendParam("business_type", ((AnchorPublishStruct) aCListenerS39S0300000_42.l0).getType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_label", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_MicroAppPublishExtension$onCreate$3$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        MicroAppPublishExtension microAppPublishExtension = (MicroAppPublishExtension) aCListenerS39S0300000_42.l1;
        AnchorPublishStruct anchorPublishStruct = microAppPublishExtension.c;
        if (anchorPublishStruct != null) {
            numValueOf = Integer.valueOf(anchorPublishStruct.getType());
        } else {
            numValueOf = null;
        }
        AbsAVPublishAnchorMobCommonExtension.mobClick$default(microAppPublishExtension, numValueOf, false, null, 6, null);
        C16Z7 c16z7 = ((MicroAppPublishExtension) aCListenerS39S0300000_42.l1).b;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        boolean z = c16z7.q;
        boolean zBooleanValue = false;
        if (!z) {
            C16Z7 c16z72 = ((MicroAppPublishExtension) aCListenerS39S0300000_42.l1).b;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            Context context = c16z72.getContext();
            Boolean value = ((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getWithStarAtlasAnchor().getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderGoods().getValue(), bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderLink().getValue(), bool) && !Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getWithStarAtlasOrderPoi().getValue(), bool)) {
                if (Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getEnterpriseMarketingToolState().getValue(), bool) && Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getEnterpriseMarketingToolSelected().getValue(), bool)) {
                    DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f110fbb, context.getString(R.string.__res_0x7f112168))).show();
                } else if (Intrinsics.areEqual(((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getAnchorForceDisable().getValue(), bool)) {
                    DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f116392)).show();
                } else {
                    DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f111fd7, context.getString(R.string.__res_0x7f112168))).show();
                }
            } else {
                DmtToast.makeNeutralToast(context, context.getString(R.string.__res_0x7f1185b0)).show();
            }
        } else {
            AnchorTransData value2 = ((ExtensionMisc) aCListenerS39S0300000_42.l2).getExtensionDataRepo().getUpdateAnchor().getValue();
            int i = 5;
            if (value2 != null) {
                MicroAppPublishExtension microAppPublishExtension2 = (MicroAppPublishExtension) aCListenerS39S0300000_42.l1;
                ExtensionMisc extensionMisc = (ExtensionMisc) aCListenerS39S0300000_42.l2;
                Integer source = value2.getSource();
                if (source != null && source.intValue() == 999) {
                    C16Z7 c16z73 = microAppPublishExtension2.b;
                    if (c16z73 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z73 = null;
                    }
                    Context context2 = c16z73.getContext();
                    C16Z7 c16z74 = microAppPublishExtension2.b;
                    if (c16z74 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z74 = null;
                    }
                    DmtToast.makeNegativeToast(context2, c16z74.getContext().getString(R.string.__res_0x7f1185b0)).show();
                } else {
                    Integer source2 = value2.getSource();
                    if (source2 != null && source2.intValue() == 5) {
                        C16Z7 c16z75 = microAppPublishExtension2.b;
                        if (c16z75 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            c16z75 = null;
                        }
                        DmtToast.makeNeutralToast(c16z75.getContext(), "任务已绑定该页面，不可切换").show();
                    } else {
                        GameAnchorUtils gameAnchorUtils = GameAnchorUtils.LIZ;
                        Integer source3 = value2.getSource();
                        gameAnchorUtils.getClass();
                        if (GameAnchorUtils.LJ(source3)) {
                            int businessType = value2.getBusinessType();
                            if (businessType == AnchorBusinessType.IDOL.getTYPE()) {
                                C16Z7 c16z76 = microAppPublishExtension2.b;
                                if (c16z76 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                    c16z76 = null;
                                }
                                Context context3 = c16z76.getContext();
                                Gson gson = new Gson();
                                AnchorTransData value3 = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue();
                                if (value3 != null) {
                                    anchorContent2 = value3.getAnchorContent();
                                } else {
                                    anchorContent2 = null;
                                }
                                AbstractC1566370qkq.LJIILLIIL(context3, ((IdolInfo) GsonProtectorUtils.fromJson(gson, anchorContent2, IdolInfo.class)).getSchema(), false, null);
                            } else if (businessType == AnchorBusinessType.MICRO_APP.getTYPE()) {
                                ExtraParams.Builder builder = new ExtraParams.Builder();
                                String str3 = "publish_page";
                                builder.enterFrom("publish_page");
                                builder.scene(MicroConstants.Scene.PUBLISH_PAGE);
                                ExtraParams extraParamsBuild = builder.build();
                                try {
                                    Gson gson2 = new Gson();
                                    AnchorTransData value4 = extensionMisc.getExtensionDataRepo().getUpdateAnchor().getValue();
                                    if (value4 != null) {
                                        anchorContent = value4.getAnchorContent();
                                    } else {
                                        anchorContent = null;
                                    }
                                    microAppModel = (MicroAppModel) gson2.fromJson(anchorContent, MicroAppModel.class);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.MicroAppPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_MicroAppPublishExtension$onCreate$3$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                                    ALog.e("MicroAppPublishExtension", e);
                                    microAppModel = null;
                                }
                                try {
                                    if (microAppModel == null || (extra = microAppModel.getExtra()) == null) {
                                        extra = "";
                                    }
                                    objCreateFailure = new JSONObject(new JSONObject(extra).optString("ghostAnchor", ""));
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.MicroAppPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_MicroAppPublishExtension$onCreate$3$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                JSONObject jSONObject = (JSONObject) objCreateFailure;
                                if (jSONObject != null && jSONObject.optBoolean("unclickable", false)) {
                                    C16Z7 c16z77 = microAppPublishExtension2.b;
                                    if (c16z77 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                        c16z77 = null;
                                    }
                                    DmtToast.makeNeutralToast(c16z77.getContext(), "该内容不可编辑").show();
                                } else if (microAppModel != null) {
                                    boolean zIsMicroAppSchema = BdpApiUtils.isMicroAppSchema(microAppModel.getSchema());
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("mp_id", microAppModel.getAppId());
                                    String PUBLISH_PAGE = MicroConstants.Scene.PUBLISH_PAGE;
                                    eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, PUBLISH_PAGE);
                                    eventMapBuilderNewBuilder.appendParam("launch_from", "publish_page");
                                    if (zIsMicroAppSchema) {
                                        str = "micro_app";
                                    } else {
                                        str = "micro_game";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
                                    eventMapBuilderNewBuilder.appendParam("entrance_form", "solid_entrance");
                                    eventMapBuilderNewBuilder.appendParam("enter_from_merge", "publish_page");
                                    if (!zIsMicroAppSchema) {
                                        str2 = "publish_page";
                                    } else {
                                        str2 = microAppPublishExtension2.a;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_position", str2);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.MicroAppPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_MicroAppPublishExtension$onCreate$3$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                    SchemaInfo.Builder builder2 = new SchemaInfo.Builder(microAppModel.getSchema());
                                    Intrinsics.checkNotNullExpressionValue(PUBLISH_PAGE, "PUBLISH_PAGE");
                                    builder2.scene(PUBLISH_PAGE);
                                    builder2.bdpLogLaunchFrom("publish_page");
                                    builder2.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
                                    builder2.bdpLogField("entrance_form", "solid_entrance");
                                    builder2.bdpLogField("enter_from_merge", "publish_page");
                                    if (zIsMicroAppSchema) {
                                        str3 = microAppPublishExtension2.a;
                                    }
                                    builder2.bdpLogField("enter_position", str3);
                                    SchemaInfo schemaInfoBuild = builder2.build();
                                    if (schemaInfoBuild != null) {
                                        schema = schemaInfoBuild.toSchema();
                                    } else {
                                        schema = null;
                                    }
                                    IMiniAppService service = MiniAppServiceProxy.inst().getService();
                                    C16Z7 c16z78 = microAppPublishExtension2.b;
                                    if (c16z78 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                        c16z78 = null;
                                    }
                                    service.openMiniApp(c16z78.getContext(), schema, extraParamsBuild);
                                }
                            }
                        }
                    }
                }
            } else {
                MicroAppPublishExtension microAppPublishExtension3 = (MicroAppPublishExtension) aCListenerS39S0300000_42.l1;
                ExtensionMisc extensionMisc2 = (ExtensionMisc) aCListenerS39S0300000_42.l2;
                Iterator it = ((List) microAppPublishExtension3.g.getValue()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.MICRO_APP.getTYPE()) {
                            if (next != null) {
                                IExternalService orNull = IExternalService.Companion.getOrNull();
                                if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null) {
                                    IExtensionEditModelDelegate modelDelegate = extensionMisc2.getModelDelegate();
                                    if (modelDelegate != null) {
                                        editModel = modelDelegate.getEditModel();
                                    } else {
                                        editModel = null;
                                    }
                                    zIsPublishImageEditMode = iAVPublishServicePublishService.isPublishImageEditMode(editModel);
                                } else {
                                    zIsPublishImageEditMode = false;
                                }
                                C16Z7 c16z79 = microAppPublishExtension3.b;
                                if (c16z79 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                    c16z79 = null;
                                }
                                Context context4 = c16z79.getContext();
                                AnchorBusinessType anchorBusinessType = AnchorBusinessType.MICRO_APP;
                                String shootWay = extensionMisc2.getMobParam().getShootWay();
                                PublishMediaTypeUtils.LIZ.getClass();
                                if (!zIsPublishImageEditMode) {
                                    i = 4;
                                }
                                GameAnchorUtils gameAnchorUtils2 = GameAnchorUtils.LIZ;
                                C16YZ publishExtensionDataContainer = extensionMisc2.getPublishExtensionDataContainer();
                                if (publishExtensionDataContainer != null) {
                                    commerceModel = publishExtensionDataContainer.getCommerceModel();
                                } else {
                                    commerceModel = null;
                                }
                                gameAnchorUtils2.getClass();
                                String strLIZ = GameAnchorUtils.LIZ(commerceModel);
                                OpenPlatformMicroAppExtraInfo microAppExtraInfo = extensionMisc2.getMicroAppExtraInfo();
                                if (microAppExtraInfo != null) {
                                    experimentType = microAppExtraInfo.getExperimentType();
                                } else {
                                    experimentType = 0;
                                }
                                OpenPlatformMicroAppExtraInfo microAppExtraInfo2 = extensionMisc2.getMicroAppExtraInfo();
                                if (microAppExtraInfo2 != null) {
                                    sourceAppId = microAppExtraInfo2.getSourceAppId();
                                } else {
                                    sourceAppId = null;
                                }
                                Boolean fromDraft = extensionMisc2.getFromDraft();
                                if (fromDraft != null) {
                                    zBooleanValue = fromDraft.booleanValue();
                                }
                                GameAnchorUtils.LJIIIIZZ(context4, anchorBusinessType, shootWay, null, i, strLIZ, experimentType, sourceAppId, "anchor", "anchor", zBooleanValue);
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS39S0300000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.MicroAppPublishExtension$onCreate$3$1", "com_ss_android_ugc_aweme_shortvideo_ui_MicroAppPublishExtension$onCreate$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS39S0300000_42(C20635115i6 c20635115i6, CommonItemView commonItemView, int i) {
        this.$t = i;
        this.l2 = c20635115i6;
        this.l1 = commonItemView;
    }

    public ACListenerS39S0300000_42(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
