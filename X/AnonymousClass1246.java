package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.hybrid.jsb.DownloadShareXPlayCastVideoResultModel;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1246, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1246 extends Fragment implements SceneInterface {
    public View c;
    public HybridCard d;
    public final C1417700mt3 e = new AbstractC1418470muI() { // from class: X.0mt3
        @Override // X.AbstractC1418470muI
        public final Map LIZ(C1418110mti manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            return MapsKt__MapsKt.mapOf(TuplesKt.to("sendXPlayMessage", new BaseStatefulMethod.Provider() { // from class: X.0mm9
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AbstractC1410170mgu<C1413380mm5, Object>() { // from class: X.0mm6
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object obj, CallContext context) {
                            C1413380mm5 params = (C1413380mm5) obj;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            C1478570oTE.LIZ().LIZIZ(new C779680UbT(params.LIZIZ(), params.LIZ()));
                            finishWithSuccess();
                        }
                    };
                }
            }), TuplesKt.to("showXPlayFloatViewTip", new BaseStatefulMethod.Provider() { // from class: X.0mmA
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AbstractC1410180mgv<C1413410mm8, Object>() { // from class: X.0mm7
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object obj, CallContext context) {
                            C1413410mm8 params = (C1413410mm8) obj;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            C1478570oTE.LIZ().LIZIZ(new Object(params.LIZIZ(), params.LIZ()) { // from class: X.01Ur
                                public final String LIZ;
                                public final Integer LIZIZ;

                                public final boolean equals(Object obj2) {
                                    if (this == obj2) {
                                        return true;
                                    }
                                    if (!(obj2 instanceof C384601Ur)) {
                                        return false;
                                    }
                                    C384601Ur c384601Ur = (C384601Ur) obj2;
                                    return Intrinsics.areEqual(this.LIZ, c384601Ur.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384601Ur.LIZIZ);
                                }

                                public final int hashCode() {
                                    String str = this.LIZ;
                                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                                    Integer num = this.LIZIZ;
                                    return iHashCode + (num != null ? num.hashCode() : 0);
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("CloudGameFloatViewTipEvent(tip=");
                                    sb.append(this.LIZ);
                                    sb.append(", duration=");
                                    sb.append(this.LIZIZ);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = str;
                                    this.LIZIZ = num;
                                }
                            });
                        }
                    };
                }
            }), TuplesKt.to("downloadShareXPlayCastVideo", new BaseStatefulMethod.Provider() { // from class: X.0mt4
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AbstractC1414930moa<JsonObject, DownloadShareXPlayCastVideoResultModel>() { // from class: X.0mt6
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(Object obj, CallContext context) {
                            String strLJIIIIZZ;
                            JsonObject params = (JsonObject) obj;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            GameCPLogger.LIZJ("LiveCloudGame", "downloadShareCloudGameCastVideo invoke()");
                            JsonElement jsonElement = params.get("imagePath");
                            if (jsonElement != null) {
                                DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                                strLJIIIIZZ = DownloadInfoFactory.LJIIIIZZ(jsonElement);
                            } else {
                                strLJIIIIZZ = null;
                            }
                            C1478570oTE.LIZ().LIZIZ(new C0CVB(strLJIIIIZZ));
                            DownloadShareXPlayCastVideoResultModel downloadShareXPlayCastVideoResultModel = new DownloadShareXPlayCastVideoResultModel();
                            downloadShareXPlayCastVideoResultModel.LIZ(DownloadShareXPlayCastVideoResultModel.Code.Success);
                            finishWithResult(downloadShareXPlayCastVideoResultModel);
                        }
                    };
                }
            }));
        }
    };
    public Disposable f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/gamecp/cloudgame_impl/view/MapPlayFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MapPlayFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.release();
        }
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        DownloadProvider.r = false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = HostProxy.getHostService().getBrowserService().LJLJL(this.e).subscribe();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        Boolean boolValueOf;
        String string13;
        Integer numValueOf;
        String string14;
        String string15;
        String string16;
        String string17;
        String string18;
        String string19;
        String string20;
        String string21;
        String string22;
        String string23;
        String string24;
        String string25;
        Integer numValueOf2;
        String string26;
        Boolean boolValueOf2;
        String string27;
        String string28;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1379, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setWillNotDraw(false);
        final C124C value = new SettingKey<C124C>() { // from class: X.124D
            {
                new C124C();
                new C124C();
            }
        }.getValue();
        Uri.Builder builderBuildUpon = Uri.parse(value.LIZ()).buildUpon();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("cloudGameId")) == null) {
            string = "";
        }
        Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("cloudGameId", string);
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("gameIcon")) == null) {
            string2 = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("gameIcon", string2);
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("isAnchor")) == null) {
            string3 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("isAnchor", string3);
        Bundle arguments4 = getArguments();
        if (arguments4 == null || (string4 = arguments4.getString(Scene.SCENE_SERVICE)) == null) {
            string4 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter(Scene.SCENE_SERVICE, string4);
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string5 = arguments5.getString("videoId")) == null) {
            string5 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("videoId", string5);
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (string6 = arguments6.getString("enterFrom")) == null) {
            string6 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("enterFrom", string6);
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (string7 = arguments7.getString("clickId")) == null) {
            string7 = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("clickId", string7);
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (string8 = arguments8.getString("isAds")) == null) {
            string8 = "";
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("isAds", string8);
        Bundle arguments9 = getArguments();
        if (arguments9 == null || (string9 = arguments9.getString("bizMode")) == null) {
            string9 = "";
        }
        Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("bizMode", string9);
        Bundle arguments10 = getArguments();
        if (arguments10 == null || (string10 = arguments10.getString("requestId")) == null) {
            string10 = "";
        }
        Uri.Builder builderAppendQueryParameter10 = builderAppendQueryParameter9.appendQueryParameter("requestId", string10);
        Bundle arguments11 = getArguments();
        if (arguments11 == null || (string11 = arguments11.getString("adExtra")) == null) {
            string11 = "";
        }
        Uri.Builder builderAppendQueryParameter11 = builderAppendQueryParameter10.appendQueryParameter("adExtra", string11);
        Bundle arguments12 = getArguments();
        if (arguments12 == null || (string12 = arguments12.getString("authorId")) == null) {
            string12 = "";
        }
        Uri.Builder builderAppendQueryParameter12 = builderAppendQueryParameter11.appendQueryParameter("authorId", string12);
        Bundle arguments13 = getArguments();
        if (arguments13 != null) {
            boolValueOf = Boolean.valueOf(arguments13.getBoolean("hasChallengeAgain", false));
        } else {
            boolValueOf = null;
        }
        Uri.Builder builderAppendQueryParameter13 = builderAppendQueryParameter12.appendQueryParameter("hasChallengeAgain", String.valueOf(boolValueOf));
        Bundle arguments14 = getArguments();
        if (arguments14 == null || (string13 = arguments14.getString("enterMethod")) == null) {
            string13 = "";
        }
        Uri.Builder builderAppendQueryParameter14 = builderAppendQueryParameter13.appendQueryParameter("enterMethod", string13);
        Bundle arguments15 = getArguments();
        if (arguments15 != null) {
            numValueOf = Integer.valueOf(arguments15.getInt("gameStageType", GameStageType.NONE.getType()));
        } else {
            numValueOf = null;
        }
        Uri.Builder builderAppendQueryParameter15 = builderAppendQueryParameter14.appendQueryParameter("gameStageType", String.valueOf(numValueOf));
        Bundle arguments16 = getArguments();
        if (arguments16 == null || (string14 = arguments16.getString("contentId")) == null) {
            string14 = "";
        }
        Uri.Builder builderAppendQueryParameter16 = builderAppendQueryParameter15.appendQueryParameter("contentId", string14);
        Bundle arguments17 = getArguments();
        if (arguments17 == null || (string15 = arguments17.getString("promoterId")) == null) {
            string15 = "";
        }
        Uri.Builder builderAppendQueryParameter17 = builderAppendQueryParameter16.appendQueryParameter("promoterId", string15);
        Bundle arguments18 = getArguments();
        if (arguments18 == null || (string16 = arguments18.getString("trafficSource")) == null) {
            string16 = "";
        }
        Uri.Builder builderAppendQueryParameter18 = builderAppendQueryParameter17.appendQueryParameter("trafficSource", string16);
        Bundle arguments19 = getArguments();
        if (arguments19 == null || (string17 = arguments19.getString("creativeId")) == null) {
            string17 = "";
        }
        Uri.Builder builderAppendQueryParameter19 = builderAppendQueryParameter18.appendQueryParameter("creativeId", string17);
        Bundle arguments20 = getArguments();
        if (arguments20 == null || (string18 = arguments20.getString("isOtherChannel")) == null) {
            string18 = "";
        }
        Uri.Builder builderAppendQueryParameter20 = builderAppendQueryParameter19.appendQueryParameter("isOtherChannel", string18);
        Bundle arguments21 = getArguments();
        if (arguments21 == null || (string19 = arguments21.getString("commonParams")) == null) {
            string19 = "";
        }
        Uri.Builder builderAppendQueryParameter21 = builderAppendQueryParameter20.appendQueryParameter("commonParams", string19);
        Bundle arguments22 = getArguments();
        if (arguments22 == null || (string20 = arguments22.getString("adLogExtra")) == null) {
            string20 = "";
        }
        Uri.Builder builderAppendQueryParameter22 = builderAppendQueryParameter21.appendQueryParameter("adLogExtra", string20);
        Bundle arguments23 = getArguments();
        if (arguments23 == null || (string21 = arguments23.getString("adSourceType")) == null) {
            string21 = "";
        }
        Uri.Builder builderAppendQueryParameter23 = builderAppendQueryParameter22.appendQueryParameter("adSourceType", string21);
        Bundle arguments24 = getArguments();
        if (arguments24 == null || (string22 = arguments24.getString("stockType")) == null) {
            string22 = "";
        }
        Uri.Builder builderAppendQueryParameter24 = builderAppendQueryParameter23.appendQueryParameter("stockType", string22);
        Bundle arguments25 = getArguments();
        if (arguments25 == null || (string23 = arguments25.getString("originalSystemOrigin")) == null) {
            string23 = "";
        }
        Uri.Builder builderAppendQueryParameter25 = builderAppendQueryParameter24.appendQueryParameter("originalSystemOrigin", string23);
        Bundle arguments26 = getArguments();
        if (arguments26 == null || (string24 = arguments26.getString("ifDou")) == null) {
            string24 = "";
        }
        Uri.Builder builderAppendQueryParameter26 = builderAppendQueryParameter25.appendQueryParameter("ifDou", string24);
        Bundle arguments27 = getArguments();
        if (arguments27 == null || (string25 = arguments27.getString("promoteInstanceId")) == null) {
            string25 = "";
        }
        Uri.Builder builderAppendQueryParameter27 = builderAppendQueryParameter26.appendQueryParameter("promoteInstanceId", string25);
        Bundle arguments28 = getArguments();
        if (arguments28 != null) {
            numValueOf2 = Integer.valueOf(arguments28.getInt("ugcCanMount", 1));
        } else {
            numValueOf2 = null;
        }
        Uri.Builder builderAppendQueryParameter28 = builderAppendQueryParameter27.appendQueryParameter("ugcCanMount", String.valueOf(numValueOf2));
        Bundle arguments29 = getArguments();
        if (arguments29 != null) {
            string26 = arguments29.getString("deeplink", "");
        } else {
            string26 = null;
        }
        Uri.Builder builderAppendQueryParameter29 = builderAppendQueryParameter28.appendQueryParameter("deeplink", string26);
        Bundle arguments30 = getArguments();
        if (arguments30 != null) {
            boolValueOf2 = Boolean.valueOf(arguments30.getBoolean("isDowngrade", false));
        } else {
            boolValueOf2 = null;
        }
        Uri uriBuild = builderAppendQueryParameter29.appendQueryParameter("isDowngrade", String.valueOf(boolValueOf2)).build();
        Context context = getContext();
        if (context != null) {
            IBrowserService browserService = HostProxy.getHostService().getBrowserService();
            Uri uri = Uri.parse(uriBuild.toString());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            this.d = browserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.124A
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onJsbRegistered() {
                    GameCPLogger.LIZJ("MapPlayFragment", "onJsbRegistered");
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadSuccess(View view) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadSuccess url: ");
                    sb.append(value);
                    GameCPLogger.LIZJ("MapPlayFragment", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onLoadFail(View view, String str2, String str3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onLoadFail url: ");
                    sb.append(str2);
                    sb.append(" reason: ");
                    sb.append(str3);
                    GameCPLogger.LIZIZ("MapPlayFragment", StringBuilderCache.release(sb));
                }
            });
        }
        View view = this.c;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null) {
            viewGroup2.addView(this.d, new FrameLayout.LayoutParams(-1, -1));
        }
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.load(null, null);
        }
        Bundle arguments31 = getArguments();
        if (arguments31 == null || (string27 = arguments31.getString("cloudGameId")) == null) {
            string27 = "";
        }
        C124W c124wLIZ = C197349123c.LIZ(string27);
        if (c124wLIZ != null) {
            String string29 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string29, "toString(...)");
            C197382124j c197382124j = c124wLIZ.j;
            c197382124j.getClass();
            c197382124j.LIZ.LJL("dygame_tech_cg_open_play_end_page", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", string29)));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("map play end page show, schema: ");
            sb.append(string29);
            C197347123a.LIZJ(StringBuilderCache.release(sb));
        }
        Bundle arguments32 = getArguments();
        if (arguments32 != null && (string28 = arguments32.getString("cloudGameId")) != null) {
            str = string28;
        }
        C124M c124mLIZJ = C197348123b.LIZJ(str);
        if (c124mLIZJ != null) {
            String string30 = uriBuild.toString();
            Intrinsics.checkNotNullExpressionValue(string30, "toString(...)");
            c124mLIZJ.LJIL(string30);
        }
        DownloadProvider.r = true;
        View view2 = this.c;
        if (view2 != null) {
            return view2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }
}
