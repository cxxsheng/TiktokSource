package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.repository.dto.AttrItem;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormat;
import com.bytedance.android.shopping.anchorv3.view.BrandQualificationDialog;
import com.bytedance.android.shopping.widget.legacy.SquareImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ced, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323000Ced extends LinearLayout implements InterfaceC322930CeW {
    public final TextView a;
    public final TextView b;
    public final SquareImageView c;
    public final RoundedFrameLayout d;
    public final LinearLayout e;
    public final LinearLayout f;
    public final TextView g;
    public String h;
    public String i;
    public InterfaceC323020Cef j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f1460m;

    @Override // X.InterfaceC322930CeW
    public final String LIZ() {
        return this.f1460m;
    }

    public final String getCurrentContentDescription() {
        String str = this.i;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC322930CeW
    public final View LIZIZ() {
        SquareImageView squareImageView = this.c;
        if (squareImageView == null || !this.k) {
            return null;
        }
        return squareImageView;
    }

    @Override // X.InterfaceC322930CeW
    public final TextView LIZJ() {
        TextView textView = this.g;
        if (textView == null || !this.l) {
            return null;
        }
        return textView;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3ProductFormatItemView", "com_bytedance_android_shopping_anchorv3_view_AnchorV3ProductFormatItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323000Ced(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = "";
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0c58, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aq3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = (SquareImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an0);
        this.d = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apx);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aov);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.apa);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.an2);
        setContentDescription(null);
    }

    public final void LIZLLL(AttrItem attrItem, final ProductFormat format, String str, InterfaceC323020Cef interfaceC323020Cef) {
        boolean z;
        Boolean boolValueOf;
        String uri;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(format, "format");
        this.h = str;
        this.j = interfaceC323020Cef;
        this.f1460m = format.getType();
        Integer maxLines = format.getMaxLines();
        final String strLIZJ = null;
        boolean z2 = true;
        if (maxLines != null && maxLines.intValue() > 0) {
            this.b.setMaxLines(maxLines.intValue());
        }
        if (attrItem != null) {
            List<ECUrlModel> picUrls = format.getPicUrls();
            if (picUrls != null && !picUrls.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            String type = format.getType();
            if (type != null) {
                boolValueOf = Boolean.valueOf(StringUtilsKt.isNonNullOrEmpty(type));
            } else {
                boolValueOf = null;
            }
            ECUrlModel logo = format.getLogo();
            if (logo != null) {
                uri = logo.getUri();
            } else {
                uri = null;
            }
            this.k = StringUtilsKt.isNonNullOrEmpty(uri);
            if (!z || !Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                z2 = false;
            }
            this.l = z2;
            if (Intrinsics.areEqual(format.getType(), "0")) {
                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f111720);
            } else if (Intrinsics.areEqual(format.getType(), ProfileManager.VERSION)) {
                strLIZJ = C333640Cvn.LIZJ(R.string.__res_0x7f111704);
            }
            LinearLayout linearLayout2 = this.f;
            if (linearLayout2 != null) {
                C0DU9.LJII(linearLayout2, this.l);
            }
            LinearLayout linearLayout3 = this.e;
            if (linearLayout3 != null) {
                C0DU9.LJII(linearLayout3, z);
            }
            RoundedFrameLayout roundedFrameLayout = this.d;
            if (roundedFrameLayout != null) {
                C0DU9.LJII(roundedFrameLayout, this.k);
            }
            this.b.setText(attrItem.getDesc());
            boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(attrItem.getTitle());
            C0DU9.LJII(this.a, zIsNonNullOrEmpty);
            if (zIsNonNullOrEmpty) {
                this.a.setText(attrItem.getTitle());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.i);
                sb.append(attrItem.getTitle());
                this.i = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.i);
            sb2.append(attrItem.getDesc());
            this.i = StringBuilderCache.release(sb2);
            if (this.k) {
                InterfaceC323020Cef interfaceC323020Cef2 = this.j;
                if (interfaceC323020Cef2 != null) {
                    interfaceC323020Cef2.LIZJ();
                }
                SquareImageView squareImageView = this.c;
                if (squareImageView != null) {
                    ECFrescoHelper.bindImage(squareImageView, format.getLogo());
                }
            }
            if (this.l) {
                format.getType();
                InterfaceC323020Cef interfaceC323020Cef3 = this.j;
                if (interfaceC323020Cef3 != null) {
                    interfaceC323020Cef3.LIZ();
                }
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText(format.getContext());
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.i);
                sb3.append(format.getContext());
                this.i = StringBuilderCache.release(sb3);
            }
            Activity activity = PluginHelper.getActivity(getContext());
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            final FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            if (supportFragmentManager != null && (linearLayout = this.e) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: X.0Cee
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC323010Cee.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC323010Cee viewOnClickListenerC323010Cee, View view) throws JSONException {
                        List<ECUrlModel> picUrls2;
                        String simpleName = null;
                        if (StringUtilsKt.isNonNullOrEmpty(strLIZJ)) {
                            C05B2 c05b2 = BrandQualificationDialog.Companion;
                            ProductFormat data = format;
                            c05b2.getClass();
                            Intrinsics.checkNotNullParameter(data, "data");
                            BrandQualificationDialog brandQualificationDialog = new BrandQualificationDialog();
                            brandQualificationDialog.mData = data;
                            brandQualificationDialog.show(supportFragmentManager, (String) null);
                        } else {
                            String pageTitle = format.getPageTitle();
                            if (pageTitle == null) {
                                pageTitle = C333640Cvn.LIZJ(R.string.__res_0x7f111725);
                            }
                            String images_panel_jump_url = ECSettingKeys.INSTANCE.getIMAGES_PANEL_JUMP_URL();
                            if (images_panel_jump_url.length() > 0 && (picUrls2 = format.getPicUrls()) != null && !picUrls2.isEmpty()) {
                                Uri.Builder builderBuildUpon = Uri.parse(images_panel_jump_url).buildUpon();
                                JSONArray jSONArray = new JSONArray();
                                Iterator<T> it = format.getPicUrls().iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), it.next()));
                                }
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("images", jSONArray);
                                jSONObject.put(MiPushMessage.KEY_TITLE, pageTitle);
                                jSONObject.put("images_padding", "16px");
                                jSONObject.put("type", 1);
                                builderBuildUpon.appendQueryParameter("mega_object", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                String string = builderBuildUpon.build().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                Context context = this.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                ECLiveHybridUtil.LIZLLL(PluginResourcesKt.pluginContext(context, true), string, null, false, false);
                            }
                        }
                        C323000Ced c323000Ced = this;
                        InterfaceC323020Cef interfaceC323020Cef4 = c323000Ced.j;
                        if (interfaceC323020Cef4 != null) {
                            interfaceC323020Cef4.LIZIZ(c323000Ced.h, strLIZJ, format.getType());
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb4 = new StringBuilder();
                                sb4.append(System.currentTimeMillis());
                                sb4.append(",2,");
                                sb4.append(viewOnClickListenerC323010Cee.toString());
                                sb4.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb4.append(simpleName);
                                sb4.append(',');
                                sb4.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb4.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.v.AnchorV3ProductFormatItemView$initAction$1", "com_bytedance_android_shopping_anchorv3_view_AnchorV3ProductFormatItemView$initAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
