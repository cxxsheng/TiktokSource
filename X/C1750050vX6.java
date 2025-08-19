package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.enterprise.messagecard.model.EnterpriseMessageCardType;
import com.ss.android.ugc.aweme.im.service.model.IMAdLog;
import defpackage.v2;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vX6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750050vX6 extends AbstractC1707290uQ8 {
    public long b;
    public long c;
    public boolean d;
    public FrameLayout e;
    public BulletContainerView f;

    @Override // X.AbstractC1707290uQ8
    public final void D1() throws Throwable {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0fab, this, true);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.csy);
        this.d = true;
        this.b = System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1750050vX6(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void H1(boolean z) {
        String cardName;
        if (this.d) {
            this.c = System.currentTimeMillis();
            EnterpriseMessageCardType messageCardType = getMessageCardType();
            if (messageCardType != null) {
                cardName = messageCardType.getCardName();
            } else {
                cardName = null;
            }
            C951910alm.LIZ(Integer.valueOf(z ? 1 : 0), Long.valueOf(this.c - this.b), "lynx", cardName);
            this.d = false;
        }
    }

    @Override // X.AbstractC1707290uQ8, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent62", "com_ss_android_ugc_aweme_enterprise_messagecard_view_lynx_fixedheight_EnterpriseFixedHeightViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1707290uQ8
    public final void E1(final Message message, int i, AbstractC575740MbJ abstractC575740MbJ, Bundle bundle, InterfaceC1028630clW enterpriseMessageCardAction) throws JSONException {
        String cardUrl;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        IMAdLog iMAdLog;
        Reference reference;
        View view;
        ViewGroup viewGroup;
        ViewGroup.LayoutParams layoutParams;
        C579550MhS c579550MhS;
        int i2;
        Intrinsics.checkNotNullParameter(enterpriseMessageCardAction, "enterpriseMessageCardAction");
        if (message != null && abstractC575740MbJ != null) {
            FrameLayout frameLayout = this.e;
            String string2 = null;
            boolean z = false;
            if (frameLayout != null && (layoutParams = frameLayout.getLayoutParams()) != null) {
                if (abstractC575740MbJ instanceof C579550MhS) {
                    c579550MhS = (C579550MhS) abstractC575740MbJ;
                } else {
                    c579550MhS = null;
                }
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (c579550MhS != null) {
                    i2 = c579550MhS.LIZ;
                } else {
                    i2 = 0;
                }
                layoutParams.height = (int) UIUtils.dip2Px(applicationContext, i2);
            }
            String uuid = message.getUuid();
            if (uuid != null && (reference = (Reference) ((LinkedHashMap) C2032707r0.LIZ).get(uuid)) != null && (view = (View) reference.get()) != null) {
                ViewParent parent = view.getParent();
                if ((parent instanceof FrameLayout) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                FrameLayout frameLayout2 = this.e;
                if (frameLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                }
                FrameLayout frameLayout3 = this.e;
                if (frameLayout3 != null) {
                    frameLayout3.addView(view);
                    return;
                }
                return;
            }
            try {
                cardUrl = C01Z8.LIZIZ.LIZ.getAwemeFeElite().getImLynxTemplateCardUrl();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent88", "gcarur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                cardUrl = null;
            }
            if (cardUrl == null || cardUrl.length() == 0) {
                cardUrl = "aweme://lynxview/?hide_nav_bar=1&channel=mp_lynx_im_template_page&bundle=template.js&dynamic=2";
            }
            if (bundle != null && bundle.getBoolean("is_single_session_info")) {
                z = true;
            }
            if (z) {
                Serializable serializable = bundle.getSerializable("im_ad_log");
                if (serializable instanceof IMAdLog) {
                    iMAdLog = (IMAdLog) serializable;
                } else {
                    iMAdLog = null;
                }
                Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
                if (iMAdLog != null) {
                    cardUrl = Uri.parse(cardUrl).buildUpon().appendQueryParameter("cid", iMAdLog.getCreativeId()).appendQueryParameter("log_extra", iMAdLog.getLogExtra()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(cardUrl, "toString(...)");
                }
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.f = new BulletContainerView(context, null, 0);
            BulletContainerView bulletContainerView = this.f;
            if (bulletContainerView != null) {
                Uri uriOldToNew = BulletUriBuilder.oldToNew(cardUrl);
                try {
                    JSONObject jSONObject = new JSONObject(message.getContent());
                    Map<String, String> ext = message.getExt();
                    Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
                    JSONObject jSONObject2 = new JSONObject(MapsKt__MapsKt.toMap(ext));
                    jSONObject2.put(Scene.SCENE_SERVICE, "im");
                    if (bundle != null) {
                        string = bundle.getString("follow_status");
                    } else {
                        string = null;
                    }
                    jSONObject2.put("relation_tag", string);
                    jSONObject.put("ext", jSONObject2);
                    jSONObject.put("server_message_id", String.valueOf(message.getMsgId()));
                    String conversationId = message.getConversationId();
                    conversationId.toString();
                    jSONObject.put("conversation_id", conversationId);
                    jSONObject.put("conversation_short_id", String.valueOf(message.getConversationShortId()));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("from_uid", String.valueOf(message.getSender()));
                    jSONObject3.put("to_uid", String.valueOf(C1754620veT.LJ(message.getConversationId())));
                    jSONObject3.put("component_type", message.getExt().get("saiyan_component_type"));
                    jSONObject3.put("component_id", message.getExt().get("saiyan_component_id"));
                    jSONObject3.put("im_message_id", String.valueOf(message.getMsgId()));
                    String conversationId2 = message.getConversationId();
                    conversationId2.toString();
                    jSONObject3.put("conversation_id", conversationId2);
                    jSONObject3.put("conversation_short_id", String.valueOf(message.getConversationShortId()));
                    if (bundle != null) {
                        string2 = bundle.getString("conversation_type");
                    }
                    jSONObject3.put("conversation_type", string2);
                    jSONObject.put("log_extra", jSONObject3);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.en.mes2.v.ly.fix1.ent62", "gd", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("initial_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                bulletContainerView.loadUri(uriOldToNew, bundle2, new IBulletLifeCycle.Base() { // from class: X.0vX7
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e3) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e3, "e");
                        super.onLoadFail(uri, e3);
                        this.a.H1(false);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadUriSuccess(uri, iKitViewService);
                        this.a.H1(true);
                        FrameLayout frameLayout4 = this.a.e;
                        if (frameLayout4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
                        }
                        C1750050vX6 c1750050vX6 = this.a;
                        FrameLayout frameLayout5 = c1750050vX6.e;
                        if (frameLayout5 != null) {
                            frameLayout5.addView(c1750050vX6.f);
                        }
                        String uuid2 = message.getUuid();
                        BulletContainerView bulletContainerView2 = this.a.f;
                        if (!(bulletContainerView2 instanceof View)) {
                            bulletContainerView2 = null;
                        }
                        if (uuid2 != null && uuid2.length() != 0 && bulletContainerView2 != null) {
                            C2032707r0.LIZ.put(uuid2, new WeakReference<>(bulletContainerView2));
                        }
                    }
                });
            }
        }
    }
}
