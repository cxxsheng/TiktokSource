package X;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.abtest.SettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cf3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C323260Cf3 extends FrameLayout {
    public TextView a;
    public C327960Cmd b;
    public C327540Clx c;
    public InterfaceC323240Cf1 d;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d0cb7;
    }

    public final InterfaceC323240Cf1 getLogAction() {
        return this.d;
    }

    public final C327960Cmd getSearchInfo() {
        return this.b;
    }

    public final C327540Clx getSearchParams() {
        return this.c;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        LayoutInflater.from(getContext()).inflate(getLayoutId(), this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.arc);
    }

    public final void setLogAction(InterfaceC323240Cf1 interfaceC323240Cf1) {
        this.d = interfaceC323240Cf1;
    }

    public final void setSearchInfo(C327960Cmd c327960Cmd) {
        this.b = c327960Cmd;
    }

    public final void setSearchParams(C327540Clx c327540Clx) {
        this.c = c327540Clx;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.w.AnchorV3SearchEditView", "com_bytedance_android_shopping_anchorv3_widget_AnchorV3SearchEditView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(View v) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(v, "v");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("a1.b8094.c9263.d4884", Boolean.FALSE);
        btmItemBuilder.withView(v);
        String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        InterfaceC323240Cf1 interfaceC323240Cf1 = this.d;
        if (interfaceC323240Cf1 != null) {
            interfaceC323240Cf1.LIZ(strCreateBtmId);
        }
        C327990Cmg c327990Cmg = C327990Cmg.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C327960Cmd c327960Cmd = this.b;
        C327540Clx c327540Clx = this.c;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        String string = PluginResourcesKt.pluginResources(context2).getString(R.string.__res_0x7f118241);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String ec_search_page_url = SettingKeys.getEC_SEARCH_PAGE_URL();
        c327990Cmg.getClass();
        C327990Cmg.LIZIZ(context, c327960Cmd, c327540Clx, string, ec_search_page_url, false, "a1.b8094.c9263.d4884", v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323260Cf3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323260Cf3(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
