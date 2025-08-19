package X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchGoodsNotBuySettings;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013190cMc extends LinearLayout {
    public C06UH a;
    public final C2139008Jl b;

    public final View getIndicatorBar() {
        C06UH c06uh = this.a;
        if (c06uh != null) {
            return c06uh.getIndicatorBar();
        }
        return null;
    }

    private final Map<String, Object> getLynxExtraData() {
        String strLIZ;
        C781690Uei c781690Uei = (C781690Uei) PhotoSearchGoodsNotBuySettings.LIZIZ.getValue();
        if (c781690Uei == null || (strLIZ = c781690Uei.LIZ()) == null) {
            return null;
        }
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushMessage.KEY_EXTRA, strLIZ));
    }

    public final void setSearchBackListener(C06UG c06ug) {
        C06UH c06uh = this.a;
        if (c06uh != null) {
            c06uh.setSearchBackListener(c06ug);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1013190cMc(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setBackground(getResources().getDrawable(R.drawable.__res_0x7f085685));
        C2139008Jl c2139008Jl = new C2139008Jl(context);
        this.b = c2139008Jl;
        addView(c2139008Jl, new LinearLayout.LayoutParams(-1, -2));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.pho43", "com_ss_android_ugc_aweme_search_vision_result_panel_widget_PhotoSearchGoodsNotBuyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PhotoEnterModel photoEnterModel, boolean z) {
        String strOptString;
        String strLIZIZ;
        if (photoEnterModel == null) {
            setVisibility(8);
            return;
        }
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C06UH c06uh = new C06UH(context);
            this.a = c06uh;
            addView(c06uh, 0, new LinearLayout.LayoutParams(-1, -2));
            C06UH c06uh2 = this.a;
            if (c06uh2 != null) {
                c06uh2.LIZ(photoEnterModel);
            }
        }
        String clientParams = photoEnterModel.getClientParams();
        if (clientParams != null) {
            try {
                strOptString = new JSONObject(clientParams).optString("product_detail_auto_show_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.pa.w.pho43", "bi", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            strOptString = null;
        }
        C2139008Jl c2139008Jl = this.b;
        if (c2139008Jl != null) {
            C781690Uei c781690Uei = (C781690Uei) PhotoSearchGoodsNotBuySettings.LIZIZ.getValue();
            if (c781690Uei == null || (strLIZIZ = c781690Uei.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            Map<String, Object> lynxExtraData = getLynxExtraData();
            BulletContainerView bulletContainerView = c2139008Jl.a;
            if (bulletContainerView != null) {
                Uri uri = Uri.parse(strLIZIZ);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
                if (strOptString == null) {
                    strOptString = "";
                }
                LynxInitDataWrapper lynxInitDataWrapperFromString = companion.fromString(strOptString);
                if (lynxExtraData != null) {
                    for (Map.Entry<String, Object> entry : lynxExtraData.entrySet()) {
                        lynxInitDataWrapperFromString.put(entry.getKey(), entry.getValue());
                    }
                }
                contextProviderFactory.registerHolder(LynxInitDataWrapper.class, lynxInitDataWrapperFromString);
                bulletContainerView.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.0XUA
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri2, Throwable e2) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(e2, "e");
                        super.onLoadFail(uri2, e2);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        super.onLoadUriSuccess(uri2, iKitViewService);
                    }
                });
            }
        }
    }
}
