package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.view.ActiveStatusViewHolderHolder;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1066940dlJ extends FrameLayout {
    public final IMContact a;
    public Map<Integer, View> b;
    public InterfaceC1082820eAv c;
    public final View d;
    public DmtTextView e;

    public abstract void LIZ(View view);

    public final IMContact getContact() {
        return this.a;
    }

    public final DmtTextView getTargetShareButtonView() {
        return this.e;
    }

    public final void setTargetShareButtonView(DmtTextView dmtTextView) {
        Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
        this.e = dmtTextView;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.h.BaseShareIMItemView", "com_ss_android_ugc_aweme_im_sdk_share_helper_BaseShareIMItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1066940dlJ(Context context, IMContact contact) {
        InterfaceC1082820eAv interfaceC1082820eAv;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        ActiveStatusViewHolderHolder activeStatusViewHolderHolderLJ = null;
        this.a = contact;
        this.b = new LinkedHashMap();
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d16a9, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        IMProxy.get().getGroupService().LJJJJIZL((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon), contact);
        ImFrescoHelper.LIZ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon), contact.getDisplayAvatar(), "BaseShareIMItemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kgx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k47);
        StringBuilder sb = new StringBuilder();
        this.e.setVisibility(0);
        sb.append(contact.getDisplayName());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.desc)).setText(sb.toString());
        DmtTextView dmtTextView = this.e;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView, new C05CB(0.75f, 150L));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2907));
        if (this.c == null) {
            IImUserActiveService userActiveStatusService = IMInternalService.createIIMInternalServicebyMonsterPlugin(false).getUserActiveStatusService();
            if (userActiveStatusService != null) {
                if (this.b == null) {
                    this.b = new LinkedHashMap();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) ((LinkedHashMap) this.b).get(Integer.valueOf(R.id._4l4_res_0x7f0ac68f));
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4l4_res_0x7f0ac68f);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        this.b.put(Integer.valueOf(R.id._4l4_res_0x7f0ac68f), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                }
                activeStatusViewHolderHolderLJ = userActiveStatusService.LJ((ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, UserActiveFetchScene.LONG_PRESS_PULL_IMITEM, getContext());
            }
            this.c = activeStatusViewHolderHolderLJ;
        }
        if (contact instanceof IMUser) {
            InterfaceC1082820eAv interfaceC1082820eAv2 = this.c;
            if (interfaceC1082820eAv2 != null) {
                interfaceC1082820eAv2.LIZIZ(contact.getSecUid(), 0, null);
                return;
            }
            return;
        }
        if (!(contact instanceof IMConversation) || (interfaceC1082820eAv = this.c) == null) {
            return;
        }
        interfaceC1082820eAv.LIZIZ(((IMConversation) contact).getConversationId(), 1, null);
    }
}
