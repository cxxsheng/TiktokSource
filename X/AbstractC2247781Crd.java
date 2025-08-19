package X;

import Y.ACListenerS17S0200000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.DynamicAreaUI;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.setting.LiveVipFeatureIterationSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Crd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2247781Crd extends AbstractC1722650uou {
    public final Conversation LIZ;
    public final SessionInfo LIZIZ;
    public View LIZJ;
    public RemoteImageView LIZLLL;
    public DmtTextView LJ;
    public RemoteImageView LJFF;
    public boolean LJI;
    public int LJII;
    public DynamicAreaInfoResponse LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public ViewTreeObserverOnGlobalLayoutListenerC2247851Crk LJIIJ;

    public int LJFF() {
        return R.color.transparent;
    }

    public void LJI(DynamicAreaInfoResponse dynamicAreaInfoResponse) {
    }

    public abstract void LJII();

    public void LJIILIIL(DynamicAreaInfoResponse dynamicInfo) {
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
    }

    public void LJIIIZ() {
        LJIIJ();
    }

    @Override // X.AbstractC1722650uou
    public final void LIZJ() {
        View view;
        ViewTreeObserver viewTreeObserver;
        if (LiveVipFeatureIterationSetting.LIZ() && (view = this.LIZJ) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJIIJ);
        }
    }

    @Override // X.AbstractC1722650uou
    public void LIZLLL() {
        if (!this.LJI) {
            LJIIIZ();
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(0);
            }
            this.LJI = true;
        }
    }

    public void LJIIIIZZ() {
        String uid;
        if (this.LJII == -1) {
            return;
        }
        if (this.LIZ.isSingleChat()) {
            String str = C1848800y6N.LIZ;
            int i = this.LJII;
            IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
            if (singleChatFromUser != null) {
                uid = singleChatFromUser.getUid();
            } else {
                uid = null;
            }
            C1848800y6N.LJJLL("private_top_function_area_click", i, "", uid, this.LIZ, this.LJIIIIZZ, this.LIZIZ);
            return;
        }
        if (!this.LIZ.isGroupChat()) {
            return;
        }
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJJLL("group_top_function_area_click", this.LJII, ConversationExtKt.LJJJLZIJ(this.LIZ), "", this.LIZ, this.LJIIIIZZ, this.LIZIZ);
    }

    public final void LJIIJ() {
        String uid;
        if (this.LJII == -1) {
            return;
        }
        if (this.LIZ.isSingleChat()) {
            String str = C1848800y6N.LIZ;
            int i = this.LJII;
            IMUser singleChatFromUser = this.LIZIZ.getSingleChatFromUser();
            if (singleChatFromUser != null) {
                uid = singleChatFromUser.getUid();
            } else {
                uid = null;
            }
            C1848800y6N.LJJLL("private_top_function_area_show", i, "", uid, this.LIZ, this.LJIIIIZZ, this.LIZIZ);
            return;
        }
        if (!this.LIZ.isGroupChat()) {
            return;
        }
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJJLL("group_top_function_area_show", this.LJII, ConversationExtKt.LJJJLZIJ(this.LIZ), "", this.LIZ, this.LJIIIIZZ, this.LIZIZ);
    }

    public View LJ(DynamicAreaUI titleBar) {
        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
        return titleBar.addCustomView(LIZIZ());
    }

    public void LJIIJJI(DynamicAreaInfoResponse dynamicInfo) {
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        C1726060uuP.LIZIZ(dynamicInfo.getSchema(), "fans_group_dynamic_area");
    }

    public void LJIIL(DynamicAreaInfoResponse dynamicInfo) {
        DmtTextView dmtTextView;
        Intrinsics.checkNotNullParameter(dynamicInfo, "dynamicInfo");
        if (!TextUtils.isEmpty(dynamicInfo.LJJZZI()) && (dmtTextView = this.LJ) != null) {
            dmtTextView.setText(dynamicInfo.LJJZZI());
        }
    }

    public AbstractC2247781Crd(Conversation conversation, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = conversation;
        this.LIZIZ = sessionInfo;
        this.LJII = -1;
        this.LJIIIZ = new HashMap<>();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Crk] */
    @Override // X.AbstractC1722650uou
    public void LIZ(DynamicAreaUI dynamicAreaUI, DynamicAreaInfoResponse dynamicAreaInfoResponse) {
        UrlModel urlModelLJJLL;
        UrlModel urlModelLJJLJLI;
        ViewTreeObserver viewTreeObserver;
        Context context;
        Context context2;
        if (dynamicAreaUI == null || dynamicAreaInfoResponse == null) {
            return;
        }
        this.LIZJ = LJ(dynamicAreaUI);
        this.LJII = dynamicAreaInfoResponse.getType();
        this.LJIIIIZZ = dynamicAreaInfoResponse;
        LJII();
        LJIIL(dynamicAreaInfoResponse);
        if (C1865790yXm.LJIILJJIL()) {
            urlModelLJJLL = dynamicAreaInfoResponse.LJJLIIJ();
        } else {
            urlModelLJJLL = dynamicAreaInfoResponse.LJJLL();
        }
        if (urlModelLJJLL != null) {
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.LJFF);
            frescoLoadParams.setUrlModel(urlModelLJJLL);
            View view = this.LIZJ;
            if (view != null && (context2 = view.getContext()) != null) {
                frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(context2, LJFF());
            }
            frescoLoadParams.setCallerId("cause_BaseDynamicAreaView");
            ImFrescoHelper.loadFresco(frescoLoadParams);
        } else {
            RemoteImageView remoteImageView = this.LJFF;
            if (remoteImageView != null) {
                remoteImageView.setVisibility(4);
            }
        }
        LJIILIIL(dynamicAreaInfoResponse);
        View view2 = this.LIZJ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS17S0200000_3(this, dynamicAreaInfoResponse, 71));
        }
        LJI(dynamicAreaInfoResponse);
        if (C1865790yXm.LJIILJJIL()) {
            urlModelLJJLJLI = dynamicAreaInfoResponse.LJJLIIIJLLLLLLLZ();
        } else {
            urlModelLJJLJLI = dynamicAreaInfoResponse.LJJLJLI();
        }
        if (urlModelLJJLJLI != null) {
            FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(this.LIZLLL);
            frescoLoadParams2.setUrlModel(urlModelLJJLJLI);
            View view3 = this.LIZJ;
            if (view3 != null && (context = view3.getContext()) != null) {
                frescoLoadParams2.LJJIIZ = ContextCompat.getDrawable(context, LJFF());
            }
            frescoLoadParams2.setCallerId("cause_BaseDynamicAreaView");
            ImFrescoHelper.loadFresco(frescoLoadParams2);
        }
        if (this.LJIIJ == null) {
            this.LJIIJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Crk
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    RemoteImageView remoteImageView2;
                    ViewGroup.LayoutParams layoutParams;
                    AbstractC2247781Crd abstractC2247781Crd = this.a;
                    View view4 = abstractC2247781Crd.LIZJ;
                    if (view4 != null && (remoteImageView2 = abstractC2247781Crd.LIZLLL) != null && (layoutParams = remoteImageView2.getLayoutParams()) != null && layoutParams.width != view4.getWidth()) {
                        layoutParams.width = view4.getWidth();
                        RemoteImageView remoteImageView3 = abstractC2247781Crd.LIZLLL;
                        if (remoteImageView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView3, layoutParams);
                        }
                    }
                }
            };
            View view4 = this.LIZJ;
            if (view4 != null && (viewTreeObserver = view4.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LJIIJ);
            }
        }
    }
}
