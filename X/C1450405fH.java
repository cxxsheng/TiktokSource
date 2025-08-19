package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideCoverText;
import com.ss.android.ugc.aweme.feed.model.longvideo.TheaterGuide;
import com.ss.android.ugc.aweme.ml.video.utils.LVTGuideUtils$showAutoAddLvtEntranceDialog$2;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.05fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1450405fH {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r2v2, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, java.lang.Object] */
    public static void LIZ(FragmentActivity activity, TheaterGuide theaterGuide) {
        UrlModel guideCover;
        GuideCoverText guideCoverText;
        String subTitle;
        GuideCoverText guideCoverText2;
        String title;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = "收藏成功";
        String str2 = "可在“我-放映厅-我的片单”查看收藏内容";
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return;
        }
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(objectRef, 3188);
        CharSequence text = duxInfoPanelSingleBtnActionView.getResources().getText(R.string.__res_0x7f117544);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        duxInfoPanelSingleBtnActionView.setBtnText(text);
        duxInfoPanelSingleBtnActionView.setBtnOnClickListener(aCListenerS40S0100000_2);
        if (theaterGuide != null) {
            HashMap<String, GuideCoverText> guideCoverTextMap = theaterGuide.getGuideCoverTextMap();
            if (guideCoverTextMap != null && (guideCoverText2 = guideCoverTextMap.get("collection")) != null && (title = guideCoverText2.getTitle()) != null) {
                str = title;
            }
            HashMap<String, GuideCoverText> guideCoverTextMap2 = theaterGuide.getGuideCoverTextMap();
            if (guideCoverTextMap2 != null && (guideCoverText = guideCoverTextMap2.get("collection")) != null && (subTitle = guideCoverText.getSubTitle()) != null) {
                str2 = subTitle;
            }
        }
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
        duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
        ImageView topBannerView = duxInfoPanelView.getTopBannerView();
        topBannerView.getLayoutParams().width = -1;
        ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
        Context context = topBannerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layoutParams.height = DuxUnitExtensionKt.LIZJ(context) / 2;
        if (theaterGuide != null) {
            guideCover = theaterGuide.getGuideCover();
        } else {
            guideCover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(guideCover));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.intoImageView(topBannerView);
        lightenImageRequestBuilderLoad.callerId("LVTGuideUtils");
        lightenImageRequestBuilderLoad.display();
        duxInfoPanelView.setTitle(str);
        duxInfoPanelView.setDesc(str2);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.content(duxInfoPanelView);
        builder.allowHeaderFloating(true);
        builder.header(basicPanelDefaultHeader);
        builder.LJIIIZ = true;
        ?? Build = builder.build();
        objectRef.element = Build;
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((Object) Build, 3187));
        Build.show(activity.getSupportFragmentManager(), "");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(activity), null, null, new LVTGuideUtils$showAutoAddLvtEntranceDialog$2(objectRef, null), 3, null);
    }
}
