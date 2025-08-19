package X;

import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2247741CrZ extends AbstractC2247781Crd {
    public LottieAnimationView LJIIJJI;

    @Override // X.AbstractC1722650uou
    public int LIZIZ() {
        return R.layout.__res_0x7f0d1aea;
    }

    @Override // X.AbstractC2247781Crd, X.AbstractC1722650uou
    public final void LIZLLL() {
        super.LIZLLL();
        LottieAnimationView lottieAnimationView = this.LJIIJJI;
        if (lottieAnimationView != null) {
            lottieAnimationView.playAnimation();
        }
    }

    @Override // X.AbstractC2247781Crd
    public void LJII() {
        View view = this.LIZJ;
        if (view != null) {
            this.LJIIJJI = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_z_res_0x7f0a5f46);
            this.LJ = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pbl);
        }
    }

    @Override // X.AbstractC2247781Crd
    public final void LJIIIZ() {
        String string;
        LJIIJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (this.LIZIZ.isSingleChat()) {
            linkedHashMap.put("enter_from_merge", "private_chat");
            String singleChatFromUserId = this.LIZIZ.getSingleChatFromUserId();
            if (singleChatFromUserId != null) {
                str = singleChatFromUserId;
            }
            linkedHashMap.put("anchor_id", str);
        } else if (this.LIZIZ.isGroupChat()) {
            linkedHashMap.put("enter_from_merge", "group_chat");
            ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
            if (coreInfo != null && (string = Long.valueOf(coreInfo.getOwner()).toString()) != null) {
                str = string;
            }
            linkedHashMap.put("anchor_id", str);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.LIZJ);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(!mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C1866710yZG.LJFF("livesdk_live_show", linkedHashMap);
    }

    @Override // X.AbstractC2247781Crd
    public final void LJIIJJI(DynamicAreaInfoResponse dynamicInfo) {
        String string;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        StringBuilder sb = new StringBuilder();
        sb.append(dynamicInfo.getSchema());
        sb.append("&enter_method=top_icon");
        String str = "";
        if (this.LIZIZ.isSingleChat()) {
            sb.append("&enter_from_merge=private_chat");
            String singleChatFromUserId = this.LIZIZ.getSingleChatFromUserId();
            if (singleChatFromUserId != null) {
                str = singleChatFromUserId;
            }
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("&user_id=");
                sb2.append(str);
                sb.append(StringBuilderCache.release(sb2));
            }
        } else if (this.LIZIZ.isGroupChat()) {
            sb.append("&enter_from_merge=group_chat");
            ConversationCoreInfo coreInfo = this.LIZ.getCoreInfo();
            if (coreInfo != null && (string = Long.valueOf(coreInfo.getOwner()).toString()) != null) {
                str = string;
            }
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("&user_id=");
                sb3.append(str);
                sb.append(StringBuilderCache.release(sb3));
            }
        }
        C1726060uuP.LIZIZ(sb.toString(), "fans_group_dynamic_area");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2247741CrZ(Conversation conversation, SessionInfo sessionInfo) {
        super(conversation, sessionInfo);
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }
}
