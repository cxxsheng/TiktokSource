package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.adapter.api.player.IECPlayerViewService;
import com.bytedance.android.ec.core.frontier.ContentWrapper;
import com.bytedance.android.ec.core.frontier.FormatType;
import com.bytedance.android.ec.core.frontier.SceneInfo;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.message.ECProtobufService;
import com.bytedance.android.ec.core.message.model.TakeoutLivecardMessage;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.takeout.store.model.LivePreviewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O6R, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6R extends FrameLayout implements View.OnClickListener {
    public final C1EGP a;
    public String b;
    public String c;
    public JSONObject d;
    public String e;
    public final C0O6V f;
    public IECLivePlayerClient g;
    public final int h;
    public int i;
    public boolean j;
    public boolean k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f1902m;
    public GenericDraweeView n;
    public View o;
    public ViewGroup p;
    public TextView q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public final C0O6S f1903t;
    public final C0O6W u;

    public final int getPlayerState() {
        return this.i;
    }

    public final float getPlayerMeasureHeight() {
        int measuredHeight;
        ViewGroup viewGroup = this.f1902m;
        if (viewGroup != null) {
            measuredHeight = viewGroup.getMeasuredHeight();
        } else {
            measuredHeight = 280;
        }
        return measuredHeight;
    }

    public final float getPlayerOriginHeight() {
        return C1539540q3Z.LJFF() * 0.8095238f;
    }

    public final float getPlayerShowHeight() {
        return C1539540q3Z.LJFF() * 0.30636364f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0OXE] */
    public final void LJ() {
        C0O6V c0o6v;
        if (this.b.length() != 0 && (c0o6v = this.f) != 0) {
            c0o6v.LJJJJLL(new SceneInfo("StoreLiveRoom", this.b), new C1DFN() { // from class: X.0OXE
                @Override // X.C1DFN
                public final void LIZ(ContentWrapper content, C1EGP c1egp) {
                    Object protobuf;
                    InterfaceC1899420zQ1 interfaceC1899420zQ1;
                    C0O6R c0o6r;
                    String contentType;
                    String content2;
                    Intrinsics.checkNotNullParameter(content, "content");
                    String contentFormat = content.getMessage().getContentFormat();
                    boolean zAreEqual = false;
                    Boolean boolValueOf = null;
                    if (!Intrinsics.areEqual(contentFormat, FormatType.JSON.getType()) && Intrinsics.areEqual(contentFormat, FormatType.PROTOBUF.getType()) && (contentType = content.getContentType()) != null && contentType.length() != 0 && (content2 = content.getMessage().getContent()) != null) {
                        protobuf = new ECProtobufService().getProtobuf(TakeoutLivecardMessage.class, content2);
                        if (!(protobuf instanceof TakeoutLivecardMessage)) {
                            protobuf = null;
                        }
                    } else {
                        protobuf = null;
                    }
                    if (c1egp != null && (interfaceC1899420zQ1 = (InterfaceC1899420zQ1) c1egp.getService(InterfaceC1899420zQ1.class)) != null && (c0o6r = (C0O6R) interfaceC1899420zQ1.LJIJ()) != null) {
                        IECLivePlayerClient iECLivePlayerClient = c0o6r.g;
                        if (iECLivePlayerClient != null) {
                            boolValueOf = Boolean.valueOf(iECLivePlayerClient.isPlaying());
                        }
                        zAreEqual = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                    }
                    if (protobuf != null && zAreEqual) {
                        Event event = new Event("ec.takeout_shop.live_card.message", System.currentTimeMillis(), null);
                        event.setBroadcast(true);
                        EventCenter.enqueueEvent(event);
                    } else {
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ActionMessageListener");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("content.get() return null, ");
                        sb.append(protobuf);
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                    }
                }
            });
        }
    }

    public final void LJI() {
        C0O6V c0o6v = this.f;
        if (c0o6v != null && c0o6v.isConnected()) {
            this.f.LJJJJZ(new SceneInfo("StoreLiveRoom", this.b));
        }
    }

    private final float getPluginBottom() {
        float fLIZIZ = (((C2296041EnH.LIZIZ(getContext()) * 763) / 1100) - C2296041EnH.LJ(getContext())) - 10;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        float f = fLIZIZ - (((28 * (r2.widthPixels / C2296041EnH.LIZJ(context).density)) * 2) / 750);
        float fLIZIZ2 = C2296041EnH.LIZIZ(getContext());
        float f2 = f - (fLIZIZ2 - (((680 * fLIZIZ2) / 840) - 100));
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return f2 * C2296041EnH.LIZJ(context2).density;
    }

    public final void LIZJ() {
        IAdapterService iAdapterService;
        IECPlayerViewService playerViewService;
        ViewGroup viewGroup;
        if (this.b.length() != 0 && this.c.length() != 0 && this.k && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (playerViewService = iAdapterService.getPlayerViewService()) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IECPlayerView playView$default = IECPlayerViewService.DefaultImpls.getPlayView$default(playerViewService, context, null, 0, this.b, "ec_feed_takeout", true, true, null, 1L, 128, null);
            if (playView$default != null) {
                playView$default.setScaleType(2);
                playView$default.getView().setVisibility(0);
                this.g = playView$default.getPlayerClient();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                ViewGroup viewGroup2 = this.f1902m;
                if (viewGroup2 != null && viewGroup2.getChildCount() > 0 && (viewGroup = this.f1902m) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, 0);
                }
                ViewGroup viewGroup3 = this.f1902m;
                if (viewGroup3 != null) {
                    viewGroup3.addView(playView$default.getView(), layoutParams);
                }
            }
        }
    }

    public final void LIZLLL() {
        IECLivePlayerClient iECLivePlayerClient = this.g;
        if (iECLivePlayerClient != null) {
            Intrinsics.checkNotNull(iECLivePlayerClient, "null cannot be cast to non-null type com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient");
            LifecycleOwner lifecycleOwner = iECLivePlayerClient.getLifecycleOwner();
            IECLivePlayerClient iECLivePlayerClient2 = this.g;
            if (iECLivePlayerClient2 != null) {
                IECRoomEventHub eventHub = iECLivePlayerClient2.getEventHub();
                eventHub.getPlaying().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 405)));
                eventHub.getPlayPrepared().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 406)));
                eventHub.getFirstFrame().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 407)));
                eventHub.getStopped().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 408)));
                eventHub.getReleased().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 409)));
                eventHub.getPlayComplete().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 410)));
                eventHub.getLiveEnd().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 411)));
                eventHub.getPlayerMediaError().observe(lifecycleOwner, new C506140JmL(new ALambdaS898S0100000_14(this, 412)));
            }
            ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
            builder.streamData(this.c);
            builder.resolution("ld");
            builder.streamType(ECLiveMode.MEDIA);
            builder.mute(this.j);
            builder.preview(true);
            ECLiveRequest eCLiveRequestBuild = builder.build();
            IECLivePlayerClient iECLivePlayerClient3 = this.g;
            if (iECLivePlayerClient3 != null && iECLivePlayerClient3.isPlaying()) {
                IECLivePlayerClient iECLivePlayerClient4 = this.g;
                if (iECLivePlayerClient4 != null) {
                    iECLivePlayerClient4.resumePlay();
                    return;
                }
                return;
            }
            IECLivePlayerClient iECLivePlayerClient5 = this.g;
            if (iECLivePlayerClient5 == null) {
                return;
            }
            IECLivePlayerClient.DefaultImpls.stream$default(iECLivePlayerClient5, eCLiveRequestBuild, null, 2, null);
        }
    }

    public final void LJFF() throws Throwable {
        List<String> stringList;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        FrameLayout.LayoutParams layoutParams3;
        JSONArray jSONArrayOptJSONArray;
        if (!this.k) {
            if (this.b.length() > 0 && this.c.length() > 0 && !this.k) {
                this.k = true;
                JSONObject jSONObject = this.d;
                ViewGroup.LayoutParams layoutParams4 = null;
                if (jSONObject == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveInfo");
                    jSONObject = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0edf, this, true);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.f1902m = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.g_q_res_0x7f0a3337);
                View view = this.l;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g_r_res_0x7f0a3338);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.n = (GenericDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view2 = this.l;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view2 = null;
                }
                this.p = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.g_l_res_0x7f0a3332);
                View view3 = this.l;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view3 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.g_m_res_0x7f0a3333);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View view4 = this.l;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view4 = null;
                }
                this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.g_s_res_0x7f0a3339);
                View view5 = this.l;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view5 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.g_k_res_0x7f0a3331);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View view6 = this.l;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveContainer");
                    view6 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.g_o_res_0x7f0a3335);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                this.s = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                GenericDraweeView genericDraweeView = this.n;
                if (genericDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    genericDraweeView = null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cover");
                if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("url_list")) != null) {
                    stringList = IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray);
                } else {
                    stringList = null;
                }
                ImageHelper.LIZJ(genericDraweeView, stringList, null, null, null, null, null);
                GenericDraweeView genericDraweeView2 = this.n;
                if (genericDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveCover");
                    genericDraweeView2 = null;
                }
                genericDraweeView2.setVisibility(0);
                int[] iArr = {0, this.h, 0};
                View view7 = this.r;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerAreaMask");
                    view7 = null;
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColors(iArr);
                Intrinsics.checkNotNullParameter(view7, "<this>");
                view7.setBackground(gradientDrawable);
                View view8 = this.r;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerAreaMask");
                    view8 = null;
                }
                ViewGroup.LayoutParams layoutParams5 = view8.getLayoutParams();
                if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams3.topMargin = C1539540q3Z.LIZ(91.0f);
                }
                View view9 = this.r;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerAreaMask");
                    view9 = null;
                }
                view9.requestLayout();
                int[] iArr2 = {0, this.h, 0};
                View view10 = this.s;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveInfoMask");
                    view10 = null;
                }
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColors(iArr2);
                Intrinsics.checkNotNullParameter(view10, "<this>");
                view10.setBackground(gradientDrawable2);
                View view11 = this.s;
                if (view11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveInfoMask");
                    view11 = null;
                }
                ViewGroup.LayoutParams layoutParams6 = view11.getLayoutParams();
                if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams6) != null) {
                    layoutParams2.topMargin = ((int) getPlayerShowHeight()) + C1539540q3Z.LIZ(30.0f);
                }
                View view12 = this.s;
                if (view12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("liveInfoMask");
                    view12 = null;
                }
                view12.requestLayout();
                View view13 = this.o;
                if (view13 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view13, this);
                }
                ViewGroup viewGroup = this.f1902m;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
                }
                String strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
                FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams7.bottomMargin = (int) getPluginBottom();
                layoutParams7.leftMargin = C1539540q3Z.LIZ(12.0f);
                layoutParams7.gravity = 80;
                if (strOptString != null) {
                    TextView textView = this.q;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                        textView = null;
                    }
                    textView.setText(strOptString);
                }
                ViewGroup viewGroup2 = this.p;
                if (viewGroup2 != null) {
                    layoutParams4 = viewGroup2.getLayoutParams();
                }
                if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                    layoutParams.bottomMargin = (int) getPluginBottom();
                    layoutParams.leftMargin = C1539540q3Z.LIZ(12.0f);
                    layoutParams.gravity = 80;
                }
                ViewGroup viewGroup3 = this.p;
                if (viewGroup3 != null) {
                    viewGroup3.requestLayout();
                }
                LIZJ();
                LIZLLL();
                return;
            }
            return;
        }
        LIZJ();
        LIZLLL();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0O6R.class.getName());
            LIZ(this, view);
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.tak.sto.v.liv221", "com_bytedance_android_takeout_store_view_LivePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String method) throws JSONException {
        Intrinsics.checkNotNullParameter(method, "method");
        Bundle bundle = new Bundle();
        bundle.putString("enter_method", "live_cell");
        bundle.putString("enter_from_merge", "store_page");
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("enter_preview_smooth", true);
        bundle2.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        User user = new User();
        user.roomId = C337620D5h.LJIJJLI(0L, this.b);
        user.roomData = this.c;
        C923160a1P c923160a1P = new C923160a1P(context, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = "store_page";
        abstractC922680a0d.LJII = bundle2;
        String str = this.e;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sourceBtmToken");
            str = null;
        }
        c923160a1P.LIZIZ.LJIIZILJ = str;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C620150ODy.LIZ.LIZJ(c923160a1P);
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("method", method));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.tak.sto.v.liv221", "enro", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        PageFinder pageFinderVia = PageFinder.via((View) this);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        eCEventService.logV3("store_enter_live_room", jSONObject, "a1.b1726.c113008.d69329", pageFinderVia);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0O6S, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C0O6R(C1EGP blenderContext, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = blenderContext;
        this.b = "";
        this.c = "";
        this.f = (C0O6V) blenderContext.getService(C0O6V.class);
        this.h = 2130706432;
        this.i = LivePreviewModel.LivePreviewLoadState.UNKNOWN.getValue();
        this.j = true;
        ?? r1 = new JsEventSubscriber() { // from class: X.0O6S
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null) {
                    C0O6R c0o6r = this.a;
                    String string = params.getString("blender_instance_id");
                    int i = params.getInt("opacity");
                    if (Intrinsics.areEqual(c0o6r.a.LJ(), string)) {
                        if (i != 0) {
                            if (i == 1) {
                                View view = c0o6r.o;
                                if (view != null) {
                                    view.setVisibility(0);
                                }
                                ViewGroup viewGroup = c0o6r.p;
                                if (viewGroup != null) {
                                    viewGroup.setVisibility(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        View view2 = c0o6r.o;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        ViewGroup viewGroup2 = c0o6r.p;
                        if (viewGroup2 == null) {
                            return;
                        }
                        viewGroup2.setVisibility(8);
                    }
                }
            }
        };
        this.f1903t = r1;
        this.u = new C0O6W(this);
        EventCenter.registerJsEventSubscriber("ec.takeout_shop.setLivePendantOpacity", r1);
    }

    public static void LIZ(C0O6R c0o6r, View view) throws JSONException {
        String simpleName;
        c0o6r.getClass();
        if (view != null) {
            int id = view.getId();
            if (id == R.id.g_s_res_0x7f0a3339) {
                if (c0o6r.j) {
                    IECLivePlayerClient iECLivePlayerClient = c0o6r.g;
                    if (iECLivePlayerClient != null) {
                        iECLivePlayerClient.unmute();
                    }
                    c0o6r.j = false;
                    View view2 = c0o6r.o;
                    if (view2 != null) {
                        view2.setBackgroundResource(R.drawable.__res_0x7f081b25);
                    }
                } else {
                    IECLivePlayerClient iECLivePlayerClient2 = c0o6r.g;
                    if (iECLivePlayerClient2 != null) {
                        iECLivePlayerClient2.mute();
                    }
                    c0o6r.j = true;
                    View view3 = c0o6r.o;
                    if (view3 != null) {
                        view3.setBackgroundResource(R.drawable.__res_0x7f081b24);
                    }
                }
            } else if (id == R.id.g_q_res_0x7f0a3337) {
                c0o6r.LIZIZ("click");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0o6r.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.tak.sto.v.liv221", "com_bytedance_android_takeout_store_view_LivePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
