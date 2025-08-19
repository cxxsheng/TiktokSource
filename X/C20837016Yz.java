package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.settings.PublishModifyAnchorSettings;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20837016Yz {
    public static final String LIZIZ(ExtensionMisc extensionMisc) {
        CommerceModel commerceModel;
        Anchor anchor;
        String id;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null || (anchor = commerceModel.getAnchor()) == null || (id = anchor.getId()) == null) {
            return "";
        }
        return id;
    }

    public static final void LJFF(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ALog.d("StarAtlasPublish", event);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event", event);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("star_atlas_publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.anchor.ui.PublishExtentionHelperKt", "com.ss.android.ugc.aweme.commercialize.anchor.ui.PublishExtentionHelperKt", "mobStarAtlas", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static final boolean LIZJ(ExtensionMisc extensionMisc) {
        CommerceModel commerceModel;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        Anchor anchor = commerceModel.getAnchor();
        if (anchor != null && anchor.getType() == AnchorBusinessType.AR_ANCHOR.getTYPE()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(ExtensionMisc extensionMisc) {
        CommerceModel commerceModel;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        Anchor anchor = commerceModel.getAnchor();
        if (anchor != null && anchor.getType() == AnchorBusinessType.ORDER_SHOW_ANCHOR.getTYPE()) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(ExtensionMisc extensionMisc) {
        CommerceModel commerceModel;
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer == null || (commerceModel = publishExtensionDataContainer.getCommerceModel()) == null) {
            commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
        }
        Anchor anchor = commerceModel.getAnchor();
        if (anchor != null && anchor.getSource() == 10) {
            return true;
        }
        return false;
    }

    public static final void LIZ(ExtensionMisc extensionMisc) {
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        C16YZ publishExtensionDataContainer = extensionMisc.getPublishExtensionDataContainer();
        if (publishExtensionDataContainer != null) {
            CommerceModel commerceModel = publishExtensionDataContainer.getCommerceModel();
            if (commerceModel == null) {
                commerceModel = new CommerceModel(null, null, null, null, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, false, null, null, null, new ArrayList(), false, false, null, null, null, null);
            }
            Anchor anchor = commerceModel.getAnchor();
            if (anchor == null) {
                anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
            }
            commerceModel.setAnchor(anchor);
            Anchor anchor2 = commerceModel.getAnchor();
            if (anchor2 != null) {
                anchor2.setType(AnchorBusinessType.NO_TYPE.getTYPE());
                anchor2.setContent("");
                anchor2.setTitle("");
                anchor2.setTag("");
                if (PublishModifyAnchorSettings.INSTANCE.enable()) {
                    anchor2.setCanModifyAnchor(null);
                }
                anchor2.setSilentAdd(null);
                anchor2.setFrom(null);
            }
            commerceModel.setSeedId("");
            commerceModel.setSeedName("");
            commerceModel.setAddAnchor(false);
            commerceModel.setHasUserOperateAnchor(false);
            commerceModel.setAnchorType("");
            publishExtensionDataContainer.setCommerceModel(commerceModel);
            publishExtensionDataContainer.Eq();
        }
    }
}
