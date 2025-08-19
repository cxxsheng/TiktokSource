package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.flowfeed.utils.h;
import com.ss.android.ugc.aweme.search.mob.vs.VsMovieSelectionPopupEvent;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS170S0101000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212600hYF extends AbstractC1212610hYG implements StatefulMethod {
    public boolean d;

    public static void LIZJ(String str, InterfaceC1212620hYH interfaceC1212620hYH) {
        VsMovieSelectionPopupEvent vsMovieSelectionPopupEvent = new VsMovieSelectionPopupEvent(0);
        vsMovieSelectionPopupEvent.LJJJJI(str);
        Map<String, Object> logExtra = interfaceC1212620hYH.getLogExtra();
        if (logExtra != null) {
            for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                vsMovieSelectionPopupEvent.LJJI(entry.getKey(), entry.getValue().toString());
            }
        }
        vsMovieSelectionPopupEvent.post();
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue;
        XContextProviderFactory contextProviderFactory;
        final InterfaceC1212620hYH params = (InterfaceC1212620hYH) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            DmtToast.makeNegativeToast((Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class), R.string.network_unavailable).show();
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "network error.", null, 4, null);
            return;
        }
        if (!h.LIZ()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "double click!", null, 4, null);
            return;
        }
        this.d = false;
        String albumId = params.getParams().getAlbumId();
        int iIntValue3 = params.getParams().getSeqsCount().intValue();
        int iIntValue4 = params.getParams().getAlbumListShowTitle().intValue();
        String title = params.getParams().getTitle();
        boolean zAreEqual = Intrinsics.areEqual(params.getType(), "vs");
        String alasrc = params.getParams().getAlasrc();
        if (alasrc == null) {
            alasrc = "";
        }
        if (iIntValue4 != 1) {
            z = true;
        } else {
            z = false;
        }
        Number mpId = params.getParams().getMpId();
        if (mpId != null) {
            iIntValue = mpId.intValue();
        } else {
            iIntValue = 0;
        }
        Number schemaType = params.getParams().getSchemaType();
        if (schemaType != null) {
            iIntValue2 = schemaType.intValue();
        } else {
            iIntValue2 = 0;
        }
        Boolean showPeriod = params.getParams().getShowPeriod();
        if (showPeriod != null) {
            zBooleanValue = showPeriod.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (albumId.length() != 0 && iIntValue3 != 0 && title.length() != 0) {
            final Context context = (Context) C524630Kb4.LIZ(getContextProviderFactory(), Context.class);
            if (context == null && ((contextProviderFactory = getContextProviderFactory()) == null || (context = (Context) contextProviderFactory.provideInstance(Context.class)) == null)) {
                return;
            }
            if (context instanceof FragmentActivity) {
                try {
                    C1217880hgl.LIZJ(C1217590hgI.LIZ(iIntValue3, new InterfaceC1217560hgF() { // from class: X.0hYD
                        @Override // X.InterfaceC1217560hgF
                        public final void Sb(int i, EpisodeData episodeData) {
                            Intrinsics.checkNotNullParameter(episodeData, "episodeData");
                            C1212600hYF c1212600hYF = this;
                            if (!c1212600hYF.d) {
                                c1212600hYF.d = true;
                                C1212600hYF.LIZJ("show", params);
                            }
                        }

                        @Override // X.InterfaceC1217560hgF
                        public final void h5(int i, EpisodeData episodeData) {
                            Intrinsics.checkNotNullParameter(episodeData, "episodeData");
                            C1217880hgl.LIZIZ((FragmentActivity) context);
                            C1212600hYF c1212600hYF = this;
                            InterfaceC1212620hYH interfaceC1212620hYH = params;
                            Context context2 = context;
                            c1212600hYF.getClass();
                            Uri.Builder builderBuildUpon = Uri.parse(episodeData.getScheme()).buildUpon();
                            Map<String, Object> schemaLogExtra = interfaceC1212620hYH.getSchemaLogExtra();
                            if (schemaLogExtra != null) {
                                for (Map.Entry<String, Object> entry : schemaLogExtra.entrySet()) {
                                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue().toString());
                                }
                            }
                            SmartRouter.buildRoute(context2, builderBuildUpon.build().toString()).open();
                            C1212600hYF c1212600hYF2 = this;
                            InterfaceC1212620hYH interfaceC1212620hYH2 = params;
                            c1212600hYF2.getClass();
                            C1212600hYF.LIZJ("click", interfaceC1212620hYH2);
                        }
                    }, new InterfaceC1217630hgM() { // from class: X.0hYE
                        @Override // X.InterfaceC1217630hgM
                        public final void f5() {
                            C1212600hYF c1212600hYF = this.a;
                            InterfaceC1212620hYH interfaceC1212620hYH = params;
                            c1212600hYF.getClass();
                            C1212600hYF.LIZJ("switch_tab", interfaceC1212620hYH);
                        }
                    }, false, false, iIntValue, albumId, zAreEqual, z, iIntValue2, null, 0, 0, alasrc, zBooleanValue), (FragmentActivity) context, title, new ALambdaS170S0101000_26(context, iIntValue3, 1));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xop11", "h", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "XOpenEpisodeSheetMethod");
                    C1181120gjT.LIZJ("XOpenEpisodeSheetMethod", "XOpenEpisodeSheetError", e);
                }
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC1212640hYJ.class), null, 2, null);
                return;
            }
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "providerContext isn't FragmentActivity.", null, 4, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid input params. album = ");
        sb.append(albumId);
        sb.append(", count = ");
        sb.append(iIntValue3);
        sb.append(", title = ");
        sb.append(title);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb), null, 4, null);
    }
}
