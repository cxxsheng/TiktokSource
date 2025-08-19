package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.ability.RtsBridge;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0O3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617400O3j extends FrameLayout {
    public AnnieXLynxView a;
    public RtsBridge b;

    public final RtsBridge getBridgeHandler() {
        return this.b;
    }

    public final AnnieXLynxView getLynxView() {
        return this.a;
    }

    public final void setBridgeHandler(RtsBridge rtsBridge) {
        Intrinsics.checkNotNullParameter(rtsBridge, "<set-?>");
        this.b = rtsBridge;
    }

    public final void setLynxView(AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "<set-?>");
        this.a = annieXLynxView;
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
                CatcherTrace.reportThrowable(e, "c.b.sal1.ui.RtsCardView", "com_bytedance_salamander_ui_RtsCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C617400O3j(Context context, String url, Map<String, ? extends Object> state) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(state, "state");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("key1", "value1");
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", linkedHashMap, new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        Uri uri = Uri.parse(url);
        TemplateData templateDataFromMap = TemplateData.fromMap(state);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, true, templateDataFromMap, null, "annieXCard");
        this.a = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild);
        this.a.load(annieXLynxModelBuild, null, null);
        this.a.addLynxViewClient(new LynxViewClient() { // from class: X.0O3k
            @Override // com.lynx.tasm.LynxViewClient
            public final void onDataUpdated() {
                super.onDataUpdated();
            }
        });
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.b = new RtsBridge(context, StringsKt__StringsJVMKt.replace$default(string, Constants.ACCEPT_TIME_SEPARATOR_SERVER, "", false, 4, (Object) null));
        this.b.LIZJ(this.a);
        addView(this.a, new FrameLayout.LayoutParams(-1, -1));
    }
}
