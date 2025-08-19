package Y;

import X.C041T;
import X.C16YB;
import X.C16YZ;
import X.C192340106l;
import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.book.anchor.AnchorBookPublishExtension;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchor.publish.extension.GoodsPublishExtension;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.task.publish.PoiTaskPublishExtension;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IPublishAnchorExtensionMobService;
import com.ss.android.ugc.aweme.utils.PublishExtensionController;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.poi.PoiTaskModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AObjectS136S0300000_42 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
        }
    }

    public static final void onChanged$1(AObjectS136S0300000_42 aObjectS136S0300000_42, Object obj) {
        String string;
        if (((Boolean) obj).booleanValue()) {
            GoodsPublishExtension goodsPublishExtension = (GoodsPublishExtension) aObjectS136S0300000_42.l0;
            if (goodsPublishExtension.b != null) {
                goodsPublishExtension.LIZLLL();
                ((ExtensionMisc) aObjectS136S0300000_42.l1).getExtensionDataRepo().getGoodsState().postValue(Boolean.FALSE);
                Context componentContext = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l2).getComponentContext();
                Context componentContext2 = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l2).getComponentContext();
                if (componentContext2 != null) {
                    string = componentContext2.getString(R.string.__res_0x7f11194e);
                } else {
                    string = null;
                }
                DmtToast.makeNegativeToast(componentContext, string).show();
            }
        }
    }

    public static final void onChanged$0(AObjectS136S0300000_42 aObjectS136S0300000_42, Object obj) {
        final AnchorTransData anchorTransData = (AnchorTransData) obj;
        if (anchorTransData != null) {
            UrlModel anchorIcon = anchorTransData.getAnchorIcon();
            if (anchorIcon == null) {
                anchorIcon = new UrlModel();
                ArrayList arrayList = new ArrayList();
                arrayList.add(UriUtil.getUriForResourceId(R.drawable.__res_0x7f0841b6).toString());
                anchorIcon.setUrlList(arrayList);
            }
            C192340106l c192340106l = ((AnchorBookPublishExtension) aObjectS136S0300000_42.l0).a;
            String string = null;
            if (c192340106l == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c192340106l = null;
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
            final AnchorBookPublishExtension anchorBookPublishExtension = (AnchorBookPublishExtension) aObjectS136S0300000_42.l0;
            final AVPublishContentType aVPublishContentType = (AVPublishContentType) aObjectS136S0300000_42.l1;
            final ExtensionMisc extensionMisc = (ExtensionMisc) aObjectS136S0300000_42.l2;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.book.anchor.AnchorBookPublishExtension$onCreate$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    AnchorBookPublishExtension anchorBookPublishExtension2 = anchorBookPublishExtension;
                    AnchorTransData anchorTransData2 = anchorTransData;
                    IPublishAnchorExtensionMobService iPublishAnchorExtensionMobService = (IPublishAnchorExtensionMobService) anchorBookPublishExtension2.e.getValue();
                    if (iPublishAnchorExtensionMobService != null) {
                        iPublishAnchorExtensionMobService.mobRemoveAnchorContent(anchorBookPublishExtension2.LIZIZ(), Integer.valueOf(anchorTransData2.getBusinessType()), "post_page");
                    }
                    AVPublishContentType aVPublishContentType2 = aVPublishContentType;
                    if (aVPublishContentType2 == AVPublishContentType.Image || aVPublishContentType2 == AVPublishContentType.SLIDES) {
                        AnchorBookPublishExtension anchorBookPublishExtension3 = anchorBookPublishExtension;
                        CommerceModel commerceModelLIZ = anchorBookPublishExtension3.LIZ();
                        commerceModelLIZ.setAnchor(new Anchor("", AnchorBusinessType.NO_TYPE.getTYPE(), "", "", null, 0, "", "", "", "", null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null));
                        anchorBookPublishExtension3.c = commerceModelLIZ;
                        C16YZ publishExtensionDataContainer = anchorBookPublishExtension3.LIZIZ().getPublishExtensionDataContainer();
                        if (publishExtensionDataContainer != null) {
                            publishExtensionDataContainer.setCommerceModel(anchorBookPublishExtension3.c);
                        }
                    }
                    AnchorBookPublishExtension anchorBookPublishExtension4 = anchorBookPublishExtension;
                    ExtensionMisc extensionMisc2 = extensionMisc;
                    anchorBookPublishExtension4.c = null;
                    MutableLiveData<Boolean> locationState = extensionMisc2.getExtensionDataRepo().getLocationState();
                    Boolean bool = Boolean.TRUE;
                    locationState.setValue(bool);
                    extensionMisc2.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
                    extensionMisc2.getExtensionDataRepo().getLinkState().setValue(bool);
                    extensionMisc2.getExtensionDataRepo().getUpdateAnchor().setValue(null);
                    anchorBookPublishExtension4.refreshAnchorShow();
                    return Unit.INSTANCE;
                }
            };
            c192340106l.getClass();
            FrescoHelper.LJIIJJI(anchorIcon, c192340106l.getLeftDrawableView());
            c192340106l.setDrawableRight(R.drawable.__res_0x7f0841cd);
            ImageView iconRight = c192340106l.getIconRight();
            Context context = c192340106l.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f115051);
            }
            iconRight.setContentDescription(string);
            c192340106l.setRightIconListener(new ACListenerS17S0200000_3(c192340106l, function0, 53));
            c192340106l.setTagText(anchorTag);
            c192340106l.setTitle(title);
            c192340106l.setSubtitle("");
            c192340106l.setLabelText("");
        }
    }

    public static final void onChanged$2(AObjectS136S0300000_42 aObjectS136S0300000_42, Object obj) {
        String taskId;
        CommerceModel commerceModel;
        PoiTaskModel poiPublishTask;
        String taskOrderId;
        CommerceModel commerceModel2;
        PoiTaskModel poiPublishTask2;
        CommerceModel commerceModel3;
        PoiTaskModel poiPublishTask3;
        String taskName;
        CommerceModel commerceModel4;
        PoiTaskModel poiTaskModel;
        C16YB c16yb = (C16YB) obj;
        C16YZ c16yzDataContainer = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l0).dataContainer();
        String taskOrderId2 = null;
        if (c16yzDataContainer != null && (commerceModel4 = c16yzDataContainer.getCommerceModel()) != null) {
            if (c16yb != null) {
                poiTaskModel = c16yb.LIZ;
            } else {
                poiTaskModel = null;
            }
            commerceModel4.setPoiPublishTask(poiTaskModel);
        }
        String str = "";
        if (c16yb != null) {
            PublishExtensionController publishExtensionController = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController != null) {
                publishExtensionController.LIZJ.setText(R.string.__res_0x7f1169b1);
                publishExtensionController.LIZJ.setVisibility(0);
            }
            PublishExtensionController publishExtensionController2 = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController2 != null) {
                PoiTaskModel poiTaskModel2 = c16yb.LIZ;
                if (poiTaskModel2 == null || (taskName = poiTaskModel2.getTaskName()) == null) {
                    taskName = "";
                }
                publishExtensionController2.LJII.setText(taskName);
                publishExtensionController2.LJII.setVisibility(0);
            }
            PublishExtensionController publishExtensionController3 = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController3 != null) {
                publishExtensionController3.LJIIIZ.setImageResource(R.drawable.__res_0x7f083245);
                publishExtensionController3.LJIIIIZZ.setVisibility(0);
            }
            C16YZ c16yzDataContainer2 = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l0).dataContainer();
            if (c16yzDataContainer2 != null && (commerceModel3 = c16yzDataContainer2.getCommerceModel()) != null && (poiPublishTask3 = commerceModel3.getPoiPublishTask()) != null) {
                taskOrderId2 = poiPublishTask3.getTaskOrderId();
            }
            if (C041T.LIZ(taskOrderId2)) {
                ((ExtensionMisc) aObjectS136S0300000_42.l2).getExtensionDataRepo().getWithPoiOrGoodsAnchor().postValue(Boolean.TRUE);
            }
        } else {
            PublishExtensionController publishExtensionController4 = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController4 != null) {
                publishExtensionController4.LJII.setText("");
                publishExtensionController4.LJII.setVisibility(0);
            }
            PublishExtensionController publishExtensionController5 = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController5 != null) {
                publishExtensionController5.LIZJ.setText(R.string.__res_0x7f1169ae);
                publishExtensionController5.LIZJ.setVisibility(0);
            }
            PublishExtensionController publishExtensionController6 = ((PoiTaskPublishExtension) aObjectS136S0300000_42.l1).c;
            if (publishExtensionController6 != null) {
                publishExtensionController6.LJIIIZ.setImageResource(R.drawable.__res_0x7f08345e);
                publishExtensionController6.LJIIIIZZ.setVisibility(0);
            }
            ((ExtensionMisc) aObjectS136S0300000_42.l2).getExtensionDataRepo().getWithPoiOrGoodsAnchor().postValue(Boolean.FALSE);
        }
        PoiVideoSetting.LIZ.getClass();
        if (!Intrinsics.areEqual(PoiVideoSetting.LIZJ(), Boolean.TRUE)) {
            BcmParams bcmParams = new BcmParams();
            try {
                C16YZ c16yzDataContainer3 = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l0).dataContainer();
                if (c16yzDataContainer3 == null || (commerceModel2 = c16yzDataContainer3.getCommerceModel()) == null || (poiPublishTask2 = commerceModel2.getPoiPublishTask()) == null || (taskId = poiPublishTask2.getTaskId()) == null) {
                    taskId = "";
                }
                bcmParams.put("life_alliance_task_id", taskId);
                C16YZ c16yzDataContainer4 = ((AVPublishExtensionComponent) aObjectS136S0300000_42.l0).dataContainer();
                if (c16yzDataContainer4 != null && (commerceModel = c16yzDataContainer4.getCommerceModel()) != null && (poiPublishTask = commerceModel.getPoiPublishTask()) != null && (taskOrderId = poiPublishTask.getTaskOrderId()) != null) {
                    str = taskOrderId;
                }
                bcmParams.put("life_alliance_task_order_id", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.PoiTaskPublishExtension$onCreate$2", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            BcmSDK bcmSDK = BcmSDK.LIZIZ;
            PageFinder pageFinderVia = PageFinder.via(((AVPublishExtensionComponent) aObjectS136S0300000_42.l0).getComponentContext());
            bcmSDK.getClass();
            BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
        }
    }

    public AObjectS136S0300000_42(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
