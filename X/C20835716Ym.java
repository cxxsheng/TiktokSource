package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.settings.AnchorPermitListInImageSceneSettings;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20835716Ym extends PublishGeneralAnchorSettingItem {
    public boolean r;

    public final void setImageScene(boolean z) {
        this.r = z;
    }

    public C20835716Ym(Context context) {
        super(context);
        setId(R.id.zw__res_0x7f0aa8c1);
        SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.shortvideo.ui.AnchorPublishSettingItem.<init>()");
    }

    public final void LJIIIIZZ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (getNewAnchorSelectorController() != null) {
            C05U3 newAnchorSelectorController = getNewAnchorSelectorController();
            if (newAnchorSelectorController != null) {
                newAnchorSelectorController.LJ.setText(title);
                return;
            }
            return;
        }
        setTitle(title);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.PublishGeneralAnchorSettingItem, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.AnchorPublishSettingItem", "com_ss_android_ugc_aweme_shortvideo_ui_AnchorPublishSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJI(ExtensionMisc extensionMisc) {
        List<AnchorPublishStruct> anchorList;
        setDrawableLeft(R.drawable.__res_0x7f083249);
        setTitle(R.string.__res_0x7f111fd6);
        setTagText("");
        setSingleLine(true);
        setDrawableRight(R.drawable.__res_0x7f08345e);
        this.j.setVisibility(0);
        LIZJ();
        C05U3 newAnchorSelectorController = getNewAnchorSelectorController();
        if (newAnchorSelectorController != null) {
            ViewExtensionsKt.makeGone(newAnchorSelectorController.LIZ);
        }
        ArrayList arrayList = new ArrayList();
        if (extensionMisc != null) {
            anchorList = AnchorListService.LJIIIIZZ().LJ(extensionMisc);
        } else {
            anchorList = C20846016b1.LIZIZ.getAnchorList();
        }
        if (this.r) {
            AnchorPermitListInImageSceneSettings.LIZ.getClass();
            List list = (List) AnchorPermitListInImageSceneSettings.LIZJ.getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : anchorList) {
                AnchorPublishStruct anchorPublishStruct = (AnchorPublishStruct) obj;
                if (anchorPublishStruct.getType() != AnchorBusinessType.VENUS.getTYPE() && list.contains(Integer.valueOf(anchorPublishStruct.getType()))) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.size() > 0 && !((AnchorPublishStruct) arrayList2.get(0)).LJIIJ()) {
                arrayList.addAll(arrayList2);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : anchorList) {
                if (((AnchorPublishStruct) obj2).getType() != AnchorBusinessType.VENUS.getTYPE()) {
                    arrayList3.add(obj2);
                }
            }
            if (arrayList3.size() > 0 && !((AnchorPublishStruct) arrayList3.get(0)).LJIIJ()) {
                arrayList.addAll(arrayList3);
            }
        }
        setSubtitle("");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(AVPublishContentType.Video) && arrayList.size() == 1) {
            if (ABManager.getInstance().getIntValue(true, "anchor_publish_extension_subtitle", 31744, 0) == 0) {
                setSubtitle(((AnchorPublishStruct) arrayList.get(0)).getTitle());
            }
        } else if (arrayList.size() == 2) {
            if (ABManager.getInstance().getIntValue(true, "anchor_publish_extension_subtitle", 31744, 0) == 2) {
                return;
            }
            setSubtitle(getContext().getResources().getString(R.string.__res_0x7f112162, ((AnchorPublishStruct) arrayList.get(0)).getTitle(), ((AnchorPublishStruct) arrayList.get(1)).getTitle()));
        } else {
            if (arrayList.size() >= 3) {
                if (ABManager.getInstance().getIntValue(true, "anchor_publish_extension_subtitle", 31744, 0) == 2) {
                    return;
                }
                setSubtitle(getContext().getResources().getString(R.string.__res_0x7f112163, ((AnchorPublishStruct) arrayList.get(0)).getTitle(), ((AnchorPublishStruct) arrayList.get(1)).getTitle()));
                return;
            }
            setSubtitle("");
        }
    }

    public final void LJII(UrlModel addIcon, String title, String tag) {
        float f;
        Intrinsics.checkNotNullParameter(addIcon, "addIcon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (getNewAnchorSelectorController() != null) {
            setTitle(R.string.__res_0x7f11214d);
            setSubtitle("");
            setTagText("");
            LIZLLL();
            C05U3 newAnchorSelectorController = getNewAnchorSelectorController();
            if (newAnchorSelectorController != null) {
                newAnchorSelectorController.LIZ(addIcon, tag, title, null);
            }
        } else {
            FrescoHelper.LJIIJJI(addIcon, getLeftDrawableView());
            setTitle(title);
            setSubtitle("");
            setTagText(tag);
            LIZLLL();
        }
        if (this.q) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        setAlpha(f);
    }
}
